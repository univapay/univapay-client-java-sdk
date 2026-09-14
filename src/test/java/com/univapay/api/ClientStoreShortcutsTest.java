/*
 * Custom test (not auto-generated): pins the store-scoped convenience calls on
 * UnivapayClientSdkClient for Refunds, Cancels and Subscriptions -- the
 * shortcuts that read the store id from the configured App Token instead of
 * making the caller pass (and persist) one.
 *
 * client.getCharge(chargeId) was the first of these and has its own file,
 * ClientGetChargeTest, which spells out the contract in prose. This file holds
 * that same contract to the other fifty shortcuts, and is written as one
 * table rather than twenty-six near-identical blocks so that a new shortcut is
 * one row, and so that no shortcut can quietly be given weaker coverage than
 * its neighbours.
 *
 * Two things are guarded, exactly as in ClientGetChargeTest.
 *
 * First the *guard*: when the configured token carries no usable store_id, the
 * call must fail before a request is built. Interpolating a missing id would
 * send /stores/null/... -- a confusing 4xx instead of a clear client-side
 * failure -- so the failure cases assert not just the throw but that no request
 * was ever built.
 *
 * Second the *delegation*: on the happy path the id resolved from the token
 * must reach the request path. This SDK has no mocking framework, so -- as in
 * ClientGetChargeTest -- delegation is observed through the URL the SDK builds,
 * captured before it is sent. Those rows need the mock server and are skipped
 * without one.
 *
 * listSubscriptionCharges is the one shortcut whose endpoint is scoped by both
 * a merchant and a store, so it is the only one that resolves two ids and the
 * only one with a merchant-guard case of its own.
 *
 * The poll* shortcuts deliberately have no async form: their controllers have
 * none either. pollShortcutsHaveNoAsyncForm pins that asymmetry so it reads as
 * a decision rather than an oversight.
 *
 * Everything is synthetic -- no real credential. Note the SDK test harness
 * injects JWT_TOKEN=test-jwt, which is not a JWT at all, so a test resting on
 * an env-built client would silently exercise only the failure path. Hence the
 * locally built clients below.
 *
 * This table mirrors clientStoreShortcuts.test.ts; keep the rows aligned when
 * porting to the remaining SDKs.
 */

package com.univapay.api;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.junit.Assume.assumeNotNull;

import com.univapay.api.authentication.BearerAuthModel;
import com.univapay.api.http.client.HttpCallback;
import com.univapay.api.http.request.HttpRequest;
import com.univapay.api.models.CancelCreateRequest;
import com.univapay.api.models.ChargeCaptureRequest;
import com.univapay.api.models.ChargeUpdateRequest;
import com.univapay.api.models.CustomsDeclarationCreateRequest;
import com.univapay.api.models.CustomsDeclarationPatchRequest;
import com.univapay.api.models.CreateCustomerIdRequest;
import com.univapay.api.models.EnableTokenThreeDsRequest;
import com.univapay.api.models.TransactionTokenUpdateRequest;
import com.univapay.api.models.WebhookCreateRequest;
import com.univapay.api.models.WebhookUpdateRequest;
import com.univapay.api.models.CancelUpdateRequest;
import com.univapay.api.models.RefundCreateRequest;
import com.univapay.api.models.RefundUpdateRequest;
import com.univapay.api.models.SubscriptionPatchPaymentRequest;
import com.univapay.api.models.SubscriptionPatchTokenRequest;
import com.univapay.api.models.SubscriptionSimulationRequest;
import com.univapay.api.models.SubscriptionSuspendRequest;
import com.univapay.api.models.SubscriptionUpdateRequest;
import io.apimatic.coreinterfaces.http.Context;
import io.apimatic.coreinterfaces.http.request.Request;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import org.junit.Test;

public class ClientStoreShortcutsTest {

