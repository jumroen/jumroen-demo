package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.om.SalesIssue;
import demo.jumroen.myapp.om.SalesIssueRepository;

@Component
public class ProductSerialMapper {

    private static ProductRepository productRepository;
    private static AnalysisCodeRepository analysisCodeRepository;
    private static WarehouseRepository warehouseRepository;
    private static InventoryRepository inventoryRepository;
    private static SalesIssueRepository salesIssueRepository;

    public ProductSerialMapper(ProductRepository productRepository, AnalysisCodeRepository analysisCodeRepository, WarehouseRepository warehouseRepository, InventoryRepository inventoryRepository,  SalesIssueRepository salesIssueRepository) {
        ProductSerialMapper.productRepository = productRepository;
        ProductSerialMapper.analysisCodeRepository = analysisCodeRepository;
        ProductSerialMapper.warehouseRepository = warehouseRepository;
        ProductSerialMapper.inventoryRepository = inventoryRepository;
        ProductSerialMapper.salesIssueRepository = salesIssueRepository;
    }

    public static ProductSerialDTO toDTO(ProductSerial entity) {
        if (entity == null) return null;
        ProductSerialDTO dto = new ProductSerialDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setActiveStatus(entity.getActiveStatus());
        dto.setPurchaseReceiveStatus(entity.getPurchaseReceiveStatus());
        dto.setPurchaseReceiveReturnStatus(entity.getPurchaseReceiveReturnStatus());
        dto.setSalesIssueStatus(entity.getSalesIssueStatus());
        dto.setSalesReturnReceiveStatus(entity.getSalesReturnReceiveStatus());
        dto.setSerialNumber(entity.getSerialNumber());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getProduct() != null) {
            dto.setProductObjectId(entity.getProduct().getObjectId());
            dto.setProductId(entity.getProduct().getTransactionId());
        }
        if (entity.getBranch() != null) {
            dto.setBranchObjectId(entity.getBranch().getObjectId());
            dto.setBranchId(entity.getBranch().getTransactionId());
        }
        if (entity.getWarehouse() != null) {
            dto.setWarehouseObjectId(entity.getWarehouse().getObjectId());
            dto.setWarehouseId(entity.getWarehouse().getTransactionId());
        }
        if (entity.getInventory() != null) {
            dto.setInventoryObjectId(entity.getInventory().getObjectId());
            dto.setInventoryId(entity.getInventory().getTransactionId());
        }
        if (entity.getSalesIssue() != null) {
            dto.setSalesIssueObjectId(entity.getSalesIssue().getObjectId());
            dto.setSalesIssueId(entity.getSalesIssue().getTransactionId());
        }
        return dto;
    }

    public static ProductSerialDTO toDTOWithDetails(ProductSerial entity) {

        if (entity == null) return null;
        ProductSerialDTO dto = ProductSerialMapper.toDTO(entity);

        return dto;
    }

    public static ProductSerial toEntity(ProductSerialDTO dto) {
        if (dto == null) return null;
        ProductSerial entity = new ProductSerial();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setActiveStatus(dto.getActiveStatus());
        entity.setPurchaseReceiveStatus(dto.getPurchaseReceiveStatus());
        entity.setPurchaseReceiveReturnStatus(dto.getPurchaseReceiveReturnStatus());
        entity.setSalesIssueStatus(dto.getSalesIssueStatus());
        entity.setSalesReturnReceiveStatus(dto.getSalesReturnReceiveStatus());
        entity.setSerialNumber(dto.getSerialNumber());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getProductObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Product obj = productRepository.findByObjectId(companyObjectId, dto.getProductObjectId()).orElse(null);
            entity.setProduct(obj);
        }
        if (dto.getBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getBranchObjectId()).orElse(null);
            entity.setBranch(obj);
        }
        if (dto.getWarehouseObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Warehouse obj = warehouseRepository.findByObjectId(companyObjectId, dto.getWarehouseObjectId()).orElse(null);
            entity.setWarehouse(obj);
        }
        if (dto.getInventoryObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Inventory obj = inventoryRepository.findByObjectId(companyObjectId, dto.getInventoryObjectId()).orElse(null);
            entity.setInventory(obj);
        }
        if (dto.getSalesIssueObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesIssue obj = salesIssueRepository.findByObjectId(companyObjectId, dto.getSalesIssueObjectId()).orElse(null);
            entity.setSalesIssue(obj);
        }
        return entity;
    }
}
