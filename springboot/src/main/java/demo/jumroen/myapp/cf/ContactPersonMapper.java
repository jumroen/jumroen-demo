package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;

@Component
public class ContactPersonMapper {

    private static MasterItemRepository masterItemRepository;
    private static AccountRepository accountRepository;
    private static SalesTeamRepository salesTeamRepository;
    private static SalesPersonRepository salesPersonRepository;

    public ContactPersonMapper(MasterItemRepository masterItemRepository, AccountRepository accountRepository, SalesTeamRepository salesTeamRepository, SalesPersonRepository salesPersonRepository) {
        ContactPersonMapper.masterItemRepository = masterItemRepository;
        ContactPersonMapper.accountRepository = accountRepository;
        ContactPersonMapper.salesTeamRepository = salesTeamRepository;
        ContactPersonMapper.salesPersonRepository = salesPersonRepository;
    }

    public static ContactPersonDTO toDTO(ContactPerson entity) {
        if (entity == null) return null;
        ContactPersonDTO dto = new ContactPersonDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setEntryDate(entity.getEntryDate());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setPhone(entity.getPhone());
        dto.setMobile(entity.getMobile());
        dto.setFax(entity.getFax());
        dto.setEmail(entity.getEmail());
        dto.setWebSite(entity.getWebSite());
        dto.setAddress1(entity.getAddress1());
        dto.setAddress2(entity.getAddress2());
        dto.setPostalCode(entity.getPostalCode());
        dto.setProvince(entity.getProvince());
        dto.setCountry(entity.getCountry());
        if (entity.getNamePrefix() != null) {
            dto.setNamePrefixObjectId(entity.getNamePrefix().getObjectId());
            dto.setNamePrefixId(entity.getNamePrefix().getTransactionId());
        }
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getAccount() != null) {
            dto.setAccountObjectId(entity.getAccount().getObjectId());
            dto.setAccountId(entity.getAccount().getTransactionId());
        }
        if (entity.getAssignedSalesTeam() != null) {
            dto.setAssignedSalesTeamObjectId(entity.getAssignedSalesTeam().getObjectId());
            dto.setAssignedSalesTeamId(entity.getAssignedSalesTeam().getTransactionId());
        }
        if (entity.getAssignedSalesPerson() != null) {
            dto.setAssignedSalesPersonObjectId(entity.getAssignedSalesPerson().getObjectId());
            dto.setAssignedSalesPersonId(entity.getAssignedSalesPerson().getTransactionId());
        }
        return dto;
    }

    public static ContactPersonDTO toDTOWithDetails(ContactPerson entity) {

        if (entity == null) return null;
        ContactPersonDTO dto = ContactPersonMapper.toDTO(entity);

        return dto;
    }

    public static ContactPerson toEntity(ContactPersonDTO dto) {
        if (dto == null) return null;
        ContactPerson entity = new ContactPerson();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setEntryDate(dto.getEntryDate());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setPhone(dto.getPhone());
        entity.setMobile(dto.getMobile());
        entity.setFax(dto.getFax());
        entity.setEmail(dto.getEmail());
        entity.setWebSite(dto.getWebSite());
        entity.setAddress1(dto.getAddress1());
        entity.setAddress2(dto.getAddress2());
        entity.setPostalCode(dto.getPostalCode());
        entity.setProvince(dto.getProvince());
        entity.setCountry(dto.getCountry());
        if (dto.getNamePrefixObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getNamePrefixObjectId()).orElse(null);
            entity.setNamePrefix(obj);
        }
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getAccountObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Account obj = accountRepository.findByObjectId(companyObjectId, dto.getAccountObjectId()).orElse(null);
            entity.setAccount(obj);
        }
        if (dto.getAssignedSalesTeamObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesTeam obj = salesTeamRepository.findByObjectId(companyObjectId, dto.getAssignedSalesTeamObjectId()).orElse(null);
            entity.setAssignedSalesTeam(obj);
        }
        if (dto.getAssignedSalesPersonObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesPerson obj = salesPersonRepository.findByObjectId(companyObjectId, dto.getAssignedSalesPersonObjectId()).orElse(null);
            entity.setAssignedSalesPerson(obj);
        }
        return entity;
    }
}