    private static final String MERCHANT_ID = "11ec8e24-0ecf-2c5a-923c-331b915dc311";
    private static final String STORE_ID = "11ec8e24-b133-6c68-b54d-971717202e9b";
    private static final UUID CHARGE_ID =
            UUID.fromString("11ec8e24-c5f5-6f2e-b9b0-1f4d3c6a9e10");
    private static final UUID REFUND_ID =
            UUID.fromString("11ec8e24-d1a0-7b3f-8c21-2e5f4d7b0a22");
    private static final UUID CANCEL_ID =
            UUID.fromString("11ec8e24-e2b1-8c40-9d32-3f605e8c1b33");
    private static final UUID SUBSCRIPTION_ID =
            UUID.fromString("11ec8e24-f3c2-9d51-ae43-406f1f9d2c44");
    private static final UUID PAYMENT_ID =
            UUID.fromString("11ec8e24-04d3-ae62-bf54-5170209e3d55");
    private static final UUID CUSTOMS_ID =
            UUID.fromString("11ec8e24-15e4-bf73-c065-628131af4e66");
    private static final UUID TOKEN_ID =
            UUID.fromString("11ec8e24-26f5-c084-d176-739242b05f77");
    private static final UUID WEBHOOK_ID =
            UUID.fromString("11ec8e24-3706-d195-e287-84a353c16088");

    /** Captures the URL of every request the SDK builds, before it is sent. */
    private static final class UrlCatcher implements HttpCallback {
        private String url;

        @Override
        public void onBeforeRequest(Request request) {
            this.url = request instanceof HttpRequest
                    ? ((HttpRequest) request).getQueryUrl()
                    : request.getUrl();
        }

        @Override
        public void onAfterResponse(Context context) {
            // Nothing to do here -- the request URL is what this test asserts on.
        }

        String getUrl() {
            return url;
        }
    }

