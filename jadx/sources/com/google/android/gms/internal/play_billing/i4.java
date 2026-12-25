package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends AbstractC2170c2 implements B2 {
    private static final i4 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC2200h2 zze = AbstractC2170c2.x();
    private String zzg = "";

    static {
        i4 i4Var = new i4();
        zzb = i4Var;
        AbstractC2170c2.i(i4.class, i4Var);
    }

    private i4() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new i4();
        }
        AbstractC2202h4 abstractC2202h4 = null;
        if (i11 == 4) {
            return new C2196g4(abstractC2202h4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
