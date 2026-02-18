package demo.jumroen.myapp.tax;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class WithholdingTaxFormMapper {

    public static WithholdingTaxFormDTO toDTO(WithholdingTaxForm entity) {
        if (entity == null) return null;
        WithholdingTaxFormDTO dto = new WithholdingTaxFormDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static WithholdingTaxFormDTO toDTOWithDetails(WithholdingTaxForm entity) {

        if (entity == null) return null;
        WithholdingTaxFormDTO dto = WithholdingTaxFormMapper.toDTO(entity);

        return dto;
    }

    public static WithholdingTaxForm toEntity(WithholdingTaxFormDTO dto) {
        if (dto == null) return null;
        WithholdingTaxForm entity = new WithholdingTaxForm();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        return entity;
    }
}
