package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2163b1 extends AbstractC2170c2 implements B2 {
    private static final C2163b1 zzb;
    private int zzd;
    private C2220l1 zze;
    private C2220l1 zzf;
    private int zzg;

    static {
        C2163b1 c2163b1 = new C2163b1();
        zzb = c2163b1;
        AbstractC2170c2.i(C2163b1.class, c2163b1);
    }

    private C2163b1() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", AbstractC2235o1.a()});
        }
        if (i11 == 3) {
            return new C2163b1();
        }
        AbstractC2181e1 abstractC2181e1 = null;
        if (i11 == 4) {
            return new C2157a1(abstractC2181e1);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
