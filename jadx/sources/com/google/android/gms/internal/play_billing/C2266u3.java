package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2266u3 extends AbstractC2170c2 implements B2 {
    private static final C2266u3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private D3 zzh;
    private int zzi;

    static {
        C2266u3 c2266u3 = new C2266u3();
        zzb = c2266u3;
        AbstractC2170c2.i(C2266u3.class, c2266u3);
    }

    private C2266u3() {
    }

    static /* synthetic */ void C(C2266u3 c2266u3, C2172c4 c2172c4) {
        c2172c4.getClass();
        c2266u3.zzf = c2172c4;
        c2266u3.zze = 7;
    }

    static /* synthetic */ void D(C2266u3 c2266u3, x4 x4Var) {
        x4Var.getClass();
        c2266u3.zzf = x4Var;
        c2266u3.zze = 6;
    }

    static /* synthetic */ void E(C2266u3 c2266u3, int i10) {
        c2266u3.zzg = i10 - 1;
        c2266u3.zzd |= 1;
    }

    public static C2256s3 F() {
        return (C2256s3) zzb.r();
    }

    public static C2266u3 H(byte[] bArr) {
        return (C2266u3) AbstractC2170c2.v(zzb, bArr);
    }

    static /* synthetic */ void J(C2266u3 c2266u3, I3 i10) {
        c2266u3.zzi = i10.c();
        c2266u3.zzd |= 4;
    }

    static /* synthetic */ void K(C2266u3 c2266u3, D3 d10) {
        d10.getClass();
        c2266u3.zzh = d10;
        c2266u3.zzd |= 2;
    }

    public final C2172c4 I() {
        return this.zze == 7 ? (C2172c4) this.zzf : C2172c4.D();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", C2271v3.f31818a, "zzh", W3.class, "zzi", H3.f31510a, x4.class, C2172c4.class});
        }
        if (i11 == 3) {
            return new C2266u3();
        }
        AbstractC2261t3 abstractC2261t3 = null;
        if (i11 == 4) {
            return new C2256s3(abstractC2261t3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
