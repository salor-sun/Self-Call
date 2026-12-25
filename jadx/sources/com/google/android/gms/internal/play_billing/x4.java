package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class x4 extends AbstractC2170c2 implements B2 {
    private static final x4 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        x4 x4Var = new x4();
        zzb = x4Var;
        AbstractC2170c2.i(x4.class, x4Var);
    }

    private x4() {
    }

    public static v4 C() {
        return (v4) zzb.r();
    }

    static /* synthetic */ void E(x4 x4Var, boolean z10) {
        x4Var.zzd |= 8;
        x4Var.zzh = z10;
    }

    static /* synthetic */ void F(x4 x4Var, int i10) {
        x4Var.zzd |= 16;
        x4Var.zzi = i10;
    }

    static /* synthetic */ void G(x4 x4Var, long j10) {
        x4Var.zzd |= 4;
        x4Var.zzg = j10;
    }

    static /* synthetic */ void H(x4 x4Var, int i10) {
        x4Var.zzd |= 32;
        x4Var.zzj = i10;
    }

    static /* synthetic */ void I(x4 x4Var, boolean z10) {
        x4Var.zzd |= 2;
        x4Var.zzf = true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new x4();
        }
        w4 w4Var = null;
        if (i11 == 4) {
            return new v4(w4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
