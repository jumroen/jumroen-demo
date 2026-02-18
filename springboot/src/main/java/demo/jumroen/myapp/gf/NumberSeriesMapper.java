package demo.jumroen.myapp.gf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;

@Component
public class NumberSeriesMapper {

    public static NumberSeriesDTO toDTO(NumberSeries entity) {
        if (entity == null) return null;
        NumberSeriesDTO dto = new NumberSeriesDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setPrefix1(entity.getPrefix1());
        dto.setPrefix2(entity.getPrefix2());
        dto.setPrefix3(entity.getPrefix3());
        dto.setPrefix4(entity.getPrefix4());
        dto.setPrefix5(entity.getPrefix5());
        dto.setRunningNo(entity.getRunningNo());
        dto.setCurrentId(entity.getCurrentId());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        return dto;
    }

    public static NumberSeriesDTO toDTOWithDetails(NumberSeries entity) {

        if (entity == null) return null;
        NumberSeriesDTO dto = NumberSeriesMapper.toDTO(entity);

        return dto;
    }

    public static NumberSeries toEntity(NumberSeriesDTO dto) {
        if (dto == null) return null;
        NumberSeries entity = new NumberSeries();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setPrefix1(dto.getPrefix1());
        entity.setPrefix2(dto.getPrefix2());
        entity.setPrefix3(dto.getPrefix3());
        entity.setPrefix4(dto.getPrefix4());
        entity.setPrefix5(dto.getPrefix5());
        entity.setRunningNo(dto.getRunningNo());
        entity.setCurrentId(dto.getCurrentId());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        return entity;
    }
}
