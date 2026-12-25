package Ub;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p126ic.u0;
import p126ic.v0;
import p140jc.AbstractC2585a;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements p140jc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jc.e.a f17524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p140jc.g f17525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p140jc.f f17526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function2 f17527e;

    public static final class a extends u0 {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p f17528l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, boolean z11, boolean z12, p pVar, p140jc.f fVar, p140jc.g gVar) {
            super(z10, z11, z12, true, pVar, fVar, gVar);
            this.f17528l = pVar;
        }

        @Override // p126ic.u0
        public boolean f(p182mc.i iVar, p182mc.i iVar2) {
            p026bb.n.g(iVar, "subType");
            p026bb.n.g(iVar2, "superType");
            if (!(iVar instanceof S)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iVar2 instanceof S) {
                return ((Boolean) this.f17528l.f17527e.w(iVar, iVar2)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public p(Map map, jc.e.a aVar, p140jc.g gVar, p140jc.f fVar, Function2 function2) {
        p026bb.n.g(aVar, "equalityAxioms");
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        p026bb.n.g(fVar, "kotlinTypePreparator");
        this.f17523a = map;
        this.f17524b = aVar;
        this.f17525c = gVar;
        this.f17526d = fVar;
        this.f17527e = function2;
    }

    private final boolean M0(v0 v0Var, v0 v0Var2) {
        if (this.f17524b.a(v0Var, v0Var2)) {
            return true;
        }
        Map map = this.f17523a;
        if (map == null) {
            return false;
        }
        v0 v0Var3 = (v0) map.get(v0Var);
        v0 v0Var4 = (v0) this.f17523a.get(v0Var2);
        return (v0Var3 != null && p026bb.n.c(v0Var3, v0Var2)) || (v0Var4 != null && p026bb.n.c(v0Var4, v0Var));
    }

    @Override // p182mc.r
    public p182mc.m A(p182mc.c cVar) {
        return jc.b.a.j0(this, cVar);
    }

    @Override // p182mc.r
    public p182mc.m A0(p182mc.i iVar, int i10) {
        return jc.b.a.m(this, iVar, i10);
    }

    @Override // p182mc.r
    public Collection B(p182mc.p pVar) {
        return jc.b.a.l0(this, pVar);
    }

    @Override // p182mc.r
    public u0.c B0(p182mc.j jVar) {
        return jc.b.a.k0(this, jVar);
    }

    @Override // p140jc.b
    public p182mc.i C(p182mc.j jVar, p182mc.j jVar2) {
        return jc.b.a.l(this, jVar, jVar2);
    }

    @Override // p182mc.r
    public boolean C0(p182mc.j jVar) {
        return jc.b.a.Y(this, jVar);
    }

    @Override // p182mc.r
    public p182mc.d D(p182mc.j jVar) {
        p026bb.n.g(jVar, "<this>");
        return f(x(jVar));
    }

    @Override // p126ic.H0
    public p209ob.l D0(p182mc.p pVar) {
        return jc.b.a.s(this, pVar);
    }

    @Override // p182mc.r
    public p182mc.e E(p182mc.j jVar) {
        return jc.b.a.e(this, jVar);
    }

    @Override // p182mc.r
    public boolean E0(p182mc.i iVar) {
        return jc.b.a.N(this, iVar);
    }

    @Override // p182mc.r
    public boolean F(p182mc.j jVar) {
        p026bb.n.g(jVar, "<this>");
        return E(jVar) != null;
    }

    @Override // p182mc.r
    public p182mc.q F0(p182mc.p pVar, int i10) {
        return jc.b.a.p(this, pVar, i10);
    }

    @Override // p182mc.r
    public int G(p182mc.i iVar) {
        return jc.b.a.b(this, iVar);
    }

    @Override // p182mc.o
    public u0 G0(boolean z10, boolean z11, boolean z12) {
        if (this.f17527e != null) {
            return new a(z10, z11, z12, this, this.f17526d, this.f17525c);
        }
        return AbstractC2585a.a(z10, z11, this, this.f17526d, this.f17525c);
    }

    @Override // p182mc.r
    public p182mc.i H(Collection collection) {
        return jc.b.a.D(this, collection);
    }

    @Override // p126ic.H0
    public boolean H0(p182mc.i iVar, Qb.c cVar) {
        return jc.b.a.A(this, iVar, cVar);
    }

    @Override // p182mc.r
    public p182mc.b I(p182mc.d dVar) {
        return jc.b.a.k(this, dVar);
    }

    @Override // p182mc.r
    public boolean I0(p182mc.p pVar) {
        return jc.b.a.E(this, pVar);
    }

    @Override // p182mc.r
    public p182mc.f J(p182mc.g gVar) {
        jc.b.a.f(this, gVar);
        return null;
    }

    @Override // p182mc.r
    public boolean J0(p182mc.j jVar) {
        p026bb.n.g(jVar, "<this>");
        return x0(a(jVar));
    }

    @Override // p182mc.r
    public p182mc.l K(p182mc.j jVar) {
        return jc.b.a.c(this, jVar);
    }

    @Override // p126ic.H0
    public p182mc.i K0(p182mc.i iVar) {
        p182mc.j jVarD;
        p026bb.n.g(iVar, "<this>");
        p182mc.j jVarE = e(iVar);
        return (jVarE == null || (jVarD = d(jVarE, true)) == null) ? iVar : jVarD;
    }

    @Override // p182mc.t
    public boolean L() {
        return jc.b.a.M(this);
    }

    @Override // p182mc.r
    public int M(p182mc.p pVar) {
        return jc.b.a.h0(this, pVar);
    }

    @Override // p182mc.r
    public boolean N(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        p182mc.g gVarG0 = g0(iVar);
        if (gVarG0 == null) {
            return false;
        }
        J(gVarG0);
        return false;
    }

    @Override // p182mc.r
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 u(p182mc.j jVar, p182mc.b bVar) {
        return jc.b.a.j(this, jVar, bVar);
    }

    @Override // p182mc.r
    public boolean O(p182mc.p pVar) {
        return jc.b.a.P(this, pVar);
    }

    @Override // p182mc.r
    public boolean P(p182mc.p pVar) {
        return jc.b.a.G(this, pVar);
    }

    @Override // p182mc.r
    public List Q(p182mc.q qVar) {
        return jc.b.a.x(this, qVar);
    }

    @Override // p182mc.r
    public boolean R(p182mc.p pVar) {
        return jc.b.a.F(this, pVar);
    }

    @Override // p182mc.r
    public Collection S(p182mc.j jVar) {
        return jc.b.a.i0(this, jVar);
    }

    @Override // p182mc.r
    public p182mc.i T(p182mc.d dVar) {
        return jc.b.a.d0(this, dVar);
    }

    @Override // p182mc.r
    public boolean U(p182mc.i iVar) {
        return jc.b.a.Q(this, iVar);
    }

    @Override // p182mc.r
    public boolean V(p182mc.i iVar) {
        return jc.b.a.a0(this, iVar);
    }

    @Override // p182mc.r
    public boolean W(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return g0(iVar) != null;
    }

    @Override // p182mc.r
    public p182mc.i X(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return k0(iVar, false);
    }

    @Override // p182mc.r
    public p182mc.j Y(p182mc.i iVar) {
        p182mc.j jVarG;
        p026bb.n.g(iVar, "<this>");
        p182mc.g gVarG0 = g0(iVar);
        if (gVarG0 != null && (jVarG = g(gVarG0)) != null) {
            return jVarG;
        }
        p182mc.j jVarE = e(iVar);
        p026bb.n.d(jVarE);
        return jVarE;
    }

    @Override // p182mc.u
    public boolean Z(p182mc.j jVar, p182mc.j jVar2) {
        return jc.b.a.C(this, jVar, jVar2);
    }

    @Override // p140jc.b, p182mc.r
    public p182mc.p a(p182mc.j jVar) {
        return jc.b.a.n0(this, jVar);
    }

    @Override // p182mc.r
    public boolean a0(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return O(t(iVar)) && !U(iVar);
    }

    @Override // p140jc.b, p182mc.r
    public boolean b(p182mc.m mVar) {
        return jc.b.a.X(this, mVar);
    }

    @Override // p126ic.H0
    public boolean b0(p182mc.p pVar) {
        return jc.b.a.J(this, pVar);
    }

    @Override // p140jc.b, p182mc.r
    public boolean c(p182mc.j jVar) {
        return jc.b.a.V(this, jVar);
    }

    @Override // p182mc.r
    public p182mc.j c0(p182mc.i iVar) {
        p182mc.j jVarH;
        p026bb.n.g(iVar, "<this>");
        p182mc.g gVarG0 = g0(iVar);
        if (gVarG0 != null && (jVarH = h(gVarG0)) != null) {
            return jVarH;
        }
        p182mc.j jVarE = e(iVar);
        p026bb.n.d(jVarE);
        return jVarE;
    }

    @Override // p182mc.r
    public boolean d0(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        p182mc.j jVarE = e(iVar);
        return (jVarE != null ? E(jVarE) : null) != null;
    }

    @Override // p182mc.r
    public boolean e0(p182mc.p pVar) {
        return jc.b.a.L(this, pVar);
    }

    @Override // p140jc.b, p182mc.r
    public p182mc.d f(p182mc.k kVar) {
        return jc.b.a.d(this, kVar);
    }

    @Override // p182mc.r
    public boolean f0(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return E0(c0(iVar)) != E0(Y(iVar));
    }

    @Override // p182mc.r
    public p182mc.g g0(p182mc.i iVar) {
        return jc.b.a.g(this, iVar);
    }

    @Override // p182mc.r
    public p182mc.q h0(p182mc.p pVar) {
        return jc.b.a.v(this, pVar);
    }

    @Override // p182mc.r
    public List i(p182mc.p pVar) {
        return jc.b.a.q(this, pVar);
    }

    @Override // p182mc.r
    public boolean i0(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        p182mc.j jVarE = e(iVar);
        return (jVarE != null ? D(jVarE) : null) != null;
    }

    @Override // p126ic.H0
    public p182mc.i j(p182mc.q qVar) {
        return jc.b.a.t(this, qVar);
    }

    @Override // p182mc.r
    public boolean j0(p182mc.i iVar) {
        return jc.b.a.O(this, iVar);
    }

    @Override // p182mc.r
    public boolean k(p182mc.k kVar) {
        return jc.b.a.S(this, kVar);
    }

    @Override // p182mc.r
    public p182mc.i k0(p182mc.i iVar, boolean z10) {
        return jc.b.a.e0(this, iVar, z10);
    }

    @Override // p182mc.r
    public List l(p182mc.i iVar) {
        return jc.b.a.n(this, iVar);
    }

    @Override // p182mc.r
    public boolean l0(p182mc.i iVar) {
        return jc.b.a.U(this, iVar);
    }

    @Override // p182mc.r
    public int m(p182mc.l lVar) {
        p026bb.n.g(lVar, "<this>");
        if (lVar instanceof p182mc.j) {
            return G((p182mc.i) lVar);
        }
        if (lVar instanceof p182mc.a) {
            return ((p182mc.a) lVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + E.b(lVar.getClass())).toString());
    }

    @Override // p182mc.r
    public p182mc.i m0(p182mc.m mVar) {
        return jc.b.a.u(this, mVar);
    }

    @Override // p182mc.r
    public boolean n(p182mc.i iVar) {
        return jc.b.a.I(this, iVar);
    }

    @Override // p182mc.r
    public boolean n0(p182mc.d dVar) {
        return jc.b.a.R(this, dVar);
    }

    @Override // p182mc.r
    public boolean o(p182mc.q qVar, p182mc.p pVar) {
        return jc.b.a.B(this, qVar, pVar);
    }

    @Override // p126ic.H0
    public p209ob.l o0(p182mc.p pVar) {
        return jc.b.a.r(this, pVar);
    }

    @Override // p182mc.r
    public boolean p(p182mc.d dVar) {
        return jc.b.a.T(this, dVar);
    }

    @Override // p182mc.r
    public boolean p0(p182mc.p pVar, p182mc.p pVar2) {
        p026bb.n.g(pVar, "c1");
        p026bb.n.g(pVar2, "c2");
        if (!(pVar instanceof v0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (pVar2 instanceof v0) {
            return jc.b.a.a(this, pVar, pVar2) || M0((v0) pVar, (v0) pVar2);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // p182mc.r
    public p182mc.i q(p182mc.i iVar, boolean z10) {
        return jc.b.a.p0(this, iVar, z10);
    }

    @Override // p182mc.r
    public p182mc.v q0(p182mc.q qVar) {
        return jc.b.a.z(this, qVar);
    }

    @Override // p182mc.r
    public p182mc.m r(p182mc.i iVar) {
        return jc.b.a.i(this, iVar);
    }

    @Override // p182mc.r
    public List r0(p182mc.j jVar, p182mc.p pVar) {
        p026bb.n.g(jVar, "<this>");
        p026bb.n.g(pVar, "constructor");
        return null;
    }

    @Override // p126ic.H0
    public p182mc.i s(p182mc.i iVar) {
        return jc.b.a.w(this, iVar);
    }

    @Override // p126ic.H0
    public Qb.d s0(p182mc.p pVar) {
        return jc.b.a.o(this, pVar);
    }

    @Override // p182mc.r
    public p182mc.p t(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        p182mc.j jVarE = e(iVar);
        if (jVarE == null) {
            jVarE = c0(iVar);
        }
        return a(jVarE);
    }

    @Override // p182mc.r
    public p182mc.k t0(p182mc.e eVar) {
        return jc.b.a.g0(this, eVar);
    }

    @Override // p182mc.r
    public p182mc.m u0(p182mc.j jVar, int i10) {
        p026bb.n.g(jVar, "<this>");
        if (i10 < 0 || i10 >= G(jVar)) {
            return null;
        }
        return A0(jVar, i10);
    }

    @Override // p182mc.r
    public p182mc.c v(p182mc.d dVar) {
        return jc.b.a.m0(this, dVar);
    }

    @Override // p182mc.r
    public boolean v0(p182mc.j jVar) {
        return jc.b.a.Z(this, jVar);
    }

    @Override // p182mc.r
    public p182mc.v w(p182mc.m mVar) {
        return jc.b.a.y(this, mVar);
    }

    @Override // p182mc.r
    public boolean w0(p182mc.i iVar) {
        p026bb.n.g(iVar, "<this>");
        return !p026bb.n.c(a(c0(iVar)), a(Y(iVar)));
    }

    @Override // p182mc.r
    public p182mc.k x(p182mc.j jVar) {
        p182mc.k kVarT0;
        p026bb.n.g(jVar, "<this>");
        p182mc.e eVarE = E(jVar);
        return (eVarE == null || (kVarT0 = t0(eVarE)) == null) ? (p182mc.k) jVar : kVarT0;
    }

    @Override // p182mc.r
    public boolean x0(p182mc.p pVar) {
        return jc.b.a.K(this, pVar);
    }

    @Override // p182mc.r
    public boolean y(p182mc.p pVar) {
        return jc.b.a.H(this, pVar);
    }

    @Override // p182mc.r
    public p182mc.m y0(p182mc.l lVar, int i10) {
        p026bb.n.g(lVar, "<this>");
        if (lVar instanceof p182mc.k) {
            return A0((p182mc.i) lVar, i10);
        }
        if (lVar instanceof p182mc.a) {
            E e10 = ((p182mc.a) lVar).get(i10);
            p026bb.n.f(e10, "get(...)");
            return (p182mc.m) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + E.b(lVar.getClass())).toString());
    }

    @Override // p126ic.H0
    public boolean z(p182mc.p pVar) {
        return jc.b.a.b0(this, pVar);
    }

    @Override // p182mc.r
    public boolean z0(p182mc.j jVar) {
        p026bb.n.g(jVar, "<this>");
        return R(a(jVar));
    }

    @Override // p182mc.r
    public p182mc.k d(p182mc.j jVar, boolean z10) {
        return jc.b.a.q0(this, jVar, z10);
    }

    @Override // p182mc.r
    public p182mc.k e(p182mc.i iVar) {
        return jc.b.a.h(this, iVar);
    }

    @Override // p182mc.r
    public p182mc.k g(p182mc.g gVar) {
        return jc.b.a.o0(this, gVar);
    }

    @Override // p182mc.r
    public p182mc.k h(p182mc.g gVar) {
        return jc.b.a.c0(this, gVar);
    }
}
