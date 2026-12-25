package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class q4 extends AbstractC2170c2 implements B2 {
    private static final q4 zzb;
    private int zzd;
    private D3 zze;
    private long zzf;

    static {
        q4 q4Var = new q4();
        zzb = q4Var;
        AbstractC2170c2.i(q4.class, q4Var);
    }

    private q4() {
    }

    public static o4 C() {
        return (o4) zzb.r();
    }

    static /* synthetic */ void E(q4 q4Var, D3 d10) {
        d10.getClass();
        q4Var.zze = d10;
        q4Var.zzd |= 1;
    }

    static /* synthetic */ void F(q4 q4Var, long j10) {
        q4Var.zzd |= 2;
        q4Var.zzf = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new q4();
        }
        p4 p4Var = null;
        if (i11 == 4) {
            return new o4(p4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
