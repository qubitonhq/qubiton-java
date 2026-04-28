package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * D&amp;B DUNS-number lookup DTOs. Mirrors the canonical {@code DUNSNumberLookupResponse}
 * server DTO. The response is a list of records under {@code dnbDirectSupplierDetail}.
 */
public final class Duns {
    private Duns() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DUNSRequest {
        @JsonProperty("dunsNumber") private String dunsNumber;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;

        public String getDunsNumber() { return dunsNumber; }
        public DUNSRequest setDunsNumber(String v) { this.dunsNumber = v; return this; }
        public String getCompanyName() { return companyName; }
        public DUNSRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public DUNSRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final DUNSRequest r = new DUNSRequest();
            public Builder dunsNumber(String v) { r.dunsNumber = v; return this; }
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public DUNSRequest build() { return r; }
        }
    }

    /** D&amp;B Direct address. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbAddress {
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("city") private String city;
        @JsonProperty("zip") private String zip;
        @JsonProperty("region") private String region;
        @JsonProperty("country") private DnbCodeValue country;

        public String getAddressLine1() { return addressLine1; }
        public void setAddressLine1(String v) { this.addressLine1 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getZip() { return zip; }
        public void setZip(String v) { this.zip = v; }
        public String getRegion() { return region; }
        public void setRegion(String v) { this.region = v; }
        public DnbCodeValue getCountry() { return country; }
        public void setCountry(DnbCodeValue v) { this.country = v; }
    }

    /** Generic code+value pair used in many D&amp;B nested fields. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbCodeValue {
        @JsonProperty("code") private String code;
        @JsonProperty("value") private String value;

        public String getCode() { return code; }
        public void setCode(String v) { this.code = v; }
        public String getValue() { return value; }
        public void setValue(String v) { this.value = v; }
    }

    /** Phone entry. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbPhone {
        @JsonProperty("number") private String number;
        public String getNumber() { return number; }
        public void setNumber(String v) { this.number = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbDiversity {
        @JsonProperty("isSmallBusiness") private Boolean isSmallBusiness;
        public Boolean getIsSmallBusiness() { return isSmallBusiness; }
        public void setIsSmallBusiness(Boolean v) { this.isSmallBusiness = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbCorporateDetails {
        @JsonProperty("name") private Map<String, Object> name;
        @JsonProperty("title") private String title;

        public Map<String, Object> getName() { return name; }
        public void setName(Map<String, Object> v) { this.name = v; }
        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbCorporateStructure {
        @JsonProperty("corporateDetails") private List<DnbCorporateDetails> corporateDetails;

        public List<DnbCorporateDetails> getCorporateDetails() { return corporateDetails; }
        public void setCorporateDetails(List<DnbCorporateDetails> v) { this.corporateDetails = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbStatus {
        @JsonProperty("description") private String description;

        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
    }

    /** D&amp;B organization detail block. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbOrganizationDetail {
        @JsonProperty("organizationName") private String organizationName;
        @JsonProperty("organizationSummary") private String organizationSummary;
        @JsonProperty("controlOwnershipYear") private Integer controlOwnershipYear;
        @JsonProperty("controlOwnershipType") private String controlOwnershipType;
        @JsonProperty("organizationStartYear") private Integer organizationStartYear;
        @JsonProperty("incorporationYear") private Integer incorporationYear;
        @JsonProperty("employeeCount") private Integer employeeCount;
        @JsonProperty("legalForm") private String legalForm;
        @JsonProperty("address") private DnbAddress address;
        @JsonProperty("phone") private List<DnbPhone> phone;
        @JsonProperty("diversity") private DnbDiversity diversity;
        @JsonProperty("corporateStructure") private DnbCorporateStructure corporateStructure;
        @JsonProperty("status") private DnbStatus status;

        public String getOrganizationName() { return organizationName; }
        public void setOrganizationName(String v) { this.organizationName = v; }
        public String getOrganizationSummary() { return organizationSummary; }
        public void setOrganizationSummary(String v) { this.organizationSummary = v; }
        public Integer getControlOwnershipYear() { return controlOwnershipYear; }
        public void setControlOwnershipYear(Integer v) { this.controlOwnershipYear = v; }
        public String getControlOwnershipType() { return controlOwnershipType; }
        public void setControlOwnershipType(String v) { this.controlOwnershipType = v; }
        public Integer getOrganizationStartYear() { return organizationStartYear; }
        public void setOrganizationStartYear(Integer v) { this.organizationStartYear = v; }
        public Integer getIncorporationYear() { return incorporationYear; }
        public void setIncorporationYear(Integer v) { this.incorporationYear = v; }
        public Integer getEmployeeCount() { return employeeCount; }
        public void setEmployeeCount(Integer v) { this.employeeCount = v; }
        public String getLegalForm() { return legalForm; }
        public void setLegalForm(String v) { this.legalForm = v; }
        public DnbAddress getAddress() { return address; }
        public void setAddress(DnbAddress v) { this.address = v; }
        public List<DnbPhone> getPhone() { return phone; }
        public void setPhone(List<DnbPhone> v) { this.phone = v; }
        public DnbDiversity getDiversity() { return diversity; }
        public void setDiversity(DnbDiversity v) { this.diversity = v; }
        public DnbCorporateStructure getCorporateStructure() { return corporateStructure; }
        public void setCorporateStructure(DnbCorporateStructure v) { this.corporateStructure = v; }
        public DnbStatus getStatus() { return status; }
        public void setStatus(DnbStatus v) { this.status = v; }
    }

    /** D&amp;B linkage entry. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbLinkage {
        @JsonProperty("type") private String type;
        @JsonProperty("dunsNumber") private String dunsNumber;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("country") private DnbCodeValue country;

        public String getType() { return type; }
        public void setType(String v) { this.type = v; }
        public String getDunsNumber() { return dunsNumber; }
        public void setDunsNumber(String v) { this.dunsNumber = v; }
        public String getBusinessName() { return businessName; }
        public void setBusinessName(String v) { this.businessName = v; }
        public DnbCodeValue getCountry() { return country; }
        public void setCountry(DnbCodeValue v) { this.country = v; }
    }

    /** D&amp;B financial block. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbFinancial {
        @JsonProperty("hasBeenAudited") private Boolean hasBeenAudited;
        @JsonProperty("profitOrLossAmount") private Map<String, Object> profitOrLossAmount;
        @JsonProperty("assets") private Map<String, Object> assets;
        @JsonProperty("liabilities") private Map<String, Object> liabilities;
        @JsonProperty("financialStress") private Map<String, Object> financialStress;
        @JsonProperty("salesRevenueAmount") private Map<String, Object> salesRevenueAmount;

        public Boolean getHasBeenAudited() { return hasBeenAudited; }
        public void setHasBeenAudited(Boolean v) { this.hasBeenAudited = v; }
        public Map<String, Object> getProfitOrLossAmount() { return profitOrLossAmount; }
        public void setProfitOrLossAmount(Map<String, Object> v) { this.profitOrLossAmount = v; }
        public Map<String, Object> getAssets() { return assets; }
        public void setAssets(Map<String, Object> v) { this.assets = v; }
        public Map<String, Object> getLiabilities() { return liabilities; }
        public void setLiabilities(Map<String, Object> v) { this.liabilities = v; }
        public Map<String, Object> getFinancialStress() { return financialStress; }
        public void setFinancialStress(Map<String, Object> v) { this.financialStress = v; }
        public Map<String, Object> getSalesRevenueAmount() { return salesRevenueAmount; }
        public void setSalesRevenueAmount(Map<String, Object> v) { this.salesRevenueAmount = v; }
    }

    /** Single supplier-detail item — element of {@link DUNSResponse#getDnbDirectSupplierDetailItems()}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DnbDirectSupplierDetailItem {
        @JsonProperty("dunsNumber") private String dunsNumber;
        @JsonProperty("organizationDetail") private DnbOrganizationDetail organizationDetail;
        @JsonProperty("totalBranchQuantity") private String totalBranchQuantity;
        @JsonProperty("linkage") private List<DnbLinkage> linkage;
        @JsonProperty("financial") private DnbFinancial financial;
        @JsonProperty("industryDetails") private Map<String, Object> industryDetails;
        @JsonProperty("scores") private Map<String, Object> scores;
        @JsonProperty("isImport") private Boolean isImport;
        @JsonProperty("isExport") private Boolean isExport;
        @JsonProperty("eventDetail") private Map<String, Object> eventDetail;
        @JsonProperty("maximumRecommendedLimit") private Map<String, Object> maximumRecommendedLimit;
        @JsonProperty("operationDetails") private Map<String, Object> operationDetails;

        public String getDunsNumber() { return dunsNumber; }
        public void setDunsNumber(String v) { this.dunsNumber = v; }
        public DnbOrganizationDetail getOrganizationDetail() { return organizationDetail; }
        public void setOrganizationDetail(DnbOrganizationDetail v) { this.organizationDetail = v; }
        public String getTotalBranchQuantity() { return totalBranchQuantity; }
        public void setTotalBranchQuantity(String v) { this.totalBranchQuantity = v; }
        public List<DnbLinkage> getLinkage() { return linkage; }
        public void setLinkage(List<DnbLinkage> v) { this.linkage = v; }
        public DnbFinancial getFinancial() { return financial; }
        public void setFinancial(DnbFinancial v) { this.financial = v; }
        public Map<String, Object> getIndustryDetails() { return industryDetails; }
        public void setIndustryDetails(Map<String, Object> v) { this.industryDetails = v; }
        public Map<String, Object> getScores() { return scores; }
        public void setScores(Map<String, Object> v) { this.scores = v; }
        public Boolean getIsImport() { return isImport; }
        public void setIsImport(Boolean v) { this.isImport = v; }
        public Boolean getIsExport() { return isExport; }
        public void setIsExport(Boolean v) { this.isExport = v; }
        public Map<String, Object> getEventDetail() { return eventDetail; }
        public void setEventDetail(Map<String, Object> v) { this.eventDetail = v; }
        public Map<String, Object> getMaximumRecommendedLimit() { return maximumRecommendedLimit; }
        public void setMaximumRecommendedLimit(Map<String, Object> v) { this.maximumRecommendedLimit = v; }
        public Map<String, Object> getOperationDetails() { return operationDetails; }
        public void setOperationDetails(Map<String, Object> v) { this.operationDetails = v; }
    }

    /** Single supplier-lookup record — element of {@link DUNSResponse#getDunsLookupResponses()}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DUNSNumberLookupResponse {
        @JsonProperty("dnbDirectSupplierDetail") private List<DnbDirectSupplierDetailItem> dnbDirectSupplierDetailItems;
        @JsonProperty("error") private List<Map<String, Object>> error;
        @JsonProperty("timestamp") private String timestamp;
        @JsonProperty("status") private Integer status;
        @JsonProperty("path") private String path;

        public List<DnbDirectSupplierDetailItem> getDnbDirectSupplierDetailItems() { return dnbDirectSupplierDetailItems; }
        public void setDnbDirectSupplierDetailItems(List<DnbDirectSupplierDetailItem> v) { this.dnbDirectSupplierDetailItems = v; }
        public List<Map<String, Object>> getError() { return error; }
        public void setError(List<Map<String, Object>> v) { this.error = v; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String v) { this.timestamp = v; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer v) { this.status = v; }
        public String getPath() { return path; }
        public void setPath(String v) { this.path = v; }
    }

    /**
     * Response body for {@code POST /api/duns-number-lookup}. Mirrors the canonical
     * {@code DUNSNumberLookupResponse} server DTO.
     *
     * <p>The server returns either a list of {@code DUNSNumberLookupResponse} records or a
     * single record — kept here as a list with the inner records exposed via
     * {@link #getDunsLookupResponses()}. For convenience, top-level fields from the canonical
     * server DTO are also exposed directly on this class.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DUNSResponse {
        @JsonProperty("dunsLookupResponses") private List<DUNSNumberLookupResponse> dunsLookupResponses;
        @JsonProperty("dnbDirectSupplierDetail") private List<DnbDirectSupplierDetailItem> dnbDirectSupplierDetailItems;
        @JsonProperty("error") private List<Map<String, Object>> error;
        @JsonProperty("timestamp") private String timestamp;
        @JsonProperty("status") private Integer status;
        @JsonProperty("path") private String path;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;
        @JsonProperty("scoreDate") private LocalDate scoreDate;

        public List<DUNSNumberLookupResponse> getDunsLookupResponses() { return dunsLookupResponses; }
        public void setDunsLookupResponses(List<DUNSNumberLookupResponse> v) { this.dunsLookupResponses = v; }
        public List<DnbDirectSupplierDetailItem> getDnbDirectSupplierDetailItems() { return dnbDirectSupplierDetailItems; }
        public void setDnbDirectSupplierDetailItems(List<DnbDirectSupplierDetailItem> v) { this.dnbDirectSupplierDetailItems = v; }
        public List<Map<String, Object>> getError() { return error; }
        public void setError(List<Map<String, Object>> v) { this.error = v; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String v) { this.timestamp = v; }
        public Integer getStatus() { return status; }
        public void setStatus(Integer v) { this.status = v; }
        public String getPath() { return path; }
        public void setPath(String v) { this.path = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
        public LocalDate getScoreDate() { return scoreDate; }
        public void setScoreDate(LocalDate v) { this.scoreDate = v; }
    }
}
