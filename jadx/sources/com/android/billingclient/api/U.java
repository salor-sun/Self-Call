package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.H0;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class U implements H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p073f1.a f28010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f28011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ X f28012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f28013d;

    U(X x10, int i10, p073f1.a aVar, Runnable runnable) {
        this.f28013d = i10;
        this.f28010a = aVar;
        this.f28011b = runnable;
        Objects.requireNonNull(x10);
        this.f28012c = x10;
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        X x10 = this.f28012c;
        if (!X.n1(iIntValue)) {
            this.f28011b.run();
        } else {
            this.f28010a.accept(x10.o1(this.f28013d, num.intValue()));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.H0
    public final void b(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f28012c.q1(B3.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, a0.f28040F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f28012c.q1(B3.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, a0.f28040F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f28011b.run();
    }
}
