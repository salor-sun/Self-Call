package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2220l1 extends AbstractC2170c2 implements B2 {
    private static final C2220l1 zzb;
    private int zzd;
    private String zze = "";

    static {
        C2220l1 c2220l1 = new C2220l1();
        zzb = c2220l1;
        AbstractC2170c2.i(C2220l1.class, c2220l1);
    }

    private C2220l1() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2220l1();
        }
        AbstractC2225m1 abstractC2225m1 = null;
        if (i11 == 4) {
            return new C2215k1(abstractC2225m1);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
