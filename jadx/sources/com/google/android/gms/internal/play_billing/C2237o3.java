package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2237o3 extends AbstractC2170c2 implements B2 {
    private static final C2237o3 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        C2237o3 c2237o3 = new C2237o3();
        zzb = c2237o3;
        AbstractC2170c2.i(C2237o3.class, c2237o3);
    }

    private C2237o3() {
    }

    public static C2227m3 C() {
        return (C2227m3) zzb.r();
    }

    public static C2237o3 E() {
        return zzb;
    }

    static /* synthetic */ void F(C2237o3 c2237o3, String str) {
        str.getClass();
        c2237o3.zzd = 3;
        c2237o3.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new K2(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", W2.class, C2255s2.class});
        }
        if (i11 == 3) {
            return new C2237o3();
        }
        AbstractC2232n3 abstractC2232n3 = null;
        if (i11 == 4) {
            return new C2227m3(abstractC2232n3);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
