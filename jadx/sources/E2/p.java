package E2;

import G1.AbstractC0879a;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends K1.g implements j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private j f4533u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f4534v;

    @Override // E2.j
    public int a(long j10) {
        return ((j) AbstractC0879a.e(this.f4533u)).a(j10 - this.f4534v);
    }

    @Override // E2.j
    public List f(long j10) {
        return ((j) AbstractC0879a.e(this.f4533u)).f(j10 - this.f4534v);
    }

    @Override // E2.j
    public long g(int i10) {
        return ((j) AbstractC0879a.e(this.f4533u)).g(i10) + this.f4534v;
    }

    @Override // E2.j
    public int h() {
        return ((j) AbstractC0879a.e(this.f4533u)).h();
    }

    @Override // K1.g, K1.a
    public void l() {
        super.l();
        this.f4533u = null;
    }

    public void y(long j10, j jVar, long j11) {
        this.f8139r = j10;
        this.f4533u = jVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f4534v = j10;
    }
}
