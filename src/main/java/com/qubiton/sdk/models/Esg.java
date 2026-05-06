package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** ESG (Environmental, Social, Governance) score lookup DTOs. */
public final class Esg {
    private Esg() {}

    /**
     * Request shape for {@code lookupESGScore}.
     *
     * <p>The body sent on the wire contains only {@code companyName}. {@code country} and
     * {@code domain} are bound on the server as {@code [FromQuery]} parameters on
     * ESGController — the SDK serialises them into the URL query string and excludes
     * them from the JSON body via {@code @JsonIgnore}. Sending them in the body would
     * silently no-op.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ESGRequest {
        @JsonProperty("companyName") private String companyName;
        /** Sent as URL query parameter {@code ?country=…}, NOT body. */
        @JsonIgnore private String country;
        /** Sent as URL query parameter {@code &domain=…}, NOT body. */
        @JsonIgnore private String domain;

        public String getCompanyName() { return companyName; }
        public ESGRequest setCompanyName(String v) { this.companyName = v; return this; }
        public String getCountry() { return country; }
        public ESGRequest setCountry(String v) { this.country = v; return this; }
        public String getDomain() { return domain; }
        public ESGRequest setDomain(String v) { this.domain = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final ESGRequest r = new ESGRequest();
            public Builder companyName(String v) { r.companyName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder domain(String v) { r.domain = v; return this; }
            public ESGRequest build() { return r; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ESGProgress {
        @JsonProperty("date") private String date;
        @JsonProperty("e") private Integer environmentScore;
        @JsonProperty("s") private Integer socialScore;
        @JsonProperty("g") private Integer governanceScore;
        @JsonProperty("total") private Integer total;

        public String getDate() { return date; }
        public void setDate(String v) { this.date = v; }
        public Integer getEnvironmentScore() { return environmentScore; }
        public void setEnvironmentScore(Integer v) { this.environmentScore = v; }
        public Integer getSocialScore() { return socialScore; }
        public void setSocialScore(Integer v) { this.socialScore = v; }
        public Integer getGovernanceScore() { return governanceScore; }
        public void setGovernanceScore(Integer v) { this.governanceScore = v; }
        public Integer getTotal() { return total; }
        public void setTotal(Integer v) { this.total = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ESGCompetitor {
        @JsonProperty("id") private Integer id;
        @JsonProperty("name") private String name;
        @JsonProperty("grade") private String grade;
        @JsonProperty("e") private Float environmentScore;
        @JsonProperty("s") private Float socialScore;
        @JsonProperty("g") private Float governanceScore;
        @JsonProperty("total") private Float total;

        public Integer getId() { return id; }
        public void setId(Integer v) { this.id = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getGrade() { return grade; }
        public void setGrade(String v) { this.grade = v; }
        public Float getEnvironmentScore() { return environmentScore; }
        public void setEnvironmentScore(Float v) { this.environmentScore = v; }
        public Float getSocialScore() { return socialScore; }
        public void setSocialScore(Float v) { this.socialScore = v; }
        public Float getGovernanceScore() { return governanceScore; }
        public void setGovernanceScore(Float v) { this.governanceScore = v; }
        public Float getTotal() { return total; }
        public void setTotal(Float v) { this.total = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ESGTopRecords {
        @JsonProperty("top") private List<ESGCompetitor> top;
        public List<ESGCompetitor> getTop() { return top; }
        public void setTop(List<ESGCompetitor> v) { this.top = v; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ESGResponse {
        @JsonProperty("ESGId") private Integer esgId;
        @JsonProperty("name") private String name;
        @JsonProperty("company_desc") private String companyDesc;
        @JsonProperty("grade") private String grade;
        @JsonProperty("exchange_symbol") private String exchangeSymbol;
        @JsonProperty("stock_symbol") private String stockSymbol;
        @JsonProperty("industry") private Integer industry;
        @JsonProperty("country") private Integer countryCode;
        @JsonProperty("e") private Integer environmentScore;
        @JsonProperty("s") private Integer socialScore;
        @JsonProperty("g") private Integer governanceScore;
        @JsonProperty("total") private Integer total;
        @JsonProperty("progress") private List<ESGProgress> progress;
        @JsonProperty("toprecords") private ESGTopRecords topRecords;
        @JsonProperty("score") private Double score;
        @JsonProperty("sourceResultCode") private String sourceResultCode;
        @JsonProperty("validationResultCode") private String validationResultCode;
        @JsonProperty("validationDate") private String validationDate;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Integer getEsgId() { return esgId; }
        public void setEsgId(Integer v) { this.esgId = v; }
        public String getName() { return name; }
        public void setName(String v) { this.name = v; }
        public String getCompanyDesc() { return companyDesc; }
        public void setCompanyDesc(String v) { this.companyDesc = v; }
        public String getGrade() { return grade; }
        public void setGrade(String v) { this.grade = v; }
        public String getExchangeSymbol() { return exchangeSymbol; }
        public void setExchangeSymbol(String v) { this.exchangeSymbol = v; }
        public String getStockSymbol() { return stockSymbol; }
        public void setStockSymbol(String v) { this.stockSymbol = v; }
        public Integer getIndustry() { return industry; }
        public void setIndustry(Integer v) { this.industry = v; }
        public Integer getCountryCode() { return countryCode; }
        public void setCountryCode(Integer v) { this.countryCode = v; }
        public Integer getEnvironmentScore() { return environmentScore; }
        public void setEnvironmentScore(Integer v) { this.environmentScore = v; }
        public Integer getSocialScore() { return socialScore; }
        public void setSocialScore(Integer v) { this.socialScore = v; }
        public Integer getGovernanceScore() { return governanceScore; }
        public void setGovernanceScore(Integer v) { this.governanceScore = v; }
        public Integer getTotal() { return total; }
        public void setTotal(Integer v) { this.total = v; }
        public List<ESGProgress> getProgress() { return progress; }
        public void setProgress(List<ESGProgress> v) { this.progress = v; }
        public ESGTopRecords getTopRecords() { return topRecords; }
        public void setTopRecords(ESGTopRecords v) { this.topRecords = v; }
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
