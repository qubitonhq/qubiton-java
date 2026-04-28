package com.qubiton.sdk.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Bank account validation request and response DTOs.
 *
 * <p>Two endpoints are exposed:
 * <ul>
 *     <li>{@code POST /api/bank/validate} — uses {@link BankRequest} / {@link BankResponse}.</li>
 *     <li>{@code POST /api/bankaccount/pro/validate} (and bulk variants) — uses
 *         {@link BankAccountProRequest} / {@link BankAccountProResponse}, the canonical
 *         {@code BankAccountNumberRequest} / {@code BankAccountNumberProResponse} server DTOs.</li>
 * </ul>
 */
public final class Bank {
    private Bank() {}

    /** Request body for {@code POST /api/bank/validate}. */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankRequest {
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("country") private String country;
        @JsonProperty("bankAccountHolder") private String bankAccountHolder;
        @JsonProperty("accountNumber") private String accountNumber;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("identityNumber") private String identityNumber;
        @JsonProperty("identityNumberType") private String identityNumberType;
        @JsonProperty("bankCode") private String bankCode;
        @JsonProperty("bankNumberType") private String bankNumberType;
        // Server camelCases: IBAN -> iban (all-caps run, no following lowercase).
        @JsonProperty("iban") private String iban;
        @JsonProperty("swiftCode") private String swiftCode;
        @JsonProperty("bankBranchCode") private String bankBranchCode;
        @JsonProperty("bankCountry") private String bankCountry;
        @JsonProperty("bankCurrencyCode") private String bankCurrencyCode;
        @JsonProperty("accountType") private String accountType;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("bankAccountAliasing") private Boolean bankAccountAliasing;

        public String getBusinessEntityType() { return businessEntityType; }
        public BankRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }
        public String getCountry() { return country; }
        public BankRequest setCountry(String v) { this.country = v; return this; }
        public String getBankAccountHolder() { return bankAccountHolder; }
        public BankRequest setBankAccountHolder(String v) { this.bankAccountHolder = v; return this; }
        public String getAccountNumber() { return accountNumber; }
        public BankRequest setAccountNumber(String v) { this.accountNumber = v; return this; }
        public String getBusinessName() { return businessName; }
        public BankRequest setBusinessName(String v) { this.businessName = v; return this; }
        public String getIdentityNumber() { return identityNumber; }
        public BankRequest setIdentityNumber(String v) { this.identityNumber = v; return this; }
        public String getIdentityNumberType() { return identityNumberType; }
        public BankRequest setIdentityNumberType(String v) { this.identityNumberType = v; return this; }
        public String getBankCode() { return bankCode; }
        public BankRequest setBankCode(String v) { this.bankCode = v; return this; }
        public String getBankNumberType() { return bankNumberType; }
        public BankRequest setBankNumberType(String v) { this.bankNumberType = v; return this; }
        public String getIban() { return iban; }
        public BankRequest setIban(String v) { this.iban = v; return this; }
        public String getSwiftCode() { return swiftCode; }
        public BankRequest setSwiftCode(String v) { this.swiftCode = v; return this; }
        public String getBankBranchCode() { return bankBranchCode; }
        public BankRequest setBankBranchCode(String v) { this.bankBranchCode = v; return this; }
        public String getBankCountry() { return bankCountry; }
        public BankRequest setBankCountry(String v) { this.bankCountry = v; return this; }
        public String getBankCurrencyCode() { return bankCurrencyCode; }
        public BankRequest setBankCurrencyCode(String v) { this.bankCurrencyCode = v; return this; }
        public String getAccountType() { return accountType; }
        public BankRequest setAccountType(String v) { this.accountType = v; return this; }
        public String getFirstName() { return firstName; }
        public BankRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getLastName() { return lastName; }
        public BankRequest setLastName(String v) { this.lastName = v; return this; }
        public Boolean getBankAccountAliasing() { return bankAccountAliasing; }
        public BankRequest setBankAccountAliasing(Boolean v) { this.bankAccountAliasing = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BankRequest r = new BankRequest();
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder bankAccountHolder(String v) { r.bankAccountHolder = v; return this; }
            public Builder accountNumber(String v) { r.accountNumber = v; return this; }
            public Builder businessName(String v) { r.businessName = v; return this; }
            public Builder identityNumber(String v) { r.identityNumber = v; return this; }
            public Builder identityNumberType(String v) { r.identityNumberType = v; return this; }
            public Builder bankCode(String v) { r.bankCode = v; return this; }
            public Builder bankNumberType(String v) { r.bankNumberType = v; return this; }
            public Builder iban(String v) { r.iban = v; return this; }
            public Builder swiftCode(String v) { r.swiftCode = v; return this; }
            public Builder bankBranchCode(String v) { r.bankBranchCode = v; return this; }
            public Builder bankCountry(String v) { r.bankCountry = v; return this; }
            public Builder bankCurrencyCode(String v) { r.bankCurrencyCode = v; return this; }
            public Builder accountType(String v) { r.accountType = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder bankAccountAliasing(Boolean v) { r.bankAccountAliasing = v; return this; }
            public BankRequest build() { return r; }
        }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BankRequest)) return false;
            BankRequest b = (BankRequest) o;
            return Objects.equals(businessEntityType, b.businessEntityType)
                    && Objects.equals(country, b.country)
                    && Objects.equals(bankAccountHolder, b.bankAccountHolder)
                    && Objects.equals(accountNumber, b.accountNumber)
                    && Objects.equals(businessName, b.businessName)
                    && Objects.equals(iban, b.iban)
                    && Objects.equals(bankCode, b.bankCode)
                    && Objects.equals(bankNumberType, b.bankNumberType);
        }
        @Override public int hashCode() {
            return Objects.hash(businessEntityType, country, bankAccountHolder, accountNumber,
                    businessName, iban, bankCode, bankNumberType);
        }
        @Override public String toString() {
            return "BankRequest{country='" + country + "', bankNumberType='" + bankNumberType
                    + "', accountNumber='[REDACTED]'}";
        }
    }

    /** Address sub-record nested in {@link AdditionalInfo}. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankAddress {
        @JsonProperty("address1") private String address1;
        @JsonProperty("address2") private String address2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private Common.Country country;

        public String getAddress1() { return address1; }
        public void setAddress1(String v) { this.address1 = v; }
        public String getAddress2() { return address2; }
        public void setAddress2(String v) { this.address2 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String v) { this.postalCode = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
    }

    /** Account holder info sub-record (used for both {@code requestedInfo} and {@code responseInfo}). */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankAccountHolderInfo {
        @JsonProperty("bankAccountHolder") private String bankAccountHolder;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("taxIdNumber") private String taxIdNumber;

        public String getBankAccountHolder() { return bankAccountHolder; }
        public void setBankAccountHolder(String v) { this.bankAccountHolder = v; }
        public String getBusinessEntityType() { return businessEntityType; }
        public void setBusinessEntityType(String v) { this.businessEntityType = v; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String v) { this.firstName = v; }
        public String getLastName() { return lastName; }
        public void setLastName(String v) { this.lastName = v; }
        public String getBusinessName() { return businessName; }
        public void setBusinessName(String v) { this.businessName = v; }
        public String getAddressLine1() { return addressLine1; }
        public void setAddressLine1(String v) { this.addressLine1 = v; }
        public String getAddressLine2() { return addressLine2; }
        public void setAddressLine2(String v) { this.addressLine2 = v; }
        public String getCity() { return city; }
        public void setCity(String v) { this.city = v; }
        public String getState() { return state; }
        public void setState(String v) { this.state = v; }
        public String getPostalCode() { return postalCode; }
        public void setPostalCode(String v) { this.postalCode = v; }
        public String getTaxIdNumber() { return taxIdNumber; }
        public void setTaxIdNumber(String v) { this.taxIdNumber = v; }
    }

    /** Generic additional info envelope on {@code /api/bank/validate} responses. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class AdditionalInfo {
        @JsonProperty("bankAddress") private BankAddress bankAddress;
        @JsonProperty("bankPhoneNumber") private String bankPhoneNumber;
        @JsonProperty("clearingCode") private String clearingCode;
        @JsonProperty("bankIdentifier") private String bankIdentifier;
        @JsonProperty("bankIdentifierType") private String bankIdentifierType;

        public BankAddress getBankAddress() { return bankAddress; }
        public void setBankAddress(BankAddress v) { this.bankAddress = v; }
        public String getBankPhoneNumber() { return bankPhoneNumber; }
        public void setBankPhoneNumber(String v) { this.bankPhoneNumber = v; }
        public String getClearingCode() { return clearingCode; }
        public void setClearingCode(String v) { this.clearingCode = v; }
        public String getBankIdentifier() { return bankIdentifier; }
        public void setBankIdentifier(String v) { this.bankIdentifier = v; }
        public String getBankIdentifierType() { return bankIdentifierType; }
        public void setBankIdentifierType(String v) { this.bankIdentifierType = v; }
    }

    /** A single validation source detail row from a bank-pro response. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankValidationDetail {
        @JsonProperty("validationSource") private String validationSource;
        @JsonProperty("accountScore") private Integer accountScore;
        @JsonProperty("customerScore") private Integer customerScore;
        @JsonProperty("accountResponse") private String accountResponse;
        @JsonProperty("accountResponseCode") private String accountResponseCode;
        @JsonProperty("accountAddedDate") private String accountAddedDate;
        @JsonProperty("accountLastUpdatedDate") private String accountLastUpdatedDate;
        @JsonProperty("accountClosedDate") private String accountClosedDate;
        @JsonProperty("customerResponseCode") private String customerResponseCode;
        @JsonProperty("customerResponse") private String customerResponse;
        @JsonProperty("accountAdditionalInfo") private List<Common.AppendInfo> accountAdditionalInfo;
        @JsonProperty("customerAdditionalInfo") private List<Common.AppendInfo> customerAdditionalInfo;
        @JsonProperty("isNameMatchOverridden") private Boolean isNameMatchOverridden;

        public String getValidationSource() { return validationSource; }
        public void setValidationSource(String v) { this.validationSource = v; }
        public Integer getAccountScore() { return accountScore; }
        public void setAccountScore(Integer v) { this.accountScore = v; }
        public Integer getCustomerScore() { return customerScore; }
        public void setCustomerScore(Integer v) { this.customerScore = v; }
        public String getAccountResponse() { return accountResponse; }
        public void setAccountResponse(String v) { this.accountResponse = v; }
        public String getAccountResponseCode() { return accountResponseCode; }
        public void setAccountResponseCode(String v) { this.accountResponseCode = v; }
        public String getAccountAddedDate() { return accountAddedDate; }
        public void setAccountAddedDate(String v) { this.accountAddedDate = v; }
        public String getAccountLastUpdatedDate() { return accountLastUpdatedDate; }
        public void setAccountLastUpdatedDate(String v) { this.accountLastUpdatedDate = v; }
        public String getAccountClosedDate() { return accountClosedDate; }
        public void setAccountClosedDate(String v) { this.accountClosedDate = v; }
        public String getCustomerResponseCode() { return customerResponseCode; }
        public void setCustomerResponseCode(String v) { this.customerResponseCode = v; }
        public String getCustomerResponse() { return customerResponse; }
        public void setCustomerResponse(String v) { this.customerResponse = v; }
        public List<Common.AppendInfo> getAccountAdditionalInfo() { return accountAdditionalInfo; }
        public void setAccountAdditionalInfo(List<Common.AppendInfo> v) { this.accountAdditionalInfo = v; }
        public List<Common.AppendInfo> getCustomerAdditionalInfo() { return customerAdditionalInfo; }
        public void setCustomerAdditionalInfo(List<Common.AppendInfo> v) { this.customerAdditionalInfo = v; }
        public Boolean getIsNameMatchOverridden() { return isNameMatchOverridden; }
        public void setIsNameMatchOverridden(Boolean v) { this.isNameMatchOverridden = v; }
    }

    /** Iframe details stub for bank-pro responses (Inverite createService). */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class IframeDetails {
        @JsonProperty("requestGuid") private String requestGuid;
        @JsonProperty("iframeUrl") private String iframeUrl;
        @JsonProperty("status") private String status;

        public String getRequestGuid() { return requestGuid; }
        public void setRequestGuid(String v) { this.requestGuid = v; }
        public String getIframeUrl() { return iframeUrl; }
        public void setIframeUrl(String v) { this.iframeUrl = v; }
        public String getStatus() { return status; }
        public void setStatus(String v) { this.status = v; }
    }

    /**
     * Response body for {@code POST /api/bank/validate}. Mirrors the canonical
     * {@code BankResponse} server DTO, which extends {@code BankAccountNumberResponse}.
     *
     * <p>{@code score}, {@code matchCode}, {@code resultCode}, and {@code threshold} are
     * decimal/double on the server (note: this SDK exposes them as {@link Double}).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankResponse {
        @JsonProperty("bankAccountNumber") private String bankAccountNumber;
        @JsonProperty("bankCurrencyCode") private String bankCurrencyCode;
        @JsonProperty("accountType") private String accountType;
        @JsonProperty("accountHolder") private String accountHolder;
        // Server camelCase: IBAN -> iban (all-caps run, fully lowercased).
        @JsonProperty("iban") private String iban;
        @JsonProperty("swiftCode") private String swiftCode;
        // Server camelCase: CLABENumber -> clabeNumber.
        @JsonProperty("clabeNumber") private String clabeNumber;
        @JsonProperty("bankGiro") private String bankGiro;
        @JsonProperty("taxIdNumber") private String taxIdNumber;

        @JsonProperty("threshold") private Double threshold;
        @JsonProperty("matchCode") private Double matchCode;
        @JsonProperty("score") private Double score;
        @JsonProperty("resultCode") private Double resultCode;

        @JsonProperty("bankBranchCode") private String bankBranchCode;
        @JsonProperty("bankName") private String bankName;
        @JsonProperty("branchName") private String branchName;
        @JsonProperty("bankKey") private String bankKey;
        @JsonProperty("localBankName") private String localBankName;
        @JsonProperty("bankCode") private String bankCode;
        @JsonProperty("bankNumberType") private String bankNumberType;
        @JsonProperty("country") private Common.Country country;

        @JsonProperty("validationStatus") private String validationStatus;
        @JsonProperty("iframeDetails") private IframeDetails iframeDetails;
        @JsonProperty("additionalInfo") private AdditionalInfo additionalInfo;
        @JsonProperty("bankValidationDetail") private List<BankValidationDetail> bankValidationDetail;
        @JsonProperty("requestedInfo") private BankAccountHolderInfo requestedInfo;
        @JsonProperty("responseInfo") private BankAccountHolderInfo responseInfo;
        @JsonProperty("bankProValidations") private Map<String, Object> bankProValidations;

        @JsonProperty("vendorName") private String vendorName;
        @JsonProperty("vendorCountry") private String vendorCountry;

        @JsonProperty("validationResults") private List<Common.ValidationResult> validationResults;
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getBankAccountNumber() { return bankAccountNumber; }
        public void setBankAccountNumber(String v) { this.bankAccountNumber = v; }
        public String getBankCurrencyCode() { return bankCurrencyCode; }
        public void setBankCurrencyCode(String v) { this.bankCurrencyCode = v; }
        public String getAccountType() { return accountType; }
        public void setAccountType(String v) { this.accountType = v; }
        public String getAccountHolder() { return accountHolder; }
        public void setAccountHolder(String v) { this.accountHolder = v; }
        public String getIban() { return iban; }
        public void setIban(String v) { this.iban = v; }
        public String getSwiftCode() { return swiftCode; }
        public void setSwiftCode(String v) { this.swiftCode = v; }
        public String getClabeNumber() { return clabeNumber; }
        public void setClabeNumber(String v) { this.clabeNumber = v; }
        public String getBankGiro() { return bankGiro; }
        public void setBankGiro(String v) { this.bankGiro = v; }
        public String getTaxIdNumber() { return taxIdNumber; }
        public void setTaxIdNumber(String v) { this.taxIdNumber = v; }
        public Double getThreshold() { return threshold; }
        public void setThreshold(Double v) { this.threshold = v; }
        public Double getMatchCode() { return matchCode; }
        public void setMatchCode(Double v) { this.matchCode = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public Double getResultCode() { return resultCode; }
        public void setResultCode(Double v) { this.resultCode = v; }
        public String getBankBranchCode() { return bankBranchCode; }
        public void setBankBranchCode(String v) { this.bankBranchCode = v; }
        public String getBankName() { return bankName; }
        public void setBankName(String v) { this.bankName = v; }
        public String getBranchName() { return branchName; }
        public void setBranchName(String v) { this.branchName = v; }
        public String getBankKey() { return bankKey; }
        public void setBankKey(String v) { this.bankKey = v; }
        public String getLocalBankName() { return localBankName; }
        public void setLocalBankName(String v) { this.localBankName = v; }
        public String getBankCode() { return bankCode; }
        public void setBankCode(String v) { this.bankCode = v; }
        public String getBankNumberType() { return bankNumberType; }
        public void setBankNumberType(String v) { this.bankNumberType = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public String getValidationStatus() { return validationStatus; }
        public void setValidationStatus(String v) { this.validationStatus = v; }
        public IframeDetails getIframeDetails() { return iframeDetails; }
        public void setIframeDetails(IframeDetails v) { this.iframeDetails = v; }
        public AdditionalInfo getAdditionalInfo() { return additionalInfo; }
        public void setAdditionalInfo(AdditionalInfo v) { this.additionalInfo = v; }
        public List<BankValidationDetail> getBankValidationDetail() { return bankValidationDetail; }
        public void setBankValidationDetail(List<BankValidationDetail> v) { this.bankValidationDetail = v; }
        public BankAccountHolderInfo getRequestedInfo() { return requestedInfo; }
        public void setRequestedInfo(BankAccountHolderInfo v) { this.requestedInfo = v; }
        public BankAccountHolderInfo getResponseInfo() { return responseInfo; }
        public void setResponseInfo(BankAccountHolderInfo v) { this.responseInfo = v; }
        public Map<String, Object> getBankProValidations() { return bankProValidations; }
        public void setBankProValidations(Map<String, Object> v) { this.bankProValidations = v; }
        public String getVendorName() { return vendorName; }
        public void setVendorName(String v) { this.vendorName = v; }
        public String getVendorCountry() { return vendorCountry; }
        public void setVendorCountry(String v) { this.vendorCountry = v; }
        public List<Common.ValidationResult> getValidationResults() { return validationResults; }
        public void setValidationResults(List<Common.ValidationResult> v) { this.validationResults = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BankResponse)) return false;
            BankResponse b = (BankResponse) o;
            return Objects.equals(bankAccountNumber, b.bankAccountNumber)
                    && Objects.equals(iban, b.iban)
                    && Objects.equals(qubitOnUniqueId, b.qubitOnUniqueId);
        }
        @Override public int hashCode() {
            return Objects.hash(bankAccountNumber, iban, qubitOnUniqueId);
        }
        @Override public String toString() {
            return "BankResponse{accountHolder='" + accountHolder + "', bankName='" + bankName
                    + "', validationStatus='" + validationStatus + "'}";
        }
    }

    /**
     * Request body for {@code POST /api/bankaccount/pro/validate} and the bulk-pro endpoints.
     * Mirrors the canonical {@code BankAccountNumberRequest} server DTO. This is intentionally
     * separate from {@link BankRequest} (which targets {@code /api/bank/validate}).
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankAccountProRequest {
        @JsonProperty("bankAccountValidationId") private Long bankAccountValidationId;
        @JsonProperty("accountNumber") private String accountNumber;
        @JsonProperty("accountType") private String accountType;
        @JsonProperty("firstName") private String firstName;
        @JsonProperty("lastName") private String lastName;
        @JsonProperty("businessName") private String businessName;
        @JsonProperty("businessEntityType") private String businessEntityType;
        @JsonProperty("bankAccountHolder") private String bankAccountHolder;
        @JsonProperty("taxIdNumber") private String taxIdNumber;
        @JsonProperty("taxType") private String taxType;
        @JsonProperty("dateOfBirth") private String dateOfBirth;
        @JsonProperty("addressLine1") private String addressLine1;
        @JsonProperty("addressLine2") private String addressLine2;
        @JsonProperty("city") private String city;
        @JsonProperty("state") private String state;
        @JsonProperty("postalCode") private String postalCode;
        @JsonProperty("country") private String country;
        @JsonProperty("bankCode") private String bankCode;
        @JsonProperty("bankBranchCode") private String bankBranchCode;
        @JsonProperty("swiftCode") private String swiftCode;
        @JsonProperty("bankGiro") private String bankGiro;
        @JsonProperty("bankCurrencyCode") private String bankCurrencyCode;
        @JsonProperty("entityCountry") private String entityCountry;
        @JsonProperty("bankName") private String bankName;
        // Server camelCase: IBAN -> iban, CLABE -> clabe (all-caps run).
        @JsonProperty("iban") private String iban;
        @JsonProperty("clabe") private String clabe;
        @JsonProperty("ifscDetails") private Boolean ifscDetails;
        @JsonProperty("continueBankValidationOnTaxFailure") private Boolean continueBankValidationOnTaxFailure;
        @JsonProperty("callbackUrl") private String callbackUrl;

        public Long getBankAccountValidationId() { return bankAccountValidationId; }
        public BankAccountProRequest setBankAccountValidationId(Long v) { this.bankAccountValidationId = v; return this; }
        public String getAccountNumber() { return accountNumber; }
        public BankAccountProRequest setAccountNumber(String v) { this.accountNumber = v; return this; }
        public String getAccountType() { return accountType; }
        public BankAccountProRequest setAccountType(String v) { this.accountType = v; return this; }
        public String getFirstName() { return firstName; }
        public BankAccountProRequest setFirstName(String v) { this.firstName = v; return this; }
        public String getLastName() { return lastName; }
        public BankAccountProRequest setLastName(String v) { this.lastName = v; return this; }
        public String getBusinessName() { return businessName; }
        public BankAccountProRequest setBusinessName(String v) { this.businessName = v; return this; }
        public String getBusinessEntityType() { return businessEntityType; }
        public BankAccountProRequest setBusinessEntityType(String v) { this.businessEntityType = v; return this; }
        public String getBankAccountHolder() { return bankAccountHolder; }
        public BankAccountProRequest setBankAccountHolder(String v) { this.bankAccountHolder = v; return this; }
        public String getTaxIdNumber() { return taxIdNumber; }
        public BankAccountProRequest setTaxIdNumber(String v) { this.taxIdNumber = v; return this; }
        public String getTaxType() { return taxType; }
        public BankAccountProRequest setTaxType(String v) { this.taxType = v; return this; }
        public String getDateOfBirth() { return dateOfBirth; }
        public BankAccountProRequest setDateOfBirth(String v) { this.dateOfBirth = v; return this; }
        public String getAddressLine1() { return addressLine1; }
        public BankAccountProRequest setAddressLine1(String v) { this.addressLine1 = v; return this; }
        public String getAddressLine2() { return addressLine2; }
        public BankAccountProRequest setAddressLine2(String v) { this.addressLine2 = v; return this; }
        public String getCity() { return city; }
        public BankAccountProRequest setCity(String v) { this.city = v; return this; }
        public String getState() { return state; }
        public BankAccountProRequest setState(String v) { this.state = v; return this; }
        public String getPostalCode() { return postalCode; }
        public BankAccountProRequest setPostalCode(String v) { this.postalCode = v; return this; }
        public String getCountry() { return country; }
        public BankAccountProRequest setCountry(String v) { this.country = v; return this; }
        public String getBankCode() { return bankCode; }
        public BankAccountProRequest setBankCode(String v) { this.bankCode = v; return this; }
        public String getBankBranchCode() { return bankBranchCode; }
        public BankAccountProRequest setBankBranchCode(String v) { this.bankBranchCode = v; return this; }
        public String getSwiftCode() { return swiftCode; }
        public BankAccountProRequest setSwiftCode(String v) { this.swiftCode = v; return this; }
        public String getBankGiro() { return bankGiro; }
        public BankAccountProRequest setBankGiro(String v) { this.bankGiro = v; return this; }
        public String getBankCurrencyCode() { return bankCurrencyCode; }
        public BankAccountProRequest setBankCurrencyCode(String v) { this.bankCurrencyCode = v; return this; }
        public String getEntityCountry() { return entityCountry; }
        public BankAccountProRequest setEntityCountry(String v) { this.entityCountry = v; return this; }
        public String getBankName() { return bankName; }
        public BankAccountProRequest setBankName(String v) { this.bankName = v; return this; }
        public String getIban() { return iban; }
        public BankAccountProRequest setIban(String v) { this.iban = v; return this; }
        public String getClabe() { return clabe; }
        public BankAccountProRequest setClabe(String v) { this.clabe = v; return this; }
        public Boolean getIfscDetails() { return ifscDetails; }
        public BankAccountProRequest setIfscDetails(Boolean v) { this.ifscDetails = v; return this; }
        public Boolean getContinueBankValidationOnTaxFailure() { return continueBankValidationOnTaxFailure; }
        public BankAccountProRequest setContinueBankValidationOnTaxFailure(Boolean v) {
            this.continueBankValidationOnTaxFailure = v; return this;
        }
        public String getCallbackUrl() { return callbackUrl; }
        public BankAccountProRequest setCallbackUrl(String v) { this.callbackUrl = v; return this; }

        public static Builder builder() { return new Builder(); }
        public static final class Builder {
            private final BankAccountProRequest r = new BankAccountProRequest();
            public Builder accountNumber(String v) { r.accountNumber = v; return this; }
            public Builder accountType(String v) { r.accountType = v; return this; }
            public Builder firstName(String v) { r.firstName = v; return this; }
            public Builder lastName(String v) { r.lastName = v; return this; }
            public Builder businessName(String v) { r.businessName = v; return this; }
            public Builder businessEntityType(String v) { r.businessEntityType = v; return this; }
            public Builder bankAccountHolder(String v) { r.bankAccountHolder = v; return this; }
            public Builder taxIdNumber(String v) { r.taxIdNumber = v; return this; }
            public Builder taxType(String v) { r.taxType = v; return this; }
            public Builder addressLine1(String v) { r.addressLine1 = v; return this; }
            public Builder addressLine2(String v) { r.addressLine2 = v; return this; }
            public Builder city(String v) { r.city = v; return this; }
            public Builder state(String v) { r.state = v; return this; }
            public Builder postalCode(String v) { r.postalCode = v; return this; }
            public Builder country(String v) { r.country = v; return this; }
            public Builder bankCode(String v) { r.bankCode = v; return this; }
            public Builder bankBranchCode(String v) { r.bankBranchCode = v; return this; }
            public Builder swiftCode(String v) { r.swiftCode = v; return this; }
            public Builder bankGiro(String v) { r.bankGiro = v; return this; }
            public Builder bankCurrencyCode(String v) { r.bankCurrencyCode = v; return this; }
            public Builder bankName(String v) { r.bankName = v; return this; }
            public Builder iban(String v) { r.iban = v; return this; }
            public Builder clabe(String v) { r.clabe = v; return this; }
            public Builder ifscDetails(Boolean v) { r.ifscDetails = v; return this; }
            public Builder callbackUrl(String v) { r.callbackUrl = v; return this; }
            public BankAccountProRequest build() { return r; }
        }
    }

    /**
     * Response body for {@code POST /api/bankaccount/pro/validate} and the bulk-pro pickup
     * endpoint. Mirrors the canonical {@code BankAccountNumberProResponse} server DTO.
     *
     * <p>Note: {@code score}, {@code matchCode}, {@code resultCode}, and {@code threshold} are
     * {@code decimal?} on the server (this SDK exposes them as {@link Double}; precision is
     * sufficient for matching scores in the 0.0-1.0 range).
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static final class BankAccountProResponse {
        @JsonProperty("bankCurrencyCode") private String bankCurrencyCode;
        @JsonProperty("accountType") private String accountType;
        @JsonProperty("accountHolder") private String accountHolder;
        @JsonProperty("iban") private String iban;
        @JsonProperty("clabeNumber") private String clabeNumber;
        @JsonProperty("bankGiro") private String bankGiro;
        @JsonProperty("taxIdNumber") private String taxIdNumber;
        @JsonProperty("taxType") private String taxType;
        @JsonProperty("bankAccountNumber") private String bankAccountNumber;

        @JsonProperty("threshold") private Double threshold;
        @JsonProperty("matchCode") private Double matchCode;
        @JsonProperty("score") private Double score;
        @JsonProperty("resultCode") private Double resultCode;

        @JsonProperty("clabe") private String clabe;
        @JsonProperty("swiftCode") private String swiftCode;
        @JsonProperty("id") private String id;

        @JsonProperty("bankBranchCode") private String bankBranchCode;
        @JsonProperty("bankName") private String bankName;
        @JsonProperty("branchName") private String branchName;
        @JsonProperty("bankKey") private String bankKey;
        @JsonProperty("localBankName") private String localBankName;
        @JsonProperty("bankCode") private String bankCode;
        @JsonProperty("bankNumberType") private String bankNumberType;
        @JsonProperty("country") private Common.Country country;
        /** Bank address — server returns as {@code AddressResponse}. */
        @JsonProperty("bankAddress") private Address.AddressResponse bankAddress;

        @JsonProperty("validationStatus") private String validationStatus;
        @JsonProperty("iframeDetails") private IframeDetails iframeDetails;
        @JsonProperty("bankAccountValidations") private Map<String, Object> bankAccountValidations;
        @JsonProperty("requestedInfo") private BankAccountHolderInfo requestedInfo;
        @JsonProperty("responseInfo") private BankAccountHolderInfo responseInfo;
        /**
         * Server-side type {@code BankProDetails} has 80+ analytics fields; exposed as raw map
         * here to keep the SDK surface stable as fields evolve. Use the canonical server DTO
         * if you need typed access.
         */
        @JsonProperty("bankProValidations") private Map<String, Object> bankProValidations;

        @JsonProperty("vendorName") private String vendorName;
        @JsonProperty("vendorCountry") private String vendorCountry;

        // ValidationResults is JsonIgnore'd on the server (overridden), so don't expose here.
        @JsonProperty("sourceUniqueId") private String sourceUniqueId;
        @JsonProperty("qubitOnUniqueId") private String qubitOnUniqueId;

        public String getBankCurrencyCode() { return bankCurrencyCode; }
        public void setBankCurrencyCode(String v) { this.bankCurrencyCode = v; }
        public String getAccountType() { return accountType; }
        public void setAccountType(String v) { this.accountType = v; }
        public String getAccountHolder() { return accountHolder; }
        public void setAccountHolder(String v) { this.accountHolder = v; }
        public String getIban() { return iban; }
        public void setIban(String v) { this.iban = v; }
        public String getClabeNumber() { return clabeNumber; }
        public void setClabeNumber(String v) { this.clabeNumber = v; }
        public String getBankGiro() { return bankGiro; }
        public void setBankGiro(String v) { this.bankGiro = v; }
        public String getTaxIdNumber() { return taxIdNumber; }
        public void setTaxIdNumber(String v) { this.taxIdNumber = v; }
        public String getTaxType() { return taxType; }
        public void setTaxType(String v) { this.taxType = v; }
        public String getBankAccountNumber() { return bankAccountNumber; }
        public void setBankAccountNumber(String v) { this.bankAccountNumber = v; }
        public Double getThreshold() { return threshold; }
        public void setThreshold(Double v) { this.threshold = v; }
        public Double getMatchCode() { return matchCode; }
        public void setMatchCode(Double v) { this.matchCode = v; }
        public Double getScore() { return score; }
        public void setScore(Double v) { this.score = v; }
        public Double getResultCode() { return resultCode; }
        public void setResultCode(Double v) { this.resultCode = v; }
        public String getClabe() { return clabe; }
        public void setClabe(String v) { this.clabe = v; }
        public String getSwiftCode() { return swiftCode; }
        public void setSwiftCode(String v) { this.swiftCode = v; }
        public String getId() { return id; }
        public void setId(String v) { this.id = v; }
        public String getBankBranchCode() { return bankBranchCode; }
        public void setBankBranchCode(String v) { this.bankBranchCode = v; }
        public String getBankName() { return bankName; }
        public void setBankName(String v) { this.bankName = v; }
        public String getBranchName() { return branchName; }
        public void setBranchName(String v) { this.branchName = v; }
        public String getBankKey() { return bankKey; }
        public void setBankKey(String v) { this.bankKey = v; }
        public String getLocalBankName() { return localBankName; }
        public void setLocalBankName(String v) { this.localBankName = v; }
        public String getBankCode() { return bankCode; }
        public void setBankCode(String v) { this.bankCode = v; }
        public String getBankNumberType() { return bankNumberType; }
        public void setBankNumberType(String v) { this.bankNumberType = v; }
        public Common.Country getCountry() { return country; }
        public void setCountry(Common.Country v) { this.country = v; }
        public Address.AddressResponse getBankAddress() { return bankAddress; }
        public void setBankAddress(Address.AddressResponse v) { this.bankAddress = v; }
        public String getValidationStatus() { return validationStatus; }
        public void setValidationStatus(String v) { this.validationStatus = v; }
        public IframeDetails getIframeDetails() { return iframeDetails; }
        public void setIframeDetails(IframeDetails v) { this.iframeDetails = v; }
        public Map<String, Object> getBankAccountValidations() { return bankAccountValidations; }
        public void setBankAccountValidations(Map<String, Object> v) { this.bankAccountValidations = v; }
        public BankAccountHolderInfo getRequestedInfo() { return requestedInfo; }
        public void setRequestedInfo(BankAccountHolderInfo v) { this.requestedInfo = v; }
        public BankAccountHolderInfo getResponseInfo() { return responseInfo; }
        public void setResponseInfo(BankAccountHolderInfo v) { this.responseInfo = v; }
        public Map<String, Object> getBankProValidations() { return bankProValidations; }
        public void setBankProValidations(Map<String, Object> v) { this.bankProValidations = v; }
        public String getVendorName() { return vendorName; }
        public void setVendorName(String v) { this.vendorName = v; }
        public String getVendorCountry() { return vendorCountry; }
        public void setVendorCountry(String v) { this.vendorCountry = v; }
        public String getSourceUniqueId() { return sourceUniqueId; }
        public void setSourceUniqueId(String v) { this.sourceUniqueId = v; }
        public String getQubitOnUniqueId() { return qubitOnUniqueId; }
        public void setQubitOnUniqueId(String v) { this.qubitOnUniqueId = v; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof BankAccountProResponse)) return false;
            BankAccountProResponse b = (BankAccountProResponse) o;
            return Objects.equals(bankAccountNumber, b.bankAccountNumber)
                    && Objects.equals(iban, b.iban)
                    && Objects.equals(qubitOnUniqueId, b.qubitOnUniqueId);
        }
        @Override public int hashCode() {
            return Objects.hash(bankAccountNumber, iban, qubitOnUniqueId);
        }
        @Override public String toString() {
            return "BankAccountProResponse{accountHolder='" + accountHolder
                    + "', validationStatus='" + validationStatus + "'}";
        }
    }
}
