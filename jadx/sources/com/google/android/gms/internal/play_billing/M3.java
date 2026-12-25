package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class M3 extends AbstractC2170c2 implements B2 {
    private static final M3 zzb;
    private int zzd;
    private int zzf;
    private D3 zzi;
    private boolean zzj;
    private boolean zzk;
    private n4 zzl;
    private String zze = "";
    private InterfaceC2194g2 zzg = AbstractC2170c2.w();
    private InterfaceC2200h2 zzh = AbstractC2170c2.x();

    static {
        M3 m10 = new M3();
        zzb = m10;
        AbstractC2170c2.i(M3.class, m10);
    }

    private M3() {
    }

    public static J3 C() {
        return (J3) zzb.r();
    }

    static /* synthetic */ void E(M3 m10, I3 i10) {
        i10.getClass();
        InterfaceC2194g2 interfaceC2194g2 = m10.zzg;
        if (!interfaceC2194g2.g()) {
            int size = interfaceC2194g2.size();
            m10.zzg = interfaceC2194g2.i(size + size);
        }
        m10.zzg.c(i10.c());
    }

    static /* synthetic */ void F(M3 m10, D3 d10) {
        d10.getClass();
        m10.zzi = d10;
        m10.zzd |= 4;
    }

    static /* synthetic */ void G(M3 m10, String str) {
        m10.zzd |= 1;
        m10.zze = "ProxyBillingBroadcastReceiver";
    }

    static /* synthetic */ void H(M3 m10, n4 n4Var) {
        n4Var.getClass();
        m10.zzl = n4Var;
        m10.zzd |= 32;
    }

    static /* synthetic */ void I(M3 m10, int i10) {
        m10.zzf = i10 - 1;
        m10.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", K3.f31535a, "zzg", H3.f31510a, "zzh", i4.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new M3();
        }
        L3 l10 = null;
        if (i11 == 4) {
            return new J3(l10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
