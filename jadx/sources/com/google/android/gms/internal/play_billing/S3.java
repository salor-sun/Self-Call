package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class S3 extends AbstractC2170c2 implements B2 {
    private static final S3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        S3 s10 = new S3();
        zzb = s10;
        AbstractC2170c2.i(S3.class, s10);
    }

    private S3() {
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new S3();
        }
        R3 r10 = null;
        if (i11 == 4) {
            return new Q3(r10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
