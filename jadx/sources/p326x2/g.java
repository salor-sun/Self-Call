package p326x2;

import G1.H;
import G1.M;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f45155b;

    private g(long j10, long j11) {
        this.f45154a = j10;
        this.f45155b = j11;
    }

    static g d(H h10, long j10, M m10) {
        long jE = e(h10, j10);
        return new g(jE, m10.b(jE));
    }

    static long e(H h10, long j10) {
        long jM = h10.M();
        if ((128 & jM) != 0) {
            return 8589934591L & ((((jM & 1) << 32) | h10.O()) + j10);
        }
        return -9223372036854775807L;
    }

    @Override // p326x2.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f45154a + ", playbackPositionUs= " + this.f45155b + " }";
    }
}
