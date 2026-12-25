package com.google.android.gms.common.util;

import android.os.Process;
import p317w7.q;
import p317w7.r;
import p317w7.t;
import p317w7.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f31313a;

    public static boolean a() {
        Boolean boolValueOf = f31313a;
        if (boolValueOf == null) {
            if (f.d()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = r.a(Process.class, "isIsolated", new q[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new u(t.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f31313a = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
