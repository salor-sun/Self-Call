package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.B3;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class C implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p327x3.B f27947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f27948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f27949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1992b f27950d;

    C(C1992b c1992b, p327x3.B b10, String str, boolean z10) {
        this.f27947a = b10;
        this.f27948b = str;
        this.f27949c = z10;
        Objects.requireNonNull(c1992b);
        this.f27950d = c1992b;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C1992b c1992b = this.f27950d;
        if (!c1992b.y0(f0.b())) {
            B3 b10 = B3.SERVICE_CONNECTION_NOT_READY;
            C1995e c1995e = a0.f28055j;
            c1992b.h0(b10, 9, c1995e);
            this.f27947a.a(c1995e, com.google.android.gms.internal.play_billing.S.s());
            return null;
        }
        String str = this.f27948b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Please provide a valid product type.");
            B3 b11 = B3.EMPTY_PRODUCT_TYPE;
            C1995e c1995e2 = a0.f28050e;
            c1992b.h0(b11, 9, c1995e2);
            this.f27947a.a(c1995e2, com.google.android.gms.internal.play_billing.S.s());
            return null;
        }
        p327x3.U uG0 = c1992b.g0(str, this.f27949c, 9);
        if (uG0.b() != null) {
            this.f27947a.a(uG0.a(), uG0.b());
            return null;
        }
        this.f27947a.a(uG0.a(), com.google.android.gms.internal.play_billing.S.s());
        return null;
    }
}
