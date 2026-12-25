package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class u4 extends AbstractC2170c2 implements B2 {
    private static final u4 zzb;
    private int zzd;
    private int zze;

    static {
        u4 u4Var = new u4();
        zzb = u4Var;
        AbstractC2170c2.i(u4.class, u4Var);
    }

    private u4() {
    }

    public static u4 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", s4.f31790a});
        }
        if (i11 == 3) {
            return new u4();
        }
        t4 t4Var = null;
        if (i11 == 4) {
            return new r4(t4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
