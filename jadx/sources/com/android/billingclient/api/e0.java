package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.C2193g1;

/* JADX INFO: loaded from: classes.dex */
abstract class e0 {
    public static C1995e a(Bundle bundle, String str, int i10, Z z10, int i11) {
        if (!bundle.containsKey("BILLING_RESULT")) {
            com.google.android.gms.internal.play_billing.Q.m(str, "delegateToBackendAsync does not contain a billing result in the response");
            B3 b10 = B3.MISSING_BILLING_RESULT_IN_DELEGATE_TO_BACKEND_RESPONSE;
            C1995e c1995e = a0.f28053h;
            b0.a(b10, c1995e, z10, i10, i11);
            return c1995e;
        }
        try {
            byte[] byteArray = bundle.getByteArray("BILLING_RESULT");
            if (byteArray == null) {
                throw new Exception("Billing result is null");
            }
            C2193g1 c2193g1E = C2193g1.E(byteArray);
            C1995e.a aVarD = C1995e.d();
            aVarD.d(c2193g1E.C());
            aVarD.b(c2193g1E.F());
            C1995e c1995eA = aVarD.a();
            if (c1995eA.c() != 0) {
                b0.a(B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY, c1995eA, z10, i10, i11);
                return c1995eA;
            }
            if (bundle.containsKey("RESPONSE_DATA")) {
                return c1995eA;
            }
            com.google.android.gms.internal.play_billing.Q.m(str, "delegateToBackendAsync returned a bundle with neither an error nor response data");
            B3 b11 = B3.MISSING_RESPONSE_DATA_IN_DELEGATE_TO_BACKEND_RESPONSE;
            C1995e c1995e2 = a0.f28053h;
            b0.a(b11, c1995e2, z10, i10, i11);
            return c1995e2;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.Q.n(str, "Failed parsing BillingResult.", e10);
            B3 b12 = B3.ERROR_DECODING_DELEGATE_TO_BACKEND_BILLING_RESULT;
            C1995e c1995e3 = a0.f28053h;
            b0.b(b12, c1995e3, z10, i10, i11, Y.a(e10));
            return c1995e3;
        }
    }
}
