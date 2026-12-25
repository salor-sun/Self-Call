package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class W3 extends AbstractC2170c2 implements B2 {
    private static final W3 zzb;
    private int zzd;
    private int zze;

    static {
        W3 w10 = new W3();
        zzb = w10;
        AbstractC2170c2.i(W3.class, w10);
    }

    private W3() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", U3.f31584a});
        }
        if (i11 == 3) {
            return new W3();
        }
        V3 v10 = null;
        if (i11 == 4) {
            return new T3(v10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
