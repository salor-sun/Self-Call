package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2175d1 extends AbstractC2170c2 implements B2 {
    private static final C2175d1 zzb;
    private InterfaceC2200h2 zzd = AbstractC2170c2.x();

    static {
        C2175d1 c2175d1 = new C2175d1();
        zzb = c2175d1;
        AbstractC2170c2.i(C2175d1.class, c2175d1);
    }

    private C2175d1() {
    }

    public static C2169c1 C() {
        return (C2169c1) zzb.r();
    }

    static /* synthetic */ void E(C2175d1 c2175d1, Iterable iterable) {
        InterfaceC2200h2 interfaceC2200h2 = c2175d1.zzd;
        if (!interfaceC2200h2.g()) {
            int size = interfaceC2200h2.size();
            c2175d1.zzd = interfaceC2200h2.i(size + size);
        }
        AbstractC2249r1.g(iterable, c2175d1.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C2163b1.class});
        }
        if (i11 == 3) {
            return new C2175d1();
        }
        AbstractC2181e1 abstractC2181e1 = null;
        if (i11 == 4) {
            return new C2169c1(abstractC2181e1);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
