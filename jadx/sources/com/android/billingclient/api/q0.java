package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class q0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1995e f28264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28265b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Z f28266c;

    q0(Z z10) {
        this.f28266c = z10;
    }

    final C1995e a() {
        return this.f28264a;
    }

    final void b() {
        this.f28264a = null;
    }

    final boolean c() {
        return this.f28265b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingReceiver", "Null intent!");
            return;
        }
        com.google.android.gms.internal.play_billing.Q.l("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION")) {
            if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
                com.google.android.gms.internal.play_billing.Q.m("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
                return;
            }
            this.f28265b = true;
            Z z10 = this.f28266c;
            if (z10 != null) {
                z10.j(intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!intent.hasExtra("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.Q.m("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
            Z z11 = this.f28266c;
            if (z11 != null) {
                z11.e(null, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        C1995e.a aVarD = C1995e.d();
        aVarD.d(intent.getIntExtra("RESPONSE_CODE", 0));
        aVarD.b(com.google.android.gms.internal.play_billing.E.c(intent.getStringExtra("DEBUG_MESSAGE")));
        C1995e c1995eA = aVarD.a();
        this.f28264a = c1995eA;
        Z z12 = this.f28266c;
        if (z12 != null) {
            z12.e(c1995eA, intent.getLongExtra("billingClientTransactionId", 0L));
        }
    }
}
