package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/** Currency exchange-rate lookup DTOs. */
public final class ExchangeRates {
    private ExchangeRates() {}

    /**
     * Request input for {@code POST /api/currency/exchange-rates/{baseCurrency}}.
     * The base currency is sent as a path parameter; {@code dates} becomes the JSON body.
     */
    public static final class ExchangeRateRequest {
        private String baseCurrency;
        private List<String> dates;

        public ExchangeRateRequest() {}
        public ExchangeRateRequest(String baseCurrency, List<String> dates) {
            this.baseCurrency = baseCurrency;
            this.dates = dates;
        }

        public String getBaseCurrency() { return baseCurrency; }
        public ExchangeRateRequest setBaseCurrency(String v) { this.baseCurrency = v; return this; }
        public List<String> getDates() { return dates; }
        public ExchangeRateRequest setDates(List<String> v) { this.dates = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final ExchangeRateRequest r = new ExchangeRateRequest();
            public Builder baseCurrency(String v) { r.baseCurrency = v; return this; }
            public Builder dates(List<String> v) { r.dates = v; return this; }
            public ExchangeRateRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExchangeRateRequest)) return false;
            ExchangeRateRequest r = (ExchangeRateRequest) o;
            return Objects.equals(baseCurrency, r.baseCurrency) && Objects.equals(dates, r.dates);
        }
        @Override public int hashCode() { return Objects.hash(baseCurrency, dates); }
        @Override public String toString() {
            return "ExchangeRateRequest{baseCurrency='" + baseCurrency + "', dates=" + dates + "}";
        }
    }

    /** A single per-currency rate row inside {@link CurrencyDayExchangeRates}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CurrencyExchangeRate {
        @JsonProperty("currency")   private String currency;
        @JsonProperty("rate")       private BigDecimal rate;
        @JsonProperty("dataSource") private String dataSource;

        public String getCurrency() { return currency; }
        public void setCurrency(String v) { this.currency = v; }
        public BigDecimal getRate() { return rate; }
        public void setRate(BigDecimal v) { this.rate = v; }
        public String getDataSource() { return dataSource; }
        public void setDataSource(String v) { this.dataSource = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof CurrencyExchangeRate)) return false;
            CurrencyExchangeRate c = (CurrencyExchangeRate) o;
            return Objects.equals(currency, c.currency)
                    && Objects.equals(rate, c.rate)
                    && Objects.equals(dataSource, c.dataSource);
        }
        @Override public int hashCode() { return Objects.hash(currency, rate, dataSource); }
        @Override public String toString() {
            return "CurrencyExchangeRate{currency='" + currency + "', rate=" + rate + "}";
        }
    }

    /**
     * One per-day record returned by {@code POST /api/currency/exchange-rates/{baseCurrency}}.
     * The server returns an array of these (one per requested date); the SDK wraps the array
     * inside {@link ExchangeRateResponse#getDays()} for convenience.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class CurrencyDayExchangeRates {
        @JsonProperty("date") private String date;
        @JsonProperty("baseCurrency") private String baseCurrency;
        /**
         * Server-side property is {@code ExchangeRates} (camelCased to {@code exchangeRates}),
         * a {@code List<CurrencyExchangeRate>}.
         */
        @JsonProperty("exchangeRates") private List<CurrencyExchangeRate> exchangeRates;

        public String getDate() { return date; }
        public void setDate(String v) { this.date = v; }
        public String getBaseCurrency() { return baseCurrency; }
        public void setBaseCurrency(String v) { this.baseCurrency = v; }
        public List<CurrencyExchangeRate> getExchangeRates() { return exchangeRates; }
        public void setExchangeRates(List<CurrencyExchangeRate> v) { this.exchangeRates = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof CurrencyDayExchangeRates)) return false;
            CurrencyDayExchangeRates c = (CurrencyDayExchangeRates) o;
            return Objects.equals(date, c.date)
                    && Objects.equals(baseCurrency, c.baseCurrency)
                    && Objects.equals(exchangeRates, c.exchangeRates);
        }
        @Override public int hashCode() { return Objects.hash(date, baseCurrency, exchangeRates); }
        @Override public String toString() {
            return "CurrencyDayExchangeRates{date='" + date + "', baseCurrency='" + baseCurrency
                    + "', exchangeRates=" + (exchangeRates == null ? 0 : exchangeRates.size()) + "}";
        }
    }

    /**
     * Wrapper response for {@code POST /api/currency/exchange-rates/{baseCurrency}} that is
     * Jackson-deserialised from the bare JSON array via the
     * {@link com.fasterxml.jackson.annotation.JsonCreator} ({@link JsonCreator.Mode#DELEGATING})
     * hook on {@link ExchangeRateResponse#fromArray(List)} — so the SDK can keep its
     * {@code ExchangeRateResponse} return type while the server returns an array.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class ExchangeRateResponse {
        @JsonProperty("baseCurrency") private String baseCurrency;
        @JsonProperty("days") private List<CurrencyDayExchangeRates> days;

        public ExchangeRateResponse() {}

        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public static ExchangeRateResponse fromArray(List<CurrencyDayExchangeRates> raw) {
            ExchangeRateResponse r = new ExchangeRateResponse();
            r.days = raw;
            if (raw != null && !raw.isEmpty()) {
                r.baseCurrency = raw.get(0).getBaseCurrency();
            }
            return r;
        }

        public String getBaseCurrency() { return baseCurrency; }
        public void setBaseCurrency(String v) { this.baseCurrency = v; }
        public List<CurrencyDayExchangeRates> getDays() { return days; }
        public void setDays(List<CurrencyDayExchangeRates> v) { this.days = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ExchangeRateResponse)) return false;
            ExchangeRateResponse r = (ExchangeRateResponse) o;
            return Objects.equals(baseCurrency, r.baseCurrency) && Objects.equals(days, r.days);
        }
        @Override public int hashCode() { return Objects.hash(baseCurrency, days); }
        @Override public String toString() {
            return "ExchangeRateResponse{baseCurrency='" + baseCurrency
                    + "', days=" + (days == null ? 0 : days.size()) + "}";
        }
    }
}
