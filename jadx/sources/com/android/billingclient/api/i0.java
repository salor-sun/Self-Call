package com.android.billingclient.api;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractBinderC2161b;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.Z0;
import p327x3.InterfaceC3105j;

/* JADX INFO: loaded from: classes.dex */
final class i0 extends AbstractBinderC2161b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC3105j f28224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Z f28225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f28226d;

    i0(InterfaceC3105j interfaceC3105j, Z z10, int i10) {
        interfaceC3105j.getClass();
        this.f28224b = interfaceC3105j;
        this.f28225c = z10;
        this.f28226d = i10;
    }

    private final void o2(C1995e c1995e) {
        InterfaceC3105j interfaceC3105j = this.f28224b;
        if (interfaceC3105j != null) {
            interfaceC3105j.a(c1995e, null);
        } else {
            b0.a(B3.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, c1995e, this.f28225c, c0.GET_BILLING_CONFIG.f(), this.f28226d);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2167c
    public final void v1(Bundle bundle) {
        if (bundle == null) {
            Z z10 = this.f28225c;
            B3 b10 = B3.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
            C1995e c1995e = a0.f28053h;
            b0.a(b10, c1995e, z10, c0.GET_BILLING_CONFIG.f(), this.f28226d);
            o2(c1995e);
            return;
        }
        C1995e c1995eA = e0.a(bundle, "GetBillingConfigDelegateToBackendCallback", c0.GET_BILLING_CONFIG.f(), this.f28225c, this.f28226d);
        if (c1995eA.c() != 0) {
            o2(c1995eA);
            return;
        }
        try {
            byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray == null) {
                throw new IllegalArgumentException("Response data is null");
            }
            this.f28224b.a(c1995eA, C1993c.a(Z0.D(byteArray).E()));
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.Q.n("GetBillingConfigDelegateToBackendCallback", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
            Z z11 = this.f28225c;
            B3 b11 = B3.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA;
            C1995e c1995e2 = a0.f28053h;
            b0.b(b11, c1995e2, z11, c0.GET_BILLING_CONFIG.f(), this.f28226d, Y.a(e10));
            o2(c1995e2);
        }
    }
}
