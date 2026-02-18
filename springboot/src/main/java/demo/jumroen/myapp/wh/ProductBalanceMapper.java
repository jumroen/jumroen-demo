package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.gf.UserRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class ProductBalanceMapper {

    private static AnalysisCodeRepository analysisCodeRepository;
    private static UserRepository userRepository;
    private static ProductRepository productRepository;
    private static WarehouseRepository warehouseRepository;

    public ProductBalanceMapper(AnalysisCodeRepository analysisCodeRepository, UserRepository userRepository, ProductRepository productRepository, WarehouseRepository warehouseRepository) {
        ProductBalanceMapper.analysisCodeRepository = analysisCodeRepository;
        ProductBalanceMapper.userRepository = userRepository;
        ProductBalanceMapper.productRepository = productRepository;
        ProductBalanceMapper.warehouseRepository = warehouseRepository;
    }

    public static ProductBalanceDTO toDTO(ProductBalance entity) {
        if (entity == null) return null;
        ProductBalanceDTO dto = new ProductBalanceDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setBalanceDate(entity.getBalanceDate());
        dto.setBalanceQuantity(entity.getBalanceQuantity());
        dto.setPurchaseUnitPrice(entity.getPurchaseUnitPrice());
        dto.setTotalPurchaseAmount(entity.getTotalPurchaseAmount());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getBranch() != null) {
            dto.setBranchObjectId(entity.getBranch().getObjectId());
            dto.setBranchId(entity.getBranch().getTransactionId());
        }
        if (entity.getEnteredUser() != null) {
            dto.setEnteredUserObjectId(entity.getEnteredUser().getObjectId());
            dto.setEnteredUserId(entity.getEnteredUser().getTransactionId());
        }
        if (entity.getProduct() != null) {
            dto.setProductObjectId(entity.getProduct().getObjectId());
            dto.setProductId(entity.getProduct().getTransactionId());
        }
        if (entity.getWarehouse() != null) {
            dto.setWarehouseObjectId(entity.getWarehouse().getObjectId());
            dto.setWarehouseId(entity.getWarehouse().getTransactionId());
        }
        return dto;
    }

    public static ProductBalanceDTO toDTOWithDetails(ProductBalance entity) {

        if (entity == null) return null;
        ProductBalanceDTO dto = ProductBalanceMapper.toDTO(entity);

        return dto;
    }

    public static ProductBalance toEntity(ProductBalanceDTO dto) {
        if (dto == null) return null;
        ProductBalance entity = new ProductBalance();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setBalanceDate(dto.getBalanceDate());
        entity.setBalanceQuantity(dto.getBalanceQuantity());
        entity.setPurchaseUnitPrice(dto.getPurchaseUnitPrice());
        entity.setTotalPurchaseAmount(dto.getTotalPurchaseAmount());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getBranchObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getBranchObjectId()).orElse(null);
            entity.setBranch(obj);
        }
        if (dto.getEnteredUserObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            User obj = userRepository.findByObjectId(companyObjectId, dto.getEnteredUserObjectId()).orElse(null);
            entity.setEnteredUser(obj);
        }
        if (dto.getProductObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Product obj = productRepository.findByObjectId(companyObjectId, dto.getProductObjectId()).orElse(null);
            entity.setProduct(obj);
        }
        if (dto.getWarehouseObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Warehouse obj = warehouseRepository.findByObjectId(companyObjectId, dto.getWarehouseObjectId()).orElse(null);
            entity.setWarehouse(obj);
        }
        return entity;
    }
}
