package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class W2 extends AbstractC2170c2 implements B2 {
    private static final W2 zzb;
    private C2270v2 zzd = C2270v2.c();

    static {
        W2 w10 = new W2();
        zzb = w10;
        AbstractC2170c2.i(W2.class, w10);
    }

    private W2() {
    }

    public static T2 C() {
        return (T2) zzb.r();
    }

    static /* synthetic */ Map E(W2 w10) {
        if (!w10.zzd.h()) {
            w10.zzd = w10.zzd.d();
        }
        return w10.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new K2(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzd", U2.f31583a});
        }
        if (i11 == 3) {
            return new W2();
        }
        V2 v10 = null;
        if (i11 == 4) {
            return new T2(v10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
