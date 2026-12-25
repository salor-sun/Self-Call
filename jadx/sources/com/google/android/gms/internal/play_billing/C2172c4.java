package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2172c4 extends AbstractC2170c2 implements B2 {
    private static final C2172c4 zzb;
    private int zzd;
    private InterfaceC2200h2 zze = AbstractC2170c2.x();
    private String zzf = "";
    private boolean zzg;

    static {
        C2172c4 c2172c4 = new C2172c4();
        zzb = c2172c4;
        AbstractC2170c2.i(C2172c4.class, c2172c4);
    }

    private C2172c4() {
    }

    public static C2172c4 D() {
        return zzb;
    }

    static /* synthetic */ void E(C2172c4 c2172c4, boolean z10) {
        c2172c4.zzd |= 2;
        c2172c4.zzg = z10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", C2160a4.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2172c4();
        }
        AbstractC2166b4 abstractC2166b4 = null;
        if (i11 == 4) {
            return new X3(abstractC2166b4);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
