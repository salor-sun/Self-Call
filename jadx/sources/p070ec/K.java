package p070ec;

import Lb.e;
import Lb.k;
import Lb.l;
import Lb.o;
import Lb.r;
import Lb.s;
import Lb.v;
import Lb.y;
import Na.AbstractC1199u;
import Nb.b;
import Nb.g;
import Nb.i;
import Qb.f;
import Sb.p;
import Ub.h;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p026bb.n;
import p098gc.C2438a;
import p098gc.C2440c;
import p098gc.C2450m;
import p098gc.O;
import p098gc.P;
import p098gc.T;
import p112hc.j;
import p126ic.S;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.Z;
import p251rb.c0;
import p251rb.g0;
import p251rb.h0;
import p251rb.l0;
import p251rb.t0;
import p293ub.L;
import p293ub.M;
import p293ub.V;

/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2374p f34667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2365g f34668b;

    public K(C2374p c2374p) {
        n.g(c2374p, "c");
        this.f34667a = c2374p;
        this.f34668b = new C2365g(c2374p.c().q(), c2374p.c().r());
    }

    private final c0 A(r rVar, C2374p c2374p, InterfaceC2927a interfaceC2927a, int i10) {
        return h.b(interfaceC2927a, c2374p.i().u(rVar), null, p265sb.h.f43060m.b(), i10);
    }

    private final List B(List list, p pVar, EnumC2362d enumC2362d) {
        InterfaceC2939m interfaceC2939mE = this.f34667a.e();
        n.e(interfaceC2939mE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC2927a interfaceC2927a = (InterfaceC2927a) interfaceC2939mE;
        InterfaceC2939m interfaceC2939mB = interfaceC2927a.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        N nI = i(interfaceC2939mB);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            v vVar = (v) obj;
            int iK = vVar.Q() ? vVar.K() : 0;
            p265sb.h hVarB = (nI == null || !b.f11708c.d(iK).booleanValue()) ? p265sb.h.f43060m.b() : new T(this.f34667a.h(), new H(this, nI, pVar, enumC2362d, i10, vVar));
            f fVarB = L.b(this.f34667a.g(), vVar.L());
            S sU = this.f34667a.i().u(g.q(vVar, this.f34667a.j()));
            Boolean boolD = b.f11697H.d(iK);
            n.f(boolD, "get(...)");
            boolean zBooleanValue = boolD.booleanValue();
            Boolean boolD2 = b.f11698I.d(iK);
            n.f(boolD2, "get(...)");
            boolean zBooleanValue2 = boolD2.booleanValue();
            Boolean boolD3 = b.f11699J.d(iK);
            n.f(boolD3, "get(...)");
            boolean zBooleanValue3 = boolD3.booleanValue();
            r rVarT = g.t(vVar, this.f34667a.j());
            S sU2 = rVarT != null ? this.f34667a.i().u(rVarT) : null;
            h0 h0Var = h0.f42540a;
            n.f(h0Var, "NO_SOURCE");
            InterfaceC2927a interfaceC2927a2 = interfaceC2927a;
            arrayList.add(new V(interfaceC2927a2, null, i10, hVarB, fVarB, sU, zBooleanValue, zBooleanValue2, zBooleanValue3, sU2, h0Var));
            interfaceC2927a = interfaceC2927a2;
            i10 = i11;
        }
        return AbstractC1199u.U0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C(K k10, N n10, p pVar, EnumC2362d enumC2362d, int i10, v vVar) {
        return AbstractC1199u.U0(k10.f34667a.c().d().k(n10, pVar, enumC2362d, i10, vVar));
    }

    private final N i(InterfaceC2939m interfaceC2939m) {
        if (interfaceC2939m instanceof N) {
            return new N.b(((N) interfaceC2939m).f(), this.f34667a.g(), this.f34667a.j(), this.f34667a.d());
        }
        if (interfaceC2939m instanceof C2450m) {
            return ((C2450m) interfaceC2939m).p1();
        }
        return null;
    }

    private final p265sb.h j(p pVar, int i10, EnumC2362d enumC2362d) {
        return !b.f11708c.d(i10).booleanValue() ? p265sb.h.f43060m.b() : new T(this.f34667a.h(), new E(this, pVar, enumC2362d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(K k10, p pVar, EnumC2362d enumC2362d) {
        N nI = k10.i(k10.f34667a.e());
        List listU0 = nI != null ? AbstractC1199u.U0(k10.f34667a.c().d().c(nI, pVar, enumC2362d)) : null;
        return listU0 == null ? AbstractC1199u.l() : listU0;
    }

    private final c0 l() {
        InterfaceC2939m interfaceC2939mE = this.f34667a.e();
        InterfaceC2931e interfaceC2931e = interfaceC2939mE instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mE : null;
        if (interfaceC2931e != null) {
            return interfaceC2931e.Q0();
        }
        return null;
    }

    private final p265sb.h m(o oVar, boolean z10) {
        return !b.f11708c.d(oVar.e0()).booleanValue() ? p265sb.h.f43060m.b() : new T(this.f34667a.h(), new F(this, z10, oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(K k10, boolean z10, o oVar) {
        List listU0;
        N nI = k10.i(k10.f34667a.e());
        if (nI != null) {
            listU0 = z10 ? AbstractC1199u.U0(k10.f34667a.c().d().e(nI, oVar)) : AbstractC1199u.U0(k10.f34667a.c().d().a(nI, oVar));
        } else {
            listU0 = null;
        }
        return listU0 == null ? AbstractC1199u.l() : listU0;
    }

    private final p265sb.h o(p pVar, EnumC2362d enumC2362d) {
        return new C2438a(this.f34667a.h(), new G(this, pVar, enumC2362d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(K k10, p pVar, EnumC2362d enumC2362d) {
        N nI = k10.i(k10.f34667a.e());
        List listF = nI != null ? k10.f34667a.c().d().f(nI, pVar, enumC2362d) : null;
        return listF == null ? AbstractC1199u.l() : listF;
    }

    private final void q(O o10, c0 c0Var, c0 c0Var2, List list, List list2, List list3, S s10, E e10, AbstractC2946u abstractC2946u, Map map) {
        o10.v1(c0Var, c0Var2, list, list2, list3, s10, e10, abstractC2946u, map);
    }

    private final int t(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j v(K k10, o oVar, p098gc.N n10) {
        return k10.f34667a.h().h(new I(k10, oVar, n10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wb.g w(K k10, o oVar, p098gc.N n10) {
        N nI = k10.i(k10.f34667a.e());
        n.d(nI);
        InterfaceC2363e interfaceC2363eD = k10.f34667a.c().d();
        S sE = n10.e();
        n.f(sE, "getReturnType(...)");
        return (Wb.g) interfaceC2363eD.i(nI, oVar, sE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j x(K k10, o oVar, p098gc.N n10) {
        return k10.f34667a.h().h(new J(k10, oVar, n10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wb.g y(K k10, o oVar, p098gc.N n10) {
        N nI = k10.i(k10.f34667a.e());
        n.d(nI);
        InterfaceC2363e interfaceC2363eD = k10.f34667a.c().d();
        S sE = n10.e();
        n.f(sE, "getReturnType(...)");
        return (Wb.g) interfaceC2363eD.d(nI, oVar, sE);
    }

    public final InterfaceC2930d r(e eVar, boolean z10) {
        n.g(eVar, "proto");
        InterfaceC2939m interfaceC2939mE = this.f34667a.e();
        n.e(interfaceC2939mE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) interfaceC2939mE;
        int iN = eVar.N();
        EnumC2362d enumC2362d = EnumC2362d.FUNCTION;
        C2440c c2440c = new C2440c(interfaceC2931e, null, j(eVar, iN, enumC2362d), z10, InterfaceC2928b.a.DECLARATION, eVar, this.f34667a.g(), this.f34667a.j(), this.f34667a.k(), this.f34667a.d(), null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, null);
        K kF = C2374p.b(this.f34667a, c2440c, AbstractC1199u.l(), null, null, null, null, 60, null).f();
        List listQ = eVar.Q();
        n.f(listQ, "getValueParameterList(...)");
        c2440c.x1(kF.B(listQ, eVar, enumC2362d), P.a(O.f34683a, (y) b.f11709d.d(eVar.N())));
        c2440c.n1(interfaceC2931e.r());
        c2440c.d1(interfaceC2931e.o0());
        c2440c.f1(!b.f11720o.d(eVar.N()).booleanValue());
        return c2440c;
    }

    public final g0 s(Lb.j jVar) {
        S sU;
        n.g(jVar, "proto");
        int iG0 = jVar.w0() ? jVar.g0() : t(jVar.i0());
        EnumC2362d enumC2362d = EnumC2362d.FUNCTION;
        p265sb.h hVarJ = j(jVar, iG0, enumC2362d);
        p265sb.h hVarO = g.g(jVar) ? o(jVar, enumC2362d) : p265sb.h.f43060m.b();
        O o10 = new O(this.f34667a.e(), null, hVarJ, L.b(this.f34667a.g(), jVar.h0()), P.b(O.f34683a, (k) b.f11721p.d(iG0)), jVar, this.f34667a.g(), this.f34667a.j(), n.c(Yb.e.o(this.f34667a.e()).b(L.b(this.f34667a.g(), jVar.h0())), Q.f34695a) ? i.f11744b.b() : this.f34667a.k(), this.f34667a.d(), null, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, null);
        C2374p c2374p = this.f34667a;
        List listP0 = jVar.p0();
        n.f(listP0, "getTypeParameterList(...)");
        C2374p c2374pB = C2374p.b(c2374p, o10, listP0, null, null, null, null, 60, null);
        r rVarK = g.k(jVar, this.f34667a.j());
        c0 c0VarI = (rVarK == null || (sU = c2374pB.i().u(rVarK)) == null) ? null : h.i(o10, sU, hVarO);
        c0 c0VarL = l();
        List listC = g.c(jVar, this.f34667a.j());
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listC) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            c0 c0VarA = A((r) obj, c2374pB, o10, i10);
            if (c0VarA != null) {
                arrayList.add(c0VarA);
            }
            i10 = i11;
        }
        List listM = c2374pB.i().m();
        K kF = c2374pB.f();
        List listT0 = jVar.t0();
        n.f(listT0, "getValueParameterList(...)");
        List listB = kF.B(listT0, jVar, EnumC2362d.FUNCTION);
        S sU2 = c2374pB.i().u(g.m(jVar, this.f34667a.j()));
        O o11 = O.f34683a;
        q(o10, c0VarI, c0VarL, arrayList, listM, listB, sU2, o11.b((l) b.f11710e.d(iG0)), P.a(o11, (y) b.f11709d.d(iG0)), Na.O.i());
        Boolean boolD = b.f11722q.d(iG0);
        n.f(boolD, "get(...)");
        o10.m1(boolD.booleanValue());
        Boolean boolD2 = b.f11723r.d(iG0);
        n.f(boolD2, "get(...)");
        o10.j1(boolD2.booleanValue());
        Boolean boolD3 = b.f11726u.d(iG0);
        n.f(boolD3, "get(...)");
        o10.e1(boolD3.booleanValue());
        Boolean boolD4 = b.f11724s.d(iG0);
        n.f(boolD4, "get(...)");
        o10.l1(boolD4.booleanValue());
        Boolean boolD5 = b.f11725t.d(iG0);
        n.f(boolD5, "get(...)");
        o10.p1(boolD5.booleanValue());
        Boolean boolD6 = b.f11727v.d(iG0);
        n.f(boolD6, "get(...)");
        o10.o1(boolD6.booleanValue());
        Boolean boolD7 = b.f11728w.d(iG0);
        n.f(boolD7, "get(...)");
        o10.d1(boolD7.booleanValue());
        o10.f1(!b.f11729x.d(iG0).booleanValue());
        Pair pairA = this.f34667a.c().h().a(jVar, o10, this.f34667a.j(), c2374pB.i());
        if (pairA != null) {
            o10.b1((InterfaceC2927a.InterfaceC0567a) pairA.c(), pairA.d());
        }
        return o10;
    }

    public final Z u(o oVar) {
        b.d dVar;
        L lD;
        L l10;
        boolean z10;
        M m10;
        S sU;
        n.g(oVar, "proto");
        int iE0 = oVar.s0() ? oVar.e0() : t(oVar.h0());
        InterfaceC2939m interfaceC2939mE = this.f34667a.e();
        p265sb.h hVarJ = j(oVar, iE0, EnumC2362d.PROPERTY);
        O o10 = O.f34683a;
        E eB = o10.b((l) b.f11710e.d(iE0));
        AbstractC2946u abstractC2946uA = P.a(o10, (y) b.f11709d.d(iE0));
        Boolean boolD = b.f11730y.d(iE0);
        n.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        f fVarB = L.b(this.f34667a.g(), oVar.g0());
        InterfaceC2928b.a aVarB = P.b(o10, (k) b.f11721p.d(iE0));
        Boolean boolD2 = b.f11692C.d(iE0);
        n.f(boolD2, "get(...)");
        boolean zBooleanValue2 = boolD2.booleanValue();
        Boolean boolD3 = b.f11691B.d(iE0);
        n.f(boolD3, "get(...)");
        boolean zBooleanValue3 = boolD3.booleanValue();
        Boolean boolD4 = b.f11694E.d(iE0);
        n.f(boolD4, "get(...)");
        boolean zBooleanValue4 = boolD4.booleanValue();
        Boolean boolD5 = b.f11695F.d(iE0);
        n.f(boolD5, "get(...)");
        boolean zBooleanValue5 = boolD5.booleanValue();
        Boolean boolD6 = b.f11696G.d(iE0);
        n.f(boolD6, "get(...)");
        int i10 = iE0;
        p098gc.N n10 = new p098gc.N(interfaceC2939mE, null, hVarJ, eB, abstractC2946uA, zBooleanValue, fVarB, aVarB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolD6.booleanValue(), oVar, this.f34667a.g(), this.f34667a.j(), this.f34667a.k(), this.f34667a.d());
        C2374p c2374p = this.f34667a;
        List listQ0 = oVar.q0();
        n.f(listQ0, "getTypeParameterList(...)");
        C2374p c2374pB = C2374p.b(c2374p, n10, listQ0, null, null, null, null, 60, null);
        Boolean boolD7 = b.f11731z.d(i10);
        n.f(boolD7, "get(...)");
        boolean zBooleanValue6 = boolD7.booleanValue();
        p265sb.h hVarO = (zBooleanValue6 && g.h(oVar)) ? o(oVar, EnumC2362d.PROPERTY_GETTER) : p265sb.h.f43060m.b();
        S sU2 = c2374pB.i().u(g.n(oVar, this.f34667a.j()));
        List listM = c2374pB.i().m();
        c0 c0VarL = l();
        r rVarL = g.l(oVar, this.f34667a.j());
        c0 c0VarI = (rVarL == null || (sU = c2374pB.i().u(rVarL)) == null) ? null : h.i(n10, sU, hVarO);
        List listD = g.d(oVar, this.f34667a.j());
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listD, 10));
        int i11 = 0;
        for (Object obj : listD) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1199u.v();
            }
            arrayList.add(A((r) obj, c2374pB, n10, i11));
            i11 = i12;
        }
        n10.i1(sU2, listM, c0VarL, c0VarI, arrayList);
        Boolean boolD8 = b.f11708c.d(i10);
        n.f(boolD8, "get(...)");
        boolean zBooleanValue7 = boolD8.booleanValue();
        b.d dVar2 = b.f11709d;
        y yVar = (y) dVar2.d(i10);
        b.d dVar3 = b.f11710e;
        int iB = b.b(zBooleanValue7, yVar, (l) dVar3.d(i10), false, false, false);
        if (zBooleanValue6) {
            int iF0 = oVar.t0() ? oVar.f0() : iB;
            Boolean boolD9 = b.f11700K.d(iF0);
            n.f(boolD9, "get(...)");
            boolean zBooleanValue8 = boolD9.booleanValue();
            Boolean boolD10 = b.f11701L.d(iF0);
            n.f(boolD10, "get(...)");
            boolean zBooleanValue9 = boolD10.booleanValue();
            Boolean boolD11 = b.f11702M.d(iF0);
            n.f(boolD11, "get(...)");
            boolean zBooleanValue10 = boolD11.booleanValue();
            p265sb.h hVarJ2 = j(oVar, iF0, EnumC2362d.PROPERTY_GETTER);
            if (zBooleanValue8) {
                O o11 = O.f34683a;
                dVar = dVar3;
                lD = new L(n10, hVarJ2, o11.b((l) dVar3.d(iF0)), P.a(o11, (y) dVar2.d(iF0)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, n10.l(), null, h0.f42540a);
            } else {
                dVar = dVar3;
                lD = h.d(n10, hVarJ2);
                n.d(lD);
            }
            lD.W0(n10.e());
        } else {
            c2374pB = c2374pB;
            dVar2 = dVar2;
            dVar = dVar3;
            lD = null;
        }
        if (b.f11690A.d(i10).booleanValue()) {
            if (oVar.A0()) {
                iB = oVar.m0();
            }
            int i13 = iB;
            Boolean boolD12 = b.f11700K.d(i13);
            n.f(boolD12, "get(...)");
            boolean zBooleanValue11 = boolD12.booleanValue();
            Boolean boolD13 = b.f11701L.d(i13);
            n.f(boolD13, "get(...)");
            boolean zBooleanValue12 = boolD13.booleanValue();
            Boolean boolD14 = b.f11702M.d(i13);
            n.f(boolD14, "get(...)");
            boolean zBooleanValue13 = boolD14.booleanValue();
            EnumC2362d enumC2362d = EnumC2362d.PROPERTY_SETTER;
            p265sb.h hVarJ3 = j(oVar, i13, enumC2362d);
            if (zBooleanValue11) {
                O o12 = O.f34683a;
                l10 = lD;
                z10 = true;
                M m11 = new M(n10, hVarJ3, o12.b((l) dVar.d(i13)), P.a(o12, (y) dVar2.d(i13)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, n10.l(), null, h0.f42540a);
                m10 = m11;
                m10.X0((t0) AbstractC1199u.I0(C2374p.b(c2374pB, m11, AbstractC1199u.l(), null, null, null, null, 60, null).f().B(AbstractC1199u.e(oVar.n0()), oVar, enumC2362d)));
            } else {
                l10 = lD;
                z10 = true;
                M mE = h.e(n10, hVarJ3, p265sb.h.f43060m.b());
                n.d(mE);
                m10 = mE;
            }
        } else {
            l10 = lD;
            z10 = true;
            m10 = null;
        }
        if (b.f11693D.d(i10).booleanValue()) {
            n10.S0(new C(this, oVar, n10));
        }
        InterfaceC2939m interfaceC2939mE2 = this.f34667a.e();
        InterfaceC2931e interfaceC2931e = interfaceC2939mE2 instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mE2 : null;
        if ((interfaceC2931e != null ? interfaceC2931e.l() : null) == EnumC2932f.ANNOTATION_CLASS) {
            n10.S0(new D(this, oVar, n10));
        }
        n10.c1(l10, m10, new p293ub.r(m(oVar, false), n10), new p293ub.r(m(oVar, z10), n10));
        return n10;
    }

    public final l0 z(s sVar) {
        n.g(sVar, "proto");
        sb.h.a aVar = p265sb.h.f43060m;
        List<Lb.b> listS = sVar.S();
        n.f(listS, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listS, 10));
        for (Lb.b bVar : listS) {
            C2365g c2365g = this.f34668b;
            n.d(bVar);
            arrayList.add(c2365g.a(bVar, this.f34667a.g()));
        }
        P p10 = new P(this.f34667a.h(), this.f34667a.e(), aVar.a(arrayList), L.b(this.f34667a.g(), sVar.a0()), P.a(O.f34683a, (y) b.f11709d.d(sVar.Z())), sVar, this.f34667a.g(), this.f34667a.j(), this.f34667a.k(), this.f34667a.d());
        C2374p c2374p = this.f34667a;
        List listD0 = sVar.d0();
        n.f(listD0, "getTypeParameterList(...)");
        C2374p c2374pB = C2374p.b(c2374p, p10, listD0, null, null, null, null, 60, null);
        p10.d1(c2374pB.i().m(), c2374pB.i().o(g.r(sVar, this.f34667a.j()), false), c2374pB.i().o(g.e(sVar, this.f34667a.j()), false));
        return p10;
    }
}
