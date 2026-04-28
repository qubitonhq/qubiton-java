package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Domain security and IP-quality DTOs. */
public final class Security {
    private Security() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DomainSecurityRequest {
        @JsonProperty("domain") private String domain;

        public String getDomain() { return domain; }
        public DomainSecurityRequest setDomain(String v) { this.domain = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final DomainSecurityRequest r = new DomainSecurityRequest();
            public Builder domain(String v) { r.domain = v; return this; }
            public DomainSecurityRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/itsecurity/domainreport}. Mirrors the canonical
     * {@code DomainReportResponse} server DTO. Most nested objects are exposed as raw
     * {@code Map} for flexibility — refer to the server DTO for the full structure of
     * inner blocks ({@code categoryScores}, {@code elementScores}, {@code priorities},
     * {@code summary}).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class DomainSecurityResponse {
        @JsonProperty("error") private Boolean error;
        @JsonProperty("message") private String message;
        @JsonProperty("timestamp") private String timestamp;
        @JsonProperty("expire_at") private String expireAt;
        @JsonProperty("subject") private String subject;
        @JsonProperty("audit_duration") private String auditDuration;
        @JsonProperty("report_id") private String reportId;
        @JsonProperty("summary") private java.util.Map<String, Object> summary;
        @JsonProperty("category_scores") private java.util.Map<String, Object> categoryScores;
        @JsonProperty("priorities") private java.util.Map<String, Object> priorities;
        @JsonProperty("element_scores") private java.util.Map<String, Object> elementScores;
        @JsonProperty("report_url") private String reportUrl;
        @JsonProperty("score") private Integer score;
        @JsonProperty("data") private java.util.Map<String, Object> data;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public Boolean getError() { return error; }
        public void setError(Boolean v) { this.error = v; }
        public String getMessage() { return message; }
        public void setMessage(String v) { this.message = v; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String v) { this.timestamp = v; }
        public String getExpireAt() { return expireAt; }
        public void setExpireAt(String v) { this.expireAt = v; }
        public String getSubject() { return subject; }
        public void setSubject(String v) { this.subject = v; }
        public String getAuditDuration() { return auditDuration; }
        public void setAuditDuration(String v) { this.auditDuration = v; }
        public String getReportId() { return reportId; }
        public void setReportId(String v) { this.reportId = v; }
        public java.util.Map<String, Object> getSummary() { return summary; }
        public void setSummary(java.util.Map<String, Object> v) { this.summary = v; }
        public java.util.Map<String, Object> getCategoryScores() { return categoryScores; }
        public void setCategoryScores(java.util.Map<String, Object> v) { this.categoryScores = v; }
        public java.util.Map<String, Object> getPriorities() { return priorities; }
        public void setPriorities(java.util.Map<String, Object> v) { this.priorities = v; }
        public java.util.Map<String, Object> getElementScores() { return elementScores; }
        public void setElementScores(java.util.Map<String, Object> v) { this.elementScores = v; }
        public String getReportUrl() { return reportUrl; }
        public void setReportUrl(String v) { this.reportUrl = v; }
        public Integer getScore() { return score; }
        public void setScore(Integer v) { this.score = v; }
        public java.util.Map<String, Object> getData() { return data; }
        public void setData(java.util.Map<String, Object> v) { this.data = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }


    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IPQualityRequest {
        @JsonProperty("ipAddress") private String ipAddress;
        @JsonProperty("userAgent") private String userAgent;

        public String getIpAddress() { return ipAddress; }
        public IPQualityRequest setIpAddress(String v) { this.ipAddress = v; return this; }
        public String getUserAgent() { return userAgent; }
        public IPQualityRequest setUserAgent(String v) { this.userAgent = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final IPQualityRequest r = new IPQualityRequest();
            public Builder ipAddress(String v) { r.ipAddress = v; return this; }
            public Builder userAgent(String v) { r.userAgent = v; return this; }
            public IPQualityRequest build() { return r; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IPQualityResponse {
        @JsonProperty("ipAddress") private String ipAddress;
        @JsonProperty("userAgent") private String userAgent;
        @JsonProperty("fraudScore") private Integer fraudScore;
        @JsonProperty("isProxy") private Boolean isProxy;
        @JsonProperty("isVPN") private Boolean isVPN;
        @JsonProperty("isActiveVPN") private Boolean isActiveVPN;
        @JsonProperty("isp") private String isp;
        @JsonProperty("isCrawler") private Boolean isCrawler;
        @JsonProperty("isTOR") private Boolean isTOR;
        @JsonProperty("isActiveTOR") private Boolean isActiveTOR;
        @JsonProperty("recentAbuse") private Boolean recentAbuse;
        @JsonProperty("organization") private String organization;
        @JsonProperty("latitude") private Double latitude;
        @JsonProperty("longitude") private Double longitude;
        @JsonProperty("timezone") private String timezone;
        @JsonProperty("city") private String city;
        @JsonProperty("region") private String region;
        @JsonProperty("host") private String host;
        @JsonProperty("asn") private Integer asn;
        @JsonProperty("connectionType") private String connectionType;
        @JsonProperty("country") private Common.Country country;
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getIpAddress() { return ipAddress; }
        public void setIpAddress(String v) { this.ipAddress = v; }
        public String getUserAgent() { return userAgent; }
        public void setUserAgent(String v) { this.userAgent = v; }
        public Integer getFraudScore() { return fraudScore; }
        public void setFraudScore(Integer v) { this.fraudScore = v; }
        public Boolean getIsProxy() { return isProxy; }
        public void setIsProxy(Boolean v) { this.isProxy = v; }
        public Boolean getIsVPN() { return isVPN; }
        public void setIsVPN(Boolean v) { this.isVPN = v; }
        public Boolean getIsActiveVPN() { return isActiveVPN; }
        public void setIsActiveVPN(Boolean v) { this.isActiveVPN = v; }
        public String getIsp() { return isp; }
        public void setIsp(String v) { this.isp = v; }
        public Boolean getIsCrawler() { return isCrawler; }
        public void setIsCrawler(Boolean v) { this.isCrawler = v; }
        public Boolean getIsTOR() { return isTOR; }
        public void setIsTOR(Boolean v) { this.isTOR = v; }
        public Boolean getIsActiveTOR() { return isActiveTOR; }
        public void setIsActiveTOR(Boolean v) { this.isActiveTOR = v; }
        public Boolean getRecentAbuse() { return recentAbuse; }
        public void setRecentAbuse(Boolean v) { this.recentAbuse = v; }
        public String getOrganization() { return organization; }
        public void setOrganization(String v) { this.organization = v; }
        public Double getLatitude() { return latitude; }
        public void setLatitude(Double v) { this.latitude = v; }
        public Double getLongitude() { return longitude; }
        public void setLongitude(Double v) { this.longitude = v; }
        public String getTimezone() { return timezone; }
        public void setTimezone(String v) { this.timezone = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getRegion() { return region; }
        public void setRegion(String v) { this.region = v; }
        public String getHost() { return host; }
        public void setHost(String v) { this.host = v; }
        public Integer getAsn() { return asn; }
        public void setAsn(Integer v) { this.asn = v; }
        public String getConnectionType() { return connectionType; }
        public void setConnectionType(String v) { this.connectionType = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
