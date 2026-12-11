/*
 * UnivapayClientSdk
 *
 * This file was automatically generated for Univapay by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.univapay.api;

import com.univapay.api.apis.CancelsApi;
import com.univapay.api.apis.ChargesApi;
import com.univapay.api.apis.CheckoutApi;
import com.univapay.api.apis.DirectDebitApi;
import com.univapay.api.apis.MerchantsApi;
import com.univapay.api.apis.RefundsApi;
import com.univapay.api.apis.StoresApi;
import com.univapay.api.apis.SubscriptionsApi;
import com.univapay.api.apis.TransactionHistoryApi;
import com.univapay.api.apis.TransactionTokensApi;
import com.univapay.api.apis.WebhooksApi;
import com.univapay.api.authentication.BearerAuthManager;
import com.univapay.api.authentication.BearerAuthModel;
import com.univapay.api.exceptions.ApiException;
import com.univapay.api.http.client.HttpCallback;
import com.univapay.api.http.client.HttpClientConfiguration;
import com.univapay.api.http.client.ReadonlyHttpClientConfiguration;
import com.univapay.api.http.response.ApiResponse;
import com.univapay.api.logging.configuration.ApiLoggingConfiguration;
import com.univapay.api.logging.configuration.ReadonlyLoggingConfiguration;
import com.univapay.api.models.BankTransferLedgerList;
import com.univapay.api.models.Cancel;
import com.univapay.api.models.CancelCreateRequest;
import com.univapay.api.models.CancelList;
import com.univapay.api.models.CancelUpdateRequest;
import com.univapay.api.models.Charge;
import com.univapay.api.models.ChargeList;
import com.univapay.api.models.ChargeCaptureRequest;
import com.univapay.api.models.ChargeMode;
import com.univapay.api.models.ChargeUpdateRequest;
import com.univapay.api.models.CursorDirectionQuery;
import com.univapay.api.models.CustomsDeclarationCreateRequest;
import com.univapay.api.models.CustomsDeclarationPatchRequest;
import com.univapay.api.models.CustomsDeclarationWebhookData;
import com.univapay.api.models.IssuerToken;
import com.univapay.api.models.ModeQuery;
import com.univapay.api.models.Refund;
import com.univapay.api.models.RefundCreateRequest;
import com.univapay.api.models.RefundList;
import com.univapay.api.models.RefundUpdateRequest;
import com.univapay.api.models.Subscription;
import com.univapay.api.models.SubscriptionList;
import com.univapay.api.models.SubscriptionPatchPaymentRequest;
import com.univapay.api.models.SubscriptionPatchTokenRequest;
import com.univapay.api.models.SubscriptionPayment;
import com.univapay.api.models.SubscriptionPaymentList;
import com.univapay.api.models.SubscriptionSimulationPayment;
import com.univapay.api.models.SubscriptionSimulationRequest;
import com.univapay.api.models.SubscriptionStatus;
import com.univapay.api.models.SubscriptionSuspendRequest;
import com.univapay.api.models.SubscriptionUpdateRequest;
import com.univapay.api.models.ThreeDsIssuerToken;
import com.univapay.api.models.containers.TransactionToken;
import com.univapay.api.models.BankTransferPaymentStatus;
import com.univapay.api.models.CreateCustomerIdRequest;
import com.univapay.api.models.CreateCustomerIdResponse;
import com.univapay.api.models.EnableTokenThreeDsRequest;
import com.univapay.api.models.TransactionHistoryList;
import com.univapay.api.models.TransactionHistoryMode;
import com.univapay.api.models.TransactionHistoryServiceProvider;
import com.univapay.api.models.TransactionHistoryStatus;
import com.univapay.api.models.TransactionHistoryType;
import com.univapay.api.models.TransactionTokenActiveFilter;
import com.univapay.api.models.WebhookActiveFilter;
import com.univapay.api.models.TransactionTokenList;
import com.univapay.api.models.TransactionTokenListType;
import com.univapay.api.models.TransactionTokenUpdateRequest;
import com.univapay.api.models.Webhook;
import com.univapay.api.models.WebhookCreateRequest;
import com.univapay.api.models.WebhookEventList;
import com.univapay.api.models.WebhookList;
import com.univapay.api.models.WebhookUpdateRequest;
import io.apimatic.core.GlobalConfiguration;
import io.apimatic.coreinterfaces.authentication.Authentication;
import io.apimatic.coreinterfaces.compatibility.CompatibilityFactory;
import io.apimatic.coreinterfaces.http.HttpClient;
import io.apimatic.okhttpclient.adapter.OkClient;
import java.io.IOException;
import java.util.AbstractMap.SimpleEntry;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Gateway class for the library.
 * This class acts as a factory for Apis.
 * It holds the state of the SDK.
 */
public final class UnivapayClientSdkClient implements Configuration {

    /**
     * Private store for controllers.
     */
    private ChargesApi charges;
    private TransactionTokensApi transactionTokens;
    private RefundsApi refunds;
    private SubscriptionsApi subscriptions;
    private CancelsApi cancels;
    private MerchantsApi merchants;
    private StoresApi stores;
    private WebhooksApi webhooks;
    private DirectDebitApi directDebit;
    private CheckoutApi checkout;
    private TransactionHistoryApi transactionHistory;

    private static final CompatibilityFactory compatibilityFactory = new CompatibilityFactoryImpl();

    private static String userAgent = "Java-SDK/1.2.4 (OS: {os-info}, Engine: {engine}/{engine-version})";

    /**
     * Current API environment.
     */
    private final Environment environment;

    /**
     * Base URL for the API
     */
    private final String baseUrl;

    /**
     * Base URL for the Direct Debit API
     */
    private final String directDebitBaseUrl;

    /**
     * The HTTP Client instance to use for making HTTP requests.
     */
    private final HttpClient httpClient;

    /**
     * Http Client Configuration instance.
     */
    private final ReadonlyHttpClientConfiguration httpClientConfig;

    /**
     * Logging Configuration instance.
     */
    private final ReadonlyLoggingConfiguration loggingConfig;

    /**
     * BearerAuthManager.
     */
    private BearerAuthManager bearerAuthManager;

    /**
     * The instance of BearerAuthModel.
     */
    private BearerAuthModel bearerAuthModel;

    /**
     * Map of authentication Managers.
     */
    private Map<String, Authentication> authentications = new HashMap<String, Authentication>();

    /**
     * Callback to be called before and after the HTTP call for an endpoint is made.
     */
    private final HttpCallback httpCallback;

    private UnivapayClientSdkClient(Environment environment, String baseUrl,
            String directDebitBaseUrl, HttpClient httpClient,
            ReadonlyHttpClientConfiguration httpClientConfig,
            ReadonlyLoggingConfiguration loggingConfig, BearerAuthModel bearerAuthModel,
            HttpCallback httpCallback) {
        this.environment = environment;
        this.baseUrl = baseUrl;
        this.directDebitBaseUrl = directDebitBaseUrl;
        this.httpClient = httpClient;
        this.httpClientConfig = httpClientConfig;
        this.loggingConfig = loggingConfig;
        if (httpCallback instanceof IdempotencyCallback) {
            this.httpCallback = httpCallback;
        } else {
            this.httpCallback = new IdempotencyCallback(httpCallback);
        }

        this.bearerAuthModel = bearerAuthModel;

        this.bearerAuthManager = new BearerAuthManager(bearerAuthModel);
        this.authentications.put("JWT_TOKEN", bearerAuthManager);

        GlobalConfiguration globalConfig = new GlobalConfiguration.Builder()
                .httpClient(httpClient).baseUri(server -> getBaseUri(server))
                .compatibilityFactory(compatibilityFactory)
                .authentication(this.authentications)
                .callback(httpCallback)
                .userAgent(userAgent)
                .loggingConfiguration(((ApiLoggingConfiguration) loggingConfig).getConfiguration())
                .build();
        charges = new ChargesApi(globalConfig);
        transactionTokens = new TransactionTokensApi(globalConfig);
        refunds = new RefundsApi(globalConfig);
        subscriptions = new SubscriptionsApi(globalConfig);
        cancels = new CancelsApi(globalConfig);
        merchants = new MerchantsApi(globalConfig);
        stores = new StoresApi(globalConfig);
        webhooks = new WebhooksApi(globalConfig);
        directDebit = new DirectDebitApi(globalConfig);
        checkout = new CheckoutApi(globalConfig);
        transactionHistory = new TransactionHistoryApi(globalConfig);
    }

    /**
     * Shutdown the underlying HttpClient instance.
     */
    public static void shutdown() {
        OkClient.shutdown();
    }

