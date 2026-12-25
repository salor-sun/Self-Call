package p140jc;

import java.util.Collection;
import java.util.List;
import p026bb.E;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.u0;
import p182mc.a;
import p182mc.b;
import p182mc.c;
import p182mc.d;
import p182mc.e;
import p182mc.f;
import p182mc.g;
import p182mc.i;
import p182mc.j;
import p182mc.k;
import p182mc.m;
import p182mc.p;
import p182mc.q;
import p182mc.v;
import p209ob.l;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f38434a = new s();

    private s() {
    }

    @Override // p182mc.r
    public m A(c cVar) {
        return b.a.j0(this, cVar);
    }

    @Override // p182mc.r
    public m A0(i iVar, int i10) {
        return b.a.m(this, iVar, i10);
    }

    @Override // p182mc.r
    public Collection B(p pVar) {
        return b.a.l0(this, pVar);
    }

    @Override // p182mc.r
    public u0.c B0(j jVar) {
        return b.a.k0(this, jVar);
    }

    @Override // p140jc.b
    public i C(j jVar, j jVar2) {
        return b.a.l(this, jVar, jVar2);
    }

    @Override // p182mc.r
    public boolean C0(j jVar) {
        return b.a.Y(this, jVar);
    }

    @Override // p182mc.r
    public d D(j jVar) {
        n.g(jVar, "<this>");
        return f(x(jVar));
    }

    @Override // p126ic.H0
    public l D0(p pVar) {
        return b.a.s(this, pVar);
    }

    @Override // p182mc.r
    public e E(j jVar) {
        return b.a.e(this, jVar);
    }

    @Override // p182mc.r
    public boolean E0(i iVar) {
        return b.a.N(this, iVar);
    }

    @Override // p182mc.r
    public boolean F(j jVar) {
        n.g(jVar, "<this>");
        return E(jVar) != null;
    }

    @Override // p182mc.r
    public q F0(p pVar, int i10) {
        return b.a.p(this, pVar, i10);
    }

    @Override // p182mc.r
    public int G(i iVar) {
        return b.a.b(this, iVar);
    }

    @Override // p182mc.o
    public u0 G0(boolean z10, boolean z11, boolean z12) {
        return b.a.f0(this, z10, z11, z12);
    }

    @Override // p182mc.r
    public i H(Collection collection) {
        return b.a.D(this, collection);
    }

    @Override // p126ic.H0
    public boolean H0(i iVar, Qb.c cVar) {
        return b.a.A(this, iVar, cVar);
    }

    @Override // p182mc.r
    public b I(d dVar) {
        return b.a.k(this, dVar);
    }

    @Override // p182mc.r
    public boolean I0(p pVar) {
        return b.a.E(this, pVar);
    }

    @Override // p182mc.r
    public f J(g gVar) {
        b.a.f(this, gVar);
        return null;
    }

    @Override // p182mc.r
    public boolean J0(j jVar) {
        n.g(jVar, "<this>");
        return x0(a(jVar));
    }

    @Override // p182mc.r
    public p182mc.l K(j jVar) {
        return b.a.c(this, jVar);
    }

    @Override // p126ic.H0
    public i K0(i iVar) {
        j jVarD;
        n.g(iVar, "<this>");
        j jVarE = e(iVar);
        return (jVarE == null || (jVarD = d(jVarE, true)) == null) ? iVar : jVarD;
    }

    @Override // p182mc.t
    public boolean L() {
        return b.a.M(this);
    }

    @Override // p182mc.r
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 u(j jVar, b bVar) {
        return b.a.j(this, jVar, bVar);
    }

    @Override // p182mc.r
    public int M(p pVar) {
        return b.a.h0(this, pVar);
    }

    @Override // p182mc.r
    public boolean N(i iVar) {
        n.g(iVar, "<this>");
        g gVarG0 = g0(iVar);
        if (gVarG0 == null) {
            return false;
        }
        J(gVarG0);
        return false;
    }

    @Override // p182mc.r
    public boolean O(p pVar) {
        return b.a.P(this, pVar);
    }

    @Override // p182mc.r
    public boolean P(p pVar) {
        return b.a.G(this, pVar);
    }

    @Override // p182mc.r
    public List Q(q qVar) {
        return b.a.x(this, qVar);
    }

    @Override // p182mc.r
    public boolean R(p pVar) {
        return b.a.F(this, pVar);
    }

    @Override // p182mc.r
    public Collection S(j jVar) {
        return b.a.i0(this, jVar);
    }

    @Override // p182mc.r
    public i T(d dVar) {
        return b.a.d0(this, dVar);
    }

    @Override // p182mc.r
    public boolean U(i iVar) {
        return b.a.Q(this, iVar);
    }

    @Override // p182mc.r
    public boolean V(i iVar) {
        return b.a.a0(this, iVar);
    }

    @Override // p182mc.r
    public boolean W(i iVar) {
        n.g(iVar, "<this>");
        return g0(iVar) != null;
    }

    @Override // p182mc.r
    public i X(i iVar) {
        n.g(iVar, "<this>");
        return k0(iVar, false);
    }

    @Override // p182mc.r
    public j Y(i iVar) {
        j jVarG;
        n.g(iVar, "<this>");
        g gVarG0 = g0(iVar);
        if (gVarG0 != null && (jVarG = g(gVarG0)) != null) {
            return jVarG;
        }
        j jVarE = e(iVar);
        n.d(jVarE);
        return jVarE;
    }

    @Override // p182mc.u
    public boolean Z(j jVar, j jVar2) {
        return b.a.C(this, jVar, jVar2);
    }

    @Override // p140jc.b, p182mc.r
    public p a(j jVar) {
        return b.a.n0(this, jVar);
    }

    @Override // p182mc.r
    public boolean a0(i iVar) {
        n.g(iVar, "<this>");
        return O(t(iVar)) && !U(iVar);
    }

    @Override // p140jc.b, p182mc.r
    public boolean b(m mVar) {
        return b.a.X(this, mVar);
    }

    @Override // p126ic.H0
    public boolean b0(p pVar) {
        return b.a.J(this, pVar);
    }

    @Override // p140jc.b, p182mc.r
    public boolean c(j jVar) {
        return b.a.V(this, jVar);
    }

    @Override // p182mc.r
    public j c0(i iVar) {
        j jVarH;
        n.g(iVar, "<this>");
        g gVarG0 = g0(iVar);
        if (gVarG0 != null && (jVarH = h(gVarG0)) != null) {
            return jVarH;
        }
        j jVarE = e(iVar);
        n.d(jVarE);
        return jVarE;
    }

    @Override // p182mc.r
    public boolean d0(i iVar) {
        n.g(iVar, "<this>");
        j jVarE = e(iVar);
        return (jVarE != null ? E(jVarE) : null) != null;
    }

    @Override // p182mc.r
    public boolean e0(p pVar) {
        return b.a.L(this, pVar);
    }

    @Override // p140jc.b, p182mc.r
    public d f(k kVar) {
        return b.a.d(this, kVar);
    }

    @Override // p182mc.r
    public boolean f0(i iVar) {
        n.g(iVar, "<this>");
        return E0(c0(iVar)) != E0(Y(iVar));
    }

    @Override // p182mc.r
    public g g0(i iVar) {
        return b.a.g(this, iVar);
    }

    @Override // p182mc.r
    public q h0(p pVar) {
        return b.a.v(this, pVar);
    }

    @Override // p182mc.r
    public List i(p pVar) {
        return b.a.q(this, pVar);
    }

    @Override // p182mc.r
    public boolean i0(i iVar) {
        n.g(iVar, "<this>");
        j jVarE = e(iVar);
        return (jVarE != null ? D(jVarE) : null) != null;
    }

    @Override // p126ic.H0
    public i j(q qVar) {
        return b.a.t(this, qVar);
    }

    @Override // p182mc.r
    public boolean j0(i iVar) {
        return b.a.O(this, iVar);
    }

    @Override // p182mc.r
    public boolean k(k kVar) {
        return b.a.S(this, kVar);
    }

    @Override // p182mc.r
    public i k0(i iVar, boolean z10) {
        return b.a.e0(this, iVar, z10);
    }

    @Override // p182mc.r
    public List l(i iVar) {
        return b.a.n(this, iVar);
    }

    @Override // p182mc.r
    public boolean l0(i iVar) {
        return b.a.U(this, iVar);
    }

    @Override // p182mc.r
    public int m(p182mc.l lVar) {
        n.g(lVar, "<this>");
        if (lVar instanceof j) {
            return G((i) lVar);
        }
        if (lVar instanceof a) {
            return ((a) lVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + E.b(lVar.getClass())).toString());
    }

    @Override // p182mc.r
    public i m0(m mVar) {
        return b.a.u(this, mVar);
    }

    @Override // p182mc.r
    public boolean n(i iVar) {
        return b.a.I(this, iVar);
    }

    @Override // p182mc.r
    public boolean n0(d dVar) {
        return b.a.R(this, dVar);
    }

    @Override // p182mc.r
    public boolean o(q qVar, p pVar) {
        return b.a.B(this, qVar, pVar);
    }

    @Override // p126ic.H0
    public l o0(p pVar) {
        return b.a.r(this, pVar);
    }

    @Override // p182mc.r
    public boolean p(d dVar) {
        return b.a.T(this, dVar);
    }

    @Override // p182mc.r
    public boolean p0(p pVar, p pVar2) {
        return b.a.a(this, pVar, pVar2);
    }

    @Override // p182mc.r
    public i q(i iVar, boolean z10) {
        return b.a.p0(this, iVar, z10);
    }

    @Override // p182mc.r
    public v q0(q qVar) {
        return b.a.z(this, qVar);
    }

    @Override // p182mc.r
    public m r(i iVar) {
        return b.a.i(this, iVar);
    }

    @Override // p182mc.r
    public List r0(j jVar, p pVar) {
        n.g(jVar, "<this>");
        n.g(pVar, "constructor");
        return null;
    }

    @Override // p126ic.H0
    public i s(i iVar) {
        return b.a.w(this, iVar);
    }

    @Override // p126ic.H0
    public Qb.d s0(p pVar) {
        return b.a.o(this, pVar);
    }

    @Override // p182mc.r
    public p t(i iVar) {
        n.g(iVar, "<this>");
        j jVarE = e(iVar);
        if (jVarE == null) {
            jVarE = c0(iVar);
        }
        return a(jVarE);
    }

    @Override // p182mc.r
    public k t0(e eVar) {
        return b.a.g0(this, eVar);
    }

    @Override // p182mc.r
    public m u0(j jVar, int i10) {
        n.g(jVar, "<this>");
        if (i10 < 0 || i10 >= G(jVar)) {
            return null;
        }
        return A0(jVar, i10);
    }

    @Override // p182mc.r
    public c v(d dVar) {
        return b.a.m0(this, dVar);
    }

    @Override // p182mc.r
    public boolean v0(j jVar) {
        return b.a.Z(this, jVar);
    }

    @Override // p182mc.r
    public v w(m mVar) {
        return b.a.y(this, mVar);
    }

    @Override // p182mc.r
    public boolean w0(i iVar) {
        n.g(iVar, "<this>");
        return !n.c(a(c0(iVar)), a(Y(iVar)));
    }

    @Override // p182mc.r
    public k x(j jVar) {
        k kVarT0;
        n.g(jVar, "<this>");
        e eVarE = E(jVar);
        return (eVarE == null || (kVarT0 = t0(eVarE)) == null) ? (k) jVar : kVarT0;
    }

    @Override // p182mc.r
    public boolean x0(p pVar) {
        return b.a.K(this, pVar);
    }

    @Override // p182mc.r
    public boolean y(p pVar) {
        return b.a.H(this, pVar);
    }

    @Override // p182mc.r
    public m y0(p182mc.l lVar, int i10) {
        n.g(lVar, "<this>");
        if (lVar instanceof k) {
            return A0((i) lVar, i10);
        }
        if (lVar instanceof a) {
            E e10 = ((a) lVar).get(i10);
            n.f(e10, "get(...)");
            return (m) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + E.b(lVar.getClass())).toString());
    }

    @Override // p126ic.H0
    public boolean z(p pVar) {
        return b.a.b0(this, pVar);
    }

    @Override // p182mc.r
    public boolean z0(j jVar) {
        n.g(jVar, "<this>");
        return R(a(jVar));
    }

    @Override // p182mc.r
    public k d(j jVar, boolean z10) {
        return b.a.q0(this, jVar, z10);
    }

    @Override // p182mc.r
    public k e(i iVar) {
        return b.a.h(this, iVar);
    }

    @Override // p182mc.r
    public k g(g gVar) {
        return b.a.o0(this, gVar);
    }

    @Override // p182mc.r
    public k h(g gVar) {
        return b.a.c0(this, gVar);
    }
}
