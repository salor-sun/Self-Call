package com.android.billingclient.api;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
abstract class w0 {
    static synchronized double a(final Context context) {
        return ((Double) e(new v0(context) { // from class: com.android.billingclient.api.u0
            @Override // com.android.billingclient.api.v0
            public final Object c() {
                return Double.valueOf(2.0d);
            }
        }, Double.valueOf(2.0d))).doubleValue();
    }

    static synchronized long b(final Context context) {
        return ((Long) e(new v0(context) { // from class: com.android.billingclient.api.t0
            @Override // com.android.billingclient.api.v0
            public final Object c() {
                return 3L;
            }
        }, 3L)).longValue();
    }

    static synchronized long c(final Context context) {
        return ((Long) e(new v0(context) { // from class: com.android.billingclient.api.r0
            @Override // com.android.billingclient.api.v0
            public final Object c() {
                return 100L;
            }
        }, 100L)).longValue();
    }

    static synchronized long d(final Context context) {
        return ((Long) e(new v0(context) { // from class: com.android.billingclient.api.s0
            @Override // com.android.billingclient.api.v0
            public final Object c() {
                return 60000L;
            }
        }, 60000L)).longValue();
    }

    private static Object e(v0 v0Var, Object obj) {
        try {
            return v0Var.c();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.Q.m("RuntimeFlags", "Fail to get the runtime flags: ".concat(e10.toString()));
            return obj;
        }
    }
}
