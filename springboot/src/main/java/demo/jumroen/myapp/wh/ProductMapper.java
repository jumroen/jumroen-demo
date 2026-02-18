package demo.jumroen.myapp.wh;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.AccountRepository;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.common.MyHelper;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.MasterItemRepository;
import demo.jumroen.myapp.gl.AnalysisCode;
import demo.jumroen.myapp.gl.AnalysisCodeRepository;
import demo.jumroen.myapp.gl.AnalysisCodeSet;
import demo.jumroen.myapp.gl.AnalysisCodeSetRepository;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSet;
import demo.jumroen.myapp.gl.PostingAnalysisCodeSetRepository;

@Component
public class ProductMapper {

    private static ProductGroupRepository productGroupRepository;
    private static AccountRepository accountRepository;
    private static MasterItemRepository masterItemRepository;
    private static AnalysisCodeRepository analysisCodeRepository;
    private static AnalysisCodeSetRepository analysisCodeSetRepository;
    private static PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository;

    public ProductMapper(ProductGroupRepository productGroupRepository, AccountRepository accountRepository, MasterItemRepository masterItemRepository, AnalysisCodeRepository analysisCodeRepository, AnalysisCodeSetRepository analysisCodeSetRepository, PostingAnalysisCodeSetRepository postingAnalysisCodeSetRepository) {
        ProductMapper.productGroupRepository = productGroupRepository;
        ProductMapper.accountRepository = accountRepository;
        ProductMapper.masterItemRepository = masterItemRepository;
        ProductMapper.analysisCodeRepository = analysisCodeRepository;
        ProductMapper.analysisCodeSetRepository = analysisCodeSetRepository;
        ProductMapper.postingAnalysisCodeSetRepository = postingAnalysisCodeSetRepository;
    }

