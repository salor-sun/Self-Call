package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class G3 extends AbstractC2170c2 implements B2 {
    private static final G3 zzb;

    static {
        G3 g10 = new G3();
        zzb = g10;
        AbstractC2170c2.i(G3.class, g10);
    }

    private G3() {
    }

    public static G3 D() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        F3 f10 = null;
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0000", null);
        }
        if (i11 == 3) {
            return new G3();
        }
        if (i11 == 4) {
            return new E3(f10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
