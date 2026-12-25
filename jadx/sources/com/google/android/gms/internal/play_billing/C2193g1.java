package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2193g1 extends AbstractC2170c2 implements B2 {
    private static final C2193g1 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C2193g1 c2193g1 = new C2193g1();
        zzb = c2193g1;
        AbstractC2170c2.i(C2193g1.class, c2193g1);
    }

    private C2193g1() {
    }

    public static C2193g1 E(byte[] bArr) {
        return (C2193g1) AbstractC2170c2.v(zzb, bArr);
    }

    public final int C() {
        return this.zze;
    }

    public final String F() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2193g1();
        }
        AbstractC2210j1 abstractC2210j1 = null;
        if (i11 == 4) {
            return new C2187f1(abstractC2210j1);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
