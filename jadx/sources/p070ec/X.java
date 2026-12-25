package p070ec;

import Lb.r;
import Lb.t;
import Na.AbstractC1199u;
import Na.O;
import Nb.g;
import Qb.b;
import Qb.c;
import Yb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p026bb.x;
import p098gc.C2438a;
import p098gc.S;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2538h0;
import p126ic.B0;
import p126ic.C2540i0;
import p126ic.C2544k0;
import p126ic.C2561y;
import p126ic.D0;
import p126ic.N0;
import p126ic.V;
import p126ic.W;
import p126ic.q0;
import p126ic.r0;
import p126ic.v0;
import p154kc.k;
import p154kc.l;
import p196nc.d;
import p209ob.i;
import p209ob.o;
import p251rb.AbstractC2950y;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.l0;
import p251rb.m0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2374p f34703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X f34704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f34707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1 f34708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f34709g;

    public X(C2374p c2374p, X x10, List list, String str, String str2) {
        Map linkedHashMap;
        n.g(c2374p, "c");
        n.g(list, "typeParameterProtos");
        n.g(str, "debugName");
        n.g(str2, "containerPresentableName");
        this.f34703a = c2374p;
        this.f34704b = x10;
        this.f34705c = str;
        this.f34706d = str2;
        this.f34707e = c2374p.h().e(new S(this));
        this.f34708f = c2374p.h().e(new T(this));
        if (list.isEmpty()) {
            linkedHashMap = O.i();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                t tVar = (t) it.next();
                linkedHashMap.put(Integer.valueOf(tVar.M()), new S(this.f34703a, tVar, i10));
                i10++;
            }
        }
        this.f34709g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(r rVar) {
        n.g(rVar, "it");
        return rVar.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2934h f(X x10, int i10) {
        return x10.g(i10);
    }

    private final InterfaceC2934h g(int i10) {
        b bVarA = L.a(this.f34703a.g(), i10);
        return bVarA.i() ? this.f34703a.c().b(bVarA) : AbstractC2950y.c(this.f34703a.c().q(), bVarA);
    }

    private final AbstractC2530d0 h(int i10) {
        if (L.a(this.f34703a.g(), i10).i()) {
            return this.f34703a.c().o().a();
        }
        return null;
    }

    private final InterfaceC2934h i(int i10) {
        b bVarA = L.a(this.f34703a.g(), i10);
        if (bVarA.i()) {
            return null;
        }
        return AbstractC2950y.f(this.f34703a.c().q(), bVarA);
    }

    private final AbstractC2530d0 j(p126ic.S s10, p126ic.S s11) {
        i iVarN = d.n(s10);
        h annotations = s10.getAnnotations();
        p126ic.S sK = p209ob.h.k(s10);
        List listE = p209ob.h.e(s10);
        List listE0 = AbstractC1199u.e0(p209ob.h.m(s10), 1);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listE0, 10));
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            arrayList.add(((B0) it.next()).getType());
        }
        return p209ob.h.b(iVarN, annotations, sK, listE, arrayList, null, s11, true).Y0(s10.V0());
    }

    private final AbstractC2530d0 k(r0 r0Var, v0 v0Var, List list, boolean z10) {
        List list2;
        AbstractC2530d0 abstractC2530d0L;
        int size;
        int size2 = v0Var.b().size() - list.size();
        if (size2 != 0) {
            abstractC2530d0L = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                v0 v0VarN = v0Var.p().Y(size).n();
                n.f(v0VarN, "getTypeConstructor(...)");
                list2 = list;
                abstractC2530d0L = V.k(r0Var, v0VarN, list2, z10, null, 16, null);
            } else {
                list2 = list;
            }
        } else {
            list2 = list;
            abstractC2530d0L = l(r0Var, v0Var, list2, z10);
        }
        return abstractC2530d0L == null ? l.f38704a.f(k.f38672e0, list2, v0Var, new String[0]) : abstractC2530d0L;
    }

    private final AbstractC2530d0 l(r0 r0Var, v0 v0Var, List list, boolean z10) {
        AbstractC2530d0 abstractC2530d0K = V.k(r0Var, v0Var, list, z10, null, 16, null);
        if (p209ob.h.q(abstractC2530d0K)) {
            return t(abstractC2530d0K);
        }
        return null;
    }

    private final m0 n(int i10) {
        m0 m0Var = (m0) this.f34709g.get(Integer.valueOf(i10));
        if (m0Var != null) {
            return m0Var;
        }
        X x10 = this.f34704b;
        if (x10 != null) {
            return x10.n(i10);
        }
        return null;
    }

    private static final List p(r rVar, X x10) {
        List listV = rVar.V();
        n.f(listV, "getArgumentList(...)");
        r rVarJ = g.j(rVar, x10.f34703a.j());
        List listP = rVarJ != null ? p(rVarJ, x10) : null;
        if (listP == null) {
            listP = AbstractC1199u.l();
        }
        return AbstractC1199u.F0(listV, listP);
    }

    public static /* synthetic */ AbstractC2530d0 q(X x10, r rVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return x10.o(rVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(X x10, r rVar) {
        return x10.f34703a.c().d().g(rVar, x10.f34703a.g());
    }

    private final r0 s(List list, h hVar, v0 v0Var, InterfaceC2939m interfaceC2939m) {
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((q0) it.next()).a(hVar, v0Var, interfaceC2939m));
        }
        return r0.f37907r.j(AbstractC1199u.y(arrayList));
    }

    private final AbstractC2530d0 t(p126ic.S s10) {
        p126ic.S type;
        B0 b10 = (B0) AbstractC1199u.x0(p209ob.h.m(s10));
        if (b10 == null || (type = b10.getType()) == null) {
            return null;
        }
        InterfaceC2934h interfaceC2934hR = type.U0().r();
        c cVarO = interfaceC2934hR != null ? e.o(interfaceC2934hR) : null;
        if (type.S0().size() != 1 || (!n.c(cVarO, o.f40870v) && !n.c(cVarO, Y.f34711a))) {
            return (AbstractC2530d0) s10;
        }
        p126ic.S type2 = ((B0) AbstractC1199u.I0(type.S0())).getType();
        n.f(type2, "getType(...)");
        InterfaceC2939m interfaceC2939mE = this.f34703a.e();
        InterfaceC2927a interfaceC2927a = interfaceC2939mE instanceof InterfaceC2927a ? (InterfaceC2927a) interfaceC2939mE : null;
        return n.c(interfaceC2927a != null ? e.k(interfaceC2927a) : null, Q.f34695a) ? j(s10, type2) : j(s10, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2934h v(X x10, int i10) {
        return x10.i(i10);
    }

    private final B0 w(m0 m0Var, r.b bVar) {
        if (bVar.x() == r.b.c.STAR) {
            return m0Var == null ? new C2540i0(this.f34703a.c().q().p()) : new C2544k0(m0Var);
        }
        O o10 = O.f34683a;
        r.b.c cVarX = bVar.x();
        n.f(cVarX, "getProjection(...)");
        N0 n0C = o10.c(cVarX);
        r rVarP = g.p(bVar, this.f34703a.j());
        return rVarP == null ? new D0(l.d(k.f38646O0, bVar.toString())) : new D0(n0C, u(rVarP));
    }

    private final v0 x(r rVar) {
        InterfaceC2934h interfaceC2934hY;
        Object next;
        if (rVar.l0()) {
            interfaceC2934hY = (InterfaceC2934h) this.f34707e.c(Integer.valueOf(rVar.W()));
            if (interfaceC2934hY == null) {
                interfaceC2934hY = y(this, rVar, rVar.W());
            }
        } else if (rVar.u0()) {
            interfaceC2934hY = n(rVar.h0());
            if (interfaceC2934hY == null) {
                return l.f38704a.e(k.f38670c0, String.valueOf(rVar.h0()), this.f34706d);
            }
        } else if (rVar.v0()) {
            String string = this.f34703a.g().getString(rVar.i0());
            Iterator it = m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!n.c(((m0) next).getName().f(), string));
            interfaceC2934hY = (m0) next;
            if (interfaceC2934hY == null) {
                return l.f38704a.e(k.f38671d0, string, this.f34703a.e().toString());
            }
        } else {
            if (!rVar.t0()) {
                return l.f38704a.e(k.f38674g0, new String[0]);
            }
            interfaceC2934hY = (InterfaceC2934h) this.f34708f.c(Integer.valueOf(rVar.g0()));
            if (interfaceC2934hY == null) {
                interfaceC2934hY = y(this, rVar, rVar.g0());
            }
        }
        v0 v0VarN = interfaceC2934hY.n();
        n.f(v0VarN, "getTypeConstructor(...)");
        return v0VarN;
    }

    private static final InterfaceC2931e y(X x10, r rVar, int i10) {
        b bVarA = L.a(x10.f34703a.g(), i10);
        List listS = p294uc.l.S(p294uc.l.J(p294uc.l.o(rVar, new V(x10)), W.f34702q));
        int iV = p294uc.l.v(p294uc.l.o(bVarA, new x() { // from class: ec.X.a
            @Override // p026bb.x, p125ib.m
            public Object get(Object obj) {
                return ((b) obj).e();
            }
        }));
        while (listS.size() < iV) {
            listS.add(0);
        }
        return x10.f34703a.c().r().d(bVarA, listS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r z(X x10, r rVar) {
        n.g(rVar, "it");
        return g.j(rVar, x10.f34703a.j());
    }

    public final List m() {
        return AbstractC1199u.U0(this.f34709g.values());
    }

    public final AbstractC2530d0 o(r rVar, boolean z10) {
        AbstractC2530d0 abstractC2530d0C;
        AbstractC2530d0 abstractC2530d0J;
        n.g(rVar, "proto");
        AbstractC2530d0 abstractC2530d0H = rVar.l0() ? h(rVar.W()) : rVar.t0() ? h(rVar.g0()) : null;
        if (abstractC2530d0H != null) {
            return abstractC2530d0H;
        }
        v0 v0VarX = x(rVar);
        if (l.m(v0VarX.r())) {
            return l.f38704a.c(k.f38636J0, v0VarX, v0VarX.toString());
        }
        C2438a c2438a = new C2438a(this.f34703a.h(), new U(this, rVar));
        r0 r0VarS = s(this.f34703a.c().v(), c2438a, v0VarX, this.f34703a.e());
        List listP = p(rVar, this);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listP, 10));
        int i10 = 0;
        for (Object obj : listP) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            List listB = v0VarX.b();
            n.f(listB, "getParameters(...)");
            arrayList.add(w((m0) AbstractC1199u.m0(listB, i10), (r.b) obj));
            i10 = i11;
        }
        List listU0 = AbstractC1199u.U0(arrayList);
        InterfaceC2934h interfaceC2934hR = v0VarX.r();
        if (z10 && (interfaceC2934hR instanceof l0)) {
            AbstractC2530d0 abstractC2530d0C2 = V.c((l0) interfaceC2934hR, listU0);
            abstractC2530d0C = abstractC2530d0C2.Y0(W.b(abstractC2530d0C2) || rVar.d0()).a1(s(this.f34703a.c().v(), h.f43060m.a(AbstractC1199u.D0(c2438a, abstractC2530d0C2.getAnnotations())), v0VarX, this.f34703a.e()));
        } else if (Nb.b.f11706a.d(rVar.Z()).booleanValue()) {
            abstractC2530d0C = k(r0VarS, v0VarX, listU0, rVar.d0());
        } else {
            AbstractC2530d0 abstractC2530d0K = V.k(r0VarS, v0VarX, listU0, rVar.d0(), null, 16, null);
            if (Nb.b.f11707b.d(rVar.Z()).booleanValue()) {
                abstractC2530d0C = C2561y.a.c(C2561y.f37942t, abstractC2530d0K, true, false, 4, null);
                if (abstractC2530d0C == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC2530d0K + '\'').toString());
                }
            } else {
                abstractC2530d0C = abstractC2530d0K;
            }
        }
        r rVarA = g.a(rVar, this.f34703a.j());
        return (rVarA == null || (abstractC2530d0J = AbstractC2538h0.j(abstractC2530d0C, o(rVarA, false))) == null) ? abstractC2530d0C : abstractC2530d0J;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34705c);
        if (this.f34704b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f34704b.f34705c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final p126ic.S u(r rVar) {
        n.g(rVar, "proto");
        if (!rVar.n0()) {
            return o(rVar, true);
        }
        String string = this.f34703a.g().getString(rVar.a0());
        AbstractC2530d0 abstractC2530d0Q = q(this, rVar, false, 2, null);
        r rVarF = g.f(rVar, this.f34703a.j());
        n.d(rVarF);
        return this.f34703a.c().m().a(rVar, string, abstractC2530d0Q, q(this, rVarF, false, 2, null));
    }
}