    /** Builds a JWT carrying payloadJson. Header and signature are inert. */
    private static String jwt(String payloadJson) {
        Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();
        String header = encoder.encodeToString(
                "{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(StandardCharsets.UTF_8));
        String payload = encoder.encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));
        return header + "." + payload + ".c2ln";
    }

    private static final String STORE_TOKEN = jwt(
            "{\"merchant_id\":\"" + MERCHANT_ID + "\",\"store_id\":\"" + STORE_ID + "\"}");
    private static final String MERCHANT_TOKEN =
            jwt("{\"merchant_id\":\"" + MERCHANT_ID + "\"}");
    private static final String NON_UUID_STORE_TOKEN = jwt(
            "{\"merchant_id\":\"" + MERCHANT_ID + "\",\"store_id\":\"store-1\"}");
    /** A store scope with no merchant -- only listSubscriptionCharges can notice. */
    private static final String STORE_ONLY_TOKEN =
            jwt("{\"store_id\":\"" + STORE_ID + "\"}");

    private static UnivapayClientSdkClient clientWith(String jwtToken, UrlCatcher catcher) {
        UnivapayClientSdkClient.Builder builder = new UnivapayClientSdkClient.Builder();
        if (jwtToken != null) {
            builder.bearerAuthCredentials(
                    new BearerAuthModel.Builder("not-a-real-secret", jwtToken).build());
        }
        if (catcher != null) {
            builder.httpCallback(catcher);
        }
        String baseUrl = System.getenv("BASE_URL");
        if (baseUrl != null) {
            builder.baseUrl(baseUrl);
        }
        return builder.build();
    }

    /** One shortcut invocation. Bodies are empty: no request body is asserted on. */
    @FunctionalInterface
    private interface Call {
        void run(UnivapayClientSdkClient client) throws Exception;
    }

    /**
     * One row of the table.
     *
     * <p>{@code path} is the fragment the built URL must contain -- it carries
     * the ids the shortcut resolved from the token and the caller never passed.
     * {@code async} is null for the poll* rows, whose controllers expose no
     * asynchronous form.
     */
    private static final class Shortcut {
        private final String label;
        private final String path;
        private final Call sync;
        private final Call async;

        Shortcut(String label, String path, Call sync, Call async) {
            this.label = label;
            this.path = path;
            this.sync = sync;
            this.async = async;
        }
    }

    private static final String STORE_PATH = "/stores/" + STORE_ID;
    private static final String CHARGE_PATH = STORE_PATH + "/charges/" + CHARGE_ID;
    private static final String SUB_PATH = STORE_PATH + "/subscriptions/" + SUBSCRIPTION_ID;
    private static final String TOKEN_PATH = STORE_PATH + "/tokens/" + TOKEN_ID;
    private static final String WEBHOOK_PATH = STORE_PATH + "/webhooks/" + WEBHOOK_ID;

    private static final List<Shortcut> SHORTCUTS = Arrays.asList(
            // -- Refunds --------------------------------------------------------
            new Shortcut("listRefunds", CHARGE_PATH + "/refunds",
                c -> c.listRefunds(CHARGE_ID, null, null, null, null),
                c -> c.listRefundsAsync(CHARGE_ID, null, null, null, null)),
            new Shortcut("createRefund", CHARGE_PATH + "/refunds",
                c -> c.createRefund(CHARGE_ID, new RefundCreateRequest(), null),
                c -> c.createRefundAsync(CHARGE_ID, new RefundCreateRequest(), null)),
            new Shortcut("getRefund", CHARGE_PATH + "/refunds/" + REFUND_ID,
                c -> c.getRefund(CHARGE_ID, REFUND_ID, null),
                c -> c.getRefundAsync(CHARGE_ID, REFUND_ID, null)),
            new Shortcut("updateRefund", CHARGE_PATH + "/refunds/" + REFUND_ID,
                c -> c.updateRefund(CHARGE_ID, REFUND_ID, new RefundUpdateRequest(), null),
                c -> c.updateRefundAsync(
                        CHARGE_ID, REFUND_ID, new RefundUpdateRequest(), null)),
            new Shortcut("pollRefund", CHARGE_PATH + "/refunds/" + REFUND_ID,
                c -> c.pollRefund(CHARGE_ID, REFUND_ID, 1), null),

            // -- Cancels --------------------------------------------------------
            new Shortcut("listCancels", CHARGE_PATH + "/cancels",
                c -> c.listCancels(CHARGE_ID, null, null, null),
                c -> c.listCancelsAsync(CHARGE_ID, null, null, null)),
            new Shortcut("createCancel", CHARGE_PATH + "/cancels",
                c -> c.createCancel(CHARGE_ID, null, new CancelCreateRequest()),
                c -> c.createCancelAsync(CHARGE_ID, null, new CancelCreateRequest())),
            new Shortcut("getCancel", CHARGE_PATH + "/cancels/" + CANCEL_ID,
                c -> c.getCancel(CHARGE_ID, CANCEL_ID, null),
                c -> c.getCancelAsync(CHARGE_ID, CANCEL_ID, null)),
            new Shortcut("updateCancel", CHARGE_PATH + "/cancels/" + CANCEL_ID,
                c -> c.updateCancel(CHARGE_ID, CANCEL_ID, new CancelUpdateRequest(), null),
                c -> c.updateCancelAsync(
                        CHARGE_ID, CANCEL_ID, new CancelUpdateRequest(), null)),
            new Shortcut("pollCancel", CHARGE_PATH + "/cancels/" + CANCEL_ID,
                c -> c.pollCancel(CHARGE_ID, CANCEL_ID, 1), null),

            // -- Subscriptions --------------------------------------------------
            new Shortcut("listStoreSubscriptions", STORE_PATH + "/subscriptions",
                c -> c.listStoreSubscriptions(null, null, null, null, null, null),
                c -> c.listStoreSubscriptionsAsync(null, null, null, null, null, null)),
            new Shortcut("simulateStoreSubscriptionPlan",
                STORE_PATH + "/subscriptions/simulate_plan",
                c -> c.simulateStoreSubscriptionPlan(
                        null, new SubscriptionSimulationRequest()),
                c -> c.simulateStoreSubscriptionPlanAsync(
                        null, new SubscriptionSimulationRequest())),
            new Shortcut("getSubscription", SUB_PATH,
                c -> c.getSubscription(SUBSCRIPTION_ID, null),
                c -> c.getSubscriptionAsync(SUBSCRIPTION_ID, null)),
            new Shortcut("updateSubscription", SUB_PATH,
                c -> c.updateSubscription(
                        SUBSCRIPTION_ID, null, new SubscriptionUpdateRequest()),
                c -> c.updateSubscriptionAsync(
                        SUBSCRIPTION_ID, null, new SubscriptionUpdateRequest())),
            new Shortcut("cancelSubscription", SUB_PATH,
                c -> c.cancelSubscription(SUBSCRIPTION_ID),
                c -> c.cancelSubscriptionAsync(SUBSCRIPTION_ID)),
            new Shortcut("listSubscriptionPayments", SUB_PATH + "/payments",
                c -> c.listSubscriptionPayments(SUBSCRIPTION_ID, null, null, null),
                c -> c.listSubscriptionPaymentsAsync(SUBSCRIPTION_ID, null, null, null)),
            new Shortcut("getSubscriptionPayment", SUB_PATH + "/payments/" + PAYMENT_ID,
                c -> c.getSubscriptionPayment(SUBSCRIPTION_ID, PAYMENT_ID),
                c -> c.getSubscriptionPaymentAsync(SUBSCRIPTION_ID, PAYMENT_ID)),
            new Shortcut("updateSubscriptionPayment", SUB_PATH + "/payments/" + PAYMENT_ID,
                c -> c.updateSubscriptionPayment(SUBSCRIPTION_ID, PAYMENT_ID,
                        new SubscriptionPatchPaymentRequest(), null),
                c -> c.updateSubscriptionPaymentAsync(SUBSCRIPTION_ID, PAYMENT_ID,
                        new SubscriptionPatchPaymentRequest(), null)),
            new Shortcut("getSubscriptionLatestCharge", SUB_PATH + "/charges/latest",
                c -> c.getSubscriptionLatestCharge(SUBSCRIPTION_ID),
                c -> c.getSubscriptionLatestChargeAsync(SUBSCRIPTION_ID)),
            // The only endpoint scoped by merchant *and* store, so the only row
            // whose expected path starts with a merchant id.
            new Shortcut("listSubscriptionCharges",
                "/merchants/" + MERCHANT_ID + STORE_PATH
                        + "/subscriptions/" + SUBSCRIPTION_ID + "/charges",
                c -> c.listSubscriptionCharges(SUBSCRIPTION_ID, null, null, null),
                c -> c.listSubscriptionChargesAsync(SUBSCRIPTION_ID, null, null, null)),
            new Shortcut("listChargesForSubscriptionPayment",
                SUB_PATH + "/payments/" + PAYMENT_ID + "/charges",
                c -> c.listChargesForSubscriptionPayment(
                        SUBSCRIPTION_ID, PAYMENT_ID, null, null, null),
                c -> c.listChargesForSubscriptionPaymentAsync(
                        SUBSCRIPTION_ID, PAYMENT_ID, null, null, null)),
            new Shortcut("suspendSubscription", SUB_PATH + "/suspend",
                c -> c.suspendSubscription(
                        SUBSCRIPTION_ID, null, new SubscriptionSuspendRequest()),
                c -> c.suspendSubscriptionAsync(
                        SUBSCRIPTION_ID, null, new SubscriptionSuspendRequest())),
            new Shortcut("unsuspendSubscription", SUB_PATH + "/unsuspend",
                c -> c.unsuspendSubscription(SUBSCRIPTION_ID, null),
                c -> c.unsuspendSubscriptionAsync(SUBSCRIPTION_ID, null)),
            new Shortcut("updateSubscriptionToken", SUB_PATH + "/token",
                c -> c.updateSubscriptionToken(
                        SUBSCRIPTION_ID, new SubscriptionPatchTokenRequest(), null),
                c -> c.updateSubscriptionTokenAsync(
                        SUBSCRIPTION_ID, new SubscriptionPatchTokenRequest(), null)),
            new Shortcut("pollSubscription", SUB_PATH,
                c -> c.pollSubscription(SUBSCRIPTION_ID, 1), null),

            // -- Charges --------------------------------------------------------
            // Charges are otherwise out of scope here -- getCharge already had
            // its shortcut -- but leaving pollCharge as the one poll helper
            // without one would be a gap callers would trip over.
            // -- Charges (remaining store-scoped operations) --------------------
            new Shortcut("listStoreCharges", STORE_PATH + "/charges",
                c -> c.listStoreCharges(null, null, null, null, null, null, null,
                        null, null, null, null, null, null, null, null, null, null),
                c -> c.listStoreChargesAsync(null, null, null, null, null, null, null,
                        null, null, null, null, null, null, null, null, null, null)),
            new Shortcut("updateCharge", CHARGE_PATH,
                c -> c.updateCharge(CHARGE_ID, null, new ChargeUpdateRequest()),
                c -> c.updateChargeAsync(CHARGE_ID, null, new ChargeUpdateRequest())),
            new Shortcut("captureCharge", CHARGE_PATH + "/capture",
                c -> c.captureCharge(CHARGE_ID, null, new ChargeCaptureRequest()),
                c -> c.captureChargeAsync(CHARGE_ID, null, new ChargeCaptureRequest())),
            new Shortcut("getChargeIssuerToken", CHARGE_PATH + "/issuer_token",
                c -> c.getChargeIssuerToken(CHARGE_ID),
                c -> c.getChargeIssuerTokenAsync(CHARGE_ID)),
            new Shortcut("getChargeThreeDsIssuerToken",
                CHARGE_PATH + "/three_ds/issuer_token",
                c -> c.getChargeThreeDsIssuerToken(CHARGE_ID),
                c -> c.getChargeThreeDsIssuerTokenAsync(CHARGE_ID)),
            new Shortcut("listBankTransferLedgers",
                CHARGE_PATH + "/bank_transfer_ledgers",
                c -> c.listBankTransferLedgers(CHARGE_ID),
                c -> c.listBankTransferLedgersAsync(CHARGE_ID)),
            new Shortcut("createCustomsDeclaration", CHARGE_PATH + "/customs",
                c -> c.createCustomsDeclaration(
                        CHARGE_ID, new CustomsDeclarationCreateRequest(), null),
                c -> c.createCustomsDeclarationAsync(
                        CHARGE_ID, new CustomsDeclarationCreateRequest(), null)),
            new Shortcut("getCustomsDeclaration",
                CHARGE_PATH + "/customs/" + CUSTOMS_ID,
                c -> c.getCustomsDeclaration(CHARGE_ID, CUSTOMS_ID, null),
                c -> c.getCustomsDeclarationAsync(CHARGE_ID, CUSTOMS_ID, null)),
            new Shortcut("patchCustomsDeclaration",
                CHARGE_PATH + "/customs/" + CUSTOMS_ID,
                c -> c.patchCustomsDeclaration(CHARGE_ID, CUSTOMS_ID,
                        new CustomsDeclarationPatchRequest(), null),
                c -> c.patchCustomsDeclarationAsync(CHARGE_ID, CUSTOMS_ID,
                        new CustomsDeclarationPatchRequest(), null)),

            new Shortcut("listStoreTransactionTokens", STORE_PATH + "/tokens",
                c -> c.listStoreTransactionTokens(null, null, null, null, null, null, null, null),
                c -> c.listStoreTransactionTokensAsync(null, null, null, null, null, null, null, null)),
            new Shortcut("getTransactionToken", TOKEN_PATH,
                c -> c.getTransactionToken(TOKEN_ID, null),
                c -> c.getTransactionTokenAsync(TOKEN_ID, null)),
            new Shortcut("updateTransactionToken", TOKEN_PATH,
                c -> c.updateTransactionToken(TOKEN_ID, null, new TransactionTokenUpdateRequest()),
                c -> c.updateTransactionTokenAsync(TOKEN_ID, null, new TransactionTokenUpdateRequest())),
            new Shortcut("deleteTransactionToken", TOKEN_PATH,
                c -> c.deleteTransactionToken(TOKEN_ID),
                c -> c.deleteTransactionTokenAsync(TOKEN_ID)),
            new Shortcut("enableTokenThreeDs", TOKEN_PATH + "/three_ds",
                c -> c.enableTokenThreeDs(TOKEN_ID, null, new EnableTokenThreeDsRequest()),
                c -> c.enableTokenThreeDsAsync(TOKEN_ID, null, new EnableTokenThreeDsRequest())),
            new Shortcut("disableTokenThreeDs", TOKEN_PATH + "/three_ds",
                c -> c.disableTokenThreeDs(TOKEN_ID),
                c -> c.disableTokenThreeDsAsync(TOKEN_ID)),
            new Shortcut("getTokenThreeDsIssuerToken", TOKEN_PATH + "/three_ds/issuer_token",
                c -> c.getTokenThreeDsIssuerToken(TOKEN_ID),
                c -> c.getTokenThreeDsIssuerTokenAsync(TOKEN_ID)),
            new Shortcut("listWebhooks", STORE_PATH + "/webhooks",
                c -> c.listWebhooks(null, null, null, null),
                c -> c.listWebhooksAsync(null, null, null, null)),
            new Shortcut("createWebhook", STORE_PATH + "/webhooks",
                c -> c.createWebhook(new WebhookCreateRequest(), null),
                c -> c.createWebhookAsync(new WebhookCreateRequest(), null)),
            new Shortcut("getWebhook", WEBHOOK_PATH,
                c -> c.getWebhook(WEBHOOK_ID),
                c -> c.getWebhookAsync(WEBHOOK_ID)),
            new Shortcut("updateWebhook", WEBHOOK_PATH,
                c -> c.updateWebhook(WEBHOOK_ID, new WebhookUpdateRequest(), null),
                c -> c.updateWebhookAsync(WEBHOOK_ID, new WebhookUpdateRequest(), null)),
            new Shortcut("deleteWebhook", WEBHOOK_PATH,
                c -> c.deleteWebhook(WEBHOOK_ID),
                c -> c.deleteWebhookAsync(WEBHOOK_ID)),
            new Shortcut("listWebhookEvents", WEBHOOK_PATH + "/events",
                c -> c.listWebhookEvents(WEBHOOK_ID, null, null, null),
                c -> c.listWebhookEventsAsync(WEBHOOK_ID, null, null, null)),
            new Shortcut("listStoreTransactionHistory", STORE_PATH + "/transaction_history",
                c -> c.listStoreTransactionHistory(null, null, null, null, null, null, null, null, WEBHOOK_ID, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null),
                c -> c.listStoreTransactionHistoryAsync(null, null, null, null, null, null, null, null, WEBHOOK_ID, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null)),
            new Shortcut("createCustomerId", STORE_PATH + "/create_customer_id",
                c -> c.createCustomerId(new CreateCustomerIdRequest()),
                c -> c.createCustomerIdAsync(new CreateCustomerIdRequest())),
            new Shortcut("pollCharge", CHARGE_PATH,
                c -> c.pollCharge(CHARGE_ID, 1), null));

    @Test
    public void coversEveryShortcutExactlyOnce() {
        // A duplicated row would silently halve another shortcut's coverage.
        List<String> labels = new ArrayList<>();
        for (Shortcut shortcut : SHORTCUTS) {
            assertFalse("duplicated row: " + shortcut.label, labels.contains(shortcut.label));
            labels.add(shortcut.label);
        }
        assertTrue("table looks truncated", labels.size() >= 50);
    }

    // -- Delegation. These build a real request, so they need the mock server. --

    @Test
    public void delegatesWithTheIdsFromTheToken() {
        assumeNotNull(System.getenv("BASE_URL"));

        for (Shortcut shortcut : SHORTCUTS) {
            UrlCatcher catcher = new UrlCatcher();
            UnivapayClientSdkClient client = clientWith(STORE_TOKEN, catcher);

            // The response is irrelevant here: onBeforeRequest has already
            // captured the URL by the time the mock server answers, so a 4xx on
            // an empty body cannot mask what this asserts.
            ignoringResponse(shortcut.sync, client);

            assertNotNull(shortcut.label + " built no request", catcher.getUrl());
            assertTrue(
                    shortcut.label + " built " + catcher.getUrl()
                            + ", expected it to contain " + shortcut.path,
                    catcher.getUrl().contains(shortcut.path));
        }
    }

    @Test
    public void asyncFormsAlsoDelegateWithTheIdsFromTheToken() {
        assumeNotNull(System.getenv("BASE_URL"));

        for (Shortcut shortcut : SHORTCUTS) {
            if (shortcut.async == null) {
                continue;
            }
            UrlCatcher catcher = new UrlCatcher();
            UnivapayClientSdkClient client = clientWith(STORE_TOKEN, catcher);

            ignoringResponse(shortcut.async, client);

            assertNotNull(shortcut.label + "Async built no request", catcher.getUrl());
            assertTrue(
                    shortcut.label + "Async built " + catcher.getUrl(),
                    catcher.getUrl().contains(shortcut.path));
        }
    }

    // -- The guard. No request is built, so no mock server is needed. ----------

    @Test
    public void rejectsATokenWithNoUsableStore() {
        // Both tokens carry a merchant, so every shortcut -- including the
        // two-guard one -- reaches the *store* guard.
        for (String token : Arrays.asList(MERCHANT_TOKEN, NON_UUID_STORE_TOKEN)) {
            for (Shortcut shortcut : SHORTCUTS) {
                UrlCatcher catcher = new UrlCatcher();
                UnivapayClientSdkClient client = clientWith(token, catcher);

                String message = expectIllegalState(shortcut.label, shortcut.sync, client);

                assertTrue(shortcut.label + ": " + message,
                        message.contains("store-level App Token"));
                // The guard builds every message from the caller's own
                // signature, so a shortcut that forgot to identify itself would
                // leave the user guessing which of twenty-six calls failed.
                assertTrue(shortcut.label + " did not name itself: " + message,
                        message.contains(shortcut.label));
                assertTrue(shortcut.label + " did not name the explicit call: " + message,
                        message.contains("with an explicit store id"));
                // The guard runs before the controller is even reached, so a
                // missing id can never be interpolated into /stores/null/... .
                assertNull(shortcut.label + " built a request anyway", catcher.getUrl());
            }
        }
    }

    @Test
    public void rejectsATokenWithNoUsableIdsAtAll() {
        // No merchant either. listSubscriptionCharges checks the merchant
        // first, so for that one row this surfaces the merchant message rather
        // than the store one -- both are correct, and both must still fail
        // before a request is built.
        for (String token : Arrays.asList("not.a-jwt", null)) {
            for (Shortcut shortcut : SHORTCUTS) {
                UrlCatcher catcher = new UrlCatcher();
                UnivapayClientSdkClient client = clientWith(token, catcher);

                String message = expectIllegalState(shortcut.label, shortcut.sync, client);

                assertTrue(shortcut.label + ": " + message, message.contains("App Token"));
                assertNull(shortcut.label + " built a request anyway", catcher.getUrl());
            }
        }
    }

    @Test
    public void asyncFormsThrowSynchronously() {
        for (Shortcut shortcut : SHORTCUTS) {
            if (shortcut.async == null) {
                continue;
            }
            UrlCatcher catcher = new UrlCatcher();
            UnivapayClientSdkClient client = clientWith(MERCHANT_TOKEN, catcher);

            // Thrown before anything is scheduled, not delivered through the
            // returned future -- so a caller that never inspects the future
            // still cannot silently proceed.
            String message = expectIllegalState(shortcut.label, shortcut.async, client);

            assertTrue(shortcut.label + "Async: " + message,
                    message.contains("store-level App Token"));
            assertNull(shortcut.label + "Async built a request anyway", catcher.getUrl());
        }
    }

    @Test
    public void neverPutsTheCredentialInTheMessage() {
        for (Shortcut shortcut : SHORTCUTS) {
            UnivapayClientSdkClient client = clientWith(MERCHANT_TOKEN, null);

            String message = expectIllegalState(shortcut.label, shortcut.sync, client);

            // The credential and its claims must never reach an error message or
            // a log -- checked on every shortcut, not a sampled one, because
            // each is a separate call site that could have composed its own.
            assertFalse(shortcut.label + " leaked the token", message.contains(MERCHANT_TOKEN));
            assertFalse(shortcut.label + " leaked the merchant id",
                    message.contains(MERCHANT_ID));
            assertFalse(shortcut.label + " leaked the store id", message.contains(STORE_ID));
        }
    }

    // -- The one shortcut scoped by merchant and store ------------------------

    @Test
    public void listSubscriptionChargesRejectsATokenWithNoMerchant() {
        UrlCatcher catcher = new UrlCatcher();
        UnivapayClientSdkClient client = clientWith(STORE_ONLY_TOKEN, catcher);

        String message = expectIllegalState("listSubscriptionCharges",
                c -> c.listSubscriptionCharges(SUBSCRIPTION_ID, null, null, null), client);

        assertTrue(message, message.contains("merchant"));
        assertNull("built a request without a merchant id", catcher.getUrl());
        assertFalse(message.contains(STORE_ONLY_TOKEN));
        assertFalse(message.contains(MERCHANT_ID));
        assertFalse(message.contains(STORE_ID));
    }

    @Test
    public void listSubscriptionChargesAsyncRejectsATokenWithNoMerchant() {
        UnivapayClientSdkClient client = clientWith(STORE_ONLY_TOKEN, null);

        String message = expectIllegalState("listSubscriptionChargesAsync",
                c -> c.listSubscriptionChargesAsync(SUBSCRIPTION_ID, null, null, null),
                client);

        assertTrue(message, message.contains("merchant"));
    }

    // -- The deliberate asymmetry ---------------------------------------------

    @Test
    public void pollShortcutsHaveNoAsyncForm() {
        // The controllers expose the poll helpers as blocking-only, so the
        // shortcuts match them. Pinned here so the absence reads as a decision
        // rather than an oversight.
        for (String name : Arrays.asList(
                "pollChargeAsync", "pollRefundAsync",
                "pollCancelAsync", "pollSubscriptionAsync")) {
            for (Method method : UnivapayClientSdkClient.class.getMethods()) {
                assertFalse("unexpected " + name, method.getName().equals(name));
            }
        }
    }

    // -- Helpers ---------------------------------------------------------------

    /** Runs a call for its request URL alone, discarding whatever the server says. */
    private static void ignoringResponse(Call call, UnivapayClientSdkClient client) {
        try {
            call.run(client);
        } catch (Exception ignored) {
            // An error response is fine: the URL was captured before sending.
        }
    }

    /** Asserts the call fails the guard, and returns the message it failed with. */
    private static String expectIllegalState(
            String label, Call call, UnivapayClientSdkClient client) {
        try {
            call.run(client);
        } catch (IllegalStateException expected) {
            return expected.getMessage();
        } catch (Exception unexpected) {
            fail(label + " threw " + unexpected.getClass().getName()
                    + " instead of IllegalStateException: " + unexpected.getMessage());
        }
        fail(label + " did not throw");
        return null;
    }
}
