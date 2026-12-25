package androidx.media3.exoplayer.hls;

import G1.AbstractC0879a;
import L1.F;
import Z1.c0;

/* JADX INFO: loaded from: classes.dex */
final class h implements c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f24925q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f24926r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f24927s = -1;

    public h(l lVar, int i10) {
        this.f24926r = lVar;
        this.f24925q = i10;
    }

    private boolean c() {
        int i10 = this.f24927s;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    public void a() {
        AbstractC0879a.a(this.f24927s == -1);
        this.f24927s = this.f24926r.A(this.f24925q);
    }

    @Override // Z1.c0
    public void b() throws R1.i {
        int i10 = this.f24927s;
        if (i10 == -2) {
            throw new R1.i(this.f24926r.u().b(this.f24925q).c(0).f3357o);
        }
        if (i10 == -1) {
            this.f24926r.X();
        } else if (i10 != -3) {
            this.f24926r.Y(i10);
        }
    }

    public void d() {
        if (this.f24927s != -1) {
            this.f24926r.t0(this.f24925q);
            this.f24927s = -1;
        }
    }

    @Override // Z1.c0
    public boolean g() {
        if (this.f24927s != -3) {
            return c() && this.f24926r.S(this.f24927s);
        }
        return true;
    }

    @Override // Z1.c0
    public int r(long j10) {
        if (c()) {
            return this.f24926r.s0(this.f24927s, j10);
        }
        return 0;
    }

    @Override // Z1.c0
    public int s(F f10, K1.f fVar, int i10) {
        if (this.f24927s == -3) {
            fVar.j(4);
            return -4;
        }
        if (c()) {
            return this.f24926r.i0(this.f24927s, f10, fVar, i10);
        }
        return -3;
    }
}
