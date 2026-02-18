package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;

@Component
public class FiscalYearMapper {

    private static FiscalYearRepository fiscalYearRepository;
    private static FiscalPeriodRepository fiscalPeriodRepository;

    public FiscalYearMapper(FiscalYearRepository fiscalYearRepository, FiscalPeriodRepository fiscalPeriodRepository) {
        FiscalYearMapper.fiscalYearRepository = fiscalYearRepository;
        FiscalYearMapper.fiscalPeriodRepository = fiscalPeriodRepository;
    }

    public static FiscalYearDTO toDTO(FiscalYear entity) {
        if (entity == null) return null;
        FiscalYearDTO dto = new FiscalYearDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getPreviousFiscalYear() != null) {
            dto.setPreviousFiscalYearObjectId(entity.getPreviousFiscalYear().getObjectId());
            dto.setPreviousFiscalYearId(entity.getPreviousFiscalYear().getTransactionId());
        }
        if (entity.getNextFiscalYear() != null) {
            dto.setNextFiscalYearObjectId(entity.getNextFiscalYear().getObjectId());
            dto.setNextFiscalYearId(entity.getNextFiscalYear().getTransactionId());
        }
        if (entity.getFirstFiscalPeriod() != null) {
            dto.setFirstFiscalPeriodObjectId(entity.getFirstFiscalPeriod().getObjectId());
            dto.setFirstFiscalPeriodId(entity.getFirstFiscalPeriod().getTransactionId());
        }
        if (entity.getLastFiscalPeriod() != null) {
            dto.setLastFiscalPeriodObjectId(entity.getLastFiscalPeriod().getObjectId());
            dto.setLastFiscalPeriodId(entity.getLastFiscalPeriod().getTransactionId());
        }
        return dto;
    }

    public static FiscalYearDTO toDTOWithDetails(FiscalYear entity) {

        if (entity == null) return null;
        FiscalYearDTO dto = FiscalYearMapper.toDTO(entity);

        if (entity.getFiscalPeriods() != null) {
            dto.setFiscalPeriods(
                entity.getFiscalPeriods().stream()
                    .map(FiscalPeriodMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static FiscalYear toEntity(FiscalYearDTO dto) {
        if (dto == null) return null;
        FiscalYear entity = new FiscalYear();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getPreviousFiscalYearObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalYear obj = fiscalYearRepository.findByObjectId(companyObjectId, dto.getPreviousFiscalYearObjectId()).orElse(null);
            entity.setPreviousFiscalYear(obj);
        }
        if (dto.getNextFiscalYearObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalYear obj = fiscalYearRepository.findByObjectId(companyObjectId, dto.getNextFiscalYearObjectId()).orElse(null);
            entity.setNextFiscalYear(obj);
        }
        if (dto.getFirstFiscalPeriodObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalPeriod obj = fiscalPeriodRepository.findByObjectId(companyObjectId, dto.getFirstFiscalPeriodObjectId()).orElse(null);
            entity.setFirstFiscalPeriod(obj);
        }
        if (dto.getLastFiscalPeriodObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            FiscalPeriod obj = fiscalPeriodRepository.findByObjectId(companyObjectId, dto.getLastFiscalPeriodObjectId()).orElse(null);
            entity.setLastFiscalPeriod(obj);
        }
        if (dto.getFiscalPeriods() != null) {
            Set<FiscalPeriod> children = new HashSet<>();
            for (FiscalPeriodDTO d : dto.getFiscalPeriods()) {
                children.add(FiscalPeriodMapper.toEntity(d));
            }
            entity.setFiscalPeriods(children);
        }
        return entity;
    }
}
