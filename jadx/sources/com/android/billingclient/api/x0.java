package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.B3;
import com.google.android.gms.internal.play_billing.C2266u3;
import com.google.android.gms.internal.play_billing.I3;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
final class x0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y0 f28286c;

    x0(y0 y0Var, boolean z10) {
        Objects.requireNonNull(y0Var);
        this.f28286c = y0Var;
        this.f28285b = z10;
    }

    private final void d(Bundle bundle, C1995e c1995e, int i10, I3 i11, long j10, boolean z10) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f28286c.f28294e.n(C2266u3.H(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j10, z10);
            } else {
                this.f28286c.f28294e.n(Y.b(B3.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, c1995e, null, i11), j10, z10);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f28284a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f28285b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f28284a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        x0 x0Var;
        try {
            try {
                if (this.f28284a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    x0Var = this;
                    context.registerReceiver(x0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f28285b ? 4 : 2);
                } else {
                    x0Var = this;
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                x0Var.f28284a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.f28284a) {
            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f28284a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b10;
        I3 i10;
        int i11;
        C1995e c1995eH;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            i10 = I3.PURCHASES_UPDATED_ACTION;
        } else if (b10 != 1) {
            i10 = b10 != 2 ? I3.BROADCAST_ACTION_UNSPECIFIED : I3.ALTERNATIVE_BILLING_ACTION;
        } else {
            i10 = I3.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        I3 i12 = i10;
        I3 i13 = I3.LOCAL_PURCHASES_UPDATED_ACTION;
        if (i12.equals(i13) || i12.equals(I3.ALTERNATIVE_BILLING_ACTION)) {
            i11 = 2;
        } else {
            i11 = i12.equals(I3.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Bundle is null.");
            y0 y0Var = this.f28286c;
            Z z10 = y0Var.f28294e;
            B3 b11 = B3.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C1995e c1995e = a0.f28053h;
            z10.m(Y.b(b11, i11, c1995e, null, i12));
            if (y0Var.f28291b != null) {
                y0Var.f28291b.n(c1995e, null);
            }
        } else {
            if (i11 == 2) {
                int i14 = com.google.android.gms.internal.play_billing.Q.f31560a;
                C1995e.a aVarD = C1995e.d();
                aVarD.d(com.google.android.gms.internal.play_billing.Q.b(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        com.google.android.gms.internal.play_billing.Q.l("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else {
                            com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                        }
                        aVarD.c(iIntValue);
                        aVarD.b(com.google.android.gms.internal.play_billing.Q.i(intent.getExtras(), "BillingBroadcastManager"));
                        c1995eH = aVarD.a();
                    }
                }
                iIntValue = 0;
                aVarD.c(iIntValue);
                aVarD.b(com.google.android.gms.internal.play_billing.Q.i(intent.getExtras(), "BillingBroadcastManager"));
                c1995eH = aVarD.a();
            } else {
                c1995eH = com.google.android.gms.internal.play_billing.Q.h(intent, "BillingBroadcastManager");
            }
            C1995e c1995e2 = c1995eH;
            long j10 = extras.getLong("billingClientTransactionId", 0L);
            boolean z11 = extras.getBoolean("wasServiceAutoReconnected", false);
            if (i12.equals(I3.PURCHASES_UPDATED_ACTION) || i12.equals(i13)) {
                y0 y0Var2 = this.f28286c;
                List listK = com.google.android.gms.internal.play_billing.Q.k(extras, y0Var2.f28298i);
                if (c1995e2.c() == 0) {
                    y0Var2.f28294e.c(Y.c(i11, i12), j10, z11);
                } else {
                    d(extras, c1995e2, i11, i12, j10, z11);
                }
                y0Var2.f28291b.n(c1995e2, listK);
                return;
            }
            if (i12.equals(I3.ALTERNATIVE_BILLING_ACTION)) {
                if (c1995e2.c() != 0) {
                    d(extras, c1995e2, i11, i12, j10, z11);
                    this.f28286c.f28291b.n(c1995e2, com.google.android.gms.internal.play_billing.S.s());
                    return;
                }
                y0 y0Var3 = this.f28286c;
                if (y0Var3.f28292c == null && y0Var3.f28293d == null) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                    Z z12 = y0Var3.f28294e;
                    B3 b12 = B3.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                    C1995e c1995e3 = a0.f28053h;
                    z12.n(Y.b(b12, i11, c1995e3, null, i12), j10, z11);
                    y0Var3.f28291b.n(c1995e3, com.google.android.gms.internal.play_billing.S.s());
                    return;
                }
                String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string == null) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                    Z z13 = y0Var3.f28294e;
                    B3 b13 = B3.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                    C1995e c1995e4 = a0.f28053h;
                    z13.n(Y.b(b13, i11, c1995e4, null, i12), j10, z11);
                    y0Var3.f28291b.n(c1995e4, com.google.android.gms.internal.play_billing.S.s());
                    return;
                }
                try {
                    if (y0Var3.f28292c != null) {
                        y0Var3.f28292c.a(new C2003m(string));
                    } else {
                        y0Var3.f28293d.a(new C1996f(string));
                    }
                    this.f28286c.f28294e.c(Y.c(i11, i12), j10, z11);
                } catch (JSONException unused) {
                    com.google.android.gms.internal.play_billing.Q.m("BillingBroadcastManager", String.format("Error when parsing invalid user choice data: [%s]", string));
                    y0 y0Var4 = this.f28286c;
                    Z z14 = y0Var4.f28294e;
                    B3 b14 = B3.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                    C1995e c1995e5 = a0.f28053h;
                    z14.n(Y.b(b14, i11, c1995e5, null, i12), j10, z11);
                    y0Var4.f28291b.n(c1995e5, com.google.android.gms.internal.play_billing.S.s());
                }
            }
        }
    }
}
