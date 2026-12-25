package R2;

import G1.AbstractC0879a;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class R6 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final D1.N.e f14703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final R6 f14704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f14705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f14706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f14707o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f14708p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f14709q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14710r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f14711s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f14712t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f14713u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f14714v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.N.e f14715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f14722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f14724j;

    static {
        D1.N.e eVar = new D1.N.e(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f14703k = eVar;
        f14704l = new R6(eVar, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        f14705m = G1.Y.G0(0);
        f14706n = G1.Y.G0(1);
        f14707o = G1.Y.G0(2);
        f14708p = G1.Y.G0(3);
        f14709q = G1.Y.G0(4);
        f14710r = G1.Y.G0(5);
        f14711s = G1.Y.G0(6);
        f14712t = G1.Y.G0(7);
        f14713u = G1.Y.G0(8);
        f14714v = G1.Y.G0(9);
    }

    public R6(D1.N.e eVar, boolean z10, long j10, long j11, long j12, int i10, long j13, long j14, long j15, long j16) {
        AbstractC0879a.a(z10 == (eVar.f2966i != -1));
        this.f14715a = eVar;
        this.f14716b = z10;
        this.f14717c = j10;
        this.f14718d = j11;
        this.f14719e = j12;
        this.f14720f = i10;
        this.f14721g = j13;
        this.f14722h = j14;
        this.f14723i = j15;
        this.f14724j = j16;
    }

    public static R6 b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f14705m);
        return new R6(bundle2 == null ? f14703k : D1.N.e.c(bundle2), bundle.getBoolean(f14706n, false), bundle.getLong(f14707o, -9223372036854775807L), bundle.getLong(f14708p, -9223372036854775807L), bundle.getLong(f14709q, 0L), bundle.getInt(f14710r, 0), bundle.getLong(f14711s, 0L), bundle.getLong(f14712t, -9223372036854775807L), bundle.getLong(f14713u, -9223372036854775807L), bundle.getLong(f14714v, 0L));
    }

    public R6 a(boolean z10, boolean z11) {
        long j10;
        long j11;
        long j12;
        if (z10 && z11) {
            return this;
        }
        D1.N.e eVarB = this.f14715a.b(z10, z11);
        boolean z12 = z10 && this.f14716b;
        long j13 = this.f14717c;
        long j14 = z10 ? this.f14718d : -9223372036854775807L;
        long j15 = z10 ? this.f14719e : 0L;
        int i10 = z10 ? this.f14720f : 0;
        long j16 = z10 ? this.f14721g : 0L;
        long j17 = z10 ? this.f14722h : -9223372036854775807L;
        long j18 = z10 ? this.f14723i : -9223372036854775807L;
        if (z10) {
            j10 = j14;
            j12 = this.f14724j;
            j11 = j18;
        } else {
            j10 = j14;
            j11 = j18;
            j12 = 0;
        }
        new R6(eVarB, z12, j13, j10, j15, i10, j16, j17, j11, j12);
        return r3;
    }

    public Bundle c(int i10) {
        Bundle bundle = new Bundle();
        if (i10 < 3 || !f14703k.a(this.f14715a)) {
            bundle.putBundle(f14705m, this.f14715a.d(i10));
        }
        boolean z10 = this.f14716b;
        if (z10) {
            bundle.putBoolean(f14706n, z10);
        }
        long j10 = this.f14717c;
        if (j10 != -9223372036854775807L) {
            bundle.putLong(f14707o, j10);
        }
        long j11 = this.f14718d;
        if (j11 != -9223372036854775807L) {
            bundle.putLong(f14708p, j11);
        }
        if (i10 < 3 || this.f14719e != 0) {
            bundle.putLong(f14709q, this.f14719e);
        }
        int i11 = this.f14720f;
        if (i11 != 0) {
            bundle.putInt(f14710r, i11);
        }
        long j12 = this.f14721g;
        if (j12 != 0) {
            bundle.putLong(f14711s, j12);
        }
        long j13 = this.f14722h;
        if (j13 != -9223372036854775807L) {
            bundle.putLong(f14712t, j13);
        }
        long j14 = this.f14723i;
        if (j14 != -9223372036854775807L) {
            bundle.putLong(f14713u, j14);
        }
        if (i10 >= 3 && this.f14724j == 0) {
            return bundle;
        }
        bundle.putLong(f14714v, this.f14724j);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && R6.class == obj.getClass()) {
            R6 r10 = (R6) obj;
            if (this.f14717c == r10.f14717c && this.f14715a.equals(r10.f14715a) && this.f14716b == r10.f14716b && this.f14718d == r10.f14718d && this.f14719e == r10.f14719e && this.f14720f == r10.f14720f && this.f14721g == r10.f14721g && this.f14722h == r10.f14722h && this.f14723i == r10.f14723i && this.f14724j == r10.f14724j) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f14715a, Boolean.valueOf(this.f14716b));
    }

    public String toString() {
        return "SessionPositionInfo {PositionInfo {mediaItemIndex=" + this.f14715a.f2960c + ", periodIndex=" + this.f14715a.f2963f + ", positionMs=" + this.f14715a.f2964g + ", contentPositionMs=" + this.f14715a.f2965h + ", adGroupIndex=" + this.f14715a.f2966i + ", adIndexInAdGroup=" + this.f14715a.f2967j + "}, isPlayingAd=" + this.f14716b + ", eventTimeMs=" + this.f14717c + ", durationMs=" + this.f14718d + ", bufferedPositionMs=" + this.f14719e + ", bufferedPercentage=" + this.f14720f + ", totalBufferedDurationMs=" + this.f14721g + ", currentLiveOffsetMs=" + this.f14722h + ", contentDurationMs=" + this.f14723i + ", contentBufferedPositionMs=" + this.f14724j + "}";
    }
}
