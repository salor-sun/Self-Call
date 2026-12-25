package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2255s2 extends AbstractC2170c2 implements B2 {
    private static final C2255s2 zzb;
    private InterfaceC2200h2 zzd = I2.f();

    static {
        C2255s2 c2255s2 = new C2255s2();
        zzb = c2255s2;
        AbstractC2170c2.i(C2255s2.class, c2255s2);
    }

    private C2255s2() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new K2(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C2237o3.class});
        }
        if (i11 == 3) {
            return new C2255s2();
        }
        AbstractC2250r2 abstractC2250r2 = null;
        if (i11 == 4) {
            return new C2246q2(abstractC2250r2);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
