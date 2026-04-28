package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** SAP Ariba supplier profile lookup DTOs. */
public final class Ariba {
    private Ariba() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class AribaSupplierRequest {
        @JsonProperty("anid") private String anid;
        @JsonProperty("companyName") private String companyName;
        @JsonProperty("country") private String country;

        public String getAnid() { return anid; }
        public AribaSupplierRequest setAnid(String v) { this.anid = v; return this; }
        public String getCompanyName() { return companyName; }
        public AribaSupplierRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public AribaSupplierRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final AribaSupplierRequest r = new AribaSupplierRequest();
            public Builder anid(String v) { r.anid = v; return this; }
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public AribaSupplierRequest build() { return r; }
        }
    }

    /** Showcase project entry. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SupplierEntityShowCases {
        @JsonProperty("projectName") private String projectName;
        @JsonProperty("projectDescription") private String projectDescription;

        public String getProjectName() { return projectName; }
        public void setProjectName(String v) { this.projectName = v; }
        public String getProjectDescription() { return projectDescription; }
        public void setProjectDescription(String v) { this.projectDescription = v; }
    }

    /** Supplier activity / transactional metadata. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SupplierEntityActivity {
        @JsonProperty("transactingRelationships") private String transactingRelationships;
        @JsonProperty("transactionCount") private String transactionCount;
        @JsonProperty("transactionSpend") private String transactionSpend;
        @JsonProperty("subscription") private String subscription;
        @JsonProperty("sourcingInfo") private String sourcingInfo;
        @JsonProperty("postingResponses") private String postingResponses;
        @JsonProperty("timesAwarded") private String timesAwarded;
        @JsonProperty("timesShortlisted") private String timesShortlisted;

        public String getTransactingRelationships() { return transactingRelationships; }
        public void setTransactingRelationships(String v) { this.transactingRelationships = v; }
        public String getTransactionCount() { return transactionCount; }
        public void setTransactionCount(String v) { this.transactionCount = v; }
        public String getTransactionSpend() { return transactionSpend; }
        public void setTransactionSpend(String v) { this.transactionSpend = v; }
        public String getSubscription() { return subscription; }
        public void setSubscription(String v) { this.subscription = v; }
        public String getSourcingInfo() { return sourcingInfo; }
        public void setSourcingInfo(String v) { this.sourcingInfo = v; }
        public String getPostingResponses() { return postingResponses; }
        public void setPostingResponses(String v) { this.postingResponses = v; }
        public String getTimesAwarded() { return timesAwarded; }
        public void setTimesAwarded(String v) { this.timesAwarded = v; }
        public String getTimesShortlisted() { return timesShortlisted; }
        public void setTimesShortlisted(String v) { this.timesShortlisted = v; }
    }

    /** Inner supplier entity object — mirrors the canonical {@code SupplierEntity} server DTO. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class SupplierEntity {
        @JsonProperty("supplierName") private String supplierName;
        @JsonProperty("supplierID") private String supplierID;
        @JsonProperty("title") private String title;
        @JsonProperty("description") private String description;
        @JsonProperty("legalName") private String legalName;
        @JsonProperty("stateOfIncorporation") private String stateOfIncorporation;
        @JsonProperty("organizationType") private String organizationType;
        @JsonProperty("businessType") private String businessType;
        @JsonProperty("yearFounded") private String yearFounded;
        @JsonProperty("revenue") private String revenue;
        @JsonProperty("noOfEmployees") private String noOfEmployees;
        @JsonProperty("supplierWebsite") private String supplierWebsite;
        @JsonProperty("certifications") private List<String> certifications;
        @JsonProperty("address") private Address.AddressResponse address;
        @JsonProperty("shipToOrServicesLocations") private List<String> shipToOrServicesLocations;
        @JsonProperty("productAndServiceCategories") private List<String> productAndServiceCategories;
        @JsonProperty("industries") private List<String> industries;
        @JsonProperty("supplierShowCases") private List<SupplierEntityShowCases> supplierShowCases;
        @JsonProperty("supplierActivity") private List<SupplierEntityActivity> supplierActivity;

        public String getSupplierName() { return supplierName; }
        public void setSupplierName(String v) { this.supplierName = v; }
        public String getSupplierID() { return supplierID; }
        public void setSupplierID(String v) { this.supplierID = v; }
        public String getTitle() { return title; }
        public void setTitle(String v) { this.title = v; }
        public String getDescription() { return description; }
        public void setDescription(String v) { this.description = v; }
        public String getLegalName() { return legalName; }
        public void setLegalName(String v) { this.legalName = v; }
        public String getStateOfIncorporation() { return stateOfIncorporation; }
        public void setStateOfIncorporation(String v) { this.stateOfIncorporation = v; }
        public String getOrganizationType() { return organizationType; }
        public void setOrganizationType(String v) { this.organizationType = v; }
        public String getBusinessType() { return businessType; }
        public void setBusinessType(String v) { this.businessType = v; }
        public String getYearFounded() { return yearFounded; }
        public void setYearFounded(String v) { this.yearFounded = v; }
        public String getRevenue() { return revenue; }
        public void setRevenue(String v) { this.revenue = v; }
        public String getNoOfEmployees() { return noOfEmployees; }
        public void setNoOfEmployees(String v) { this.noOfEmployees = v; }
        public String getSupplierWebsite() { return supplierWebsite; }
        public void setSupplierWebsite(String v) { this.supplierWebsite = v; }
        public List<String> getCertifications() { return certifications; }
        public void setCertifications(List<String> v) { this.certifications = v; }
        public Address.AddressResponse getAddress() { return address; }
        public void setAddress(Address.AddressResponse v) { this.address = v; }
        public List<String> getShipToOrServicesLocations() { return shipToOrServicesLocations; }
        public void setShipToOrServicesLocations(List<String> v) { this.shipToOrServicesLocations = v; }
        public List<String> getProductAndServiceCategories() { return productAndServiceCategories; }
        public void setProductAndServiceCategories(List<String> v) { this.productAndServiceCategories = v; }
        public List<String> getIndustries() { return industries; }
        public void setIndustries(List<String> v) { this.industries = v; }
        public List<SupplierEntityShowCases> getSupplierShowCases() { return supplierShowCases; }
        public void setSupplierShowCases(List<SupplierEntityShowCases> v) { this.supplierShowCases = v; }
        public List<SupplierEntityActivity> getSupplierActivity() { return supplierActivity; }
        public void setSupplierActivity(List<SupplierEntityActivity> v) { this.supplierActivity = v; }
    }

    /**
     * Response element for {@code POST /api/aribasupplierprofile/lookup} (server returns a JSON
     * array of these) and {@code POST /api/aribasupplierprofile/validate} (returns a single
     * record). Mirrors the canonical {@code SupplierEntityResponse} server DTO with the
     * nested {@code supplierEntity} object.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class AribaSupplierResponse {
        @JsonProperty("supplierEntity") private SupplierEntity supplierEntity;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        // Inherited from BaseLookupResponse
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        // Inherited from BaseTrackingResponse
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public SupplierEntity getSupplierEntity() { return supplierEntity; }
        public void setSupplierEntity(SupplierEntity v) { this.supplierEntity = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getSourceResultCode() { return sourceResultCode; }
        public void setSourceResultCode(String v) { this.sourceResultCode = v; }
        public String getValidationResultCode() { return validationResultCode; }
        public void setValidationResultCode(String v) { this.validationResultCode = v; }
        public String getValidationDate() { return validationDate; }
        public void setValidationDate(String v) { this.validationDate = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
