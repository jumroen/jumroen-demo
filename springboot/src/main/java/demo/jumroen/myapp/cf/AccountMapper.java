package demo.jumroen.myapp.cf;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;

@Component
public class AccountMapper {

    private static AccountGroupRepository accountGroupRepository;
    private static SalesTeamRepository salesTeamRepository;
    private static SalesPersonRepository salesPersonRepository;
    private static MasterItemRepository masterItemRepository;
    private static PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;
    private static ContactPersonRepository contactPersonRepository;

    public AccountMapper(AccountGroupRepository accountGroupRepository, SalesTeamRepository salesTeamRepository, SalesPersonRepository salesPersonRepository, MasterItemRepository masterItemRepository, PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository, ContactPersonRepository contactPersonRepository) {
        AccountMapper.accountGroupRepository = accountGroupRepository;
        AccountMapper.salesTeamRepository = salesTeamRepository;
        AccountMapper.salesPersonRepository = salesPersonRepository;
        AccountMapper.masterItemRepository = masterItemRepository;
        AccountMapper.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
        AccountMapper.contactPersonRepository = contactPersonRepository;
    }

    public static AccountDTO toDTO(Account entity) {
        if (entity == null) return null;
        AccountDTO dto = new AccountDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setEntryDate(entity.getEntryDate());
        dto.setEnableStatus(entity.getEnableStatus());
        dto.setAccountName(entity.getAccountName());
        dto.setRegistrationId(entity.getRegistrationId());
        dto.setTaxId(entity.getTaxId());
        dto.setPhone(entity.getPhone());
        dto.setMobile(entity.getMobile());
        dto.setFax(entity.getFax());
        dto.setEmail(entity.getEmail());
        dto.setWebSite(entity.getWebSite());
        dto.setContactAddress(entity.getContactAddress());
        dto.setInvoiceAddress(entity.getInvoiceAddress());
        dto.setShipToAddress(entity.getShipToAddress());
        dto.setAddress1(entity.getAddress1());
        dto.setAddress2(entity.getAddress2());
        dto.setPostalCode(entity.getPostalCode());
        dto.setProvince(entity.getProvince());
        dto.setCountry(entity.getCountry());
        dto.setPurchaseVatIncludedType(entity.getPurchaseVatIncludedType());
        dto.setSellVatIncludedType(entity.getSellVatIncludedType());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getAccountGroup() != null) {
            dto.setAccountGroupObjectId(entity.getAccountGroup().getObjectId());
            dto.setAccountGroupId(entity.getAccountGroup().getTransactionId());
        }
        if (entity.getSalesTeam() != null) {
            dto.setSalesTeamObjectId(entity.getSalesTeam().getObjectId());
            dto.setSalesTeamId(entity.getSalesTeam().getTransactionId());
        }
        if (entity.getSalesPerson() != null) {
            dto.setSalesPersonObjectId(entity.getSalesPerson().getObjectId());
            dto.setSalesPersonId(entity.getSalesPerson().getTransactionId());
        }
        if (entity.getIndustry() != null) {
            dto.setIndustryObjectId(entity.getIndustry().getObjectId());
            dto.setIndustryId(entity.getIndustry().getTransactionId());
        }
        if (entity.getLeadSource() != null) {
            dto.setLeadSourceObjectId(entity.getLeadSource().getObjectId());
            dto.setLeadSourceId(entity.getLeadSource().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSetObjectId(entity.getPostingAnalysisCodeSet().getObjectId());
            dto.setPostingAnalysisCodeSetId(entity.getPostingAnalysisCodeSet().getTransactionId());
        }
        return dto;
    }

    public static AccountDTO toDTOWithDetails(Account entity) {

        if (entity == null) return null;
        AccountDTO dto = AccountMapper.toDTO(entity);

        if (entity.getContacts() != null) {
            dto.setContacts(
                entity.getContacts().stream()
                    .map(ContactPersonMapper::toDTO)
                    .collect(Collectors.toSet())
            );
        }
        return dto;
    }

    public static Account toEntity(AccountDTO dto) {
        if (dto == null) return null;
        Account entity = new Account();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setEntryDate(dto.getEntryDate());
        entity.setEnableStatus(dto.getEnableStatus());
        entity.setAccountName(dto.getAccountName());
        entity.setRegistrationId(dto.getRegistrationId());
        entity.setTaxId(dto.getTaxId());
        entity.setPhone(dto.getPhone());
        entity.setMobile(dto.getMobile());
        entity.setFax(dto.getFax());
        entity.setEmail(dto.getEmail());
        entity.setWebSite(dto.getWebSite());
        entity.setContactAddress(dto.getContactAddress());
        entity.setInvoiceAddress(dto.getInvoiceAddress());
        entity.setShipToAddress(dto.getShipToAddress());
        entity.setAddress1(dto.getAddress1());
        entity.setAddress2(dto.getAddress2());
        entity.setPostalCode(dto.getPostalCode());
        entity.setProvince(dto.getProvince());
        entity.setCountry(dto.getCountry());
        entity.setPurchaseVatIncludedType(dto.getPurchaseVatIncludedType());
        entity.setSellVatIncludedType(dto.getSellVatIncludedType());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getAccountGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AccountGroup obj = accountGroupRepository.findByObjectId(companyObjectId, dto.getAccountGroupObjectId()).orElse(null);
            entity.setAccountGroup(obj);
        }
        if (dto.getSalesTeamObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesTeam obj = salesTeamRepository.findByObjectId(companyObjectId, dto.getSalesTeamObjectId()).orElse(null);
            entity.setSalesTeam(obj);
        }
        if (dto.getSalesPersonObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            SalesPerson obj = salesPersonRepository.findByObjectId(companyObjectId, dto.getSalesPersonObjectId()).orElse(null);
            entity.setSalesPerson(obj);
        }
        if (dto.getIndustryObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getIndustryObjectId()).orElse(null);
            entity.setIndustry(obj);
        }
        if (dto.getLeadSourceObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getLeadSourceObjectId()).orElse(null);
            entity.setLeadSource(obj);
        }
        if (dto.getPostingAnalysisCodeSetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSet(obj);
        }
        if (dto.getContacts() != null) {
            Set<ContactPerson> children = new HashSet<>();
            for (ContactPersonDTO d : dto.getContacts()) {
                children.add(ContactPersonMapper.toEntity(d));
            }
            entity.setContacts(children);
        }
        return entity;
    }
}
