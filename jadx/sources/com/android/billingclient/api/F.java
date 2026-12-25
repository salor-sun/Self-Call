package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.B4;
import java.util.Objects;
import p327x3.InterfaceC3104i;

/* JADX INFO: loaded from: classes.dex */
final class F implements InterfaceC3104i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ B4 f27954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1992b f27955b;

    F(C1992b c1992b, B4 b10) {
        this.f27954a = b10;
        Objects.requireNonNull(c1992b);
        this.f27955b = c1992b;
    }

    @Override // p327x3.InterfaceC3104i
    public final void a(final C1995e c1995e) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection finished with result: " + c1995e.c());
        try {
            this.f27954a.b(c1995e);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception setting completer.", th);
        }
        C1992b c1992b = this.f27955b;
        if (c1992b.f28082K != null) {
            c1992b.a0(new Runnable() { // from class: com.android.billingclient.api.E
                @Override // java.lang.Runnable
                public final void run() {
                    F f10 = this.f27952q;
                    try {
                        f10.f27955b.f28082K.a(c1995e);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }

    @Override // p327x3.InterfaceC3104i
    public final void b() {
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection attempt failed.");
        try {
            this.f27954a.b(a0.f28055j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception setting completer.", th);
        }
        C1992b c1992b = this.f27955b;
        if (c1992b.f28082K != null) {
            c1992b.a0(new Runnable() { // from class: com.android.billingclient.api.D
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f27951q.f27955b.f28082K.b();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }
}
