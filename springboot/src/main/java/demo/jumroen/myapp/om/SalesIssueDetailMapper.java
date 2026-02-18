package demo.jumroen.myapp.om;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.tax.VatRepository;
import demo.jumroen.myapp.wh.Product;
import demo.jumroen.myapp.wh.ProductRepository;
import demo.jumroen.myapp.wh.ProductSerial;
import demo.jumroen.myapp.wh.ProductSerialRepository;

@Component
public class SalesIssueDetailMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static SalesIssueRepository salesIssueRepository;
    private static ProductRepository productRepository;
    private static ProductSerialRepository productSerialRepository;
    private static VatRepository vatRepository;
    private static MasterItemRepository masterItemRepository;

    public SalesIssueDetailMapper(AnalysisCodeRepository analysisCodeRepository, SalesIssueRepository salesIssueRepository, ProductRepository productRepository, ProductSerialRepository productSerialRepository, VatRepository vatRepository, MasterItemRepository masterItemRepository) {
        SalesIssueDetailMapper.analysisCodeRepository = analysisCodeRepository;
        SalesIssueDetailMapper.salesIssueRepository = salesIssueRepository;
        SalesIssueDetailMapper.productRepository = productRepository;
        SalesIssueDetailMapper.productSerialRepository = productSerialRepository;
        SalesIssueDetailMapper.vatRepository = vatRepository;
        SalesIssueDetailMapper.masterItemRepository = masterItemRepository;
    }

    public static SalesIssueDetailDTO toDTO(SalesIssueDetail entity) {
        if (entity == null) return null;
        SalesIssueDetailDTO dto = new SalesIssueDetailDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setProductVendorPartNo(entity.getProductVendorPartNo());
        dto.setStatus(entity.getStatus());
        dto.setQuantity(entity.getQuantity());
        dto.setUnitAmountWithVat(entity.getUnitAmountWithVat());
        dto.setUnitAmount(entity.getUnitAmount());
        dto.setSubTotalAmount(entity.getSubTotalAmount());
        dto.setSubTotalAmountNoVat(entity.getSubTotalAmountNoVat());
        dto.setSubTotalAmountWithVat(entity.getSubTotalAmountWithVat());
        dto.setMasterDiscountAmount(entity.getMasterDiscountAmount());
        dto.setDiscountAmount(entity.getDiscountAmount());
        dto.setDiscountAmountWithVat(entity.getDiscountAmountWithVat());
        dto.setTransportationAmount(entity.getTransportationAmount());
        dto.setTransportationAmount2(entity.getTransportationAmount2());
        dto.setTransportationAmountWithVat(entity.getTransportationAmountWithVat());
        dto.setTransportationAmountWithVat2(entity.getTransportationAmountWithVat2());
        dto.setTotalDiscountAmount(entity.getTotalDiscountAmount());
        dto.setNetTotalAmount(entity.getNetTotalAmount());
        dto.setVatAmount(entity.getVatAmount());
        dto.setTotalAmount(entity.getTotalAmount());
        dto.setCostOfSalesAmount(entity.getCostOfSalesAmount());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getBranch() != null) {
            dto.setBranchObjectId(entity.getBranch().getObjectId());
            dto.setBranchId(entity.getBranch().getTransactionId());
        }
        if (entity.getSalesIssue() != null) {
            dto.setSalesIssueObjectId(entity.getSalesIssue().getObjectId());
            dto.setSalesIssueId(entity.getSalesIssue().getTransactionId());
        }
        if (entity.getProduct() != null) {
            dto.setProductObjectId(entity.getProduct().getObjectId());
            dto.setProductId(entity.getProduct().getTransactionId());
        }
        if (entity.getProductSerial() != null) {
            dto.setProductSerialObjectId(entity.getProductSerial().getObjectId());
            dto.setProductSerialId(entity.getProductSerial().getTransactionId());
        }
        if (entity.getVat() != null) {
            dto.setVatObjectId(entity.getVat().getObjectId());
            dto.setVatId(entity.getVat().getTransactionId());
        }
        if (entity.getUnit() != null) {
            dto.setUnitObjectId(entity.getUnit().getObjectId());
            dto.setUnitId(entity.getUnit().getTransactionId());
        }
        return dto;
    }

    public static SalesIssueDetailDTO toDTOWithDetails(SalesIssueDetail entity) {

        if (entity == null) return null;
        SalesIssueDetailDTO dto = SalesIssueDetailMapper.toDTO(entity);

        return dto;
    }

    public static SalesIssueDetail toEntity(SalesIssueDetailDTO dto) {
        if (dto == null) return null;
        SalesIssueDetail entity = new SalesIssueDetail();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setProductVendorPartNo(dto.getProductVendorPartNo());
        entity.setStatus(dto.getStatus());
        entity.setQuantity(dto.getQuantity());
        entity.setUnitAmountWithVat(dto.getUnitAmountWithVat());
        entity.setUnitAmount(dto.getUnitAmount());
        entity.setSubTotalAmount(dto.getSubTotalAmount());
        entity.setSubTotalAmountNoVat(dto.getSubTotalAmountNoVat());
        entity.setSubTotalAmountWithVat(dto.getSubTotalAmountWithVat());
        entity.setMasterDiscountAmount(dto.getMasterDiscountAmount());
        entity.setDiscountAmount(dto.getDiscountAmount());
        entity.setDiscountAmountWithVat(dto.getDiscountAmountWithVat());
        entity.setTransportationAmount(dto.getTransportationAmount());
        entity.setTransportationAmount2(dto.getTransportationAmount2());
        entity.setTransportationAmountWithVat(dto.getTransportationAmountWithVat());
        entity.setTransportationAmountWithVat2(dto.getTransportationAmountWithVat2());
        entity.setTotalDiscountAmount(dto.getTotalDiscountAmount());
        entity.setNetTotalAmount(dto.getNetTotalAmount());
        entity.setVatAmount(dto.getVatAmount());
        entity.setTotalAmount(dto.getTotalAmount());
        entity.setCostOfSalesAmount(dto.getCostOfSalesAmount());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getBranchObjectId()).orElse(null);
            entity.setBranch(obj);
        }
        if (dto.getSalesIssueObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesIssue obj = salesIssueRepository.findByObjectId(companyObjectId, dto.getSalesIssueObjectId()).orElse(null);
            entity.setSalesIssue(obj);
        }
        if (dto.getProductObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Product obj = productRepository.findByObjectId(companyObjectId, dto.getProductObjectId()).orElse(null);
            entity.setProduct(obj);
        }
        if (dto.getProductSerialObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            ProductSerial obj = productSerialRepository.findByObjectId(companyObjectId, dto.getProductSerialObjectId()).orElse(null);
            entity.setProductSerial(obj);
        }
        if (dto.getVatObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Vat obj = vatRepository.findByObjectId(companyObjectId, dto.getVatObjectId()).orElse(null);
            entity.setVat(obj);
        }
        if (dto.getUnitObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getUnitObjectId()).orElse(null);
            entity.setUnit(obj);
        }
        return entity;
    }
}
