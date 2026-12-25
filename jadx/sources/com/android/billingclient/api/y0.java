package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
import p327x3.InterfaceC3113s;

/* JADX INFO: loaded from: classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p327x3.C f28291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p327x3.E f28292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC3113s f28293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Z f28294e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f28297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.X f28298i = com.google.android.gms.internal.play_billing.X.s();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x0 f28295f = new x0(this, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x0 f28296g = new x0(this, false);

    y0(Context context, p327x3.C c10, p327x3.Q q10, p327x3.E e10, InterfaceC3113s interfaceC3113s, Z z10) {
        this.f28290a = context;
        this.f28291b = c10;
        this.f28292c = e10;
        this.f28293d = interfaceC3113s;
        this.f28294e = z10;
    }

    final p327x3.C d() {
        return this.f28291b;
    }

    final void g() {
        x0 x0Var = this.f28295f;
        Context context = this.f28290a;
        x0Var.c(context);
        this.f28296g.c(context);
    }

    final void h(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f28297h = z10;
        x0 x0Var = this.f28296g;
        Context context = this.f28290a;
        x0Var.a(context, intentFilter2);
        if (this.f28297h) {
            this.f28295f.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f28295f.a(context, intentFilter);
        }
    }

    final void i(com.google.android.gms.internal.play_billing.X x10) {
        this.f28298i = x10;
    }
}
