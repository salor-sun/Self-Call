package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2190f4 extends AbstractC2170c2 implements B2 {
    private static final C2190f4 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private P3 zzg;
    private S3 zzh;

    static {
        C2190f4 c2190f4 = new C2190f4();
        zzb = c2190f4;
        AbstractC2170c2.i(C2190f4.class, c2190f4);
    }

    private C2190f4() {
    }

    static /* synthetic */ void C(C2190f4 c2190f4, q4 q4Var) {
        q4Var.getClass();
        c2190f4.zzf = q4Var;
        c2190f4.zze = 8;
    }

    static /* synthetic */ void D(C2190f4 c2190f4, u4 u4Var) {
        c2190f4.zzf = u4Var;
        c2190f4.zze = 4;
    }

    public static C2178d4 E() {
        return (C2178d4) zzb.r();
    }

    static /* synthetic */ void G(C2190f4 c2190f4, C2266u3 c2266u3) {
        c2190f4.zzf = c2266u3;
        c2190f4.zze = 2;
    }

    static /* synthetic */ void H(C2190f4 c2190f4, C2286y3 c2286y3) {
        c2190f4.zzf = c2286y3;
        c2190f4.zze = 3;
    }

    static /* synthetic */ void I(C2190f4 c2190f4, G3 g10) {
        g10.getClass();
        c2190f4.zzf = g10;
        c2190f4.zze = 7;
    }

    static /* synthetic */ void J(C2190f4 c2190f4, M3 m10) {
        m10.getClass();
        c2190f4.zzf = m10;
        c2190f4.zze = 5;
    }

    static /* synthetic */ void K(C2190f4 c2190f4, P3 p10) {
        p10.getClass();
        c2190f4.zzg = p10;
        c2190f4.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C2266u3.class, C2286y3.class, u4.class, M3.class, "zzh", G3.class, q4.class});
        }
        if (i11 == 3) {
            return new C2190f4();
        }
        AbstractC2184e4 abstractC2184e4 = null;
        if (i11 == 4) {
            return new C2178d4(abstractC2184e4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
