package p170m0;

import K0.n;
import K0.o;
import K0.r;
import Z.e;
import Z.g;
import p156l0.a;
import p198o0.AbstractC2691d0;
import p198o0.T;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final T f39212q;

    public p(T t10) {
        this.f39212q = t10;
    }

    private final long c() {
        T tA = q.a(this.f39212q);
        i iVarV = tA.v();
        e.a aVar = e.f19049b;
        return e.p(Y(iVarV, aVar.c()), b().Y(tA.M1(), aVar.c()));
    }

    @Override // p170m0.i
    public long P(i iVar, long j10, boolean z10) {
        if (!(iVar instanceof p)) {
            T tA = q.a(this.f39212q);
            long jP = P(tA.N1(), j10, z10);
            long jT1 = tA.t1();
            float fG = n.g(jT1);
            long jP2 = e.p(jP, e.e((4294967295L & ((long) Float.floatToRawIntBits(n.h(jT1)))) | (Float.floatToRawIntBits(fG) << 32)));
            i iVarO2 = tA.M1().o2();
            if (iVarO2 == null) {
                iVarO2 = tA.M1().v();
            }
            return e.q(jP2, iVarO2.P(iVar, e.f19049b.c(), z10));
        }
        T t10 = ((p) iVar).f39212q;
        t10.M1().H2();
        T tM2 = b().c2(t10.M1()).m2();
        if (tM2 != null) {
            long j11 = n.j(n.k(t10.R1(tM2, !z10), o.d(j10)), this.f39212q.R1(tM2, !z10));
            return e.e((((long) Float.floatToRawIntBits(n.g(j11))) << 32) | (((long) Float.floatToRawIntBits(n.h(j11))) & 4294967295L));
        }
        T tA2 = q.a(t10);
        long jK = n.k(n.k(t10.R1(tA2, !z10), tA2.t1()), o.d(j10));
        T tA3 = q.a(this.f39212q);
        long j12 = n.j(jK, n.k(this.f39212q.R1(tA3, !z10), tA3.t1()));
        float fG2 = n.g(j12);
        long jE = e.e((((long) Float.floatToRawIntBits(n.h(j12))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32));
        AbstractC2691d0 abstractC2691d0T2 = tA3.M1().t2();
        p026bb.n.d(abstractC2691d0T2);
        AbstractC2691d0 abstractC2691d0T3 = tA2.M1().t2();
        p026bb.n.d(abstractC2691d0T3);
        return abstractC2691d0T2.P(abstractC2691d0T3, jE, z10);
    }

    @Override // p170m0.i
    public long Q(long j10) {
        return b().Q(e.q(j10, c()));
    }

    @Override // p170m0.i
    public g V(i iVar, boolean z10) {
        return b().V(iVar, z10);
    }

    @Override // p170m0.i
    public i X() {
        T tM2;
        if (!a()) {
            a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC2691d0 abstractC2691d0T2 = b().p1().s0().t2();
        if (abstractC2691d0T2 == null || (tM2 = abstractC2691d0T2.m2()) == null) {
            return null;
        }
        return tM2.v();
    }

    @Override // p170m0.i
    public long Y(i iVar, long j10) {
        return P(iVar, j10, true);
    }

    @Override // p170m0.i
    public boolean a() {
        return b().a();
    }

    public final AbstractC2691d0 b() {
        return this.f39212q.M1();
    }

    @Override // p170m0.i
    public long d0(long j10) {
        return b().d0(e.q(j10, c()));
    }

    @Override // p170m0.i
    public long g() {
        T t10 = this.f39212q;
        return r.c((((long) t10.C0()) << 32) | (((long) t10.t0()) & 4294967295L));
    }

    @Override // p170m0.i
    public long z(long j10) {
        return b().z(e.q(j10, c()));
    }
}