    public static ProductDTO toDTO(Product entity) {
        if (entity == null) return null;
        ProductDTO dto = new ProductDTO();

        dto.setObjectId(entity.getObjectId());
        dto.setTransactionId(entity.getTransactionId());
        dto.setDescription(entity.getDescription());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setModifiedDate(entity.getModifiedDate());
        dto.setSalesStartDate(entity.getSalesStartDate());
        dto.setSalesEndDate(entity.getSalesEndDate());
        dto.setActiveStatus(entity.getActiveStatus());
        dto.setStockControlStatus(entity.getStockControlStatus());
        dto.setCalculateVATStatus(entity.getCalculateVATStatus());
        dto.setSmallPartStatus(entity.getSmallPartStatus());
        dto.setSerialControlStatus(entity.getSerialControlStatus());
        dto.setProductType(entity.getProductType());
        dto.setVatIncludedType(entity.getVatIncludedType());
        dto.setSalesVatIncludedType(entity.getSalesVatIncludedType());
        dto.setPurchaseVatIncludedType(entity.getPurchaseVatIncludedType());
        dto.setBarcodeId(entity.getBarcodeId());
        dto.setPartNo(entity.getPartNo());
        dto.setSerialNo(entity.getSerialNo());
        dto.setModel(entity.getModel());
        dto.setManufacturerPartNo(entity.getManufacturerPartNo());
        dto.setVendorPartNo(entity.getVendorPartNo());
        dto.setSalesUnitPrice(entity.getSalesUnitPrice());
        dto.setLastSalesUnitPrice(entity.getLastSalesUnitPrice());
        dto.setSalesUnitPriceLevel1(entity.getSalesUnitPriceLevel1());
        dto.setLastSalesUnitPriceLevel1(entity.getLastSalesUnitPriceLevel1());
        dto.setSalesUnitPriceLevel2(entity.getSalesUnitPriceLevel2());
        dto.setLastSalesUnitPriceLevel2(entity.getLastSalesUnitPriceLevel2());
        dto.setSalesUnitPriceLevel3(entity.getSalesUnitPriceLevel3());
        dto.setLastSalesUnitPriceLevel3(entity.getLastSalesUnitPriceLevel3());
        dto.setPurchaseUnitPrice(entity.getPurchaseUnitPrice());
        dto.setLastPurchaseUnitPrice(entity.getLastPurchaseUnitPrice());
        dto.setAverageUnitPrice(entity.getAverageUnitPrice());
        dto.setSalesUnitPriceWithVat(entity.getSalesUnitPriceWithVat());
        dto.setLastSalesUnitPriceWithVat(entity.getLastSalesUnitPriceWithVat());
        dto.setSalesUnitPriceWithVatLevel1(entity.getSalesUnitPriceWithVatLevel1());
        dto.setLastSalesUnitPriceWithVatLevel1(entity.getLastSalesUnitPriceWithVatLevel1());
        dto.setSalesUnitPriceWithVatLevel2(entity.getSalesUnitPriceWithVatLevel2());
        dto.setLastSalesUnitPriceWithVatLevel2(entity.getLastSalesUnitPriceWithVatLevel2());
        dto.setSalesUnitPriceWithVatLevel3(entity.getSalesUnitPriceWithVatLevel3());
        dto.setLastSalesUnitPriceWithVatLevel3(entity.getLastSalesUnitPriceWithVatLevel3());
        dto.setPurchaseUnitPriceWithVat(entity.getPurchaseUnitPriceWithVat());
        dto.setLastPurchaseUnitPriceWithVat(entity.getLastPurchaseUnitPriceWithVat());
        dto.setAverageUnitPriceWithVat(entity.getAverageUnitPriceWithVat());
        dto.setOnHandQuantity(entity.getOnHandQuantity());
        dto.setAllocatedQuantity(entity.getAllocatedQuantity());
        dto.setAvailableQuantity(entity.getAvailableQuantity());
        dto.setOnOrderQuantity(entity.getOnOrderQuantity());
        dto.setProductImageFileName1(entity.getProductImageFileName1());
        dto.setProductImageFileName2(entity.getProductImageFileName2());
        dto.setProductImageFileName3(entity.getProductImageFileName3());
        if (entity.getCompany() != null) {
            dto.setCompanyObjectId(entity.getCompany().getObjectId());
            dto.setCompanyId(entity.getCompany().getShortName());
        }
        if (entity.getProductGroup() != null) {
            dto.setProductGroupObjectId(entity.getProductGroup().getObjectId());
            dto.setProductGroupId(entity.getProductGroup().getTransactionId());
        }
        if (entity.getVendor() != null) {
            dto.setVendorObjectId(entity.getVendor().getObjectId());
            dto.setVendorId(entity.getVendor().getTransactionId());
        }
        if (entity.getBrand() != null) {
            dto.setBrandObjectId(entity.getBrand().getObjectId());
            dto.setBrandId(entity.getBrand().getTransactionId());
        }
        if (entity.getManufacturerName() != null) {
            dto.setManufacturerNameObjectId(entity.getManufacturerName().getObjectId());
            dto.setManufacturerNameId(entity.getManufacturerName().getTransactionId());
        }
        if (entity.getSalesUnit() != null) {
            dto.setSalesUnitObjectId(entity.getSalesUnit().getObjectId());
            dto.setSalesUnitId(entity.getSalesUnit().getTransactionId());
        }
        if (entity.getPurchaseUnit() != null) {
            dto.setPurchaseUnitObjectId(entity.getPurchaseUnit().getObjectId());
            dto.setPurchaseUnitId(entity.getPurchaseUnit().getTransactionId());
        }
        if (entity.getStockUnit() != null) {
            dto.setStockUnitObjectId(entity.getStockUnit().getObjectId());
            dto.setStockUnitId(entity.getStockUnit().getTransactionId());
        }
        if (entity.getAnalysisCode() != null) {
            dto.setAnalysisCodeObjectId(entity.getAnalysisCode().getObjectId());
            dto.setAnalysisCodeId(entity.getAnalysisCode().getTransactionId());
        }
        if (entity.getAnalysisCodeCOS() != null) {
            dto.setAnalysisCodeCOSObjectId(entity.getAnalysisCodeCOS().getObjectId());
            dto.setAnalysisCodeCOSId(entity.getAnalysisCodeCOS().getTransactionId());
        }
        if (entity.getAnalysisCodeIncome1() != null) {
            dto.setAnalysisCodeIncome1ObjectId(entity.getAnalysisCodeIncome1().getObjectId());
            dto.setAnalysisCodeIncome1Id(entity.getAnalysisCodeIncome1().getTransactionId());
        }
        if (entity.getAnalysisCodeIncome2() != null) {
            dto.setAnalysisCodeIncome2ObjectId(entity.getAnalysisCodeIncome2().getObjectId());
            dto.setAnalysisCodeIncome2Id(entity.getAnalysisCodeIncome2().getTransactionId());
        }
        if (entity.getAnalysisCodeExpense1() != null) {
            dto.setAnalysisCodeExpense1ObjectId(entity.getAnalysisCodeExpense1().getObjectId());
            dto.setAnalysisCodeExpense1Id(entity.getAnalysisCodeExpense1().getTransactionId());
        }
        if (entity.getAnalysisCodeExpense2() != null) {
            dto.setAnalysisCodeExpense2ObjectId(entity.getAnalysisCodeExpense2().getObjectId());
            dto.setAnalysisCodeExpense2Id(entity.getAnalysisCodeExpense2().getTransactionId());
        }
        if (entity.getAnalysisCodeAsset() != null) {
            dto.setAnalysisCodeAssetObjectId(entity.getAnalysisCodeAsset().getObjectId());
            dto.setAnalysisCodeAssetId(entity.getAnalysisCodeAsset().getTransactionId());
        }
        if (entity.getAnalysisCodeWIP() != null) {
            dto.setAnalysisCodeWIPObjectId(entity.getAnalysisCodeWIP().getObjectId());
            dto.setAnalysisCodeWIPId(entity.getAnalysisCodeWIP().getTransactionId());
        }
        if (entity.getAnalysisCodeSet() != null) {
            dto.setAnalysisCodeSetObjectId(entity.getAnalysisCodeSet().getObjectId());
            dto.setAnalysisCodeSetId(entity.getAnalysisCodeSet().getTransactionId());
        }
        if (entity.getAnalysisCodeSetCOS() != null) {
            dto.setAnalysisCodeSetCOSObjectId(entity.getAnalysisCodeSetCOS().getObjectId());
            dto.setAnalysisCodeSetCOSId(entity.getAnalysisCodeSetCOS().getTransactionId());
        }
        if (entity.getAnalysisCodeSetIncome1() != null) {
            dto.setAnalysisCodeSetIncome1ObjectId(entity.getAnalysisCodeSetIncome1().getObjectId());
            dto.setAnalysisCodeSetIncome1Id(entity.getAnalysisCodeSetIncome1().getTransactionId());
        }
        if (entity.getAnalysisCodeSetIncome2() != null) {
            dto.setAnalysisCodeSetIncome2ObjectId(entity.getAnalysisCodeSetIncome2().getObjectId());
            dto.setAnalysisCodeSetIncome2Id(entity.getAnalysisCodeSetIncome2().getTransactionId());
        }
        if (entity.getAnalysisCodeSetAsset() != null) {
            dto.setAnalysisCodeSetAssetObjectId(entity.getAnalysisCodeSetAsset().getObjectId());
            dto.setAnalysisCodeSetAssetId(entity.getAnalysisCodeSetAsset().getTransactionId());
        }
        if (entity.getAnalysisCodeSetWIP() != null) {
            dto.setAnalysisCodeSetWIPObjectId(entity.getAnalysisCodeSetWIP().getObjectId());
            dto.setAnalysisCodeSetWIPId(entity.getAnalysisCodeSetWIP().getTransactionId());
        }
        if (entity.getPostingAnalysisCode() != null) {
            dto.setPostingAnalysisCodeObjectId(entity.getPostingAnalysisCode().getObjectId());
            dto.setPostingAnalysisCodeId(entity.getPostingAnalysisCode().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeCOS() != null) {
            dto.setPostingAnalysisCodeCOSObjectId(entity.getPostingAnalysisCodeCOS().getObjectId());
            dto.setPostingAnalysisCodeCOSId(entity.getPostingAnalysisCodeCOS().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeIncome1() != null) {
            dto.setPostingAnalysisCodeIncome1ObjectId(entity.getPostingAnalysisCodeIncome1().getObjectId());
            dto.setPostingAnalysisCodeIncome1Id(entity.getPostingAnalysisCodeIncome1().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeIncome2() != null) {
            dto.setPostingAnalysisCodeIncome2ObjectId(entity.getPostingAnalysisCodeIncome2().getObjectId());
            dto.setPostingAnalysisCodeIncome2Id(entity.getPostingAnalysisCodeIncome2().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeAsset() != null) {
            dto.setPostingAnalysisCodeAssetObjectId(entity.getPostingAnalysisCodeAsset().getObjectId());
            dto.setPostingAnalysisCodeAssetId(entity.getPostingAnalysisCodeAsset().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeWIP() != null) {
            dto.setPostingAnalysisCodeWIPObjectId(entity.getPostingAnalysisCodeWIP().getObjectId());
            dto.setPostingAnalysisCodeWIPId(entity.getPostingAnalysisCodeWIP().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSet() != null) {
            dto.setPostingAnalysisCodeSetObjectId(entity.getPostingAnalysisCodeSet().getObjectId());
            dto.setPostingAnalysisCodeSetId(entity.getPostingAnalysisCodeSet().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSetCOS() != null) {
            dto.setPostingAnalysisCodeSetCOSObjectId(entity.getPostingAnalysisCodeSetCOS().getObjectId());
            dto.setPostingAnalysisCodeSetCOSId(entity.getPostingAnalysisCodeSetCOS().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSetIncome1() != null) {
            dto.setPostingAnalysisCodeSetIncome1ObjectId(entity.getPostingAnalysisCodeSetIncome1().getObjectId());
            dto.setPostingAnalysisCodeSetIncome1Id(entity.getPostingAnalysisCodeSetIncome1().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSetIncome2() != null) {
            dto.setPostingAnalysisCodeSetIncome2ObjectId(entity.getPostingAnalysisCodeSetIncome2().getObjectId());
            dto.setPostingAnalysisCodeSetIncome2Id(entity.getPostingAnalysisCodeSetIncome2().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSetAsset() != null) {
            dto.setPostingAnalysisCodeSetAssetObjectId(entity.getPostingAnalysisCodeSetAsset().getObjectId());
            dto.setPostingAnalysisCodeSetAssetId(entity.getPostingAnalysisCodeSetAsset().getTransactionId());
        }
        if (entity.getPostingAnalysisCodeSetWIP() != null) {
            dto.setPostingAnalysisCodeSetWIPObjectId(entity.getPostingAnalysisCodeSetWIP().getObjectId());
            dto.setPostingAnalysisCodeSetWIPId(entity.getPostingAnalysisCodeSetWIP().getTransactionId());
        }
        return dto;
    }

    public static ProductDTO toDTOWithDetails(Product entity) {

        if (entity == null) return null;
        ProductDTO dto = ProductMapper.toDTO(entity);

        return dto;
    }

    public static Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        Product entity = new Product();
        Company company = MyHelper.getActiveCompany();
        entity.setObjectId(dto.getObjectId());
        entity.setTransactionId(dto.getTransactionId());
        entity.setDescription(dto.getDescription());
        entity.setCreatedDate(dto.getCreatedDate());
        entity.setModifiedDate(dto.getModifiedDate());
        entity.setSalesStartDate(dto.getSalesStartDate());
        entity.setSalesEndDate(dto.getSalesEndDate());
        entity.setActiveStatus(dto.getActiveStatus());
        entity.setStockControlStatus(dto.getStockControlStatus());
        entity.setCalculateVATStatus(dto.getCalculateVATStatus());
        entity.setSmallPartStatus(dto.getSmallPartStatus());
        entity.setSerialControlStatus(dto.getSerialControlStatus());
        entity.setProductType(dto.getProductType());
        entity.setVatIncludedType(dto.getVatIncludedType());
        entity.setSalesVatIncludedType(dto.getSalesVatIncludedType());
        entity.setPurchaseVatIncludedType(dto.getPurchaseVatIncludedType());
        entity.setBarcodeId(dto.getBarcodeId());
        entity.setPartNo(dto.getPartNo());
        entity.setSerialNo(dto.getSerialNo());
        entity.setModel(dto.getModel());
        entity.setManufacturerPartNo(dto.getManufacturerPartNo());
        entity.setVendorPartNo(dto.getVendorPartNo());
        entity.setSalesUnitPrice(dto.getSalesUnitPrice());
        entity.setLastSalesUnitPrice(dto.getLastSalesUnitPrice());
        entity.setSalesUnitPriceLevel1(dto.getSalesUnitPriceLevel1());
        entity.setLastSalesUnitPriceLevel1(dto.getLastSalesUnitPriceLevel1());
        entity.setSalesUnitPriceLevel2(dto.getSalesUnitPriceLevel2());
        entity.setLastSalesUnitPriceLevel2(dto.getLastSalesUnitPriceLevel2());
        entity.setSalesUnitPriceLevel3(dto.getSalesUnitPriceLevel3());
        entity.setLastSalesUnitPriceLevel3(dto.getLastSalesUnitPriceLevel3());
        entity.setPurchaseUnitPrice(dto.getPurchaseUnitPrice());
        entity.setLastPurchaseUnitPrice(dto.getLastPurchaseUnitPrice());
        entity.setAverageUnitPrice(dto.getAverageUnitPrice());
        entity.setSalesUnitPriceWithVat(dto.getSalesUnitPriceWithVat());
        entity.setLastSalesUnitPriceWithVat(dto.getLastSalesUnitPriceWithVat());
        entity.setSalesUnitPriceWithVatLevel1(dto.getSalesUnitPriceWithVatLevel1());
        entity.setLastSalesUnitPriceWithVatLevel1(dto.getLastSalesUnitPriceWithVatLevel1());
        entity.setSalesUnitPriceWithVatLevel2(dto.getSalesUnitPriceWithVatLevel2());
        entity.setLastSalesUnitPriceWithVatLevel2(dto.getLastSalesUnitPriceWithVatLevel2());
        entity.setSalesUnitPriceWithVatLevel3(dto.getSalesUnitPriceWithVatLevel3());
        entity.setLastSalesUnitPriceWithVatLevel3(dto.getLastSalesUnitPriceWithVatLevel3());
        entity.setPurchaseUnitPriceWithVat(dto.getPurchaseUnitPriceWithVat());
        entity.setLastPurchaseUnitPriceWithVat(dto.getLastPurchaseUnitPriceWithVat());
        entity.setAverageUnitPriceWithVat(dto.getAverageUnitPriceWithVat());
        entity.setOnHandQuantity(dto.getOnHandQuantity());
        entity.setAllocatedQuantity(dto.getAllocatedQuantity());
        entity.setAvailableQuantity(dto.getAvailableQuantity());
        entity.setOnOrderQuantity(dto.getOnOrderQuantity());
        entity.setProductImageFileName1(dto.getProductImageFileName1());
        entity.setProductImageFileName2(dto.getProductImageFileName2());
        entity.setProductImageFileName3(dto.getProductImageFileName3());
        if (dto.getCompanyObjectId() != null) {
            entity.setCompany(company);
        }
        if (dto.getProductGroupObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            ProductGroup obj = productGroupRepository.findByObjectId(companyObjectId, dto.getProductGroupObjectId()).orElse(null);
            entity.setProductGroup(obj);
        }
        if (dto.getVendorObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            Account obj = accountRepository.findByObjectId(companyObjectId, dto.getVendorObjectId()).orElse(null);
            entity.setVendor(obj);
        }
        if (dto.getBrandObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getBrandObjectId()).orElse(null);
            entity.setBrand(obj);
        }
        if (dto.getManufacturerNameObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getManufacturerNameObjectId()).orElse(null);
            entity.setManufacturerName(obj);
        }
        if (dto.getSalesUnitObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getSalesUnitObjectId()).orElse(null);
            entity.setSalesUnit(obj);
        }
        if (dto.getPurchaseUnitObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getPurchaseUnitObjectId()).orElse(null);
            entity.setPurchaseUnit(obj);
        }
        if (dto.getStockUnitObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            MasterItem obj = masterItemRepository.findByObjectId(companyObjectId, dto.getStockUnitObjectId()).orElse(null);
            entity.setStockUnit(obj);
        }
        if (dto.getAnalysisCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeObjectId()).orElse(null);
            entity.setAnalysisCode(obj);
        }
        if (dto.getAnalysisCodeCOSObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeCOSObjectId()).orElse(null);
            entity.setAnalysisCodeCOS(obj);
        }
        if (dto.getAnalysisCodeIncome1ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeIncome1ObjectId()).orElse(null);
            entity.setAnalysisCodeIncome1(obj);
        }
        if (dto.getAnalysisCodeIncome2ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeIncome2ObjectId()).orElse(null);
            entity.setAnalysisCodeIncome2(obj);
        }
        if (dto.getAnalysisCodeExpense1ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeExpense1ObjectId()).orElse(null);
            entity.setAnalysisCodeExpense1(obj);
        }
        if (dto.getAnalysisCodeExpense2ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeExpense2ObjectId()).orElse(null);
            entity.setAnalysisCodeExpense2(obj);
        }
        if (dto.getAnalysisCodeAssetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeAssetObjectId()).orElse(null);
            entity.setAnalysisCodeAsset(obj);
        }
        if (dto.getAnalysisCodeWIPObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCode obj = analysisCodeRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeWIPObjectId()).orElse(null);
            entity.setAnalysisCodeWIP(obj);
        }
        if (dto.getAnalysisCodeSetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetObjectId()).orElse(null);
            entity.setAnalysisCodeSet(obj);
        }
        if (dto.getAnalysisCodeSetCOSObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetCOSObjectId()).orElse(null);
            entity.setAnalysisCodeSetCOS(obj);
        }
        if (dto.getAnalysisCodeSetIncome1ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetIncome1ObjectId()).orElse(null);
            entity.setAnalysisCodeSetIncome1(obj);
        }
        if (dto.getAnalysisCodeSetIncome2ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetIncome2ObjectId()).orElse(null);
            entity.setAnalysisCodeSetIncome2(obj);
        }
        if (dto.getAnalysisCodeSetAssetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetAssetObjectId()).orElse(null);
            entity.setAnalysisCodeSetAsset(obj);
        }
        if (dto.getAnalysisCodeSetWIPObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            AnalysisCodeSet obj = analysisCodeSetRepository.findByObjectId(companyObjectId, dto.getAnalysisCodeSetWIPObjectId()).orElse(null);
            entity.setAnalysisCodeSetWIP(obj);
        }
        if (dto.getPostingAnalysisCodeObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeObjectId()).orElse(null);
            entity.setPostingAnalysisCode(obj);
        }
        if (dto.getPostingAnalysisCodeCOSObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeCOSObjectId()).orElse(null);
            entity.setPostingAnalysisCodeCOS(obj);
        }
        if (dto.getPostingAnalysisCodeIncome1ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeIncome1ObjectId()).orElse(null);
            entity.setPostingAnalysisCodeIncome1(obj);
        }
        if (dto.getPostingAnalysisCodeIncome2ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeIncome2ObjectId()).orElse(null);
            entity.setPostingAnalysisCodeIncome2(obj);
        }
        if (dto.getPostingAnalysisCodeAssetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeAssetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeAsset(obj);
        }
        if (dto.getPostingAnalysisCodeWIPObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeWIPObjectId()).orElse(null);
            entity.setPostingAnalysisCodeWIP(obj);
        }
        if (dto.getPostingAnalysisCodeSetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSet(obj);
        }
        if (dto.getPostingAnalysisCodeSetCOSObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetCOSObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSetCOS(obj);
        }
        if (dto.getPostingAnalysisCodeSetIncome1ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetIncome1ObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSetIncome1(obj);
        }
        if (dto.getPostingAnalysisCodeSetIncome2ObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetIncome2ObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSetIncome2(obj);
        }
        if (dto.getPostingAnalysisCodeSetAssetObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetAssetObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSetAsset(obj);
        }
        if (dto.getPostingAnalysisCodeSetWIPObjectId() != null) {
            String companyObjectId = MyHelper.getActiveCompanyId();
            PostingAnalysisCodeSet obj = postingAnalysisCodeSetRepository.findByObjectId(companyObjectId, dto.getPostingAnalysisCodeSetWIPObjectId()).orElse(null);
            entity.setPostingAnalysisCodeSetWIP(obj);
        }
        return entity;
    }
}
