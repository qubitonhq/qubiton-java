package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Objects;

/**
 * Common DTOs shared across multiple QubitOn endpoints — country codes, validation results,
 * and the standard error envelope.
 */
public final class Common {
    private Common() {}

    /**
     * Standard error envelope: {@code {"error": "...", "statusCode": N}}.
     * Used by {@link com.qubiton.sdk.QubitOnClient} to parse error responses.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static final class ErrorResponse {
        @JsonProperty("error")
        private String error;

        @JsonProperty("statusCode")
        private Integer statusCode;

        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
        public Integer getStatusCode() { return statusCode; }
        public void setStatusCode(Integer statusCode) { this.statusCode = statusCode; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ErrorResponse)) return false;
            ErrorResponse that = (ErrorResponse) o;
            return Objects.equals(error, that.error) && Objects.equals(statusCode, that.statusCode);
        }
        @Override public int hashCode() { return Objects.hash(error, statusCode); }
        @Override public String toString() {
            return "ErrorResponse{error='" + error + "', statusCode=" + statusCode + '}';
        }
    }

    /**
     * Country block returned in many response DTOs (address, bank, IP-quality, etc.).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static final class Country {
        // Server camelCases CountryName -> countryName, but CountryISO2 -> countryISO2
        // (only the leading "C" lowercased; ISO2 is preceded by lowercase letters so the
        // run-of-leading-uppercase rule doesn't reach into it).
        @JsonProperty("countryName")     private String countryName;
        @JsonProperty("countryISO2")     private String countryISO2;
        @JsonProperty("countryISO3")     private String countryISO3;
        @JsonProperty("continent")       private String continent;
        @JsonProperty("alternateCountry") private String alternateCountry;

        public String getCountryName() { return countryName; }
        public void setCountryName(String v) { this.countryName = v; }
        public String getCountryISO2() { return countryISO2; }
        public void setCountryISO2(String v) { this.countryISO2 = v; }
        public String getCountryISO3() { return countryISO3; }
        public void setCountryISO3(String v) { this.countryISO3 = v; }
        public String getContinent() { return continent; }
        public void setContinent(String v) { this.continent = v; }
        public String getAlternateCountry() { return alternateCountry; }
        public void setAlternateCountry(String v) { this.alternateCountry = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Country)) return false;
            Country c = (Country) o;
            return Objects.equals(countryName, c.countryName)
                    && Objects.equals(countryISO2, c.countryISO2)
                    && Objects.equals(countryISO3, c.countryISO3)
                    && Objects.equals(continent, c.continent)
                    && Objects.equals(alternateCountry, c.alternateCountry);
        }
        @Override public int hashCode() {
            return Objects.hash(countryName, countryISO2, countryISO3, continent, alternateCountry);
        }
        @Override public String toString() {
            return "Country{iso2='" + countryISO2 + "', iso3='" + countryISO3
                    + "', name='" + countryName + "', continent='" + continent
                    + "', alternateCountry='" + alternateCountry + "'}";
        }
    }

    /**
     * Generic key/value pair sub-record. Mirrors the canonical {@code AppendInfo} server DTO,
     * used in {@link ValidationResult#getAdditionalInfo()} and bank validation detail rows.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static final class AppendInfo {
        @JsonProperty("key")   private String key;
        @JsonProperty("value") private String value;

        public AppendInfo() {}
        public AppendInfo(String key, String value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() { return key; }
        public void setKey(String v) { this.key = v; }
        public String getValue() { return value; }
        public void setValue(String v) { this.value = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AppendInfo)) return false;
            AppendInfo a = (AppendInfo) o;
            return Objects.equals(key, a.key) && Objects.equals(value, a.value);
        }
        @Override public int hashCode() { return Objects.hash(key, value); }
        @Override public String toString() {
            return "AppendInfo{key='" + key + "', value='" + value + "'}";
        }
    }

    /**
     * Result of a single validation check, as returned by every validation endpoint
     * (address, tax, bank, email, phone, IP-quality, etc.). Mirrors the canonical
     * {@code ValidationResults} server DTO.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static final class ValidationResult {
        @JsonProperty("score")                  private Double score;
        @JsonProperty("validationResultCode")   private String validationResultCode;
        @JsonProperty("sourceResultCode")       private String sourceResultCode;
        @JsonProperty("validationPass")         private Boolean validationPass;
        @JsonProperty("validationDescription")  private String validationDescription;
        @JsonProperty("validationDate")         private String validationDate;
        @JsonProperty("validationType")         private String validationType;
        @JsonProperty("validationSubType")      private String validationSubType;
        /**
         * Server-side type is {@code List&lt;AppendInfo&gt;} (key/value pairs); use
         * {@link AppendInfo#getKey()} / {@link AppendInfo#getValue()} for typed access.
         */
        @JsonProperty("additionalInfo")         private List<AppendInfo> additionalInfo;

        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public String getValidationResultCode() { return validationResultCode; }
        public void setValidationResultCode(String v) { this.validationResultCode = v; }
        public String getSourceResultCode() { return sourceResultCode; }
        public void setSourceResultCode(String v) { this.sourceResultCode = v; }
        public Boolean getValidationPass() { return validationPass; }
        public void setValidationPass(Boolean v) { this.validationPass = v; }
        public String getValidationDescription() { return validationDescription; }
        public void setValidationDescription(String v) { this.validationDescription = v; }
        public String getValidationDate() { return validationDate; }
        public void setValidationDate(String v) { this.validationDate = v; }
        public String getValidationType() { return validationType; }
        public void setValidationType(String v) { this.validationType = v; }
        public String getValidationSubType() { return validationSubType; }
        public void setValidationSubType(String v) { this.validationSubType = v; }
        public List<AppendInfo> getAdditionalInfo() { return additionalInfo; }
        public void setAdditionalInfo(List<AppendInfo> v) { this.additionalInfo = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ValidationResult)) return false;
            ValidationResult v = (ValidationResult) o;
            return Objects.equals(score, v.score)
                    && Objects.equals(validationResultCode, v.validationResultCode)
                    && Objects.equals(sourceResultCode, v.sourceResultCode)
                    && Objects.equals(validationPass, v.validationPass)
                    && Objects.equals(validationDescription, v.validationDescription)
                    && Objects.equals(validationDate, v.validationDate)
                    && Objects.equals(validationType, v.validationType)
                    && Objects.equals(validationSubType, v.validationSubType)
                    && Objects.equals(additionalInfo, v.additionalInfo);
        }
        @Override public int hashCode() {
            return Objects.hash(score, validationResultCode, sourceResultCode, validationPass,
                    validationDescription, validationDate, validationType, validationSubType,
                    additionalInfo);
        }
        @Override public String toString() {
            return "ValidationResult{type=" + validationType + ", code=" + validationResultCode
                    + ", pass=" + validationPass + "}";
        }
    }
}
