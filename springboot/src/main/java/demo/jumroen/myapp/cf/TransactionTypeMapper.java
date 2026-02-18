package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;

@Component
public class TransactionTypeMapper {

    private static TransactionSourceRepository transactionSourceRepository;

    public TransactionTypeMapper(TransactionSourceRepository transactionSourceRepository) {
        TransactionTypeMapper.transactionSourceRepository = transactionSourceRepository;
    }

    public static TransactionTypeDTO toDTO(TransactionType entity) {
        if (entity == null) return null;
        TransactionTypeDTO dto = new TransactionTypeDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setSystemStatus(entity.getSystemStatus());
        dto.setManualEntryStatus(entity.getManualEntryStatus());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getTransactionSource() != null) {
            dto.setTransactionSourceObjectId(entity.getTransactionSource().getObjectId());
            dto.setTransactionSourceId(entity.getTransactionSource().getTransactionId());
        }
        return dto;
    }

    public static TransactionTypeDTO toDTOWithDetails(TransactionType entity) {

        if (entity == null) return null;
        TransactionTypeDTO dto = TransactionTypeMapper.toDTO(entity);

        return dto;
    }

    public static TransactionType toEntity(TransactionTypeDTO dto) {
        if (dto == null) return null;
        TransactionType entity = new TransactionType();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setSystemStatus(dto.getSystemStatus());
        entity.setManualEntryStatus(dto.getManualEntryStatus());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getTransactionSourceObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            TransactionSource obj = transactionSourceRepository.findByObjectId(companyObjectId, dto.getTransactionSourceObjectId()).orElse(null);
            entity.setTransactionSource(obj);
        }
        return entity;
    }
}
