package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C2190f4;

/* JADX INFO: loaded from: classes.dex */
final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W6.f f28169b;

    h0(Context context) {
        try {
            Y6.t.f(context);
            this.f28169b = Y6.t.c().g(com.google.android.datatransport.cct.a.f31258g).a("PLAY_BILLING_LIBRARY", C2190f4.class, W6.b.b("proto"), new W6.e() { // from class: x3.P
                @Override // W6.e
                public final Object apply(Object obj) {
                    return ((C2190f4) obj).a();
                }
            });
        } catch (Throwable unused) {
            this.f28168a = true;
        }
    }

    public final void a(C2190f4 c2190f4) {
        if (this.f28168a) {
            com.google.android.gms.internal.play_billing.Q.m("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f28169b.a(W6.c.d(c2190f4));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.Q.m("BillingLogger", "logging failed.");
        }
    }
}
