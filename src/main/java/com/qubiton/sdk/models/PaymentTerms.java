package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Payment-terms analysis DTOs. */
public final class PaymentTerms {
    private PaymentTerms() {}

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PaymentTermsRequest {
        @JsonProperty("currentPayTerm") private Double currentPayTerm;
        @JsonProperty("annualSpend") private Double annualSpend;
        @JsonProperty("avgDaysPay") private Double avgDaysPay;
        @JsonProperty("savingsRate") private Double savingsRate;
        @JsonProperty("threshold") private Double threshold;
        @JsonProperty("vendorName") private String vendorName;
        @JsonProperty("country") private String country;

        public Double getCurrentPayTerm() { return currentPayTerm; }
        public PaymentTermsRequest setCurrentPayTerm(Double v) { this.currentPayTerm = v; return this; }
        public Double getAnnualSpend() { return annualSpend; }
        public PaymentTermsRequest setAnnualSpend(Double v) { this.annualSpend = v; return this; }
        public Double getAvgDaysPay() { return avgDaysPay; }
        public PaymentTermsRequest setAvgDaysPay(Double v) { this.avgDaysPay = v; return this; }
        public Double getSavingsRate() { return savingsRate; }
        public PaymentTermsRequest setSavingsRate(Double v) { this.savingsRate = v; return this; }
        public Double getThreshold() { return threshold; }
        public PaymentTermsRequest setThreshold(Double v) { this.threshold = v; return this; }
        public String getVendorName() { return vendorName; }
        public PaymentTermsRequest setVendorName(String v) { this.vendorName = v; return this; }
        public String getCountry() { return country; }
        public PaymentTermsRequest setCountry(String v) { this.country = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final PaymentTermsRequest r = new PaymentTermsRequest();
            public Builder currentPayTerm(Double v) { r.currentPayTerm = v; return this; }
            public Builder annualSpend(Double v) { r.annualSpend = v; return this; }
            public Builder avgDaysPay(Double v) { r.avgDaysPay = v; return this; }
            public Builder savingsRate(Double v) { r.savingsRate = v; return this; }
            public Builder threshold(Double v) { r.threshold = v; return this; }
            public Builder vendorName(String v) { r.vendorName = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public PaymentTermsRequest build() { return r; }
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class PaymentTermsResponse {
        @JsonProperty("recommendedTerm") private Double recommendedTerm;
        @JsonProperty("potentialSavings") private Double potentialSavings;

        public Double getRecommendedTerm() { return recommendedTerm; }
        public void setRecommendedTerm(Double v) { this.recommendedTerm = v; }
        public Double getPotentialSavings() { return potentialSavings; }
        public void setPotentialSavings(Double v) { this.potentialSavings = v; }
    }
}
