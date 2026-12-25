package Fb;

import Db.p;
import Hb.A;
import Hb.C;
import Hb.v;
import Hb.x;
import Hb.y;
import Na.AbstractC1199u;
import Na.K;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p126ic.A0;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.D0;
import p126ic.I0;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.Y;
import p126ic.r0;
import p126ic.s0;
import p126ic.v0;
import p154kc.l;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.m0;
import p265sb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Db.k f5570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f5571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f5572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A0 f5573d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(Db.k kVar, p pVar) {
        n.g(kVar, "c");
        n.g(pVar, "typeParameterResolver");
        this.f5570a = kVar;
        this.f5571b = pVar;
        g gVar = new g();
        this.f5572c = gVar;
        this.f5573d = new A0(gVar, null, 2, 0 == true ? 1 : 0);
    }

    private final boolean b(Hb.j jVar, InterfaceC2931e interfaceC2931e) {
        N0 n0O;
        if (!A.a((x) AbstractC1199u.x0(jVar.B()))) {
            return false;
        }
        List listB = p237qb.d.f42216a.b(interfaceC2931e).n().b();
        n.f(listB, "getParameters(...)");
        m0 m0Var = (m0) AbstractC1199u.x0(listB);
        return (m0Var == null || (n0O = m0Var.o()) == null || n0O == N0.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    private final List c(Hb.j jVar, a aVar, v0 v0Var) {
        boolean z10;
        if (!jVar.v()) {
            if (jVar.B().isEmpty()) {
                List listB = v0Var.b();
                n.f(listB, "getParameters(...)");
                z10 = listB.isEmpty() ? false : true;
            }
        }
        List listB2 = v0Var.b();
        n.f(listB2, "getParameters(...)");
        if (z10) {
            return d(jVar, listB2, v0Var, aVar);
        }
        if (listB2.size() != jVar.B().size()) {
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB2, 10));
            Iterator it = listB2.iterator();
            while (it.hasNext()) {
                arrayList.add(new D0(l.d(p154kc.k.f38679l0, ((m0) it.next()).getName().f())));
            }
            return AbstractC1199u.U0(arrayList);
        }
        Iterable<K> iterableA1 = AbstractC1199u.a1(jVar.B());
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(iterableA1, 10));
        for (K k10 : iterableA1) {
            int iA = k10.a();
            x xVar = (x) k10.b();
            listB2.size();
            m0 m0Var = (m0) listB2.get(iA);
            a aVarB = b.b(I0.COMMON, false, false, null, 7, null);
            n.d(m0Var);
            arrayList2.add(q(xVar, aVarB, m0Var));
        }
        return AbstractC1199u.U0(arrayList2);
    }

    private final List d(Hb.j jVar, List list, v0 v0Var, a aVar) {
        Hb.j jVar2;
        v0 v0Var2;
        a aVar2;
        B0 b0A;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            if (p196nc.d.q(m0Var, null, aVar.c())) {
                b0A = J0.t(m0Var, aVar);
                jVar2 = jVar;
                v0Var2 = v0Var;
                aVar2 = aVar;
            } else {
                jVar2 = jVar;
                v0Var2 = v0Var;
                aVar2 = aVar;
                b0A = this.f5572c.a(m0Var, aVar2.j(jVar2.v()), this.f5573d, new Y(this.f5570a.e(), new d(this, m0Var, aVar2, v0Var2, jVar2)));
            }
            arrayList.add(b0A);
            aVar = aVar2;
            v0Var = v0Var2;
            jVar = jVar2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S e(e eVar, m0 m0Var, a aVar, v0 v0Var, Hb.j jVar) {
        A0 a10 = eVar.f5573d;
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        return a10.e(m0Var, aVar.k(interfaceC2934hR != null ? interfaceC2934hR.r() : null).j(jVar.v()));
    }

    private final AbstractC2530d0 f(Hb.j jVar, a aVar, AbstractC2530d0 abstractC2530d0) {
        Hb.j jVar2;
        r0 r0VarB;
        if (abstractC2530d0 == null || (r0VarB = abstractC2530d0.T0()) == null) {
            jVar2 = jVar;
            r0VarB = s0.b(new Db.g(this.f5570a, jVar2, false, 4, null));
        } else {
            jVar2 = jVar;
        }
        r0 r0Var = r0VarB;
        v0 v0VarG = g(jVar2, aVar);
        if (v0VarG == null) {
            return null;
        }
        boolean zJ = j(aVar);
        return (n.c(abstractC2530d0 != null ? abstractC2530d0.U0() : null, v0VarG) && !jVar2.v() && zJ) ? abstractC2530d0.Y0(true) : V.k(r0Var, v0VarG, c(jVar2, aVar, v0VarG), zJ, null, 16, null);
    }

    private final v0 g(Hb.j jVar, a aVar) {
        v0 v0VarN;
        Hb.i iVarD = jVar.d();
        if (iVarD == null) {
            return h(jVar);
        }
        if (!(iVarD instanceof Hb.g)) {
            if (iVarD instanceof y) {
                m0 m0VarA = this.f5571b.a((y) iVarD);
                if (m0VarA != null) {
                    return m0VarA.n();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + iVarD);
        }
        Hb.g gVar = (Hb.g) iVarD;
        Qb.c cVarF = gVar.f();
        if (cVarF != null) {
            InterfaceC2931e interfaceC2931eK = k(jVar, aVar, cVarF);
            if (interfaceC2931eK == null) {
                interfaceC2931eK = this.f5570a.a().n().a(gVar);
            }
            return (interfaceC2931eK == null || (v0VarN = interfaceC2931eK.n()) == null) ? h(jVar) : v0VarN;
        }
        throw new AssertionError("Class type should have a FQ name: " + iVarD);
    }

    private final v0 h(Hb.j jVar) {
        v0 v0VarN = this.f5570a.a().b().f().r().d(Qb.b.f13822d.c(new Qb.c(jVar.L())), AbstractC1199u.e(0)).n();
        n.f(v0VarN, "getTypeConstructor(...)");
        return v0VarN;
    }

    private final boolean i(N0 n10, m0 m0Var) {
        return (m0Var.o() == N0.INVARIANT || n10 == m0Var.o()) ? false : true;
    }

    private final boolean j(a aVar) {
        return (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.h() || aVar.b() == I0.SUPERTYPE) ? false : true;
    }

    private final InterfaceC2931e k(Hb.j jVar, a aVar, Qb.c cVar) {
        if (aVar.h() && n.c(cVar, f.f5574a)) {
            return this.f5570a.a().p().d();
        }
        p237qb.d dVar = p237qb.d.f42216a;
        InterfaceC2931e interfaceC2931eF = p237qb.d.f(dVar, cVar, this.f5570a.d().p(), null, 4, null);
        if (interfaceC2931eF == null) {
            return null;
        }
        return (dVar.d(interfaceC2931eF) && (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.b() == I0.SUPERTYPE || b(jVar, interfaceC2931eF))) ? dVar.b(interfaceC2931eF) : interfaceC2931eF;
    }

    public static /* synthetic */ S m(e eVar, Hb.f fVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return eVar.l(fVar, aVar, z10);
    }

    private final S n(Hb.j jVar, a aVar) {
        boolean z10 = (aVar.h() || aVar.b() == I0.SUPERTYPE) ? false : true;
        boolean zV = jVar.v();
        if (!zV && !z10) {
            AbstractC2530d0 abstractC2530d0F = f(jVar, aVar, null);
            return abstractC2530d0F != null ? abstractC2530d0F : o(jVar);
        }
        AbstractC2530d0 abstractC2530d0F2 = f(jVar, aVar.l(c.FLEXIBLE_LOWER_BOUND), null);
        if (abstractC2530d0F2 == null) {
            return o(jVar);
        }
        AbstractC2530d0 abstractC2530d0F3 = f(jVar, aVar.l(c.FLEXIBLE_UPPER_BOUND), abstractC2530d0F2);
        if (abstractC2530d0F3 == null) {
            return o(jVar);
        }
        return zV ? new k(abstractC2530d0F2, abstractC2530d0F3) : V.e(abstractC2530d0F2, abstractC2530d0F3);
    }

    private static final p154kc.i o(Hb.j jVar) {
        return l.d(p154kc.k.f38692v, jVar.I());
    }

    private final B0 q(x xVar, a aVar, m0 m0Var) {
        if (!(xVar instanceof C)) {
            return new D0(N0.INVARIANT, p(xVar, aVar));
        }
        C c10 = (C) xVar;
        x xVarY = c10.y();
        N0 n10 = c10.P() ? N0.OUT_VARIANCE : N0.IN_VARIANCE;
        if (xVarY == null || i(n10, m0Var)) {
            B0 b0T = J0.t(m0Var, aVar);
            n.f(b0T, "makeStarProjection(...)");
            return b0T;
        }
        p265sb.c cVarA = Ab.V.a(this.f5570a, c10);
        S sP = p(xVarY, b.b(I0.COMMON, false, false, null, 7, null));
        if (cVarA != null) {
            sP = p196nc.d.C(sP, p265sb.h.f43060m.a(AbstractC1199u.E0(sP.getAnnotations(), cVarA)));
        }
        return p196nc.d.k(sP, n10, m0Var);
    }

    public final S l(Hb.f fVar, a aVar, boolean z10) {
        n.g(fVar, "arrayType");
        n.g(aVar, "attr");
        x xVarJ = fVar.j();
        v vVar = xVarJ instanceof v ? (v) xVarJ : null;
        p209ob.l type = vVar != null ? vVar.getType() : null;
        Db.g gVar = new Db.g(this.f5570a, fVar, true);
        if (type != null) {
            AbstractC2530d0 abstractC2530d0P = this.f5570a.d().p().P(type);
            n.d(abstractC2530d0P);
            S sC = p196nc.d.C(abstractC2530d0P, new o(abstractC2530d0P.getAnnotations(), gVar));
            n.e(sC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) sC;
            return aVar.h() ? abstractC2530d0 : V.e(abstractC2530d0, abstractC2530d0.Y0(true));
        }
        S sP = p(xVarJ, b.b(I0.COMMON, aVar.h(), false, null, 6, null));
        if (aVar.h()) {
            AbstractC2530d0 abstractC2530d0N = this.f5570a.d().p().n(z10 ? N0.OUT_VARIANCE : N0.INVARIANT, sP, gVar);
            n.f(abstractC2530d0N, "getArrayType(...)");
            return abstractC2530d0N;
        }
        AbstractC2530d0 abstractC2530d0N2 = this.f5570a.d().p().n(N0.INVARIANT, sP, gVar);
        n.f(abstractC2530d0N2, "getArrayType(...)");
        return V.e(abstractC2530d0N2, this.f5570a.d().p().n(N0.OUT_VARIANCE, sP, gVar).Y0(true));
    }

    public final S p(x xVar, a aVar) {
        S sP;
        n.g(aVar, "attr");
        if (xVar instanceof v) {
            p209ob.l type = ((v) xVar).getType();
            AbstractC2530d0 abstractC2530d0S = type != null ? this.f5570a.d().p().S(type) : this.f5570a.d().p().a0();
            n.d(abstractC2530d0S);
            return abstractC2530d0S;
        }
        if (xVar instanceof Hb.j) {
            return n((Hb.j) xVar, aVar);
        }
        if (xVar instanceof Hb.f) {
            return m(this, (Hb.f) xVar, aVar, false, 4, null);
        }
        if (xVar instanceof C) {
            x xVarY = ((C) xVar).y();
            if (xVarY != null && (sP = p(xVarY, aVar)) != null) {
                return sP;
            }
            AbstractC2530d0 abstractC2530d0Z = this.f5570a.d().p().z();
            n.f(abstractC2530d0Z, "getDefaultBound(...)");
            return abstractC2530d0Z;
        }
        if (xVar == null) {
            AbstractC2530d0 abstractC2530d0Z2 = this.f5570a.d().p().z();
            n.f(abstractC2530d0Z2, "getDefaultBound(...)");
            return abstractC2530d0Z2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + xVar);
    }
}
