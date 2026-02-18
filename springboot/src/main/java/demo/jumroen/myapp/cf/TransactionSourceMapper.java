package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;

@Component
public class TransactionSourceMapper {

    public static TransactionSourceDTO toDTO(TransactionSource entity) {
        if (entity == null) return null;
        TransactionSourceDTO dto = new TransactionSourceDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static TransactionSourceDTO toDTOWithDetails(TransactionSource entity) {

        if (entity == null) return null;
        TransactionSourceDTO dto = TransactionSourceMapper.toDTO(entity);

        return dto;
    }

    public static TransactionSource toEntity(TransactionSourceDTO dto) {
        if (dto == null) return null;
        TransactionSource entity = new TransactionSource();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        return entity;
    }
}
