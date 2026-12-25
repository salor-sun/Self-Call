package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractBinderC2173d;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.I3;
import org.json.JSONException;
import p327x3.InterfaceC3105j;

/* JADX INFO: loaded from: classes.dex */
final class J extends AbstractBinderC2173d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC3105j f27963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Z f27964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f27965d;

    /* synthetic */ J(InterfaceC3105j interfaceC3105j, Z z10, int i10, p327x3.H h10) {
        this.f27963b = interfaceC3105j;
        this.f27964c = z10;
        this.f27965d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2179e
    public final void B(Bundle bundle) {
        if (bundle == null) {
            Z z10 = this.f27964c;
            B3 b10 = B3.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            C1995e c1995e = a0.f28053h;
            int i10 = Y.f28021a;
            z10.l(Y.b(b10, 13, c1995e, null, I3.BROADCAST_ACTION_UNSPECIFIED), this.f27965d);
            this.f27963b.a(c1995e, null);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.Q.b(bundle, "BillingClient");
        String strI = com.google.android.gms.internal.play_billing.Q.i(bundle, "BillingClient");
        C1995e.a aVarD = C1995e.d();
        aVarD.d(iB);
        aVarD.b(strI);
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", AbstractC2004n.a(iB, "getBillingConfig() failed. Response code: "));
            C1995e c1995eA = aVarD.a();
            Z z11 = this.f27964c;
            B3 b11 = B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = Y.f28021a;
            z11.l(Y.b(b11, 13, c1995eA, null, I3.BROADCAST_ACTION_UNSPECIFIED), this.f27965d);
            this.f27963b.a(c1995eA, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            aVarD.d(6);
            C1995e c1995eA2 = aVarD.a();
            Z z12 = this.f27964c;
            B3 b12 = B3.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i12 = Y.f28021a;
            z12.l(Y.b(b12, 13, c1995eA2, null, I3.BROADCAST_ACTION_UNSPECIFIED), this.f27965d);
            this.f27963b.a(c1995eA2, null);
            return;
        }
        try {
            this.f27963b.a(aVarD.a(), new C1993c(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
            Z z13 = this.f27964c;
            B3 b13 = B3.ERROR_DECODING_BILLING_CONFIG_DATA;
            C1995e c1995e2 = a0.f28053h;
            int i13 = Y.f28021a;
            z13.l(Y.b(b13, 13, c1995e2, null, I3.BROADCAST_ACTION_UNSPECIFIED), this.f27965d);
            this.f27963b.a(c1995e2, null);
        }
    }
}
