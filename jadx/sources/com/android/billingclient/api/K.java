package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractBinderC2185f;
import com.google.android.gms.internal.play_billing.B3;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class K extends AbstractBinderC2185f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final I f27966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Boolean f27967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f27968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1992b f27969e;

    /* synthetic */ K(C1992b c1992b, I i10, Boolean bool, int i11, p327x3.H h10) {
        Objects.requireNonNull(c1992b);
        this.f27969e = c1992b;
        this.f27966b = i10;
        this.f27967c = bool;
        this.f27968d = i11;
    }

    private final void o2(I i10, C1995e c1995e, B3 b10, boolean z10, String str, int i11) {
        this.f27969e.t0(0);
        i10.i(c1995e, b10, str, z10, i11);
        i10.k(c1995e);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2191g
    public final void B(Bundle bundle) {
        if (bundle == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Response bundle is null.");
            o2(this.f27966b, a0.f28053h, B3.NULL_BUNDLE_RETURNED_BY_PHONESKY, this.f27967c.booleanValue(), null, this.f27968d);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Response bundle doesn't contain a response code");
            o2(this.f27966b, a0.f28053h, B3.RESPONSE_CODE_NOT_SET_IN_BUNDLE, this.f27967c.booleanValue(), null, this.f27968d);
            return;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            o2(this.f27966b, a0.a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", "")), B3.NON_OK_CODE_RETURNED_BY_PHONESKY, this.f27967c.booleanValue(), "Response code from Phonesky: " + bundle.getInt("RESPONSE_CODE"), this.f27968d);
            return;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Billing API version not found in response bundle.");
            o2(this.f27966b, a0.f28053h, B3.BILLING_API_VERSION_NOT_SET_IN_BUNDLE, this.f27967c.booleanValue(), null, this.f27968d);
            return;
        }
        int i10 = bundle.getInt("BILLING_API_VERSION_KEY");
        C1992b c1992b = this.f27969e;
        C1992b.W(c1992b, i10);
        c1992b.f28097l = i10 >= 5;
        c1992b.f28096k = i10 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                f0.g(bundle2.getBoolean("DELEGATION_API_ENABLED_KEY"));
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString()), th);
            }
            try {
                f0.f(bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th2) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th2);
            }
            try {
                f0.d(bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th3) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th3);
            }
            try {
                f0.e(bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"));
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString()), th4);
            }
            try {
                f0.h(bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK"));
            } catch (Throwable th5) {
                com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString()), th5);
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            com.google.android.gms.internal.play_billing.W w10 = new com.google.android.gms.internal.play_billing.W();
            for (p327x3.Y y10 : p327x3.Y.values()) {
                if (bundle3.getBoolean(y10.name(), false)) {
                    w10.b(y10);
                }
            }
            C1992b c1992b2 = this.f27969e;
            c1992b2.f28081J = w10.c();
            if (c1992b2.f28091f != null) {
                c1992b2.f28091f.i(c1992b2.f28081J);
            }
        }
        C1992b c1992b3 = this.f27969e;
        if (c1992b3.f28098m < 3) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "In-app billing API version 3 is not supported on this device.");
            o2(this.f27966b, a0.f28047b, B3.ONE_TIME_PRODUCT_NOT_SUPPORTED, this.f27967c.booleanValue(), null, this.f27968d);
            return;
        }
        I i11 = this.f27966b;
        Boolean bool = this.f27967c;
        int i12 = this.f27968d;
        boolean zBooleanValue = bool.booleanValue();
        C1992b.Y(c1992b3, 0);
        synchronized (c1992b3.f28086a) {
            try {
                if (c1992b3.f28087b == 3) {
                    return;
                }
                i11.j(zBooleanValue, i12);
                i11.k(a0.f28054i);
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }
}
