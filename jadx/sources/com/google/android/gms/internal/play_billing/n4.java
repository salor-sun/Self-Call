package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class n4 extends AbstractC2170c2 implements B2 {
    private static final n4 zzb;
    private int zzd;
    private int zze;

    static {
        n4 n4Var = new n4();
        zzb = n4Var;
        AbstractC2170c2.i(n4.class, n4Var);
    }

    private n4() {
    }

    public static k4 C() {
        return (k4) zzb.r();
    }

    static /* synthetic */ void E(n4 n4Var, int i10) {
        n4Var.zze = i10 - 1;
        n4Var.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", l4.f31712a});
        }
        if (i11 == 3) {
            return new n4();
        }
        m4 m4Var = null;
        if (i11 == 4) {
            return new k4(m4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
