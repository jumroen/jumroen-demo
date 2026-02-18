package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class InventoryMapper {

    private static WarehouseRepository warehouseRepository;
    private static ProductRepository productRepository;
    private static ProductSerialRepository productSerialRepository;

    public InventoryMapper(WarehouseRepository warehouseRepository, ProductRepository productRepository, ProductSerialRepository productSerialRepository) {
        InventoryMapper.warehouseRepository = warehouseRepository;
        InventoryMapper.productRepository = productRepository;
        InventoryMapper.productSerialRepository = productSerialRepository;
    }

    public static InventoryDTO toDTO(Inventory entity) {
        if (entity == null) return null;
        InventoryDTO dto = new InventoryDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setActiveStatus(entity.getActiveStatus());
        dto.setOnHandQuantity(entity.getOnHandQuantity());
        dto.setAllocatedQuantity(entity.getAllocatedQuantity());
        dto.setAvailableQuantity(entity.getAvailableQuantity());
        dto.setOnOrderQuantity(entity.getOnOrderQuantity());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getWarehouse() != null) {
            dto.setWarehouseObjectId(entity.getWarehouse().getObjectId());
            dto.setWarehouseId(entity.getWarehouse().getTransactionId());
        }
        if (entity.getProduct() != null) {
            dto.setProductObjectId(entity.getProduct().getObjectId());
            dto.setProductId(entity.getProduct().getTransactionId());
        }
        return dto;
    }

    public static InventoryDTO toDTOWithDetails(Inventory entity) {

        if (entity == null) return null;
        InventoryDTO dto = InventoryMapper.toDTO(entity);

        if (entity.getProductSerials() != null) {
            dto.setProductSerials(
                entity.getProductSerials().stream()
                    .map(ProductSerialMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static Inventory toEntity(InventoryDTO dto) {
        if (dto == null) return null;
        Inventory entity = new Inventory();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setActiveStatus(dto.getActiveStatus());
        entity.setOnHandQuantity(dto.getOnHandQuantity());
        entity.setAllocatedQuantity(dto.getAllocatedQuantity());
        entity.setAvailableQuantity(dto.getAvailableQuantity());
        entity.setOnOrderQuantity(dto.getOnOrderQuantity());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getWarehouseObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Warehouse obj = warehouseRepository.findByObjectId(companyObjectId, dto.getWarehouseObjectId()).orElse(null);
            entity.setWarehouse(obj);
        }
        if (dto.getProductObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Product obj = productRepository.findByObjectId(companyObjectId, dto.getProductObjectId()).orElse(null);
            entity.setProduct(obj);
        }
        if (dto.getProductSerials() != null) {
            Set<ProductSerial> children = new HashSet<>();
            for (ProductSerialDTO d : dto.getProductSerials()) {
                children.add(ProductSerialMapper.toEntity(d));
            }
            entity.setProductSerials(children);
        }
        return entity;
    }
}