    /**
     * Get the instance of ChargesApi.
     * @return charges
     */
    public ChargesApi getChargesApi() {
        return charges;
    }

    /**
     * Get the instance of TransactionTokensApi.
     * @return transactionTokens
     */
    public TransactionTokensApi getTransactionTokensApi() {
        return transactionTokens;
    }

    /**
     * Get the instance of RefundsApi.
     * @return refunds
     */
    public RefundsApi getRefundsApi() {
        return refunds;
    }

    /**
     * Get the instance of SubscriptionsApi.
     * @return subscriptions
     */
    public SubscriptionsApi getSubscriptionsApi() {
        return subscriptions;
    }

    /**
     * Get the instance of CancelsApi.
     * @return cancels
     */
    public CancelsApi getCancelsApi() {
        return cancels;
    }

    /**
     * Get the instance of MerchantsApi.
     * @return merchants
     */
    public MerchantsApi getMerchantsApi() {
        return merchants;
    }

    /**
     * Get the instance of StoresApi.
     * @return stores
     */
    public StoresApi getStoresApi() {
        return stores;
    }

    /**
     * Get the instance of WebhooksApi.
     * @return webhooks
     */
    public WebhooksApi getWebhooksApi() {
        return webhooks;
    }

    /**
     * Get the instance of DirectDebitApi.
     * @return directDebit
     */
    public DirectDebitApi getDirectDebitApi() {
        return directDebit;
    }

    /**
     * Get the instance of CheckoutApi.
     * @return checkout
     */
    public CheckoutApi getCheckoutApi() {
        return checkout;
    }

    /**
     * Get the instance of TransactionHistoryApi.
     * @return transactionHistory
     */
    public TransactionHistoryApi getTransactionHistoryApi() {
        return transactionHistory;
    }

    /**
     * Current API environment.
     * @return environment
     */
    public Environment getEnvironment() {
        return environment;
    }

    /**
     * Base URL for the API
     * @return baseUrl
     */
    public String getBaseUrl() {
        return baseUrl;
    }

    /**
     * Base URL for the Direct Debit API
     * @return directDebitBaseUrl
     */
    public String getDirectDebitBaseUrl() {
        return directDebitBaseUrl;
    }

    /**
     * The HTTP Client instance to use for making HTTP requests.
     * @return httpClient
     */
    private HttpClient getHttpClient() {
        return httpClient;
    }

    /**
     * Http Client Configuration instance.
     * @return httpClientConfig
     */
    public ReadonlyHttpClientConfiguration getHttpClientConfig() {
        return httpClientConfig;
    }

    /**
     * Logging Configuration instance.
     * @return loggingConfig
     */
    public ReadonlyLoggingConfiguration getLoggingConfig() {
        return loggingConfig;
    }

    /**
     * The credentials to use with BearerAuth.
     * @return bearerAuthCredentials
     */
    public BearerAuthCredentials getBearerAuthCredentials() {
        return bearerAuthManager;
    }

    /**
     * The auth credential model for BearerAuth.
     * @return the instance of BearerAuthModel
     */
    public BearerAuthModel getBearerAuthModel() {
        return bearerAuthModel;
    }

    /**
     * The merchant this client's app token was issued for, decoded from the
     * configured JWT.
     *
     * <p>Both merchant-level and store-level app tokens carry a merchant, so
     * this is set for either kind of token.
     *
     * @return the merchant id, or null if no JWT is configured or its
     *         {@code merchant_id} claim is absent or not a UUID
     */
    public UUID getCurrentMerchantId() {
        return AppJwt.readUuidClaim(getJwtTokenOrNull(), "merchant_id");
    }

    /**
     * The store this client's app token was issued for, decoded from the
     * configured JWT.
     *
     * <p>Only store-level app tokens are scoped to a store. A merchant-level
     * token carries no {@code store_id} claim, so this returns null for one --
     * use {@link #getStoresApi()} to list the merchant's stores instead.
     *
     * @return the store id, or null if no JWT is configured or its
     *         {@code store_id} claim is absent or not a UUID
     */
    public UUID getCurrentStoreId() {
        return AppJwt.readUuidClaim(getJwtTokenOrNull(), "store_id");
    }

    /**
     * Retrieves a charge without being given a store id.
     *
     * <p>{@code /stores/{storeId}/charges/{id}} needs a store, which callers
     * would otherwise have to persist alongside every charge id -- but a
     * store-level app token already carries one, so this reads it from the
     * configured token and then behaves exactly like
     * {@link ChargesApi#getCharge(UUID, UUID, Boolean)}.
     *
     * @param  chargeId  The unique identifier of the charge.
     * @return    Returns the Charge wrapped in ApiResponse response from the API call
     * @throws    IllegalStateException  When the configured token carries no
     *            {@code store_id} claim -- a merchant-level token, or none at all.
     *            Thrown before any request is built. Resolve the store yourself
     *            (see {@link #getStoresApi()}) and use
     *            {@link ChargesApi#getCharge(UUID, UUID, Boolean)} instead.
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> getCharge(final UUID chargeId)
            throws ApiException, IOException {
        return getCharge(chargeId, null);
    }

    /**
     * Retrieves a charge without being given a store id.
     *
     * @param  chargeId  The unique identifier of the charge.
     * @param  polling  Optional parameter: If set to true, instructs the API to internally poll the
     *         charge status until it changes from 'pending' (the initial status) to another status.
     * @return    Returns the Charge wrapped in ApiResponse response from the API call
     * @throws    IllegalStateException  When the configured token carries no
     *            {@code store_id} claim. Thrown before any request is built.
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> getCharge(final UUID chargeId, final Boolean polling)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before
        // the arguments, so the inline form would build a ChargesApi even on the
        // failure path.
        final UUID storeId = AppJwt.requireStoreId(getCurrentStoreId(),
                "getCharge(chargeId)", "getCharge(storeId, chargeId) on ChargesApi");
        return getChargesApi().getCharge(storeId, chargeId, polling);
    }

    /**
     * Retrieves a charge without being given a store id, asynchronously.
     *
     * @param  chargeId  The unique identifier of the charge.
     * @return    Returns the Charge wrapped in ApiResponse response from the API call
     * @throws    IllegalStateException  When the configured token carries no
     *            {@code store_id} claim. Like the wrapped call's own argument
     *            checks, this surfaces synchronously rather than through the
     *            returned future -- nothing was ever scheduled.
     */
    public CompletableFuture<ApiResponse<Charge>> getChargeAsync(final UUID chargeId) {
        return getChargeAsync(chargeId, null);
    }

    /**
     * Retrieves a charge without being given a store id, asynchronously.
     *
     * @param  chargeId  The unique identifier of the charge.
     * @param  polling  Optional parameter: If set to true, instructs the API to internally poll the
     *         charge status until it changes from 'pending' (the initial status) to another status.
     * @return    Returns the Charge wrapped in ApiResponse response from the API call
     * @throws    IllegalStateException  When the configured token carries no
     *            {@code store_id} claim, surfaced synchronously.
     */
    public CompletableFuture<ApiResponse<Charge>> getChargeAsync(
            final UUID chargeId, final Boolean polling) {
        final UUID storeId = AppJwt.requireStoreId(getCurrentStoreId(),
                "getCharge(chargeId)", "getCharge(storeId, chargeId) on ChargesApi");
        return getChargesApi().getChargeAsync(storeId, chargeId, polling);
    }

    /**
     * The configured JWT, or null when no credentials are set.
     * @return the JWT token or null
     */
    private String getJwtTokenOrNull() {
        return bearerAuthModel == null ? null : bearerAuthModel.getJwtToken();
    }

    /**
     * The secret key to use, together with the JWT token, for API requests.
     * @return secretKey
     */
    public String getSecretKey() {
        return getBearerAuthCredentials().getSecretKey();
    }

    /**
     * The JWT token to use, together with the secret key, for API requests.
     * @return jwtToken
     */
    public String getJwtToken() {
        return getBearerAuthCredentials().getJwtToken();
    }
    /**
     * The timeout to use for making HTTP requests.
     * @deprecated This method will be removed in a future version. Use
     *             {@link #getHttpClientConfig()} instead.
     *
     * @return timeout
     */
    @Deprecated
    public long timeout() {
        return httpClientConfig.getTimeout();
    }

