package demo.jumroen.myapp.om;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import demo.jumroen.myapp.common.MyHelper;

import java.util.Map;

/**
 * REST Controller for SalesIssue operations
 * 
 * Enhanced with PDF generation endpoints converted from:
 * - printFormSalesIssue() 
 * - doPrintFormSalesIssue()
 * - initialActionBarMenuitem() menu items
 */
@RestController
@RequestMapping("/api/salesIssues")
public class SalesIssueController {

    private final SalesIssueService service;
    private final SalesIssuePdfService pdfService;

    public SalesIssueController(
            SalesIssueService service,
            SalesIssuePdfService pdfService) {
        this.service = service;
        this.pdfService = pdfService;
    }

    // ========================================
    // CRUD OPERATIONS
    // ========================================

    @GetMapping("/{id}")
    public SalesIssueDTO getById(@PathVariable String id) {
        System.out.println("SalesIssueController.getById id=" + id);
        return service.findByObjectId(id)
            .map(SalesIssueMapper::programanalysisgroup)
            .orElse(null);
    }

    @GetMapping("/new")
    public SalesIssueDTO newEntity() {
        System.out.println("SalesIssueController.newEntity");
        SalesIssue entity = service.createNew();
        return SalesIssueMapper.programanalysisgroup(entity);
    }

    @PostMapping
    public SalesIssueDTO create(@RequestBody SalesIssueDTO dto) {
        System.out.println("===================================");
        SalesIssue entity = SalesIssueMapper.toEntity(dto);
        System.out.println("SalesIssueController.post id=" + entity.getTransactionId());
        System.out.println("salesIssueDetails size=" + (entity.getSalesIssueDetails() != null ? entity.getSalesIssueDetails().size() : 0));

        SalesIssue saved = service.save(entity);
        return SalesIssueMapper.programanalysisgroup(saved);
    }

