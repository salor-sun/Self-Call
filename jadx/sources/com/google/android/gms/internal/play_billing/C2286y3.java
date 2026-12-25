package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2286y3 extends AbstractC2170c2 implements B2 {
    private static final C2286y3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        C2286y3 c2286y3 = new C2286y3();
        zzb = c2286y3;
        AbstractC2170c2.i(C2286y3.class, c2286y3);
    }

    private C2286y3() {
    }

    static /* synthetic */ void C(C2286y3 c2286y3, int i10) {
        c2286y3.zzg = i10 - 1;
        c2286y3.zzd |= 1;
    }

    public static C2276w3 D() {
        return (C2276w3) zzb.r();
    }

    static /* synthetic */ void G(C2286y3 c2286y3, I3 i10) {
        c2286y3.zzh = i10.c();
        c2286y3.zzd |= 2;
    }

    static /* synthetic */ void H(C2286y3 c2286y3, C2172c4 c2172c4) {
        c2172c4.getClass();
        c2286y3.zzf = c2172c4;
        c2286y3.zze = 4;
    }

    static /* synthetic */ void I(C2286y3 c2286y3, x4 x4Var) {
        x4Var.getClass();
        c2286y3.zzf = x4Var;
        c2286y3.zze = 3;
    }

    public final C2172c4 F() {
        return this.zze == 4 ? (C2172c4) this.zzf : C2172c4.D();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", C2271v3.f31818a, W3.class, x4.class, C2172c4.class, "zzh", H3.f31510a});
        }
        if (i11 == 3) {
            return new C2286y3();
        }
        AbstractC2281x3 abstractC2281x3 = null;
        if (i11 == 4) {
            return new C2276w3(abstractC2281x3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
