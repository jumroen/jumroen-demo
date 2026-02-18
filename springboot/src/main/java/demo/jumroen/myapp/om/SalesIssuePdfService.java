package demo.jumroen.myapp.om;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.common.MyUtil;
import demo.jumroen.myapp.config.ReportsConfig;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfExporterConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;

import javax.sql.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

@Service
public class SalesIssuePdfService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ReportsConfig reportsConfig;

    private final DataSource dataSource;
    private final SalesIssueService salesIssueService;

    public SalesIssuePdfService(SalesIssueService salesIssueService, DataSource dataSource) {
        this.salesIssueService = salesIssueService;
        this.dataSource = dataSource;
    }

    public byte[] generatePdf(String salesIssueId, SalesIssueFormType formType, boolean includeCopies) throws Exception {
        SalesIssue salesIssue = salesIssueService.findByObjectId(salesIssueId)
            .or(() -> salesIssueService.findByTransactionId(salesIssueId))
            .orElseThrow(() -> new IllegalArgumentException("SalesIssue not found: " + salesIssueId));
        return generatePdfInternal(salesIssue, formType, includeCopies);
    }

    private byte[] generatePdfInternal(SalesIssue salesIssue, SalesIssueFormType formType, boolean includeCopies) throws Exception {
        Company company = MyHelper.getActiveCompany();
        Map<String, Object> parameters = buildReportParameters(salesIssue, company, formType);
        Connection connection = getConnection();
        
        try {
            JasperPrint jasperPrint = generateReport(salesIssue, parameters, connection, "เอกสารออกเป็นชุด (ต้นฉบับ)");
            if (includeCopies) {
                JasperPrint jasperPrintCopy = generateReport(salesIssue, parameters, connection, "เอกสารออกเป็นชุด (สำเนา)");
                for (int i = 0; i < jasperPrintCopy.getPages().size(); i++) {
                    jasperPrint.addPage(jasperPrintCopy.getPages().get(i));
                }
                for (int i = 0; i < jasperPrintCopy.getPages().size(); i++) {
                    jasperPrint.addPage(jasperPrintCopy.getPages().get(i));
                }
            }
            return exportToPdf(jasperPrint);
        } finally {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }

    private Map<String, Object> buildReportParameters(SalesIssue salesIssue, Company company, SalesIssueFormType formType) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put(JRParameter.REPORT_LOCALE, Locale.forLanguageTag("th-TH"));
        parameters.put("Param_ReportFolderName", reportsConfig.getFolder());
        parameters.put("Param_FormName", formType.getDisplayName());
        parameters.put("Param_TaxInvoiceMasterCopyName", "เอกสารออกเป็นชุด (ต้นฉบับ)");
        parameters.put("Param_FromCompanyName", company.getName() != null ? company.getName() : "");
        parameters.put("Param_FromAddressName", company.getAddress1() != null ? company.getAddress1() : "");
        String address2 = (company.getAddress2() != null ? company.getAddress2() : "") + " " +
                         (company.getProvince() != null ? company.getProvince() : "") + " " +
                         (company.getPostalCode() != null ? company.getPostalCode() : "");
        parameters.put("Param_FromAddressName2", address2.trim());
        String taxId = company.getTaxId() != null ? company.getTaxId() : "";
        parameters.put("Param_FromCompanyTaxId", "เลขประจำตัวผู้เสียภาษี " + taxId);
        String phone = company.getPhoneNo() != null ? company.getPhoneNo() : "";
        String fax = company.getFaxNo() != null ? company.getFaxNo() : "";
        parameters.put("Param_FromCompanyPhoneFax", "Tel: " + phone + " Fax: " + fax);
        if (salesIssue.getAccount() != null) {
            parameters.put("Param_CompanyName", salesIssue.getAccountName() != null ? salesIssue.getAccountName() : "");
            parameters.put("Param_AddressName", salesIssue.getAddressInvoice() != null ? salesIssue.getAddressInvoice() : "");
            parameters.put("Param_PhoneNo", salesIssue.getAccountPhoneNo() != null ? salesIssue.getAccountPhoneNo() : "");
            parameters.put("Param_FromClientTaxId", salesIssue.getAccount().getTaxId() != null ? salesIssue.getAccount().getTaxId() : "");
        } else {
            parameters.put("Param_CompanyName", "");
            parameters.put("Param_AddressName", "");
            parameters.put("Param_PhoneNo", "");
            parameters.put("Param_FromClientTaxId", "");
        }
        parameters.put("Param_AttentionName", salesIssue.getAccountContactName() != null ? salesIssue.getAccountContactName() : "");
        parameters.put("Param_AttentionNameLabel", "");
        String salesPersonName = "";
        String salesPersonPhone = "";
        String salesPersonMobile = "";
        if (salesIssue.getAssignedToSalesPerson() != null) {
            salesPersonName = salesIssue.getAssignedToSalesPerson().getDescription() != null ? salesIssue.getAssignedToSalesPerson().getDescription() : "";
            if (salesIssue.getAssignedToSalesPerson().getUser() != null) {
                salesPersonPhone = salesIssue.getAssignedToSalesPerson().getUser().getPhoneNo() != null ? salesIssue.getAssignedToSalesPerson().getUser().getPhoneNo() : "";
                salesPersonMobile = salesIssue.getAssignedToSalesPerson().getUser().getMobileNo() != null ? salesIssue.getAssignedToSalesPerson().getUser().getMobileNo() : "";
            }
        }
        parameters.put("Param_FromName", salesPersonName);
        parameters.put("Param_FromPhoneFax", salesPersonPhone);
        parameters.put("Param_FromMobileNo", salesPersonMobile);
        parameters.put("Param_FromEMail", "");
        parameters.put("Param_FromEMailLabel", "");
        parameters.put("Param_Description", salesIssue.getDescription() != null ? salesIssue.getDescription() : "");
        parameters.put("Param_TransactionDate", "วันที่: " + MyUtil.formatDate(salesIssue.getTransactionDate()));
        String paymentDetail = MyHelper.getConfigValueString("OM", "PARAM_PAYMENT_INFORMATION", "");
        if (salesIssue.getRemark() != null && !salesIssue.getRemark().isEmpty()) {
            paymentDetail += "\n<style pdfFontName=\"Tahoma\" forecolor=\"red\" ><style isBold=\"true\">หมายเหตุ</style> " + salesIssue.getRemark() + "</style>";
        }
        parameters.put("Param_PaymentDetail", paymentDetail);
        BigDecimal totalAmount = BigDecimal.valueOf(salesIssue.getTotalAmount()).setScale(2, BigDecimal.ROUND_HALF_UP);
        parameters.put("Param_MasterTotalAmountString", "(" + MyUtil.spellNumber(totalAmount.doubleValue()) + ")");
        parameters.put("Param_PersonLabel", "ชื่อลูกค้า");
        parameters.put("Param_PersonFooter10", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER10", ""));
        parameters.put("Param_PersonFooter20", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER20", ""));
        parameters.put("Param_PersonFooter1", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER1", ""));
        parameters.put("Param_PersonFooter2", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER2", ""));
        parameters.put("Param_PersonFooter11", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER11", ""));
        parameters.put("Param_PersonFooter21", MyHelper.getConfigValueString("OM", "PARAM_SALESISSUE_PERSON_FOOTER21", ""));
        return parameters;
    }

    private JasperPrint generateReport(SalesIssue salesIssue, Map<String, Object> parameters, Connection connection, String copyName) throws Exception {
        parameters.put("Param_TaxInvoiceMasterCopyName", copyName);
        String sql = createDetailSQL(salesIssue);
        
        System.out.println("SalesIssuePdfService.generateReport() SQL: " + sql);
        
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        JRResultSetDataSource dataSource = new JRResultSetDataSource(resultSet);
        String formFileName = MyHelper.getConfigValueString("OM", "FILE_NAME_SALES_ISSUE_FORM", "form_om_taxinvoice_by_id.jasper");
        InputStream jasperStream = getJasperFile(formFileName);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperStream, parameters, dataSource);
        jasperStream.close();
        resultSet.close();
        statement.close();
        return jasperPrint;
    }

    /**
     * Create SQL query for detail data
     * Returns detail lines with master totals for JasperReports
     * Uses id fields instead of transactionId
     */
    private String createDetailSQL(SalesIssue salesIssue) {
        return String.format(
            "SELECT \n" +
            "    q.id AS masterId, \n" +
            "    qd.id AS detailId, \n" +
            "    qd.description AS description, \n" +
            "    p.id AS productId, \n" +
            "    p.description AS productDescription, \n" +
            "    qd.quantity AS quantity, \n" +
            "    qd.unitAmountWithVat AS unitAmount, \n" +
            "    qd.discountAmount AS discountAmount, \n" +
            "    qd.vatAmount AS vatAmount, \n" +
            "    qd.totalAmount AS totalAmount, \n" +
            "    q.totalProductAmountWithVat AS totalProductAmountWithVat, \n" +
            "    q.totalProductAmountNoVat AS totalProductAmountNoVat, \n" +
            "    q.netTotalAmount AS netTotalAmount, \n" +
            "    q.masterDiscountAmount AS masterDiscountAmount, \n" +
            "    q.totalDiscountAmount AS masterTotalDiscountAmount, \n" +
            "    q.totalTransportationAmount AS masterTotalTransportationAmount, \n" +
            "    q.totalTransportationAmount2 AS masterTotalTransportationAmount2, \n" +
            "    q.totalVatAmount AS masterTotalVatAmount, \n" +
            "    q.subTotalAmount AS masterSubTotalAmount, \n" +
            "    q.totalAmount AS masterTotalAmount \n" +
            "FROM SalesIssue q, \n" +
            "     SalesIssueDetail qd \n" +
            "LEFT JOIN Product p ON qd.productObjectId = p.objectId \n" +
            "WHERE qd.salesIssueObjectId = q.objectId \n" +
            "  AND q.objectId = '%s' \n" +
            "  AND q.companyObjectId = '%s' \n" +
            "ORDER BY qd.id",
            salesIssue.getObjectId(),
            salesIssue.getCompany().getObjectId()
        );
    }
    
    private byte[] exportToPdf(JasperPrint jasperPrint) throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        JRPdfExporter exporter = new JRPdfExporter();
        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
        exporter.setConfiguration(new SimplePdfExporterConfiguration());
        exporter.exportReport();
        return outputStream.toByteArray();
    }

    private Connection getConnection() throws Exception {
        try {
            return dataSource.getConnection();
        } catch (Exception e1) {
            try {
                Session session = entityManager.unwrap(Session.class);
                final Connection[] conn = new Connection[1];
                session.doWork(connection -> conn[0] = connection);
                if (conn[0] != null) return conn[0];
            } catch (Exception e2) {
                return entityManager.unwrap(Connection.class);
            }
        }
        throw new RuntimeException("Could not obtain database connection");
    }

    private InputStream getJasperFile(String fileName) throws Exception {
        String path = reportsConfig.getFolder() + "/" + fileName;
        Boolean useFilesystem = MyHelper.getConfigValueBoolean("SYSTEM", "REPORTS_USE_FILESYSTEM", false);
        if (useFilesystem) {
            File file = new File(path);
            if (file.exists()) return new FileInputStream(file);
            throw new IllegalArgumentException("Jasper file not found in filesystem: " + path);
        } else {
            Resource resource = new ClassPathResource(path);
            if (resource.exists()) return resource.getInputStream();
            throw new IllegalArgumentException("Jasper file not found in classpath: " + path);
        }
    }
}

enum SalesIssueFormType {
    INVOICE("ใบแจ้งหนี้"),
    DELIVERY_NOTE("ใบส่งของ"),
    RECEIPT("ใบเสร็จรับเงิน"),
    TAX_INVOICE("ใบเสร็จรับเงิน/ใบกำกับภาษี");
    private final String displayName;
    SalesIssueFormType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