    /**
     * Get base URI by current environment.
     * @param server Server for which to get the base URI
     * @return Processed base URI
     */
    public String getBaseUri(Server server) {
        Map<String, SimpleEntry<Object, Boolean>> parameters = new HashMap<>();
        parameters.put("baseUrl",
                new SimpleEntry<Object, Boolean>(this.baseUrl, false));
        parameters.put("directDebitBaseUrl",
                new SimpleEntry<Object, Boolean>(this.directDebitBaseUrl, false));
        StringBuilder baseUrl = new StringBuilder(environmentMapper(environment, server));
        ApiHelper.appendUrlWithTemplateParameters(baseUrl, parameters);
        return baseUrl.toString();
    }

    /**
     * Get base URI by current environment.
     * @return Processed base URI
     */
    public String getBaseUri() {
        return getBaseUri(Server.ENUM_DEFAULT);
    }


    /**
     * Get base URI by current environment.
     * 
     * @param server string for which to get the base URI
     * @return Processed base URI
     */
    public String getBaseUri(String server) {
        return getBaseUri(Server.fromString(server));
    }


    /**
     * Base URLs by environment and server aliases.
     * @param environment Environment for which to get the base URI
     * @param server Server for which to get the base URI
     * @return base URL
     */
    private static String environmentMapper(Environment environment, Server server) {
        if (environment.equals(Environment.PRODUCTION)) {
            if (server.equals(Server.ENUM_DEFAULT)) {
                return "{baseUrl}";
            }
            if (server.equals(Server.DIRECTDEBIT)) {
                return "{directDebitBaseUrl}";
            }
        }
        return "{baseUrl}";
    }

