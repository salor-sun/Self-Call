package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2205i1 extends AbstractC2170c2 implements B2 {
    private static final C2205i1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C2205i1 c2205i1 = new C2205i1();
        zzb = c2205i1;
        AbstractC2170c2.i(C2205i1.class, c2205i1);
    }

    private C2205i1() {
    }

    public static C2199h1 C() {
        return (C2199h1) zzb.r();
    }

    static /* synthetic */ void E(C2205i1 c2205i1, String str) {
        c2205i1.zzd |= 4;
        c2205i1.zzg = str;
    }

    static /* synthetic */ void F(C2205i1 c2205i1, String str) {
        str.getClass();
        c2205i1.zzd |= 16;
        c2205i1.zzi = str;
    }

    static /* synthetic */ void G(C2205i1 c2205i1, String str) {
        str.getClass();
        c2205i1.zzd |= 32;
        c2205i1.zzj = str;
    }

    static /* synthetic */ void H(C2205i1 c2205i1, String str) {
        c2205i1.zzd |= 8;
        c2205i1.zzh = "9.1.0";
    }

    static /* synthetic */ void I(C2205i1 c2205i1, int i10) {
        c2205i1.zzd |= 1;
        c2205i1.zze = 24;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new C2205i1();
        }
        AbstractC2210j1 abstractC2210j1 = null;
        if (i11 == 4) {
            return new C2199h1(abstractC2210j1);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
