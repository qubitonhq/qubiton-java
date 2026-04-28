package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Email validation request and response DTOs. */
public final class Email {
    private Email() {}

    /** Request body for {@code POST /api/email/validate}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EmailRequest {
        @JsonProperty("emailAddress") private String emailAddress;
        /** Optional classification (e.g. Personal, Business, Work) — present on the server-side DTO. */
        @JsonProperty("emailType") private String emailType;

        public String getEmailAddress() { return emailAddress; }
        public EmailRequest setEmailAddress(String v) { this.emailAddress = v; return this; }
        public String getEmailType() { return emailType; }
        public EmailRequest setEmailType(String v) { this.emailType = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final EmailRequest r = new EmailRequest();
            public Builder emailAddress(String v) { r.emailAddress = v; return this; }
            public Builder emailType(String v) { r.emailType = v; return this; }
            public EmailRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/email/validate}. Mirrors the canonical
     * {@code EmailResponse} server DTO ({@code BaseValidationResponse} + {@code emailType},
     * {@code emailAddress}, {@code fraudScore}).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class EmailResponse {
        @JsonProperty("emailType") private String emailType;
        @JsonProperty("emailAddress") private String emailAddress;
        @JsonProperty("fraudScore") private Integer fraudScore;
        // BaseValidationResponse fields
        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getEmailType() { return emailType; }
        public void setEmailType(String v) { this.emailType = v; }
        public String getEmailAddress() { return emailAddress; }
        public void setEmailAddress(String v) { this.emailAddress = v; }
        public Integer getFraudScore() { return fraudScore; }
        public void setFraudScore(Integer v) { this.fraudScore = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }
    }
}
