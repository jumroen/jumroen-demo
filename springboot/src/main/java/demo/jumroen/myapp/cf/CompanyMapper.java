package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeDTO;
import demo.jumroen.myapp.gl.AnalysisCodeMapper;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;

@Component
public class CompanyMapper {

    private static AnalysisCodeRepository analysisCodeRepository;

    public CompanyMapper(AnalysisCodeRepository analysisCodeRepository) {
        CompanyMapper.analysisCodeRepository = analysisCodeRepository;
    }

    public static CompanyDTO toDTO(Company entity) {
        if (entity == null) return null;
        CompanyDTO dto = new CompanyDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setSequenceNo(entity.getSequenceNo());
        dto.setDescription(entity.getDescription());
        dto.setName(entity.getName());
        dto.setShortName(entity.getShortName());
        dto.setAddress1(entity.getAddress1());
        dto.setAddress2(entity.getAddress2());
        dto.setAddressNo(entity.getAddressNo());
        dto.setStreet(entity.getStreet());
        dto.setSubDistrict(entity.getSubDistrict());
        dto.setDistrict(entity.getDistrict());
        dto.setProvince(entity.getProvince());
        dto.setCountry(entity.getCountry());
        dto.setPostalCode(entity.getPostalCode());
        dto.setTaxId(entity.getTaxId());
        dto.setRegistrationId(entity.getRegistrationId());
        dto.setPhoneNo(entity.getPhoneNo());
        dto.setFaxNo(entity.getFaxNo());
        dto.setMobileNo(entity.getMobileNo());
        dto.setLineId(entity.getLineId());
        dto.setWebSite(entity.getWebSite());
        dto.setEmail(entity.getEmail());
        dto.setCompanyLogoFileName(entity.getCompanyLogoFileName());
        dto.setQrCodeImageFileName(entity.getQrCodeImageFileName());
        return dto;
    }

    public static CompanyDTO toDTOWithDetails(Company entity) {

        if (entity == null) return null;
        CompanyDTO dto = CompanyMapper.toDTO(entity);

        if (entity.getPropertyValues() != null) {
            dto.setPropertyValues(
                entity.getPropertyValues().stream()
                    .map(AnalysisCodeMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static Company toEntity(CompanyDTO dto) {
        if (dto == null) return null;
        Company entity = new Company();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setSequenceNo(dto.getSequenceNo());
        entity.setDescription(dto.getDescription());
        entity.setName(dto.getName());
        entity.setShortName(dto.getShortName());
        entity.setAddress1(dto.getAddress1());
        entity.setAddress2(dto.getAddress2());
        entity.setAddressNo(dto.getAddressNo());
        entity.setStreet(dto.getStreet());
        entity.setSubDistrict(dto.getSubDistrict());
        entity.setDistrict(dto.getDistrict());
        entity.setProvince(dto.getProvince());
        entity.setCountry(dto.getCountry());
        entity.setPostalCode(dto.getPostalCode());
        entity.setTaxId(dto.getTaxId());
        entity.setRegistrationId(dto.getRegistrationId());
        entity.setPhoneNo(dto.getPhoneNo());
        entity.setFaxNo(dto.getFaxNo());
        entity.setMobileNo(dto.getMobileNo());
        entity.setLineId(dto.getLineId());
        entity.setWebSite(dto.getWebSite());
        entity.setEmail(dto.getEmail());
        entity.setCompanyLogoFileName(dto.getCompanyLogoFileName());
        entity.setQrCodeImageFileName(dto.getQrCodeImageFileName());
        if (dto.getPropertyValues() != null) {
            Set<AnalysisCode> children = new HashSet<>();
            for (AnalysisCodeDTO d : dto.getPropertyValues()) {
                children.add(AnalysisCodeMapper.toEntity(d));
            }
            entity.setPropertyValues(children);
        }
        return entity;
    }
}
