package O1;

import P1.i;
import p102h2.C2463g;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2463g f11826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11827b;

    public h(C2463g c2463g, long j10) {
        this.f11826a = c2463g;
        this.f11827b = j10;
    }

    @Override // O1.f
    public long a(long j10, long j11) {
        return this.f11826a.f36982d[(int) j10];
    }

    @Override // O1.f
    public long b(long j10, long j11) {
        return 0L;
    }

    @Override // O1.f
    public long c(long j10) {
        return this.f11826a.f36983e[(int) j10] - this.f11827b;
    }

    @Override // O1.f
    public long d(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // O1.f
    public i e(long j10) {
        C2463g c2463g = this.f11826a;
        int i10 = (int) j10;
        return new i(null, c2463g.f36981c[i10], c2463g.f36980b[i10]);
    }

    @Override // O1.f
    public long f(long j10, long j11) {
        return this.f11826a.a(j10 + this.f11827b);
    }

    @Override // O1.f
    public long g(long j10) {
        return this.f11826a.f36979a;
    }

    @Override // O1.f
    public boolean h() {
        return true;
    }

    @Override // O1.f
    public long i() {
        return 0L;
    }

    @Override // O1.f
    public long j(long j10, long j11) {
        return this.f11826a.f36979a;
    }
}
