package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;

@Component
public class FiscalPeriodMapper {

    private static FiscalYearRepository fiscalYearRepository;
    private static FiscalPeriodRepository fiscalPeriodRepository;

    public FiscalPeriodMapper(FiscalYearRepository fiscalYearRepository, FiscalPeriodRepository fiscalPeriodRepository) {
        FiscalPeriodMapper.fiscalYearRepository = fiscalYearRepository;
        FiscalPeriodMapper.fiscalPeriodRepository = fiscalPeriodRepository;
    }

    public static FiscalPeriodDTO toDTO(FiscalPeriod entity) {
        if (entity == null) return null;
        FiscalPeriodDTO dto = new FiscalPeriodDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setFirstPeriodStatus(entity.getFirstPeriodStatus());
        dto.setLastPeriodStatus(entity.getLastPeriodStatus());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getFiscalYear() != null) {
            dto.setFiscalYearObjectId(entity.getFiscalYear().getObjectId());
            dto.setFiscalYearId(entity.getFiscalYear().getTransactionId());
        }
        if (entity.getPreviousFiscalPeriod() != null) {
            dto.setPreviousFiscalPeriodObjectId(entity.getPreviousFiscalPeriod().getObjectId());
            dto.setPreviousFiscalPeriodId(entity.getPreviousFiscalPeriod().getTransactionId());
        }
        if (entity.getNextFiscalPeriod() != null) {
            dto.setNextFiscalPeriodObjectId(entity.getNextFiscalPeriod().getObjectId());
            dto.setNextFiscalPeriodId(entity.getNextFiscalPeriod().getTransactionId());
        }
        return dto;
    }

    public static FiscalPeriodDTO toDTOWithDetails(FiscalPeriod entity) {

        if (entity == null) return null;
        FiscalPeriodDTO dto = FiscalPeriodMapper.toDTO(entity);

        return dto;
    }

    public static FiscalPeriod toEntity(FiscalPeriodDTO dto) {
        if (dto == null) return null;
        FiscalPeriod entity = new FiscalPeriod();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());
        entity.setFirstPeriodStatus(dto.getFirstPeriodStatus());
        entity.setLastPeriodStatus(dto.getLastPeriodStatus());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getFiscalYearObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalYear obj = fiscalYearRepository.findByObjectId(companyObjectId, dto.getFiscalYearObjectId()).orElse(null);
            entity.setFiscalYear(obj);
        }
        if (dto.getPreviousFiscalPeriodObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalPeriod obj = fiscalPeriodRepository.findByObjectId(companyObjectId, dto.getPreviousFiscalPeriodObjectId()).orElse(null);
            entity.setPreviousFiscalPeriod(obj);
        }
        if (dto.getNextFiscalPeriodObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalPeriod obj = fiscalPeriodRepository.findByObjectId(companyObjectId, dto.getNextFiscalPeriodObjectId()).orElse(null);
            entity.setNextFiscalPeriod(obj);
        }
        return entity;
    }
}
