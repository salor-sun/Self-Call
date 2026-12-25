package androidx.media3.exoplayer.dash;

import D1.C0739v;
import G1.Y;
import L1.F;
import Z1.c0;

/* JADX INFO: loaded from: classes.dex */
final class e implements c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0739v f24721q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long[] f24723s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24724t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private P1.f f24725u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f24726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f24727w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p256s2.c f24722r = new p256s2.c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f24728x = -9223372036854775807L;

    public e(P1.f fVar, C0739v c0739v, boolean z10) {
        this.f24721q = c0739v;
        this.f24725u = fVar;
        this.f24723s = fVar.f12679b;
        d(fVar, z10);
    }

    public String a() {
        return this.f24725u.a();
    }

    @Override // Z1.c0
    public void b() {
    }

    public void c(long j10) {
        int iG = Y.g(this.f24723s, j10, true, false);
        this.f24727w = iG;
        if (!this.f24724t || iG != this.f24723s.length) {
            j10 = -9223372036854775807L;
        }
        this.f24728x = j10;
    }

    public void d(P1.f fVar, boolean z10) {
        int i10 = this.f24727w;
        long j10 = i10 == 0 ? -9223372036854775807L : this.f24723s[i10 - 1];
        this.f24724t = z10;
        this.f24725u = fVar;
        long[] jArr = fVar.f12679b;
        this.f24723s = jArr;
        long j11 = this.f24728x;
        if (j11 != -9223372036854775807L) {
            c(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f24727w = Y.g(jArr, j10, false, false);
        }
    }

    @Override // Z1.c0
    public boolean g() {
        return true;
    }

    @Override // Z1.c0
    public int r(long j10) {
        int iMax = Math.max(this.f24727w, Y.g(this.f24723s, j10, true, false));
        int i10 = iMax - this.f24727w;
        this.f24727w = iMax;
        return i10;
    }

    @Override // Z1.c0
    public int s(F f10, K1.f fVar, int i10) {
        int i11 = this.f24727w;
        boolean z10 = i11 == this.f24723s.length;
        if (z10 && !this.f24724t) {
            fVar.w(4);
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f24726v) {
            f10.f8466b = this.f24721q;
            this.f24726v = true;
            return -5;
        }
        if (z10) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f24727w = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] bArrA = this.f24722r.a(this.f24725u.f12678a[i11]);
            fVar.y(bArrA.length);
            fVar.f8131t.put(bArrA);
        }
        fVar.f8133v = this.f24723s[i11];
        fVar.w(1);
        return -4;
    }
}