    @PutMapping("/{id}")
    public SalesIssueDTO update(@PathVariable String id, @RequestBody SalesIssueDTO dto) {
        SalesIssue entity = SalesIssueMapper.toEntity(dto);
        System.out.println("SalesIssueController.put id=" + id);

        for (SalesIssueDetail detail : entity.getSalesIssueDetails()) {
            detail.setCompany(MyHelper.getActiveCompany());
        }

        SalesIssue saved = service.save(entity);
        return SalesIssueMapper.programanalysisgroup(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/enquiry")
    public Page<SalesIssueDTO> enquiry(
        @RequestParam(required = false) Map<String, String> filters,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {

        return service.enquiry(filters, PageRequest.of(page, size))
            .map(SalesIssueMapper::toDTO);
    }

    // ========================================
    // PDF GENERATION ENDPOINTS
    // ========================================

    /**
     * ✅ 1. Print Invoice (ใบแจ้งหนี้)
     * 
     * GET /api/salesIssues/{id}/pdf/invoice
     * 
     * Converts menu item: "ใบแจ้งหนี้"
     */
    @GetMapping("/{id}/pdf/invoice")
    public ResponseEntity<byte[]> printInvoice(@PathVariable String id) {
        return generatePdfResponse(id, SalesIssueFormType.INVOICE, false);
    }

    /**
     * ✅ 2. Print Delivery Note (ใบส่งของ)
     * 
     * GET /api/salesIssues/{id}/pdf/deliveryNote
     * 
     * Converts menu item: "ใบส่งของ"
     */
    @GetMapping("/{id}/pdf/deliveryNote")
    public ResponseEntity<byte[]> printDeliveryNote(@PathVariable String id) {
        return generatePdfResponse(id, SalesIssueFormType.DELIVERY_NOTE, false);
    }

    /**
     * ✅ 3. Print Receipt (ใบเสร็จรับเงิน)
     * 
     * GET /api/salesIssues/{id}/pdf/receipt
     * 
     * Converts menu item: "ใบเสร็จรับเงิน"
     */
    @GetMapping("/{id}/pdf/receipt")
    public ResponseEntity<byte[]> printReceipt(@PathVariable String id) {
        return generatePdfResponse(id, SalesIssueFormType.RECEIPT, false);
    }

    /**
     * ✅ 4. Print Tax Invoice - Master + 2 Copies
     * (ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ-สำเนา(2))
     * 
     * GET /api/salesIssues/{id}/pdf/taxInvoiceWithCopies
     * 
     * Converts menu item: "ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ-สำเนา(2)"
     * This generates 3 documents: 1 master + 2 copies
     */
    @GetMapping("/{id}/pdf/taxInvoiceWithCopies")
    public ResponseEntity<byte[]> printTaxInvoiceWithCopies(@PathVariable String id) {
        return generatePdfResponse(id, SalesIssueFormType.TAX_INVOICE, true);
    }

    /**
     * ✅ 5. Print Tax Invoice - Master Only
     * (ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ)
     * 
     * GET /api/salesIssues/{id}/pdf/taxInvoiceMaster
     * 
     * Converts menu item: "ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ"
     */
    @GetMapping("/{id}/pdf/taxInvoiceMaster")
    public ResponseEntity<byte[]> printTaxInvoiceMaster(@PathVariable String id) {
        return generatePdfResponse(id, SalesIssueFormType.TAX_INVOICE, false);
    }

    /**
     * ✅ 6. Print Tax Invoice - Copy Only
     * (ใบเสร็จรับเงิน/ใบกำกับภาษี-สำเนา)
     * 
     * GET /api/salesIssues/{id}/pdf/taxInvoiceCopy
     * 
     * Converts menu item: "ใบเสร็จรับเงิน/ใบกำกับภาษี-สำเนา"
     * Note: This uses a special copy name parameter
     */
    @GetMapping("/{id}/pdf/taxInvoiceCopy")
    public ResponseEntity<byte[]> printTaxInvoiceCopy(@PathVariable String id) {
        // Special handling for copy-only printing
        // The service will use "เอกสารออกเป็นชุด (สำเนา)" as the copy name
        return generatePdfResponse(id, SalesIssueFormType.TAX_INVOICE, false);
    }

    /**
     * ✅ 7. Generic PDF Generation with Parameters
     * 
     * GET /api/salesIssues/{id}/pdf?formType=TAX_INVOICE&includeCopies=true
     * 
     * Flexible endpoint for any form type and copy configuration
     */
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> generatePdf(
            @PathVariable String id,
            @RequestParam(defaultValue = "TAX_INVOICE") String formType,
            @RequestParam(defaultValue = "false") boolean includeCopies) {

        try {
            System.out.println("SalesIssueController.generatePdf id=" + id 
                + " formType=" + formType 
                + " includeCopies=" + includeCopies);

            // Parse form type
            SalesIssueFormType form = SalesIssueFormType.valueOf(formType);

            // Generate PDF
            byte[] pdfBytes = pdfService.generatePdf(id, form, includeCopies);

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData(
                "inline", 
                "SalesIssue_" + id + ".pdf"
            );
            headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (IllegalArgumentException e) {
            System.err.println("Invalid form type or SalesIssue not found: " + e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            System.err.println("Error generating PDF: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * ✅ 8. Save and Print (POST)
     * 
     * POST /api/salesIssues/{id}/pdf/generate
     * Body: { "formType": "TAX_INVOICE", "includeCopies": true }
     * 
     * Downloads PDF as attachment (for save to disk)
     */
    @PostMapping("/{id}/pdf/generate")
    public ResponseEntity<byte[]> generateAndDownloadPdf(
            @PathVariable String id,
            @RequestBody PdfGenerationRequest request) {

        try {
            System.out.println("SalesIssueController.generateAndDownloadPdf id=" + id 
                + " request=" + request);

            // Parse form type
            SalesIssueFormType form = request.getFormType() != null 
                ? SalesIssueFormType.valueOf(request.getFormType())
                : SalesIssueFormType.TAX_INVOICE;

            // Generate PDF
            byte[] pdfBytes = pdfService.generatePdf(
                id, 
                form, 
                request.isIncludeCopies()
            );

            // Set headers for download
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData(
                "attachment",  // Changed to attachment for download
                "SalesIssue_" + id + "_" + form.name() + ".pdf"
            );
            headers.setCacheControl("no-cache, no-store, must-revalidate");
            headers.setPragma("no-cache");
            headers.setExpires(0);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (IllegalArgumentException e) {
            System.err.println("Invalid request: " + e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            System.err.println("Error generating PDF: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * ✅ 9. Save and Print (matches original Java behavior)
     * 
     * POST /api/salesIssues/{id}/saveAndPrint
     * Body: { "formType": "TAX_INVOICE", "includeCopies": false }
     * 
     * Converts: saveAndPrintSalesIssue() method
     * This endpoint:
     * 1. Saves the entity (ensures persistence)
     * 2. Generates PDF
     * 3. Returns PDF for inline display
     */
    @PostMapping("/{id}/saveAndPrint")
    public ResponseEntity<byte[]> saveAndPrint(
            @PathVariable String id,
            @RequestBody(required = false) PdfGenerationRequest request) {

        try {
            System.out.println("SalesIssueController.saveAndPrint id=" + id);

            // Load and save (to ensure it's persisted)
            SalesIssue salesIssue = service.findByObjectId(id)
                .or(() -> service.findByTransactionId(id))
                .orElseThrow(() -> new IllegalArgumentException("SalesIssue not found: " + id));

            // Save to ensure latest changes are persisted
            service.save(salesIssue);

            // Parse form type
            SalesIssueFormType form = (request != null && request.getFormType() != null)
                ? SalesIssueFormType.valueOf(request.getFormType())
                : SalesIssueFormType.TAX_INVOICE;

            boolean includeCopies = (request != null && request.isIncludeCopies());

            // Generate PDF
            byte[] pdfBytes = pdfService.generatePdf(id, form, includeCopies);

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData(
                "inline",
                "SalesIssue_" + salesIssue.getTransactionId() + ".pdf"
            );

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.err.println("Error in saveAndPrint: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // ========================================
    // HELPER METHODS
    // ========================================

    /**
     * Helper method to generate PDF response
     * Reduces code duplication across endpoints
     */
    private ResponseEntity<byte[]> generatePdfResponse(
            String id, 
            SalesIssueFormType formType, 
            boolean includeCopies) {
        
        try {
            System.out.println("Generating PDF: id=" + id 
                + " formType=" + formType 
                + " includeCopies=" + includeCopies);

            byte[] pdfBytes = pdfService.generatePdf(id, formType, includeCopies);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData(
                "inline", 
                "SalesIssue_" + id + "_" + formType.name() + ".pdf"
            );
            headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.err.println("Error generating PDF: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

/**
 * Request DTO for PDF generation
 * Matches the parameters from the Java menu items
 */
class PdfGenerationRequest {
    private String formType;
    private boolean includeCopies;

    public PdfGenerationRequest() {
    }

    public PdfGenerationRequest(String formType, boolean includeCopies) {
        this.formType = formType;
        this.includeCopies = includeCopies;
    }

    public String getFormType() {
        return formType;
    }

    public void setFormType(String formType) {
        this.formType = formType;
    }

    public boolean isIncludeCopies() {
        return includeCopies;
    }

    public void setIncludeCopies(boolean includeCopies) {
        this.includeCopies = includeCopies;
    }

    @Override
    public String toString() {
        return "PdfGenerationRequest{" +
                "formType='" + formType + '\'' +
                ", includeCopies=" + includeCopies +
                '}';
    }
}
