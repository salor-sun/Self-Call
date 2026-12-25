package com.google.android.gms.internal.play_billing;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes2.dex */
public final class P3 extends AbstractC2170c2 implements B2 {
    private static final P3 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        P3 p10 = new P3();
        zzb = p10;
        AbstractC2170c2.i(P3.class, p10);
    }

    private P3() {
    }

    static /* synthetic */ void C(P3 p10, long j10) {
        p10.zzd |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        p10.zzn = 926300087L;
    }

    static /* synthetic */ void D(P3 p10, String str) {
        str.getClass();
        p10.zzd |= 4;
        p10.zzg = str;
    }

    static /* synthetic */ void E(P3 p10, String str) {
        str.getClass();
        p10.zzd |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        p10.zzo = str;
    }

    static /* synthetic */ void F(P3 p10, String str) {
        str.getClass();
        p10.zzd |= 8192;
        p10.zzr = str;
    }

    static /* synthetic */ void G(P3 p10, String str) {
        str.getClass();
        p10.zzd |= 4096;
        p10.zzq = str;
    }

    static /* synthetic */ void H(P3 p10, String str) {
        str.getClass();
        p10.zzd |= 2048;
        p10.zzp = str;
    }

    static /* synthetic */ void I(P3 p10, int i10) {
        p10.zzd |= 16384;
        p10.zzs = i10;
    }

    static /* synthetic */ void J(P3 p10, boolean z10) {
        p10.zzd |= 64;
        p10.zzk = z10;
    }

    static /* synthetic */ void K(P3 p10, String str) {
        str.getClass();
        p10.zzd |= 1;
        p10.zze = str;
    }

    static /* synthetic */ void L(P3 p10, String str) {
        p10.zzd |= 2;
        p10.zzf = str;
    }

    public static N3 M() {
        return (N3) zzb.r();
    }

    static /* synthetic */ void O(P3 p10, int i10) {
        p10.zzd |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        p10.zzl = i10;
    }

    static /* synthetic */ void P(P3 p10, int i10) {
        p10.zzd |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        p10.zzm = i10;
    }

    static /* synthetic */ void Q(P3 p10, int i10) {
        p10.zzd |= 8;
        p10.zzh = i10;
    }

    static /* synthetic */ void R(P3 p10, long j10) {
        p10.zzd |= 16;
        p10.zzi = j10;
    }

    static /* synthetic */ void S(P3 p10, long j10) {
        p10.zzd |= 32;
        p10.zzj = j10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2170c2
    protected final Object o(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2170c2.A(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new P3();
        }
        O3 o10 = null;
        if (i11 == 4) {
            return new N3(o10);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
