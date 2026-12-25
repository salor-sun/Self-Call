package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2160a4 extends AbstractC2170c2 implements B2 {
    private static final C2160a4 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C2160a4 c2160a4 = new C2160a4();
        zzb = c2160a4;
        AbstractC2170c2.i(C2160a4.class, c2160a4);
    }

    private C2160a4() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", Z3.f31654a, "zzf"});
        }
        if (i11 == 3) {
            return new C2160a4();
        }
        AbstractC2166b4 abstractC2166b4 = null;
        if (i11 == 4) {
            return new Y3(abstractC2166b4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
