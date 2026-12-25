package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class D3 extends AbstractC2170c2 implements B2 {
    private static final D3 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        D3 d10 = new D3();
        zzb = d10;
        AbstractC2170c2.i(D3.class, d10);
    }

    private D3() {
    }

    static /* synthetic */ void C(D3 d10, int i10) {
        d10.zzd |= 1;
        d10.zze = i10;
    }

    public static C2291z3 D() {
        return (C2291z3) zzb.r();
    }

    static /* synthetic */ void F(D3 d10, String str) {
        d10.zzd |= 8;
        d10.zzh = str;
    }

    static /* synthetic */ void G(D3 d10, String str) {
        str.getClass();
        d10.zzd |= 2;
        d10.zzf = str;
    }

    static /* synthetic */ void H(D3 d10, int i10) {
        d10.zzd |= 32;
        d10.zzj = i10;
    }

    static /* synthetic */ void I(D3 d10, int i10) {
        d10.zzd |= 16;
        d10.zzi = i10;
    }

    static /* synthetic */ void J(D3 d10, B3 b10) {
        d10.zzg = b10.c();
        d10.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", A3.f31314a, "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new D3();
        }
        C3 c10 = null;
        if (i11 == 4) {
            return new C2291z3(c10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
