package Eb;

import Ab.C0633f;
import Ab.C0636i;
import Ab.C0640m;
import Ab.InterfaceC0647u;
import Ib.m0;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p070ec.InterfaceC2380w;
import p126ic.B0;
import p126ic.I0;
import p126ic.J0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2951z;
import p251rb.g0;
import p251rb.t0;
import p293ub.C3018i;
import p293ub.C3026q;

/* JADX INFO: renamed from: Eb.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0795z extends U {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC2931e f4779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Hb.g f4780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f4781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p112hc.i f4782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p112hc.i f4783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p112hc.i f4784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p112hc.i f4785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p112hc.h f4786u;

    /* JADX INFO: renamed from: Eb.z$a */
    /* synthetic */ class a extends AbstractC1954l implements Function1 {
        a(Object obj) {
            super(1, obj, C0795z.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Collection c(Qb.f fVar) {
            p026bb.n.g(fVar, "p0");
            return ((C0795z) this.f27342r).q1(fVar);
        }
    }

    /* JADX INFO: renamed from: Eb.z$b */
    /* synthetic */ class b extends AbstractC1954l implements Function1 {
        b(Object obj) {
            super(1, obj, C0795z.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Collection c(Qb.f fVar) {
            p026bb.n.g(fVar, "p0");
            return ((C0795z) this.f27342r).r1(fVar);
        }
    }

    public /* synthetic */ C0795z(Db.k kVar, InterfaceC2931e interfaceC2931e, Hb.g gVar, boolean z10, C0795z c0795z, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC2931e, gVar, z10, (i10 & 16) != 0 ? null : c0795z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection A0(C0795z c0795z, Qb.f fVar) {
        p026bb.n.g(fVar, "it");
        return c0795z.q1(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection B0(C0795z c0795z, Qb.f fVar) {
        p026bb.n.g(fVar, "it");
        return c0795z.r1(fVar);
    }

    private final Collection C0() {
        if (!this.f4781p) {
            return L().a().k().d().g(R());
        }
        Collection collectionM = R().n().m();
        p026bb.n.f(collectionM, "getSupertypes(...)");
        return collectionM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D0(C0795z c0795z, Db.k kVar) {
        Collection collectionI = c0795z.f4780o.i();
        ArrayList arrayList = new ArrayList(collectionI.size());
        Iterator it = collectionI.iterator();
        while (it.hasNext()) {
            arrayList.add(c0795z.o1((Hb.k) it.next()));
        }
        if (c0795z.f4780o.s()) {
            InterfaceC2930d interfaceC2930dG0 = c0795z.G0();
            String strC = Jb.C.c(interfaceC2930dG0, false, false, 2, null);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(interfaceC2930dG0);
                        kVar.a().h().e(c0795z.f4780o, interfaceC2930dG0);
                        break;
                    }
                } while (!p026bb.n.c(Jb.C.c((InterfaceC2930d) it2.next(), false, false, 2, null), strC));
            } else {
                arrayList.add(interfaceC2930dG0);
                kVar.a().h().e(c0795z.f4780o, interfaceC2930dG0);
                break;
            }
        }
        kVar.a().w().a(c0795z.R(), arrayList, kVar);
        m0 m0VarR = kVar.a().r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listP = arrayList;
        if (zIsEmpty) {
            listP = AbstractC1199u.p(c0795z.F0());
        }
        return AbstractC1199u.U0(m0VarR.p(kVar, listP));
    }

    private final List E0(C3018i c3018i) {
        C3018i c3018i2;
        Pair pair;
        Collection collectionE = this.f4780o.E();
        ArrayList arrayList = new ArrayList(collectionE.size());
        Fb.a aVarB = Fb.b.b(I0.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionE) {
            if (p026bb.n.c(((Hb.r) obj).getName(), Ab.I.f510c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.getFirst();
        List<Hb.r> list2 = (List) pair2.getSecond();
        list.size();
        Hb.r rVar = (Hb.r) AbstractC1199u.l0(list);
        if (rVar != null) {
            Hb.x xVarE = rVar.e();
            if (xVarE instanceof Hb.f) {
                Hb.f fVar = (Hb.f) xVarE;
                pair = new Pair(L().g().l(fVar, aVarB, true), L().g().p(fVar.j(), aVarB));
            } else {
                pair = new Pair(L().g().p(xVarE, aVarB), null);
            }
            p126ic.S s10 = (p126ic.S) pair.getFirst();
            p126ic.S s11 = (p126ic.S) pair.getSecond();
            c3018i2 = c3018i;
            s0(arrayList, c3018i2, 0, rVar, s10, s11);
        } else {
            c3018i2 = c3018i;
        }
        int i10 = 0;
        int i11 = rVar == null ? 0 : 1;
        for (Hb.r rVar2 : list2) {
            s0(arrayList, c3018i2, i10 + i11, rVar2, L().g().p(rVar2.e(), aVarB), null);
            i10++;
        }
        return arrayList;
    }

    private final InterfaceC2930d F0() {
        boolean zR = this.f4780o.r();
        if ((this.f4780o.N() || !this.f4780o.t()) && !zR) {
            return null;
        }
        InterfaceC2931e interfaceC2931eR = R();
        Cb.b bVarA1 = Cb.b.A1(interfaceC2931eR, p265sb.h.f43060m.b(), true, L().a().t().a(this.f4780o));
        p026bb.n.f(bVarA1, "createJavaConstructor(...)");
        List listE0 = zR ? E0(bVarA1) : Collections.EMPTY_LIST;
        bVarA1.g1(false);
        bVarA1.x1(listE0, Z0(interfaceC2931eR));
        bVarA1.f1(true);
        bVarA1.n1(interfaceC2931eR.r());
        L().a().h().e(this.f4780o, bVarA1);
        return bVarA1;
    }

    private final InterfaceC2930d G0() {
        InterfaceC2931e interfaceC2931eR = R();
        Cb.b bVarA1 = Cb.b.A1(interfaceC2931eR, p265sb.h.f43060m.b(), true, L().a().t().a(this.f4780o));
        p026bb.n.f(bVarA1, "createJavaConstructor(...)");
        List listM0 = M0(bVarA1);
        bVarA1.g1(false);
        bVarA1.x1(listM0, Z0(interfaceC2931eR));
        bVarA1.f1(false);
        bVarA1.n1(interfaceC2931eR.r());
        return bVarA1;
    }

    private final g0 H0(g0 g0Var, InterfaceC2927a interfaceC2927a, Collection collection) {
        Collection<g0> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return g0Var;
        }
        for (g0 g0Var2 : collection2) {
            if (!p026bb.n.c(g0Var, g0Var2) && g0Var2.v0() == null && Q0(g0Var2, interfaceC2927a)) {
                InterfaceC2951z interfaceC2951zBuild = g0Var.A().g().build();
                p026bb.n.d(interfaceC2951zBuild);
                return (g0) interfaceC2951zBuild;
            }
        }
        return g0Var;
    }

    private final g0 I0(InterfaceC2951z interfaceC2951z, Function1 function1) {
        Object next;
        Qb.f name = interfaceC2951z.getName();
        p026bb.n.f(name, "getName(...)");
        Iterator it = ((Iterable) function1.c(name)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e1((g0) next, interfaceC2951z));
        g0 g0Var = (g0) next;
        if (g0Var == null) {
            return null;
        }
        InterfaceC2951z.a aVarA = g0Var.A();
        List listK = interfaceC2951z.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listK, 10));
        Iterator it2 = listK.iterator();
        while (it2.hasNext()) {
            arrayList.add(((t0) it2.next()).getType());
        }
        List listK2 = g0Var.k();
        p026bb.n.f(listK2, "getValueParameters(...)");
        aVarA.b(Cb.h.a(arrayList, listK2, interfaceC2951z));
        aVarA.t();
        aVarA.l();
        aVarA.f(Cb.e.f2587X, Boolean.TRUE);
        return (g0) aVarA.build();
    }

    private final Cb.f J0(p251rb.Z z10, Function1 function1) {
        g0 g0VarX0;
        p293ub.M m10 = null;
        if (!P0(z10, function1)) {
            return null;
        }
        g0 g0VarW0 = W0(z10, function1);
        p026bb.n.d(g0VarW0);
        if (z10.S()) {
            g0VarX0 = X0(z10, function1);
            p026bb.n.d(g0VarX0);
        } else {
            g0VarX0 = null;
        }
        if (g0VarX0 != null) {
            g0VarX0.w();
            g0VarW0.w();
        }
        Cb.d dVar = new Cb.d(R(), g0VarW0, g0VarX0, z10);
        p126ic.S sE = g0VarW0.e();
        p026bb.n.d(sE);
        dVar.i1(sE, AbstractC1199u.l(), O(), null, AbstractC1199u.l());
        p293ub.L lK = Ub.h.k(dVar, g0VarW0.getAnnotations(), false, false, false, g0VarW0.m());
        lK.T0(g0VarW0);
        lK.W0(dVar.getType());
        p026bb.n.f(lK, "apply(...)");
        if (g0VarX0 != null) {
            List listK = g0VarX0.k();
            p026bb.n.f(listK, "getValueParameters(...)");
            t0 t0Var = (t0) AbstractC1199u.l0(listK);
            if (t0Var == null) {
                throw new AssertionError("No parameter found for " + g0VarX0);
            }
            m10 = Ub.h.m(dVar, g0VarX0.getAnnotations(), t0Var.getAnnotations(), false, false, false, g0VarX0.g(), g0VarX0.m());
            m10.T0(g0VarX0);
        }
        dVar.b1(lK, m10);
        return dVar;
    }

    private final Cb.f K0(Hb.r rVar, p126ic.S s10, p251rb.E e10) {
        C0795z c0795z;
        p126ic.S sA;
        Cb.f fVarM1 = Cb.f.m1(R(), Db.h.a(L(), rVar), e10, Ab.V.d(rVar.g()), false, rVar.getName(), L().a().t().a(rVar), false);
        p026bb.n.f(fVarM1, "create(...)");
        p293ub.L lD = Ub.h.d(fVarM1, p265sb.h.f43060m.b());
        p026bb.n.f(lD, "createDefaultGetter(...)");
        fVarM1.b1(lD, null);
        if (s10 == null) {
            Db.k kVarI = Db.c.i(L(), fVarM1, rVar, 0, 4, null);
            c0795z = this;
            sA = c0795z.A(rVar, kVarI);
        } else {
            c0795z = this;
            sA = s10;
        }
        fVarM1.i1(sA, AbstractC1199u.l(), c0795z.O(), null, AbstractC1199u.l());
        lD.W0(sA);
        return fVarM1;
    }

    static /* synthetic */ Cb.f L0(C0795z c0795z, Hb.r rVar, p126ic.S s10, p251rb.E e10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            s10 = null;
        }
        return c0795z.K0(rVar, s10, e10);
    }

    private final List M0(C3018i c3018i) {
        Collection collectionQ = this.f4780o.q();
        ArrayList arrayList = new ArrayList(collectionQ.size());
        Fb.a aVarB = Fb.b.b(I0.COMMON, false, false, null, 6, null);
        Iterator it = collectionQ.iterator();
        int i10 = 0;
        while (true) {
            int i11 = i10;
            if (!it.hasNext()) {
                return arrayList;
            }
            i10 = i11 + 1;
            Hb.w wVar = (Hb.w) it.next();
            p126ic.S sP = L().g().p(wVar.getType(), aVarB);
            arrayList.add(new p293ub.V(c3018i, null, i11, p265sb.h.f43060m.b(), wVar.getName(), sP, false, false, false, wVar.a() ? L().a().m().p().k(sP) : null, L().a().t().a(wVar)));
        }
    }

    private final g0 N0(g0 g0Var, Qb.f fVar) {
        InterfaceC2951z.a aVarA = g0Var.A();
        aVarA.k(fVar);
        aVarA.t();
        aVarA.l();
        InterfaceC2951z interfaceC2951zBuild = aVarA.build();
        p026bb.n.d(interfaceC2951zBuild);
        return (g0) interfaceC2951zBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    private final g0 O0(g0 g0Var) {
        Qb.c cVarM;
        Qb.d dVarP;
        List listK = g0Var.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        t0 t0Var = (t0) AbstractC1199u.x0(listK);
        if (t0Var != null) {
            InterfaceC2934h interfaceC2934hR = t0Var.getType().U0().r();
            if (interfaceC2934hR == null || (dVarP = Yb.e.p(interfaceC2934hR)) == null) {
                cVarM = null;
            } else {
                if (!dVarP.f()) {
                    dVarP = null;
                }
                if (dVarP != null) {
                    cVarM = dVarP.m();
                } else {
                    cVarM = null;
                }
            }
            if (!p026bb.n.c(cVarM, p209ob.o.f40870v)) {
                t0Var = null;
            }
            if (t0Var != null) {
                InterfaceC2951z.a aVarA = g0Var.A();
                List listK2 = g0Var.k();
                p026bb.n.f(listK2, "getValueParameters(...)");
                g0 g0Var2 = (g0) aVarA.b(AbstractC1199u.e0(listK2, 1)).c(((B0) t0Var.getType().S0().get(0)).getType()).build();
                p293ub.O o10 = (p293ub.O) g0Var2;
                if (o10 != null) {
                    o10.o1(true);
                }
                return g0Var2;
            }
        }
        return null;
    }

    private final boolean P0(p251rb.Z z10, Function1 function1) {
        if (AbstractC0774d.a(z10)) {
            return false;
        }
        g0 g0VarW0 = W0(z10, function1);
        g0 g0VarX0 = X0(z10, function1);
        if (g0VarW0 == null) {
            return false;
        }
        if (z10.S()) {
            return g0VarX0 != null && g0VarX0.w() == g0VarW0.w();
        }
        return true;
    }

    private final boolean Q0(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2) {
        Ub.o.i.a aVarC = Ub.o.f17503f.F(interfaceC2927a2, interfaceC2927a, true).c();
        p026bb.n.f(aVarC, "getResult(...)");
        return aVarC == Ub.o.i.a.OVERRIDABLE && !Ab.z.f655a.a(interfaceC2927a2, interfaceC2927a);
    }

    private final boolean R0(g0 g0Var) {
        Ab.U.a aVar = Ab.U.f573a;
        Qb.f name = g0Var.getName();
        p026bb.n.f(name, "getName(...)");
        Qb.f fVarB = aVar.b(name);
        if (fVarB == null) {
            return false;
        }
        Set setB1 = b1(fVarB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            if (Ab.T.d((g0) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        g0 g0VarN0 = N0(g0Var, fVarB);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (S0((g0) it.next(), g0VarN0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean S0(g0 g0Var, InterfaceC2951z interfaceC2951z) {
        if (C0633f.f621o.m(g0Var)) {
            interfaceC2951z = interfaceC2951z.a();
        }
        p026bb.n.d(interfaceC2951z);
        return Q0(interfaceC2951z, g0Var);
    }

    private final boolean T0(g0 g0Var) {
        g0 g0VarO0 = O0(g0Var);
        if (g0VarO0 == null) {
            return false;
        }
        Qb.f name = g0Var.getName();
        p026bb.n.f(name, "getName(...)");
        Set<g0> setB1 = b1(name);
        if ((setB1 instanceof Collection) && setB1.isEmpty()) {
            return false;
        }
        for (g0 g0Var2 : setB1) {
            if (g0Var2.s() && Q0(g0VarO0, g0Var2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map U0(C0795z c0795z) {
        Collection collectionZ = c0795z.f4780o.z();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionZ) {
            if (((Hb.n) obj).M()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(Na.O.e(AbstractC1199u.w(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((Hb.n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    private final g0 V0(p251rb.Z z10, String str, Function1 function1) {
        g0 g0Var;
        Qb.f fVarL = Qb.f.l(str);
        p026bb.n.f(fVarL, "identifier(...)");
        Iterator it = ((Iterable) function1.c(fVarL)).iterator();
        do {
            g0Var = null;
            if (!it.hasNext()) {
                break;
            }
            g0 g0Var2 = (g0) it.next();
            if (g0Var2.k().size() == 0) {
                p140jc.e eVar = p140jc.e.f38407a;
                p126ic.S sE = g0Var2.e();
                if (sE == null ? false : eVar.c(sE, z10.getType())) {
                    g0Var = g0Var2;
                }
            }
        } while (g0Var == null);
        return g0Var;
    }

    private final g0 W0(p251rb.Z z10, Function1 function1) {
        p251rb.a0 a0VarH = z10.h();
        p251rb.a0 a0Var = a0VarH != null ? (p251rb.a0) Ab.T.g(a0VarH) : null;
        String strB = a0Var != null ? C0640m.f632a.b(a0Var) : null;
        if (strB != null && !Ab.T.l(R(), a0Var)) {
            return V0(z10, strB, function1);
        }
        String strF = z10.getName().f();
        p026bb.n.f(strF, "asString(...)");
        return V0(z10, Ab.H.b(strF), function1);
    }

    private final g0 X0(p251rb.Z z10, Function1 function1) {
        g0 g0Var;
        p126ic.S sE;
        String strF = z10.getName().f();
        p026bb.n.f(strF, "asString(...)");
        Qb.f fVarL = Qb.f.l(Ab.H.e(strF));
        p026bb.n.f(fVarL, "identifier(...)");
        Iterator it = ((Iterable) function1.c(fVarL)).iterator();
        do {
            g0Var = null;
            if (!it.hasNext()) {
                break;
            }
            g0 g0Var2 = (g0) it.next();
            if (g0Var2.k().size() == 1 && (sE = g0Var2.e()) != null && p209ob.i.D0(sE)) {
                p140jc.e eVar = p140jc.e.f38407a;
                List listK = g0Var2.k();
                p026bb.n.f(listK, "getValueParameters(...)");
                if (eVar.b(((t0) AbstractC1199u.I0(listK)).getType(), z10.getType())) {
                    g0Var = g0Var2;
                }
            }
        } while (g0Var == null);
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Y0(Db.k kVar, C0795z c0795z) {
        return AbstractC1199u.Y0(kVar.a().w().d(c0795z.R(), kVar));
    }

    private final AbstractC2946u Z0(InterfaceC2931e interfaceC2931e) {
        AbstractC2946u abstractC2946uG = interfaceC2931e.g();
        p026bb.n.f(abstractC2946uG, "getVisibility(...)");
        if (!p026bb.n.c(abstractC2946uG, Ab.y.f652b)) {
            return abstractC2946uG;
        }
        AbstractC2946u abstractC2946u = Ab.y.f653c;
        p026bb.n.f(abstractC2946u, "PROTECTED_AND_PACKAGE");
        return abstractC2946u;
    }

    private final Set b1(Qb.f fVar) {
        Collection collectionC0 = C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(linkedHashSet, ((p126ic.S) it.next()).q().a(fVar, p363zb.d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    private final Set d1(Qb.f fVar) {
        Collection collectionC0 = C0();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            Collection collectionC = ((p126ic.S) it.next()).q().c(fVar, p363zb.d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(collectionC, 10));
            Iterator it2 = collectionC.iterator();
            while (it2.hasNext()) {
                arrayList2.add((p251rb.Z) it2.next());
            }
            AbstractC1199u.B(arrayList, arrayList2);
        }
        return AbstractC1199u.Y0(arrayList);
    }

    private final boolean e1(g0 g0Var, InterfaceC2951z interfaceC2951z) {
        String strC = Jb.C.c(g0Var, false, false, 2, null);
        InterfaceC2951z interfaceC2951zA = interfaceC2951z.a();
        p026bb.n.f(interfaceC2951zA, "getOriginal(...)");
        return p026bb.n.c(strC, Jb.C.c(interfaceC2951zA, false, false, 2, null)) && !Q0(g0Var, interfaceC2951z);
    }

    private final boolean f1(g0 g0Var) {
        Qb.f name = g0Var.getName();
        p026bb.n.f(name, "getName(...)");
        List listA = Ab.N.a(name);
        if (listA == null || !listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                Set<p251rb.Z> setD1 = d1((Qb.f) it.next());
                if (!(setD1 instanceof Collection) || !setD1.isEmpty()) {
                    for (p251rb.Z z10 : setD1) {
                        if (P0(z10, new C0791v(g0Var, this))) {
                            if (!z10.S()) {
                                String strF = g0Var.getName().f();
                                p026bb.n.f(strF, "asString(...)");
                                if (!Ab.H.d(strF)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (R0(g0Var) || s1(g0Var) || T0(g0Var)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection g1(g0 g0Var, C0795z c0795z, Qb.f fVar) {
        p026bb.n.g(fVar, "accessorName");
        return p026bb.n.c(g0Var.getName(), fVar) ? AbstractC1199u.e(g0Var) : AbstractC1199u.F0(c0795z.q1(fVar), c0795z.r1(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set h1(C0795z c0795z) {
        return AbstractC1199u.Y0(c0795z.f4780o.D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e i1(C0795z c0795z, Db.k kVar, Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        if (((Set) c0795z.f4783r.invoke()).contains(fVar)) {
            InterfaceC0647u interfaceC0647uD = kVar.a().d();
            Qb.b bVarN = Yb.e.n(c0795z.R());
            p026bb.n.d(bVarN);
            Hb.g gVarC = interfaceC0647uD.c(new InterfaceC0647u.a(bVarN.d(fVar), null, c0795z.f4780o, 2, null));
            if (gVarC == null) {
                return null;
            }
            C0784n c0784n = new C0784n(kVar, c0795z.R(), gVarC, null, 8, null);
            kVar.a().e().a(c0784n);
            return c0784n;
        }
        if (!((Set) c0795z.f4784s.invoke()).contains(fVar)) {
            Hb.n nVar = (Hb.n) ((Map) c0795z.f4785t.invoke()).get(fVar);
            if (nVar == null) {
                return null;
            }
            return C3026q.S0(kVar.e(), c0795z.R(), fVar, kVar.e().c(new C0794y(c0795z)), Db.h.a(kVar, nVar), kVar.a().t().a(nVar));
        }
        List listC = AbstractC1199u.c();
        kVar.a().w().g(c0795z.R(), fVar, listC, kVar);
        List listA = AbstractC1199u.a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (InterfaceC2931e) AbstractC1199u.I0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set j1(C0795z c0795z) {
        return Na.X.j(c0795z.b(), c0795z.d());
    }

    private final g0 k1(g0 g0Var, Function1 function1, Collection collection) {
        g0 g0VarI0;
        InterfaceC2951z interfaceC2951zL = C0636i.l(g0Var);
        if (interfaceC2951zL != null && (g0VarI0 = I0(interfaceC2951zL, function1)) != null) {
            if (!f1(g0VarI0)) {
                g0VarI0 = null;
            }
            if (g0VarI0 != null) {
                return H0(g0VarI0, interfaceC2951zL, collection);
            }
        }
        return null;
    }

    private final g0 l1(g0 g0Var, Function1 function1, Qb.f fVar, Collection collection) {
        g0 g0Var2 = (g0) Ab.T.g(g0Var);
        if (g0Var2 == null) {
            return null;
        }
        String strE = Ab.T.e(g0Var2);
        p026bb.n.d(strE);
        Qb.f fVarL = Qb.f.l(strE);
        p026bb.n.f(fVarL, "identifier(...)");
        Iterator it = ((Collection) function1.c(fVarL)).iterator();
        while (it.hasNext()) {
            g0 g0VarN0 = N0((g0) it.next(), fVar);
            if (S0(g0Var2, g0VarN0)) {
                return H0(g0VarN0, g0Var2, collection);
            }
        }
        return null;
    }

    private final g0 m1(g0 g0Var, Function1 function1) {
        if (!g0Var.s()) {
            return null;
        }
        Qb.f name = g0Var.getName();
        p026bb.n.f(name, "getName(...)");
        Iterator it = ((Iterable) function1.c(name)).iterator();
        while (it.hasNext()) {
            g0 g0VarO0 = O0((g0) it.next());
            if (g0VarO0 == null || !Q0(g0VarO0, g0Var)) {
                g0VarO0 = null;
            }
            if (g0VarO0 != null) {
                return g0VarO0;
            }
        }
        return null;
    }

    private final Cb.b o1(Hb.k kVar) {
        InterfaceC2931e interfaceC2931eR = R();
        Cb.b bVarA1 = Cb.b.A1(interfaceC2931eR, Db.h.a(L(), kVar), false, L().a().t().a(kVar));
        p026bb.n.f(bVarA1, "createJavaConstructor(...)");
        Db.k kVarH = Db.c.h(L(), bVarA1, kVar, interfaceC2931eR.u().size());
        U.b bVarD0 = d0(kVarH, bVarA1, kVar.k());
        List listU = interfaceC2931eR.u();
        p026bb.n.f(listU, "getDeclaredTypeParameters(...)");
        List typeParameters = kVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            p251rb.m0 m0VarA = kVarH.f().a((Hb.y) it.next());
            p026bb.n.d(m0VarA);
            arrayList.add(m0VarA);
        }
        bVarA1.y1(bVarD0.a(), Ab.V.d(kVar.g()), AbstractC1199u.F0(listU, arrayList));
        bVarA1.f1(false);
        bVarA1.g1(bVarD0.b());
        bVarA1.n1(interfaceC2931eR.r());
        kVarH.a().h().e(kVar, bVarA1);
        return bVarA1;
    }

    private final Cb.e p1(Hb.w wVar) {
        Cb.e eVarW1 = Cb.e.w1(R(), Db.h.a(L(), wVar), wVar.getName(), L().a().t().a(wVar), true);
        p026bb.n.f(eVarW1, "createJavaMethod(...)");
        eVarW1.v1(null, O(), AbstractC1199u.l(), AbstractC1199u.l(), AbstractC1199u.l(), L().g().p(wVar.getType(), Fb.b.b(I0.COMMON, false, false, null, 6, null)), p251rb.E.f42487q.a(false, false, true), AbstractC2945t.f42552e, null);
        eVarW1.z1(false, false);
        L().a().h().a(wVar, eVarW1);
        return eVarW1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection q1(Qb.f fVar) {
        Collection collectionC = ((InterfaceC0773c) N().invoke()).c(fVar);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionC, 10));
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            arrayList.add(Z((Hb.r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection r1(Qb.f fVar) {
        Set setB1 = b1(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            g0 g0Var = (g0) obj;
            if (!Ab.T.d(g0Var) && C0636i.l(g0Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void s0(List list, InterfaceC2938l interfaceC2938l, int i10, Hb.r rVar, p126ic.S s10, p126ic.S s11) {
        p265sb.h hVarB = p265sb.h.f43060m.b();
        Qb.f name = rVar.getName();
        p126ic.S sN = J0.n(s10);
        p026bb.n.f(sN, "makeNotNullable(...)");
        list.add(new p293ub.V(interfaceC2938l, null, i10, hVarB, name, sN, rVar.Q(), false, false, s11 != null ? J0.n(s11) : null, L().a().t().a(rVar)));
    }

    private final boolean s1(g0 g0Var) {
        C0636i c0636i = C0636i.f624o;
        Qb.f name = g0Var.getName();
        p026bb.n.f(name, "getName(...)");
        if (!c0636i.n(name)) {
            return false;
        }
        Qb.f name2 = g0Var.getName();
        p026bb.n.f(name2, "getName(...)");
        Set setB1 = b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator it = setB1.iterator();
        while (it.hasNext()) {
            InterfaceC2951z interfaceC2951zL = C0636i.l((g0) it.next());
            if (interfaceC2951zL != null) {
                arrayList.add(interfaceC2951zL);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (e1(g0Var, (InterfaceC2951z) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final void t0(Collection collection, Qb.f fVar, Collection collection2, boolean z10) {
        Collection collectionD = Bb.a.d(fVar, collection2, collection, R(), L().a().c(), L().a().k().a());
        p026bb.n.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        if (!z10) {
            collection.addAll(collectionD);
            return;
        }
        Collection<g0> collection3 = collectionD;
        List listF0 = AbstractC1199u.F0(collection, collection3);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection3, 10));
        for (g0 g0VarH0 : collection3) {
            g0 g0Var = (g0) Ab.T.j(g0VarH0);
            if (g0Var == null) {
                p026bb.n.d(g0VarH0);
            } else {
                p026bb.n.d(g0VarH0);
                g0VarH0 = H0(g0VarH0, g0Var, listF0);
            }
            arrayList.add(g0VarH0);
        }
        collection.addAll(arrayList);
    }

    private final void u0(Qb.f fVar, Collection collection, Collection collection2, Collection collection3, Function1 function1) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            p266sc.a.a(collection3, l1(g0Var, function1, fVar, collection));
            p266sc.a.a(collection3, k1(g0Var, function1, collection));
            p266sc.a.a(collection3, m1(g0Var, function1));
        }
    }

    private final void v0(Set set, Collection collection, Set set2, Function1 function1) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            p251rb.Z z10 = (p251rb.Z) it.next();
            Cb.f fVarJ0 = J0(z10, function1);
            if (fVarJ0 != null) {
                collection.add(fVarJ0);
                if (set2 != null) {
                    set2.add(z10);
                    return;
                }
                return;
            }
        }
    }

    private final void w0(Qb.f fVar, Collection collection) {
        Hb.r rVar = (Hb.r) AbstractC1199u.J0(((InterfaceC0773c) N().invoke()).c(fVar));
        if (rVar == null) {
            return;
        }
        collection.add(L0(this, rVar, null, p251rb.E.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(Hb.q qVar) {
        p026bb.n.g(qVar, "it");
        return !qVar.T();
    }

    @Override // Eb.U
    protected void B(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
        Set setB1 = b1(fVar);
        if (!Ab.U.f573a.k(fVar) && !C0636i.f624o.n(fVar)) {
            Set set = setB1;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC2951z) it.next()).s()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (f1((g0) obj)) {
                    arrayList.add(obj);
                }
            }
            t0(collection, fVar, arrayList, false);
            return;
        }
        p266sc.k kVarA = p266sc.k.f43166s.a();
        Collection collectionD = Bb.a.d(fVar, setB1, AbstractC1199u.l(), R(), InterfaceC2380w.f34785a, L().a().k().a());
        p026bb.n.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        u0(fVar, collection, collectionD, collection, new a(this));
        u0(fVar, collection, collectionD, kVarA, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setB1) {
            if (f1((g0) obj2)) {
                arrayList2.add(obj2);
            }
        }
        t0(collection, fVar, AbstractC1199u.F0(arrayList2, kVarA), true);
    }

    @Override // Eb.U
    protected void C(Qb.f fVar, Collection collection) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(collection, "result");
        if (this.f4780o.r()) {
            w0(fVar, collection);
        }
        Set setD1 = d1(fVar);
        if (setD1.isEmpty()) {
            return;
        }
        sc.k.b bVar = p266sc.k.f43166s;
        p266sc.k kVarA = bVar.a();
        p266sc.k kVarA2 = bVar.a();
        v0(setD1, collection, kVarA, new C0792w(this));
        v0(Na.X.h(setD1, kVarA), kVarA2, null, new C0793x(this));
        Collection collectionD = Bb.a.d(fVar, Na.X.j(setD1, kVarA2), collection, R(), L().a().c(), L().a().k().a());
        p026bb.n.f(collectionD, "resolveOverridesForNonStaticMembers(...)");
        collection.addAll(collectionD);
    }

    @Override // Eb.U
    protected Set D(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        if (this.f4780o.r()) {
            return b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC0773c) N().invoke()).e());
        Collection collectionM = R().n().m();
        p026bb.n.f(collectionM, "getSupertypes(...)");
        Iterator it = collectionM.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(linkedHashSet, ((p126ic.S) it.next()).q().d());
        }
        return linkedHashSet;
    }

    @Override // Eb.U
    protected p251rb.c0 O() {
        return Ub.i.l(R());
    }

    @Override // Eb.U
    protected boolean V(Cb.e eVar) {
        p026bb.n.g(eVar, "<this>");
        if (this.f4780o.r()) {
            return false;
        }
        return f1(eVar);
    }

    @Override // Eb.U
    protected U.a Y(Hb.r rVar, List list, p126ic.S s10, List list2) {
        p026bb.n.g(rVar, "method");
        p026bb.n.g(list, "methodTypeParameters");
        p026bb.n.g(s10, "returnType");
        p026bb.n.g(list2, "valueParameters");
        Bb.o.b bVarB = L().a().s().b(rVar, R(), s10, null, list2, list);
        p026bb.n.f(bVarB, "resolvePropagatedSignature(...)");
        p126ic.S sD = bVarB.d();
        p026bb.n.f(sD, "getReturnType(...)");
        p126ic.S sC = bVarB.c();
        List listF = bVarB.f();
        p026bb.n.f(listF, "getValueParameters(...)");
        List listE = bVarB.e();
        p026bb.n.f(listE, "getTypeParameters(...)");
        boolean zG = bVarB.g();
        List listB = bVarB.b();
        p026bb.n.f(listB, "getErrors(...)");
        return new U.a(sD, sC, listF, listE, zG, listB);
    }

    @Override // Eb.U, p027bc.l, p027bc.k
    public Collection a(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        n1(fVar, bVar);
        return super.a(fVar, bVar);
    }

    public final p112hc.i a1() {
        return this.f4782q;
    }

    @Override // Eb.U, p027bc.l, p027bc.k
    public Collection c(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        n1(fVar, bVar);
        return super.c(fVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e R() {
        return this.f4779n;
    }

    @Override // p027bc.l, p027bc.n
    public InterfaceC2934h f(Qb.f fVar, p363zb.b bVar) {
        p112hc.h hVar;
        InterfaceC2931e interfaceC2931e;
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        n1(fVar, bVar);
        C0795z c0795z = (C0795z) Q();
        return (c0795z == null || (hVar = c0795z.f4786u) == null || (interfaceC2931e = (InterfaceC2931e) hVar.c(fVar)) == null) ? (InterfaceC2934h) this.f4786u.c(fVar) : interfaceC2931e;
    }

    public void n1(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        p349yb.a.a(L().a().l(), bVar, R(), fVar);
    }

    @Override // Eb.U
    public String toString() {
        return "Lazy Java member scope for " + this.f4780o.f();
    }

    @Override // Eb.U
    protected Set v(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        return Na.X.j((Set) this.f4783r.invoke(), ((Map) this.f4785t.invoke()).keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet x(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        Collection collectionM = R().n().m();
        p026bb.n.f(collectionM, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionM.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(linkedHashSet, ((p126ic.S) it.next()).q().b());
        }
        linkedHashSet.addAll(((InterfaceC0773c) N().invoke()).a());
        linkedHashSet.addAll(((InterfaceC0773c) N().invoke()).d());
        linkedHashSet.addAll(v(dVar, function1));
        linkedHashSet.addAll(L().a().w().f(R(), L()));
        return linkedHashSet;
    }

    @Override // Eb.U
    protected void y(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
        if (this.f4780o.s() && ((InterfaceC0773c) N().invoke()).f(fVar) != null) {
            Collection collection2 = collection;
            if (collection2.isEmpty()) {
                Hb.w wVarF = ((InterfaceC0773c) N().invoke()).f(fVar);
                p026bb.n.d(wVarF);
                collection.add(p1(wVarF));
            } else {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (((g0) it.next()).k().isEmpty()) {
                    }
                }
                Hb.w wVarF2 = ((InterfaceC0773c) N().invoke()).f(fVar);
                p026bb.n.d(wVarF2);
                collection.add(p1(wVarF2));
            }
        }
        L().a().w().b(R(), fVar, collection, L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Eb.U
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public C0772b z() {
        return new C0772b(this.f4780o, C0790u.f4773q);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0795z(Db.k kVar, InterfaceC2931e interfaceC2931e, Hb.g gVar, boolean z10, C0795z c0795z) {
        super(kVar, c0795z);
        p026bb.n.g(kVar, "c");
        p026bb.n.g(interfaceC2931e, "ownerDescriptor");
        p026bb.n.g(gVar, "jClass");
        this.f4779n = interfaceC2931e;
        this.f4780o = gVar;
        this.f4781p = z10;
        this.f4782q = kVar.e().c(new C0786p(this, kVar));
        this.f4783r = kVar.e().c(new C0787q(this));
        this.f4784s = kVar.e().c(new r(kVar, this));
        this.f4785t = kVar.e().c(new C0788s(this));
        this.f4786u = kVar.e().e(new C0789t(this, kVar));
    }
}