    /**
     * Converts this UnivapayClientSdkClient into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "UnivapayClientSdkClient [" + "environment=" + environment + ", baseUrl=" + baseUrl
                + ", directDebitBaseUrl=" + directDebitBaseUrl + ", httpClientConfig="
                + httpClientConfig + ", loggingConfig=" + loggingConfig + ", authentications="
                + authentications + "]";
    }

    /**
     * Builds a new {@link UnivapayClientSdkClient.Builder} object.
     * Creates the instance with the state of the current client.
     * @return a new {@link UnivapayClientSdkClient.Builder} object
     */
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.environment = getEnvironment();
        builder.baseUrl = getBaseUrl();
        builder.directDebitBaseUrl = getDirectDebitBaseUrl();
        builder.httpClient = getHttpClient();
        builder.bearerAuthCredentials(getBearerAuthModel()
                .toBuilder().build());
        builder.httpCallback = httpCallback;
        builder.httpClientConfig(() -> ((HttpClientConfiguration) httpClientConfig).newBuilder());
        builder.loggingConfig(() -> ((ApiLoggingConfiguration) loggingConfig).newBuilder());
        return builder;
    }

    /**
     * Class to build instances of {@link UnivapayClientSdkClient}.
     */
    public static class Builder {

        private Environment environment = Environment.PRODUCTION;
        private String baseUrl = "https://api.univapay.com";
        private String directDebitBaseUrl = "https://direct-debit.gopay-services.com";
        private HttpClient httpClient;
        private BearerAuthModel bearerAuthModel = new BearerAuthModel.Builder("", "").build();
        private HttpCallback httpCallback = null;
        private HttpClientConfiguration.Builder httpClientConfigBuilder =
                new HttpClientConfiguration.Builder();
        private ApiLoggingConfiguration.Builder loggingConfigBuilder = null;


        /**
         * Credentials setter for BearerAuthCredentials.
         * @param bearerAuthModel The instance of BearerAuthModel.
         * @return The current instance of builder.
         */
        public Builder bearerAuthCredentials(BearerAuthModel bearerAuthModel) {
            this.bearerAuthModel = bearerAuthModel;
            return this;
        }

        /**
         * Current API environment.
         * @param environment The environment for client.
         * @return Builder
         */
        public Builder environment(Environment environment) {
            this.environment = environment;
            return this;
        }

        /**
         * Base URL for the API
         * @param baseUrl The baseUrl for client.
         * @return Builder
         */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        /**
         * Base URL for the Direct Debit API
         * @param directDebitBaseUrl The directDebitBaseUrl for client.
         * @return Builder
         */
        public Builder directDebitBaseUrl(String directDebitBaseUrl) {
            this.directDebitBaseUrl = directDebitBaseUrl;
            return this;
        }

        /**
         * The timeout to use for making HTTP requests.
         * @deprecated This method will be removed in a future version. Use
         *             {@link #httpClientConfig(Consumer) httpClientConfig} instead.
         * @param timeout must be greater then 0.
         * @return Builder
         */
        @Deprecated
        public Builder timeout(long timeout) {
            this.httpClientConfigBuilder.timeout(timeout);
            return this;
        }

        /**
         * Setter for the Builder of LoggingConfiguration, takes in an operation to be
         * performed on the builder instance of logging configuration.
         * @param action Consumer for the builder of LoggingConfiguration.
         * @return Builder
         */
        public Builder loggingConfig(Consumer<ApiLoggingConfiguration.Builder> action) {
            if (loggingConfigBuilder == null) {
                loggingConfigBuilder = new ApiLoggingConfiguration.Builder();
            }

            if (loggingConfigBuilder.build().getLogger() == null) {
                loggingConfigBuilder.useDefaultLogger();
            }

            action.accept(loggingConfigBuilder);
            return this;
        }

        /**
         * Setter for the Builder of LoggingConfiguration with Console Logging.
         *
         * @return Builder
         */
        public Builder loggingConfig() {
            loggingConfigBuilder = new ApiLoggingConfiguration.Builder();
            loggingConfigBuilder.useDefaultLogger();
            return this;
        }

		/**
		 * Private setter for the Builder of LoggingConfiguration, takes in an operation to be
		 * performed on the builder instance of logging configuration.
		 * 
		 * @param supplier Supplier for the builder of LoggingConfiguration.
		 * @return Builder
		 */
		private Builder loggingConfig(Supplier<ApiLoggingConfiguration.Builder> supplier) {
			loggingConfigBuilder = supplier.get();
			return this;
		}

        /**
         * HttpCallback.
         * @param httpCallback Callback to be called before and after the HTTP call.
         * @return Builder
         */
        public Builder httpCallback(HttpCallback httpCallback) {
            this.httpCallback = httpCallback;
            return this;
        }

        /**
         * Setter for the Builder of httpClientConfiguration, takes in an operation to be performed
         * on the builder instance of HTTP client configuration.
         * 
         * @param action Consumer for the builder of httpClientConfiguration.
         * @return Builder
         */
        public Builder httpClientConfig(Consumer<HttpClientConfiguration.Builder> action) {
            action.accept(httpClientConfigBuilder);
            return this;
        }

        /**
         * Private Setter for the Builder of httpClientConfiguration, takes in an operation to be performed
         * on the builder instance of HTTP client configuration.
         * 
         * @param supplier Supplier for the builder of httpClientConfiguration.
         * @return Builder
         */
        private Builder httpClientConfig(Supplier<HttpClientConfiguration.Builder> supplier) {
            httpClientConfigBuilder = supplier.get();
            return this;
        }

        /**
         * Builds a new UnivapayClientSdkClient object using the set fields.
         * @return UnivapayClientSdkClient
         */
        public UnivapayClientSdkClient build() {
            HttpClientConfiguration httpClientConfig = httpClientConfigBuilder.build();
            ReadonlyLoggingConfiguration loggingConfig = loggingConfigBuilder != null ? loggingConfigBuilder.build() 
                    : new ApiLoggingConfiguration.Builder().build();
            httpClient = new OkClient(httpClientConfig.getConfiguration(), compatibilityFactory);

            return new UnivapayClientSdkClient(environment, baseUrl, directDebitBaseUrl, httpClient,
                    httpClientConfig, loggingConfig, bearerAuthModel, httpCallback);
        }
    }

    // -- Store-scoped convenience calls ---------------------------------------
    //
    // Each reads the store id from the configured app token and then delegates
    // to the controller method that takes one, forwarding every remaining
    // argument unchanged. They exist so a merchant never has to persist a store
    // id alongside every charge, refund, cancel or subscription id.
    //
    // getCharge(chargeId) above was the first of these; these follow its shape
    // exactly. Each operation has a sync and an async form, matching its
    // controller -- except the poll* helpers, which the controllers expose as
    // blocking-only, so the shortcuts do too.

    /** Signature named in the guard errors of the two-guard shortcut. */
    private static final String SUBSCRIPTION_CHARGES_SHORTCUT =
            "listSubscriptionCharges(subscriptionId)";

    /** Explicit-ids call the two-guard shortcut's errors point callers to. */
    private static final String SUBSCRIPTION_CHARGES_EXPLICIT =
            "listSubscriptionCharges(merchantId, storeId, subscriptionId) "
            + "on SubscriptionsApi";

    /**
     * The store id this client's app token was issued for, or a thrown error.
     *
     * <p>Every shortcut below funnels through here so that the guard -- and with
     * it the rule that the credential and its claims never reach a message --
     * has a single call site, and so each shortcut stays two readable lines.
     *
     * @param  shortcut This shortcut's own signature, named in the error.
     * @param  explicit The explicit-store call to fall back to.
     * @return The store id carried by the configured app token.
     * @throws IllegalStateException When the token carries no usable claim.
     */
    private UUID requireStore(final String shortcut, final String explicit) {
        return AppJwt.requireStoreId(getCurrentStoreId(), shortcut, explicit);
    }

    /**
     * Lists a charge's refunds without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getRefundsApi().listRefunds}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<RefundList> listRefunds(
            final UUID chargeId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final String metadata)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listRefunds(chargeId)",
                "listRefunds(storeId, chargeId) on RefundsApi");
        return getRefundsApi().listRefunds(
                storeId,
                chargeId,
                limit,
                cursor,
                cursorDirection,
                metadata);
    }

    /**
     * Lists a charge's refunds without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<RefundList>> listRefundsAsync(
            final UUID chargeId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final String metadata) {
        final UUID storeId = requireStore(
                "listRefunds(chargeId)",
                "listRefunds(storeId, chargeId) on RefundsApi");
        return getRefundsApi().listRefundsAsync(
                storeId,
                chargeId,
                limit,
                cursor,
                cursorDirection,
                metadata);
    }

    /**
     * Refunds a charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getRefundsApi().createRefund}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Refund> createRefund(
            final UUID chargeId,
            final RefundCreateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "createRefund(chargeId, body)",
                "createRefund(storeId, chargeId, body) on RefundsApi");
        return getRefundsApi().createRefund(storeId, chargeId, body, idempotencyKey);
    }

    /**
     * Refunds a charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Refund>> createRefundAsync(
            final UUID chargeId,
            final RefundCreateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "createRefund(chargeId, body)",
                "createRefund(storeId, chargeId, body) on RefundsApi");
        return getRefundsApi().createRefundAsync(storeId, chargeId, body, idempotencyKey);
    }

    /**
     * Retrieves a refund without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getRefundsApi().getRefund}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Refund> getRefund(
            final UUID chargeId, final UUID id, final Boolean polling)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getRefund(chargeId, id)",
                "getRefund(storeId, chargeId, id) on RefundsApi");
        return getRefundsApi().getRefund(storeId, chargeId, id, polling);
    }

    /**
     * Retrieves a refund without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Refund>> getRefundAsync(
            final UUID chargeId, final UUID id, final Boolean polling) {
        final UUID storeId = requireStore(
                "getRefund(chargeId, id)",
                "getRefund(storeId, chargeId, id) on RefundsApi");
        return getRefundsApi().getRefundAsync(storeId, chargeId, id, polling);
    }

    /**
     * Updates a refund without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getRefundsApi().updateRefund}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Refund> updateRefund(
            final UUID chargeId,
            final UUID id,
            final RefundUpdateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateRefund(chargeId, id, body)",
                "updateRefund(storeId, chargeId, id, body) on RefundsApi");
        return getRefundsApi().updateRefund(storeId, chargeId, id, body, idempotencyKey);
    }

    /**
     * Updates a refund without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Refund>> updateRefundAsync(
            final UUID chargeId,
            final UUID id,
            final RefundUpdateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "updateRefund(chargeId, id, body)",
                "updateRefund(storeId, chargeId, id, body) on RefundsApi");
        return getRefundsApi().updateRefundAsync(storeId, chargeId, id, body, idempotencyKey);
    }

    /**
     * Lists a charge's cancels without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getCancelsApi().listCancels}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<CancelList> listCancels(
            final UUID chargeId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listCancels(chargeId)",
                "listCancels(storeId, chargeId) on CancelsApi");
        return getCancelsApi().listCancels(storeId, chargeId, limit, cursor, cursorDirection);
    }

    /**
     * Lists a charge's cancels without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<CancelList>> listCancelsAsync(
            final UUID chargeId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listCancels(chargeId)",
                "listCancels(storeId, chargeId) on CancelsApi");
        return getCancelsApi().listCancelsAsync(storeId, chargeId, limit, cursor, cursorDirection);
    }

    /**
     * Cancels a charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getCancelsApi().createCancel}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Cancel> createCancel(
            final UUID chargeId,
            final String idempotencyKey,
            final CancelCreateRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "createCancel(chargeId)",
                "createCancel(storeId, chargeId) on CancelsApi");
        return getCancelsApi().createCancel(storeId, chargeId, idempotencyKey, body);
    }

    /**
     * Cancels a charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Cancel>> createCancelAsync(
            final UUID chargeId,
            final String idempotencyKey,
            final CancelCreateRequest body) {
        final UUID storeId = requireStore(
                "createCancel(chargeId)",
                "createCancel(storeId, chargeId) on CancelsApi");
        return getCancelsApi().createCancelAsync(storeId, chargeId, idempotencyKey, body);
    }

    /**
     * Retrieves a cancel without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getCancelsApi().getCancel}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Cancel> getCancel(
            final UUID chargeId, final UUID id, final Boolean polling)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getCancel(chargeId, id)",
                "getCancel(storeId, chargeId, id) on CancelsApi");
        return getCancelsApi().getCancel(storeId, chargeId, id, polling);
    }

    /**
     * Retrieves a cancel without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Cancel>> getCancelAsync(
            final UUID chargeId, final UUID id, final Boolean polling) {
        final UUID storeId = requireStore(
                "getCancel(chargeId, id)",
                "getCancel(storeId, chargeId, id) on CancelsApi");
        return getCancelsApi().getCancelAsync(storeId, chargeId, id, polling);
    }

    /**
     * Updates a cancel without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getCancelsApi().updateCancel}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Cancel> updateCancel(
            final UUID chargeId,
            final UUID id,
            final CancelUpdateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateCancel(chargeId, id, body)",
                "updateCancel(storeId, chargeId, id, body) on CancelsApi");
        return getCancelsApi().updateCancel(storeId, chargeId, id, body, idempotencyKey);
    }

    /**
     * Updates a cancel without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Cancel>> updateCancelAsync(
            final UUID chargeId,
            final UUID id,
            final CancelUpdateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "updateCancel(chargeId, id, body)",
                "updateCancel(storeId, chargeId, id, body) on CancelsApi");
        return getCancelsApi().updateCancelAsync(storeId, chargeId, id, body, idempotencyKey);
    }

    /**
     * Lists the store's subscriptions without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().listStoreSubscriptions}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<SubscriptionList> listStoreSubscriptions(
            final String search,
            final SubscriptionStatus status,
            final ChargeMode mode,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listStoreSubscriptions()",
                "listStoreSubscriptions(storeId) on SubscriptionsApi");
        return getSubscriptionsApi().listStoreSubscriptions(
                storeId,
                search,
                status,
                mode,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Lists the store's subscriptions without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<SubscriptionList>> listStoreSubscriptionsAsync(
            final String search,
            final SubscriptionStatus status,
            final ChargeMode mode,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listStoreSubscriptions()",
                "listStoreSubscriptions(storeId) on SubscriptionsApi");
        return getSubscriptionsApi().listStoreSubscriptionsAsync(
                storeId,
                search,
                status,
                mode,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Simulates a subscription plan for the store without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().simulateStoreSubscriptionPlan}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<List<SubscriptionSimulationPayment>> simulateStoreSubscriptionPlan(
            final String idempotencyKey,
            final SubscriptionSimulationRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "simulateStoreSubscriptionPlan()",
                "simulateStoreSubscriptionPlan(storeId) on SubscriptionsApi");
        return getSubscriptionsApi().simulateStoreSubscriptionPlan(storeId, idempotencyKey, body);
    }

    /**
     * Simulates a subscription plan for the store without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<List<SubscriptionSimulationPayment>>> simulateStoreSubscriptionPlanAsync(
            final String idempotencyKey,
            final SubscriptionSimulationRequest body) {
        final UUID storeId = requireStore(
                "simulateStoreSubscriptionPlan()",
                "simulateStoreSubscriptionPlan(storeId) on SubscriptionsApi");
        return getSubscriptionsApi().simulateStoreSubscriptionPlanAsync(
                storeId,
                idempotencyKey,
                body);
    }

    /**
     * Retrieves a subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().getSubscription}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> getSubscription(
            final UUID id, final Boolean polling)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getSubscription(id)",
                "getSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscription(storeId, id, polling);
    }

    /**
     * Retrieves a subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Subscription>> getSubscriptionAsync(
            final UUID id, final Boolean polling) {
        final UUID storeId = requireStore(
                "getSubscription(id)",
                "getSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscriptionAsync(storeId, id, polling);
    }

    /**
     * Updates a subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().updateSubscription}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> updateSubscription(
            final UUID id,
            final String idempotencyKey,
            final SubscriptionUpdateRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateSubscription(id)",
                "updateSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscription(storeId, id, idempotencyKey, body);
    }

    /**
     * Updates a subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Subscription>> updateSubscriptionAsync(
            final UUID id,
            final String idempotencyKey,
            final SubscriptionUpdateRequest body) {
        final UUID storeId = requireStore(
                "updateSubscription(id)",
                "updateSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscriptionAsync(storeId, id, idempotencyKey, body);
    }

    /**
     * Cancels a subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().cancelSubscription}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Void> cancelSubscription(
            final UUID id)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "cancelSubscription(id)",
                "cancelSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().cancelSubscription(storeId, id);
    }

    /**
     * Cancels a subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Void>> cancelSubscriptionAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "cancelSubscription(id)",
                "cancelSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().cancelSubscriptionAsync(storeId, id);
    }

    /**
     * Lists a subscription's payments without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().listSubscriptionPayments}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<SubscriptionPaymentList> listSubscriptionPayments(
            final UUID subscriptionId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listSubscriptionPayments(subscriptionId)",
                "listSubscriptionPayments(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().listSubscriptionPayments(
                storeId,
                subscriptionId,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Lists a subscription's payments without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<SubscriptionPaymentList>> listSubscriptionPaymentsAsync(
            final UUID subscriptionId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listSubscriptionPayments(subscriptionId)",
                "listSubscriptionPayments(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().listSubscriptionPaymentsAsync(
                storeId,
                subscriptionId,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Retrieves one subscription payment without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().getSubscriptionPayment}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<SubscriptionPayment> getSubscriptionPayment(
            final UUID subscriptionId, final UUID paymentId)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getSubscriptionPayment(subscriptionId, paymentId)",
                "getSubscriptionPayment(storeId, subscriptionId, paymentId) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscriptionPayment(storeId, subscriptionId, paymentId);
    }

    /**
     * Retrieves one subscription payment without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<SubscriptionPayment>> getSubscriptionPaymentAsync(
            final UUID subscriptionId, final UUID paymentId) {
        final UUID storeId = requireStore(
                "getSubscriptionPayment(subscriptionId, paymentId)",
                "getSubscriptionPayment(storeId, subscriptionId, paymentId) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscriptionPaymentAsync(
                storeId,
                subscriptionId,
                paymentId);
    }

    /**
     * Updates one subscription payment without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().updateSubscriptionPayment}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<SubscriptionPayment> updateSubscriptionPayment(
            final UUID subscriptionId,
            final UUID paymentId,
            final SubscriptionPatchPaymentRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateSubscriptionPayment(subscriptionId, paymentId, body)",
                "updateSubscriptionPayment(storeId, subscriptionId, paymentId, body) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscriptionPayment(
                storeId,
                subscriptionId,
                paymentId,
                body,
                idempotencyKey);
    }

    /**
     * Updates one subscription payment without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<SubscriptionPayment>> updateSubscriptionPaymentAsync(
            final UUID subscriptionId,
            final UUID paymentId,
            final SubscriptionPatchPaymentRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "updateSubscriptionPayment(subscriptionId, paymentId, body)",
                "updateSubscriptionPayment(storeId, subscriptionId, paymentId, body) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscriptionPaymentAsync(
                storeId,
                subscriptionId,
                paymentId,
                body,
                idempotencyKey);
    }

    /**
     * Retrieves a subscription's latest charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().getSubscriptionLatestCharge}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> getSubscriptionLatestCharge(
            final UUID subscriptionId)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getSubscriptionLatestCharge(subscriptionId)",
                "getSubscriptionLatestCharge(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscriptionLatestCharge(storeId, subscriptionId);
    }

    /**
     * Retrieves a subscription's latest charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Charge>> getSubscriptionLatestChargeAsync(
            final UUID subscriptionId) {
        final UUID storeId = requireStore(
                "getSubscriptionLatestCharge(subscriptionId)",
                "getSubscriptionLatestCharge(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().getSubscriptionLatestChargeAsync(storeId, subscriptionId);
    }

    /**
     * Lists a subscription's charges without being given a merchant or store id.
     *
     * <p>The one shortcut whose endpoint is scoped by both ids -- and both are in
     * the app token, so neither has to be passed. The merchant is checked first;
     * every app token carries a {@code merchant_id}, so that guard fires only for
     * a token that could not be decoded at all.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no usable
     *         {@code merchant_id} or {@code store_id} claim.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ChargeList> listSubscriptionCharges(
            final UUID subscriptionId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        final UUID merchantId = requireMerchantForSubscriptionCharges();
        final UUID storeId = requireStore(
                SUBSCRIPTION_CHARGES_SHORTCUT,
                SUBSCRIPTION_CHARGES_EXPLICIT);
        return getSubscriptionsApi().listSubscriptionCharges(
                merchantId, storeId, subscriptionId, limit, cursor, cursorDirection);
    }

    /**
     * Lists a subscription's charges without a merchant or store id.
     * Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no usable
     *         {@code merchant_id} or {@code store_id} claim. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<ChargeList>> listSubscriptionChargesAsync(
            final UUID subscriptionId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID merchantId = requireMerchantForSubscriptionCharges();
        final UUID storeId = requireStore(
                SUBSCRIPTION_CHARGES_SHORTCUT,
                SUBSCRIPTION_CHARGES_EXPLICIT);
        return getSubscriptionsApi().listSubscriptionChargesAsync(
                merchantId, storeId, subscriptionId, limit, cursor, cursorDirection);
    }

    /**
     * The merchant guard for the two-guard shortcut, kept beside its store
     * counterpart so the sync and async forms cannot drift apart.
     *
     * @return The merchant id carried by the configured app token.
     */
    private UUID requireMerchantForSubscriptionCharges() {
        return AppJwt.requireMerchantId(getCurrentMerchantId(),
                SUBSCRIPTION_CHARGES_SHORTCUT, SUBSCRIPTION_CHARGES_EXPLICIT);
    }

    /**
     * Lists the charges for one subscription payment without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().listChargesForSubscriptionPayment}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ChargeList> listChargesForSubscriptionPayment(
            final UUID subscriptionId,
            final UUID paymentId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listChargesForSubscriptionPayment(subscriptionId, paymentId)",
                "listChargesForSubscriptionPayment(storeId, subscriptionId, paymentId) on SubscriptionsApi");
        return getSubscriptionsApi().listChargesForSubscriptionPayment(
                storeId,
                subscriptionId,
                paymentId,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Lists the charges for one subscription payment without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<ChargeList>> listChargesForSubscriptionPaymentAsync(
            final UUID subscriptionId,
            final UUID paymentId,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listChargesForSubscriptionPayment(subscriptionId, paymentId)",
                "listChargesForSubscriptionPayment(storeId, subscriptionId, paymentId) on SubscriptionsApi");
        return getSubscriptionsApi().listChargesForSubscriptionPaymentAsync(
                storeId,
                subscriptionId,
                paymentId,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Suspends a subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().suspendSubscription}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> suspendSubscription(
            final UUID subscriptionId,
            final String idempotencyKey,
            final SubscriptionSuspendRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "suspendSubscription(subscriptionId)",
                "suspendSubscription(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().suspendSubscription(
                storeId,
                subscriptionId,
                idempotencyKey,
                body);
    }

    /**
     * Suspends a subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Subscription>> suspendSubscriptionAsync(
            final UUID subscriptionId,
            final String idempotencyKey,
            final SubscriptionSuspendRequest body) {
        final UUID storeId = requireStore(
                "suspendSubscription(subscriptionId)",
                "suspendSubscription(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().suspendSubscriptionAsync(
                storeId,
                subscriptionId,
                idempotencyKey,
                body);
    }

    /**
     * Resumes a suspended subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().unsuspendSubscription}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> unsuspendSubscription(
            final UUID subscriptionId, final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "unsuspendSubscription(subscriptionId)",
                "unsuspendSubscription(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().unsuspendSubscription(storeId, subscriptionId, idempotencyKey);
    }

    /**
     * Resumes a suspended subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Subscription>> unsuspendSubscriptionAsync(
            final UUID subscriptionId, final String idempotencyKey) {
        final UUID storeId = requireStore(
                "unsuspendSubscription(subscriptionId)",
                "unsuspendSubscription(storeId, subscriptionId) on SubscriptionsApi");
        return getSubscriptionsApi().unsuspendSubscriptionAsync(
                storeId,
                subscriptionId,
                idempotencyKey);
    }

    /**
     * Swaps the transaction token behind a subscription without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getSubscriptionsApi().updateSubscriptionToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> updateSubscriptionToken(
            final UUID subscriptionId,
            final SubscriptionPatchTokenRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateSubscriptionToken(subscriptionId, body)",
                "updateSubscriptionToken(storeId, subscriptionId, body) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscriptionToken(
                storeId,
                subscriptionId,
                body,
                idempotencyKey);
    }

    /**
     * Swaps the transaction token behind a subscription without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Subscription>> updateSubscriptionTokenAsync(
            final UUID subscriptionId,
            final SubscriptionPatchTokenRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "updateSubscriptionToken(subscriptionId, body)",
                "updateSubscriptionToken(storeId, subscriptionId, body) on SubscriptionsApi");
        return getSubscriptionsApi().updateSubscriptionTokenAsync(
                storeId,
                subscriptionId,
                body,
                idempotencyKey);
    }

    /**
     * Polls a refund to a final status without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getRefundsApi().pollRefund}. There is deliberately no asynchronous
     * variant: the controller has none either, and the poll helpers are blocking
     * by design.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Refund> pollRefund(
            final UUID chargeId, final UUID id, final Integer maxAttempts)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollRefund(chargeId, id)",
                "pollRefund(storeId, chargeId, id) on RefundsApi");
        return getRefundsApi().pollRefund(storeId, chargeId, id, maxAttempts);
    }

    /**
     * Polls a refund to a final status without being given a store id. Uses the default attempt count.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Refund> pollRefund(
            final UUID chargeId, final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollRefund(chargeId, id)",
                "pollRefund(storeId, chargeId, id) on RefundsApi");
        return getRefundsApi().pollRefund(storeId, chargeId, id);
    }

    /**
     * Polls a cancel to a final status without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getCancelsApi().pollCancel}. There is deliberately no asynchronous
     * variant: the controller has none either, and the poll helpers are blocking
     * by design.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Cancel> pollCancel(
            final UUID chargeId, final UUID id, final Integer maxAttempts)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollCancel(chargeId, id)",
                "pollCancel(storeId, chargeId, id) on CancelsApi");
        return getCancelsApi().pollCancel(storeId, chargeId, id, maxAttempts);
    }

    /**
     * Polls a cancel to a final status without being given a store id. Uses the default attempt count.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Cancel> pollCancel(
            final UUID chargeId, final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollCancel(chargeId, id)",
                "pollCancel(storeId, chargeId, id) on CancelsApi");
        return getCancelsApi().pollCancel(storeId, chargeId, id);
    }

    /**
     * Polls a subscription until it leaves 'unverified', without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getSubscriptionsApi().pollSubscription}. There is deliberately no asynchronous
     * variant: the controller has none either, and the poll helpers are blocking
     * by design.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> pollSubscription(
            final UUID id, final Integer maxAttempts)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollSubscription(id)",
                "pollSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().pollSubscription(storeId, id, maxAttempts);
    }

    /**
     * Polls a subscription until it leaves 'unverified', without being given a store id. Uses the default attempt count.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Subscription> pollSubscription(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollSubscription(id)",
                "pollSubscription(storeId, id) on SubscriptionsApi");
        return getSubscriptionsApi().pollSubscription(storeId, id);
    }

    /**
     * Polls a charge out of its current status without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getChargesApi().pollCharge}. There is deliberately no asynchronous
     * variant: the controller has none either, and the poll helpers are blocking
     * by design.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> pollCharge(
            final UUID chargeId, final Integer maxAttempts)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollCharge(chargeId)",
                "pollCharge(storeId, chargeId) on ChargesApi");
        return getChargesApi().pollCharge(storeId, chargeId, maxAttempts);
    }

    /**
     * Polls a charge out of its current status without being given a store id. Uses the default attempt count.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> pollCharge(
            final UUID chargeId)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "pollCharge(chargeId)",
                "pollCharge(storeId, chargeId) on ChargesApi");
        return getChargesApi().pollCharge(storeId, chargeId);
    }


    /**
     * Lists the store's charges without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().listStoreCharges}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ChargeList> listStoreCharges(
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final String lastFour,
            final String name,
            final Integer expMonth,
            final Integer expYear,
            final String from,
            final String to,
            final String email,
            final String phone,
            final Integer amountFrom,
            final Integer amountTo,
            final String currency,
            final ModeQuery mode,
            final String metadata,
            final UUID transactionTokenId)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listStoreCharges()",
                "listStoreCharges(storeId, ...) on ChargesApi");
        return getChargesApi().listStoreCharges(
                storeId,
                limit,
                cursor,
                cursorDirection,
                lastFour,
                name,
                expMonth,
                expYear,
                from,
                to,
                email,
                phone,
                amountFrom,
                amountTo,
                currency,
                mode,
                metadata,
                transactionTokenId);
    }

    /**
     * Lists the store's charges without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<ChargeList>> listStoreChargesAsync(
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final String lastFour,
            final String name,
            final Integer expMonth,
            final Integer expYear,
            final String from,
            final String to,
            final String email,
            final String phone,
            final Integer amountFrom,
            final Integer amountTo,
            final String currency,
            final ModeQuery mode,
            final String metadata,
            final UUID transactionTokenId) {
        final UUID storeId = requireStore(
                "listStoreCharges()",
                "listStoreCharges(storeId, ...) on ChargesApi");
        return getChargesApi().listStoreChargesAsync(
                storeId,
                limit,
                cursor,
                cursorDirection,
                lastFour,
                name,
                expMonth,
                expYear,
                from,
                to,
                email,
                phone,
                amountFrom,
                amountTo,
                currency,
                mode,
                metadata,
                transactionTokenId);
    }

    /**
     * Updates a charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().updateCharge}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Charge> updateCharge(
            final UUID id,
            final String idempotencyKey,
            final ChargeUpdateRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "updateCharge(id)",
                "updateCharge(storeId, id) on ChargesApi");
        return getChargesApi().updateCharge(storeId, id, idempotencyKey, body);
    }

    /**
     * Updates a charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Charge>> updateChargeAsync(
            final UUID id,
            final String idempotencyKey,
            final ChargeUpdateRequest body) {
        final UUID storeId = requireStore(
                "updateCharge(id)",
                "updateCharge(storeId, id) on ChargesApi");
        return getChargesApi().updateChargeAsync(storeId, id, idempotencyKey, body);
    }

    /**
     * Captures an authorized charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().captureCharge}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Object> captureCharge(
            final UUID id,
            final String idempotencyKey,
            final ChargeCaptureRequest body)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "captureCharge(id)",
                "captureCharge(storeId, id) on ChargesApi");
        return getChargesApi().captureCharge(storeId, id, idempotencyKey, body);
    }

    /**
     * Captures an authorized charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<Object>> captureChargeAsync(
            final UUID id,
            final String idempotencyKey,
            final ChargeCaptureRequest body) {
        final UUID storeId = requireStore(
                "captureCharge(id)",
                "captureCharge(storeId, id) on ChargesApi");
        return getChargesApi().captureChargeAsync(storeId, id, idempotencyKey, body);
    }

    /**
     * Retrieves a charge's issuer token without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().getChargeIssuerToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<IssuerToken> getChargeIssuerToken(
            final UUID id)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getChargeIssuerToken(id)",
                "getChargeIssuerToken(storeId, id) on ChargesApi");
        return getChargesApi().getChargeIssuerToken(storeId, id);
    }

    /**
     * Retrieves a charge's issuer token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<IssuerToken>> getChargeIssuerTokenAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "getChargeIssuerToken(id)",
                "getChargeIssuerToken(storeId, id) on ChargesApi");
        return getChargesApi().getChargeIssuerTokenAsync(storeId, id);
    }

    /**
     * Retrieves a charge's 3-D Secure issuer token without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().getChargeThreeDsIssuerToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ThreeDsIssuerToken> getChargeThreeDsIssuerToken(
            final UUID id)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getChargeThreeDsIssuerToken(id)",
                "getChargeThreeDsIssuerToken(storeId, id) on ChargesApi");
        return getChargesApi().getChargeThreeDsIssuerToken(storeId, id);
    }

    /**
     * Retrieves a charge's 3-D Secure issuer token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<ThreeDsIssuerToken>> getChargeThreeDsIssuerTokenAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "getChargeThreeDsIssuerToken(id)",
                "getChargeThreeDsIssuerToken(storeId, id) on ChargesApi");
        return getChargesApi().getChargeThreeDsIssuerTokenAsync(storeId, id);
    }

    /**
     * Lists a charge's bank transfer ledgers without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().listBankTransferLedgers}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<BankTransferLedgerList> listBankTransferLedgers(
            final UUID id)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "listBankTransferLedgers(id)",
                "listBankTransferLedgers(storeId, id) on ChargesApi");
        return getChargesApi().listBankTransferLedgers(storeId, id);
    }

    /**
     * Lists a charge's bank transfer ledgers without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<BankTransferLedgerList>> listBankTransferLedgersAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "listBankTransferLedgers(id)",
                "listBankTransferLedgers(storeId, id) on ChargesApi");
        return getChargesApi().listBankTransferLedgersAsync(storeId, id);
    }

    /**
     * Files a customs declaration for a charge without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().createCustomsDeclaration}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<CustomsDeclarationWebhookData> createCustomsDeclaration(
            final UUID chargeId,
            final CustomsDeclarationCreateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "createCustomsDeclaration(chargeId, body)",
                "createCustomsDeclaration(storeId, chargeId, body) on ChargesApi");
        return getChargesApi().createCustomsDeclaration(storeId, chargeId, body, idempotencyKey);
    }

    /**
     * Files a customs declaration for a charge without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<CustomsDeclarationWebhookData>> createCustomsDeclarationAsync(
            final UUID chargeId,
            final CustomsDeclarationCreateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "createCustomsDeclaration(chargeId, body)",
                "createCustomsDeclaration(storeId, chargeId, body) on ChargesApi");
        return getChargesApi().createCustomsDeclarationAsync(
                storeId,
                chargeId,
                body,
                idempotencyKey);
    }

    /**
     * Retrieves a customs declaration without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().getCustomsDeclaration}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<CustomsDeclarationWebhookData> getCustomsDeclaration(
            final UUID chargeId,
            final UUID id,
            final Boolean polling)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "getCustomsDeclaration(chargeId, id)",
                "getCustomsDeclaration(storeId, chargeId, id) on ChargesApi");
        return getChargesApi().getCustomsDeclaration(storeId, chargeId, id, polling);
    }

    /**
     * Retrieves a customs declaration without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<CustomsDeclarationWebhookData>> getCustomsDeclarationAsync(
            final UUID chargeId,
            final UUID id,
            final Boolean polling) {
        final UUID storeId = requireStore(
                "getCustomsDeclaration(chargeId, id)",
                "getCustomsDeclaration(storeId, chargeId, id) on ChargesApi");
        return getChargesApi().getCustomsDeclarationAsync(storeId, chargeId, id, polling);
    }

    /**
     * Updates a customs declaration without being given a store id.
     *
     * <p>The endpoint is scoped to a store, which callers would otherwise have
     * to persist -- but a store-level app token already carries one, so this
     * reads it from the configured token and then behaves exactly like
     * {@code getChargesApi().patchCustomsDeclaration}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown before any request is built.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<CustomsDeclarationWebhookData> patchCustomsDeclaration(
            final UUID chargeId,
            final UUID id,
            final CustomsDeclarationPatchRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        // Guard first, controller second: Java evaluates the receiver before the
        // arguments, so the inline form would build a controller even on the
        // failure path.
        final UUID storeId = requireStore(
                "patchCustomsDeclaration(chargeId, id, body)",
                "patchCustomsDeclaration(storeId, chargeId, id, body) on ChargesApi");
        return getChargesApi().patchCustomsDeclaration(storeId, chargeId, id, body, idempotencyKey);
    }

    /**
     * Updates a customs declaration without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the configured token carries no
     *         {@code store_id} claim. Thrown synchronously, before anything is
     *         scheduled.
     */
    public CompletableFuture<ApiResponse<CustomsDeclarationWebhookData>> patchCustomsDeclarationAsync(
            final UUID chargeId,
            final UUID id,
            final CustomsDeclarationPatchRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "patchCustomsDeclaration(chargeId, id, body)",
                "patchCustomsDeclaration(storeId, chargeId, id, body) on ChargesApi");
        return getChargesApi().patchCustomsDeclarationAsync(
                storeId,
                chargeId,
                id,
                body,
                idempotencyKey);
    }


    /**
     * Lists the store's transaction tokens without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().listStoreTransactionTokens}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionTokenList> listStoreTransactionTokens(
            final String search,
            final UUID customerId,
            final TransactionTokenListType type,
            final ModeQuery mode,
            final TransactionTokenActiveFilter active,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "listStoreTransactionTokens(search, customerId)",
                "listStoreTransactionTokens(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().listStoreTransactionTokens(
                storeId,
                search,
                customerId,
                type,
                mode,
                active,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Lists the store's transaction tokens without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionTokenList>> listStoreTransactionTokensAsync(
            final String search,
            final UUID customerId,
            final TransactionTokenListType type,
            final ModeQuery mode,
            final TransactionTokenActiveFilter active,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listStoreTransactionTokens(search, customerId)",
                "listStoreTransactionTokens(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().listStoreTransactionTokensAsync(
                storeId,
                search,
                customerId,
                type,
                mode,
                active,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Retrieves a transaction token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().getTransactionToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionToken> getTransactionToken(
            final UUID id,
            final Boolean polling)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "getTransactionToken(id, polling)",
                "getTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().getTransactionToken(storeId, id, polling);
    }

    /**
     * Retrieves a transaction token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionToken>> getTransactionTokenAsync(
            final UUID id,
            final Boolean polling) {
        final UUID storeId = requireStore(
                "getTransactionToken(id, polling)",
                "getTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().getTransactionTokenAsync(storeId, id, polling);
    }

    /**
     * Updates a transaction token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().updateTransactionToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionToken> updateTransactionToken(
            final UUID id,
            final String idempotencyKey,
            final TransactionTokenUpdateRequest body)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "updateTransactionToken(id, idempotencyKey)",
                "updateTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().updateTransactionToken(storeId, id, idempotencyKey, body);
    }

    /**
     * Updates a transaction token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionToken>> updateTransactionTokenAsync(
            final UUID id,
            final String idempotencyKey,
            final TransactionTokenUpdateRequest body) {
        final UUID storeId = requireStore(
                "updateTransactionToken(id, idempotencyKey)",
                "updateTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().updateTransactionTokenAsync(
                storeId,
                id,
                idempotencyKey,
                body);
    }

    /**
     * Deletes a transaction token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().deleteTransactionToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Void> deleteTransactionToken(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "deleteTransactionToken(id)",
                "deleteTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().deleteTransactionToken(storeId, id);
    }

    /**
     * Deletes a transaction token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<Void>> deleteTransactionTokenAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "deleteTransactionToken(id)",
                "deleteTransactionToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().deleteTransactionTokenAsync(storeId, id);
    }

    /**
     * Enables 3-D Secure on a transaction token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().enableTokenThreeDs}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionToken> enableTokenThreeDs(
            final UUID id,
            final String idempotencyKey,
            final EnableTokenThreeDsRequest body)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "enableTokenThreeDs(id, idempotencyKey)",
                "enableTokenThreeDs(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().enableTokenThreeDs(storeId, id, idempotencyKey, body);
    }

    /**
     * Enables 3-D Secure on a transaction token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionToken>> enableTokenThreeDsAsync(
            final UUID id,
            final String idempotencyKey,
            final EnableTokenThreeDsRequest body) {
        final UUID storeId = requireStore(
                "enableTokenThreeDs(id, idempotencyKey)",
                "enableTokenThreeDs(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().enableTokenThreeDsAsync(storeId, id, idempotencyKey, body);
    }

    /**
     * Disables 3-D Secure on a transaction token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().disableTokenThreeDs}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionToken> disableTokenThreeDs(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "disableTokenThreeDs(id)",
                "disableTokenThreeDs(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().disableTokenThreeDs(storeId, id);
    }

    /**
     * Disables 3-D Secure on a transaction token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionToken>> disableTokenThreeDsAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "disableTokenThreeDs(id)",
                "disableTokenThreeDs(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().disableTokenThreeDsAsync(storeId, id);
    }

    /**
     * Retrieves a token's 3-D Secure issuer token without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionTokensApi().getTokenThreeDsIssuerToken}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ThreeDsIssuerToken> getTokenThreeDsIssuerToken(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "getTokenThreeDsIssuerToken(id)",
                "getTokenThreeDsIssuerToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().getTokenThreeDsIssuerToken(storeId, id);
    }

    /**
     * Retrieves a token's 3-D Secure issuer token without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<ThreeDsIssuerToken>> getTokenThreeDsIssuerTokenAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "getTokenThreeDsIssuerToken(id)",
                "getTokenThreeDsIssuerToken(storeId, ...) on TransactionTokensApi");
        return getTransactionTokensApi().getTokenThreeDsIssuerTokenAsync(storeId, id);
    }

    /**
     * Lists the store's webhooks without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().listWebhooks}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<WebhookList> listWebhooks(
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final WebhookActiveFilter active)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "listWebhooks(limit, cursor)",
                "listWebhooks(storeId, ...) on WebhooksApi");
        return getWebhooksApi().listWebhooks(storeId, limit, cursor, cursorDirection, active);
    }

    /**
     * Lists the store's webhooks without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<WebhookList>> listWebhooksAsync(
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection,
            final WebhookActiveFilter active) {
        final UUID storeId = requireStore(
                "listWebhooks(limit, cursor)",
                "listWebhooks(storeId, ...) on WebhooksApi");
        return getWebhooksApi().listWebhooksAsync(storeId, limit, cursor, cursorDirection, active);
    }

    /**
     * Creates a webhook without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().createWebhook}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Webhook> createWebhook(
            final WebhookCreateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "createWebhook(body, idempotencyKey)",
                "createWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().createWebhook(storeId, body, idempotencyKey);
    }

    /**
     * Creates a webhook without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<Webhook>> createWebhookAsync(
            final WebhookCreateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "createWebhook(body, idempotencyKey)",
                "createWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().createWebhookAsync(storeId, body, idempotencyKey);
    }

    /**
     * Retrieves a webhook without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().getWebhook}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Webhook> getWebhook(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "getWebhook(id)",
                "getWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().getWebhook(storeId, id);
    }

    /**
     * Retrieves a webhook without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<Webhook>> getWebhookAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "getWebhook(id)",
                "getWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().getWebhookAsync(storeId, id);
    }

    /**
     * Updates a webhook without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().updateWebhook}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Webhook> updateWebhook(
            final UUID id,
            final WebhookUpdateRequest body,
            final String idempotencyKey)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "updateWebhook(id, body)",
                "updateWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().updateWebhook(storeId, id, body, idempotencyKey);
    }

    /**
     * Updates a webhook without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<Webhook>> updateWebhookAsync(
            final UUID id,
            final WebhookUpdateRequest body,
            final String idempotencyKey) {
        final UUID storeId = requireStore(
                "updateWebhook(id, body)",
                "updateWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().updateWebhookAsync(storeId, id, body, idempotencyKey);
    }

    /**
     * Deletes a webhook without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().deleteWebhook}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<Void> deleteWebhook(
            final UUID id)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "deleteWebhook(id)",
                "deleteWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().deleteWebhook(storeId, id);
    }

    /**
     * Deletes a webhook without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<Void>> deleteWebhookAsync(
            final UUID id) {
        final UUID storeId = requireStore(
                "deleteWebhook(id)",
                "deleteWebhook(storeId, ...) on WebhooksApi");
        return getWebhooksApi().deleteWebhookAsync(storeId, id);
    }

    /**
     * Lists a webhook's events without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getWebhooksApi().listWebhookEvents}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<WebhookEventList> listWebhookEvents(
            final UUID id,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "listWebhookEvents(id, limit)",
                "listWebhookEvents(storeId, ...) on WebhooksApi");
        return getWebhooksApi().listWebhookEvents(storeId, id, limit, cursor, cursorDirection);
    }

    /**
     * Lists a webhook's events without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<WebhookEventList>> listWebhookEventsAsync(
            final UUID id,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listWebhookEvents(id, limit)",
                "listWebhookEvents(storeId, ...) on WebhooksApi");
        return getWebhooksApi().listWebhookEventsAsync(storeId, id, limit, cursor, cursorDirection);
    }

    /**
     * Lists the store's transaction history without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getTransactionHistoryApi().listStoreTransactionHistory}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TransactionHistoryList> listStoreTransactionHistory(
            final TransactionHistoryMode mode,
            final String shortId,
            final String from,
            final String to,
            final TransactionHistoryStatus status,
            final TransactionHistoryType type,
            final String search,
            final String email,
            final UUID id,
            final String metadata,
            final String cardExp,
            final String cardLastFour,
            final String cardholder,
            final List<String> cardBrand,
            final List<String> brand,
            final List<String> brands,
            final String currency,
            final TransactionHistoryServiceProvider serviceProvider,
            final List<TransactionHistoryServiceProvider> serviceProviders,
            final String gatewayTransactionId,
            final List<BankTransferPaymentStatus> bankTransferPaymentStatuses,
            final String bankTransferLatestDepositDateFrom,
            final String bankTransferLatestDepositDateTo,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "listStoreTransactionHistory(mode, shortId)",
                "listStoreTransactionHistory(storeId, ...) on TransactionHistoryApi");
        return getTransactionHistoryApi().listStoreTransactionHistory(
                storeId,
                mode,
                shortId,
                from,
                to,
                status,
                type,
                search,
                email,
                id,
                metadata,
                cardExp,
                cardLastFour,
                cardholder,
                cardBrand,
                brand,
                brands,
                currency,
                serviceProvider,
                serviceProviders,
                gatewayTransactionId,
                bankTransferPaymentStatuses,
                bankTransferLatestDepositDateFrom,
                bankTransferLatestDepositDateTo,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Lists the store's transaction history without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<TransactionHistoryList>> listStoreTransactionHistoryAsync(
            final TransactionHistoryMode mode,
            final String shortId,
            final String from,
            final String to,
            final TransactionHistoryStatus status,
            final TransactionHistoryType type,
            final String search,
            final String email,
            final UUID id,
            final String metadata,
            final String cardExp,
            final String cardLastFour,
            final String cardholder,
            final List<String> cardBrand,
            final List<String> brand,
            final List<String> brands,
            final String currency,
            final TransactionHistoryServiceProvider serviceProvider,
            final List<TransactionHistoryServiceProvider> serviceProviders,
            final String gatewayTransactionId,
            final List<BankTransferPaymentStatus> bankTransferPaymentStatuses,
            final String bankTransferLatestDepositDateFrom,
            final String bankTransferLatestDepositDateTo,
            final Integer limit,
            final UUID cursor,
            final CursorDirectionQuery cursorDirection) {
        final UUID storeId = requireStore(
                "listStoreTransactionHistory(mode, shortId)",
                "listStoreTransactionHistory(storeId, ...) on TransactionHistoryApi");
        return getTransactionHistoryApi().listStoreTransactionHistoryAsync(
                storeId,
                mode,
                shortId,
                from,
                to,
                status,
                type,
                search,
                email,
                id,
                metadata,
                cardExp,
                cardLastFour,
                cardholder,
                cardBrand,
                brand,
                brands,
                currency,
                serviceProvider,
                serviceProviders,
                gatewayTransactionId,
                bankTransferPaymentStatuses,
                bankTransferLatestDepositDateFrom,
                bankTransferLatestDepositDateTo,
                limit,
                cursor,
                cursorDirection);
    }

    /**
     * Creates a customer id for the store without being given a store id.
     *
     * <p>Reads the store from the configured app token and then behaves exactly
     * like {@code getStoresApi().createCustomerId}.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id.
     * @throws ApiException Represents error response from the server.
     * @throws IOException Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<CreateCustomerIdResponse> createCustomerId(
            final CreateCustomerIdRequest body)
            throws ApiException, IOException {
        final UUID storeId = requireStore(
                "createCustomerId(body)",
                "createCustomerId(storeId, ...) on StoresApi");
        return getStoresApi().createCustomerId(storeId, body);
    }

    /**
     * Creates a customer id for the store without being given a store id. Asynchronous variant.
     *
     * @return The controller's response, untouched.
     * @throws IllegalStateException When the token carries no store id. Thrown
     *         synchronously, before anything is scheduled.
     */
    public CompletableFuture<ApiResponse<CreateCustomerIdResponse>> createCustomerIdAsync(
            final CreateCustomerIdRequest body) {
        final UUID storeId = requireStore(
                "createCustomerId(body)",
                "createCustomerId(storeId, ...) on StoresApi");
        return getStoresApi().createCustomerIdAsync(storeId, body);
    }

}
