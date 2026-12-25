package p098gc;

import Lb.o;
import Lb.r;
import Lb.u;
import Lb.x;
import Lb.y;
import Na.AbstractC1199u;
import Na.O;
import Na.X;
import Nb.g;
import Ub.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1943a;
import p026bb.AbstractC1954l;
import p026bb.n;
import p027bc.k;
import p027bc.l;
import p027bc.q;
import p070ec.C2372n;
import p070ec.C2374p;
import p070ec.InterfaceC2380w;
import p070ec.K;
import p070ec.L;
import p070ec.N;
import p070ec.P;
import p112hc.i;
import p112hc.j;
import p126ic.AbstractC2525b;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p126ic.v0;
import p251rb.A;
import p251rb.AbstractC2946u;
import p251rb.C2947v;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.M;
import p251rb.Z;
import p251rb.f0;
import p251rb.g0;
import p251rb.h0;
import p251rb.k0;
import p251rb.q0;
import p251rb.r0;
import p251rb.t0;
import p265sb.h;
import p293ub.AbstractC3010a;
import p293ub.AbstractC3027s;
import p293ub.C3018i;
import p293ub.C3026q;

/* JADX INFO: renamed from: gc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2450m extends AbstractC3010a implements InterfaceC2939m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final AbstractC2946u f36013A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final EnumC2932f f36014B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C2374p f36015C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f36016D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final l f36017E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f36018F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final f0 f36019G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final c f36020H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final InterfaceC2939m f36021I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final j f36022J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final i f36023K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final j f36024L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final i f36025M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final j f36026N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final N.a f36027O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final h f36028P;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lb.c f36029v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Nb.a f36030w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h0 f36031x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Qb.b f36032y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final E f36033z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gc.m$b */
    final class b extends AbstractC2525b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i f36039d;

        public b() {
            super(C2450m.this.k1().h());
            this.f36039d = C2450m.this.k1().h().c(new C2451n(C2450m.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List M(C2450m c2450m) {
            return q0.g(c2450m);
        }

        @Override // p126ic.AbstractC2558v, p126ic.v0
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public C2450m r() {
            return C2450m.this;
        }

        @Override // p126ic.v0
        public List b() {
            return (List) this.f36039d.invoke();
        }

        @Override // p126ic.AbstractC2553p
        protected Collection o() {
            String strF;
            Qb.c cVarA;
            List listO = g.o(C2450m.this.l1(), C2450m.this.k1().j());
            C2450m c2450m = C2450m.this;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(c2450m.k1().i().u((r) it.next()));
            }
            List listF0 = AbstractC1199u.F0(arrayList, C2450m.this.k1().c().c().a(C2450m.this));
            ArrayList<M.b> arrayList2 = new ArrayList();
            Iterator it2 = listF0.iterator();
            while (it2.hasNext()) {
                InterfaceC2934h interfaceC2934hR = ((S) it2.next()).U0().r();
                M.b bVar = interfaceC2934hR instanceof M.b ? (M.b) interfaceC2934hR : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC2380w interfaceC2380wJ = C2450m.this.k1().c().j();
                C2450m c2450m2 = C2450m.this;
                ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(arrayList2, 10));
                for (M.b bVar2 : arrayList2) {
                    Qb.b bVarN = Yb.e.n(bVar2);
                    if (bVarN == null || (cVarA = bVarN.a()) == null || (strF = cVarA.a()) == null) {
                        strF = bVar2.getName().f();
                        n.f(strF, "asString(...)");
                    }
                    arrayList3.add(strF);
                }
                interfaceC2380wJ.b(c2450m2, arrayList3);
            }
            return AbstractC1199u.U0(listF0);
        }

        @Override // p126ic.v0
        public boolean s() {
            return true;
        }

        public String toString() {
            String string = C2450m.this.getName().toString();
            n.f(string, "toString(...)");
            return string;
        }

        @Override // p126ic.AbstractC2553p
        protected k0 w() {
            return k0.a.f42543a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gc.m$c */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f36041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p112hc.h f36042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i f36043c;

        public c() {
            List listG0 = C2450m.this.l1().G0();
            n.f(listG0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(listG0, 10)), 16));
            for (Object obj : listG0) {
                linkedHashMap.put(L.b(C2450m.this.k1().g(), ((Lb.h) obj).F()), obj);
            }
            this.f36041a = linkedHashMap;
            this.f36042b = C2450m.this.k1().h().e(new C2452o(this, C2450m.this));
            this.f36043c = C2450m.this.k1().h().c(new C2453p(this));
        }

        private final Set e() {
            HashSet hashSet = new HashSet();
            Iterator it = C2450m.this.n().m().iterator();
            while (it.hasNext()) {
                for (InterfaceC2939m interfaceC2939m : bc.n.a.a(((S) it.next()).q(), null, null, 3, null)) {
                    if ((interfaceC2939m instanceof g0) || (interfaceC2939m instanceof Z)) {
                        hashSet.add(((InterfaceC2928b) interfaceC2939m).getName());
                    }
                }
            }
            List listL0 = C2450m.this.l1().L0();
            n.f(listL0, "getFunctionList(...)");
            C2450m c2450m = C2450m.this;
            Iterator it2 = listL0.iterator();
            while (it2.hasNext()) {
                hashSet.add(L.b(c2450m.k1().g(), ((Lb.j) it2.next()).h0()));
            }
            List listZ0 = C2450m.this.l1().Z0();
            n.f(listZ0, "getPropertyList(...)");
            C2450m c2450m2 = C2450m.this;
            Iterator it3 = listZ0.iterator();
            while (it3.hasNext()) {
                hashSet.add(L.b(c2450m2.k1().g(), ((o) it3.next()).g0()));
            }
            return X.j(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2931e f(c cVar, C2450m c2450m, Qb.f fVar) {
            n.g(fVar, "name");
            Lb.h hVar = (Lb.h) cVar.f36041a.get(fVar);
            if (hVar != null) {
                return C3026q.S0(c2450m.k1().h(), c2450m, fVar, cVar.f36043c, new C2438a(c2450m.k1().h(), new C2454q(c2450m, hVar)), h0.f42540a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List g(C2450m c2450m, Lb.h hVar) {
            return AbstractC1199u.U0(c2450m.k1().c().d().h(c2450m.p1(), hVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set h(c cVar) {
            return cVar.e();
        }

        public final Collection d() {
            Set setKeySet = this.f36041a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                InterfaceC2931e interfaceC2931eI = i((Qb.f) it.next());
                if (interfaceC2931eI != null) {
                    arrayList.add(interfaceC2931eI);
                }
            }
            return arrayList;
        }

        public final InterfaceC2931e i(Qb.f fVar) {
            n.g(fVar, "name");
            return (InterfaceC2931e) this.f36042b.c(fVar);
        }
    }

    /* JADX INFO: renamed from: gc.m$d */
    /* synthetic */ class d extends AbstractC1943a implements Function1 {
        d(Object obj) {
            super(1, obj, p070ec.X.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC2530d0 c(r rVar) {
            n.g(rVar, "p0");
            return p070ec.X.q((p070ec.X) this.f27331q, rVar, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: gc.m$e */
    /* synthetic */ class e extends AbstractC1954l implements Function1 {
        e(Object obj) {
            super(1, obj, C2450m.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final AbstractC2530d0 c(Qb.f fVar) {
            n.g(fVar, "p0");
            return ((C2450m) this.f27342r).q1(fVar);
        }
    }

    /* JADX INFO: renamed from: gc.m$f */
    /* synthetic */ class f extends AbstractC1954l implements Function1 {
        f(Object obj) {
            super(1, obj, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final a c(p140jc.g gVar) {
            n.g(gVar, "p0");
            return new a((C2450m) this.f27342r, gVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2450m(C2374p c2374p, Lb.c cVar, Nb.d dVar, Nb.a aVar, h0 h0Var) {
        l qVar;
        super(c2374p.h(), L.a(dVar, cVar.I0()).h());
        n.g(c2374p, "outerContext");
        n.g(cVar, "classProto");
        n.g(dVar, "nameResolver");
        n.g(aVar, "metadataVersion");
        n.g(h0Var, "sourceElement");
        this.f36029v = cVar;
        this.f36030w = aVar;
        this.f36031x = h0Var;
        this.f36032y = L.a(dVar, cVar.I0());
        p070ec.O o10 = p070ec.O.f34683a;
        this.f36033z = o10.b((Lb.l) Nb.b.f11710e.d(cVar.H0()));
        this.f36013A = P.a(o10, (y) Nb.b.f11709d.d(cVar.H0()));
        EnumC2932f enumC2932fA = o10.a((Lb.c.EnumC0143c) Nb.b.f11711f.d(cVar.H0()));
        this.f36014B = enumC2932fA;
        List listK1 = cVar.k1();
        n.f(listK1, "getTypeParameterList(...)");
        u uVarL1 = cVar.l1();
        n.f(uVarL1, "getTypeTable(...)");
        Nb.h hVar = new Nb.h(uVarL1);
        Nb.i.a aVar2 = Nb.i.f11744b;
        x xVarN1 = cVar.n1();
        n.f(xVarN1, "getVersionRequirementTable(...)");
        C2374p c2374pA = c2374p.a(this, listK1, dVar, hVar, aVar2.a(xVarN1), aVar);
        this.f36015C = c2374pA;
        Boolean boolD = Nb.b.f11718m.d(cVar.H0());
        n.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        this.f36016D = zBooleanValue;
        EnumC2932f enumC2932f = EnumC2932f.ENUM_CLASS;
        if (enumC2932fA == enumC2932f) {
            qVar = new q(c2374pA.h(), this, zBooleanValue || n.c(c2374pA.c().i().a(), Boolean.TRUE));
        } else {
            qVar = k.b.f27407b;
        }
        this.f36017E = qVar;
        this.f36018F = new b();
        this.f36019G = f0.f42534e.a(this, c2374pA.h(), c2374pA.c().n().d(), new f(this));
        this.f36020H = enumC2932fA == enumC2932f ? new c() : null;
        InterfaceC2939m interfaceC2939mE = c2374p.e();
        this.f36021I = interfaceC2939mE;
        this.f36022J = c2374pA.h().h(new C2441d(this));
        this.f36023K = c2374pA.h().c(new C2442e(this));
        this.f36024L = c2374pA.h().h(new C2443f(this));
        this.f36025M = c2374pA.h().c(new C2444g(this));
        this.f36026N = c2374pA.h().h(new C2445h(this));
        Nb.d dVarG = c2374pA.g();
        Nb.h hVarJ = c2374pA.j();
        C2450m c2450m = interfaceC2939mE instanceof C2450m ? (C2450m) interfaceC2939mE : null;
        this.f36027O = new N.a(cVar, dVarG, hVarJ, h0Var, c2450m != null ? c2450m.f36027O : null);
        this.f36028P = !Nb.b.f11708c.d(cVar.H0()).booleanValue() ? h.f43060m.b() : new T(c2374pA.h(), new C2446i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b1(C2450m c2450m) {
        return AbstractC1199u.U0(c2450m.f36015C.c().d().j(c2450m.f36027O));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e c1(C2450m c2450m) {
        return c2450m.d1();
    }

    private final InterfaceC2931e d1() {
        if (!this.f36029v.o1()) {
            return null;
        }
        InterfaceC2934h interfaceC2934hF = m1().f(L.b(this.f36015C.g(), this.f36029v.s0()), p363zb.d.FROM_DESERIALIZATION);
        if (interfaceC2934hF instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hF;
        }
        return null;
    }

    private final Collection e1() {
        return AbstractC1199u.F0(AbstractC1199u.F0(g1(), AbstractC1199u.p(J())), this.f36015C.c().c().e(this));
    }

    private final InterfaceC2930d f1() {
        Object next;
        if (this.f36014B.f()) {
            C3018i c3018iL = Ub.h.l(this, h0.f42540a);
            c3018iL.n1(r());
            return c3018iL;
        }
        List listX0 = this.f36029v.x0();
        n.f(listX0, "getConstructorList(...)");
        Iterator it = listX0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (Nb.b.f11719n.d(((Lb.e) next).N()).booleanValue());
        Lb.e eVar = (Lb.e) next;
        if (eVar != null) {
            return this.f36015C.f().r(eVar, true);
        }
        return null;
    }

    private final List g1() {
        List listX0 = this.f36029v.x0();
        n.f(listX0, "getConstructorList(...)");
        ArrayList<Lb.e> arrayList = new ArrayList();
        for (Object obj : listX0) {
            Boolean boolD = Nb.b.f11719n.d(((Lb.e) obj).N());
            n.f(boolD, "get(...)");
            if (boolD.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        for (Lb.e eVar : arrayList) {
            K kF = this.f36015C.f();
            n.d(eVar);
            arrayList2.add(kF.r(eVar, false));
        }
        return arrayList2;
    }

    private final Collection h1() {
        if (this.f36033z != E.SEALED) {
            return AbstractC1199u.l();
        }
        List<Integer> listA1 = this.f36029v.a1();
        n.d(listA1);
        if (listA1.isEmpty()) {
            return Ub.a.f17480a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listA1) {
            C2372n c2372nC = this.f36015C.c();
            Nb.d dVarG = this.f36015C.g();
            n.d(num);
            InterfaceC2931e interfaceC2931eB = c2372nC.b(L.a(dVarG, num.intValue()));
            if (interfaceC2931eB != null) {
                arrayList.add(interfaceC2931eB);
            }
        }
        return arrayList;
    }

    private final r0 i1() {
        if (!z() && !x()) {
            return null;
        }
        r0 r0VarB = p070ec.Z.b(this.f36029v, this.f36015C.g(), this.f36015C.j(), new d(this.f36015C.i()), new e(this));
        if (r0VarB != null) {
            return r0VarB;
        }
        if (this.f36030w.c(1, 5, 1)) {
            return null;
        }
        InterfaceC2930d interfaceC2930dJ = J();
        if (interfaceC2930dJ == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List listK = interfaceC2930dJ.k();
        n.f(listK, "getValueParameters(...)");
        Qb.f name = ((t0) AbstractC1199u.j0(listK)).getName();
        n.f(name, "getName(...)");
        AbstractC2530d0 abstractC2530d0Q1 = q1(name);
        if (abstractC2530d0Q1 != null) {
            return new A(name, abstractC2530d0Q1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection j1(C2450m c2450m) {
        return c2450m.e1();
    }

    private final a m1() {
        return (a) this.f36019G.c(this.f36015C.c().n().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC2530d0 q1(Qb.f fVar) {
        Iterator it = m1().c(fVar, p363zb.d.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((Z) next).T() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        Z z11 = (Z) obj;
        return (AbstractC2530d0) (z11 != null ? z11.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2930d s1(C2450m c2450m) {
        return c2450m.f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t1(C2450m c2450m) {
        return c2450m.h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 u1(C2450m c2450m) {
        return c2450m.i1();
    }

    @Override // p251rb.InterfaceC2931e
    public Collection E() {
        return (Collection) this.f36025M.invoke();
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        Boolean boolD = Nb.b.f11712g.d(this.f36029v.H0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return (InterfaceC2930d) this.f36022J.invoke();
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        Boolean boolD = Nb.b.f11713h.d(this.f36029v.H0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p251rb.InterfaceC2931e
    public r0 Z() {
        return (r0) this.f36026N.invoke();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        return this.f36021I;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p293ub.AbstractC3010a, p251rb.InterfaceC2931e
    public List d0() {
        List listB = g.b(this.f36029v, this.f36015C.j());
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new p293ub.N(Q0(), new p041cc.b(this, this.f36015C.i().u((r) it.next()), null, null), h.f43060m.b()));
        }
        return arrayList;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return Nb.b.f11711f.d(this.f36029v.H0()) == Lb.c.EnumC0143c.COMPANION_OBJECT;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        return this.f36013A;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        return this.f36028P;
    }

    @Override // p251rb.InterfaceC2931e
    public Collection i() {
        return (Collection) this.f36023K.invoke();
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        Boolean boolD = Nb.b.f11717l.d(this.f36029v.H0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    public final C2374p k1() {
        return this.f36015C;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        return this.f36014B;
    }

    public final Lb.c l1() {
        return this.f36029v;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        return this.f36031x;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        return this.f36018F;
    }

    public final Nb.a n1() {
        return this.f36030w;
    }

    @Override // p251rb.D
    public boolean o0() {
        Boolean boolD = Nb.b.f11715j.d(this.f36029v.H0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public l q0() {
        return this.f36017E;
    }

    public final N.a p1() {
        return this.f36027O;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return (InterfaceC2931e) this.f36024L.invoke();
    }

    public final boolean r1(Qb.f fVar) {
        n.g(fVar, "name");
        return m1().t().contains(fVar);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(o0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        return this.f36015C.i().m();
    }

    @Override // p251rb.D
    public boolean v() {
        Boolean boolD = Nb.b.f11714i.d(this.f36029v.H0());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        return this.f36033z;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return Nb.b.f11716k.d(this.f36029v.H0()).booleanValue() && this.f36030w.c(1, 4, 2);
    }

    @Override // p293ub.z
    protected k x0(p140jc.g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return this.f36019G.c(gVar);
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return Nb.b.f11716k.d(this.f36029v.H0()).booleanValue() && this.f36030w.e(1, 4, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gc.m$a */
    final class a extends w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p140jc.g f36034g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final i f36035h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final i f36036i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C2450m f36037j;

        /* JADX INFO: renamed from: gc.m$a$a, reason: collision with other inner class name */
        public static final class C0475a extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f36038a;

            C0475a(List list) {
                this.f36038a = list;
            }

            @Override // Ub.n
            public void a(InterfaceC2928b interfaceC2928b) {
                n.g(interfaceC2928b, "fakeOverride");
                Ub.o.K(interfaceC2928b, null);
                this.f36038a.add(interfaceC2928b);
            }

            @Override // Ub.m
            protected void e(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
                n.g(interfaceC2928b, "fromSuper");
                n.g(interfaceC2928b2, "fromCurrent");
                if (interfaceC2928b2 instanceof AbstractC3027s) {
                    ((AbstractC3027s) interfaceC2928b2).b1(C2947v.f42565a, interfaceC2928b);
                }
            }
        }

        public a(C2450m c2450m, p140jc.g gVar) {
            n.g(gVar, "kotlinTypeRefiner");
            this.f36037j = c2450m;
            C2374p c2374pK1 = c2450m.k1();
            List listL0 = c2450m.l1().L0();
            n.f(listL0, "getFunctionList(...)");
            List listZ0 = c2450m.l1().Z0();
            n.f(listZ0, "getPropertyList(...)");
            List listH1 = c2450m.l1().h1();
            n.f(listH1, "getTypeAliasList(...)");
            List listW0 = c2450m.l1().W0();
            n.f(listW0, "getNestedClassNameList(...)");
            Nb.d dVarG = c2450m.k1().g();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listW0, 10));
            Iterator it = listW0.iterator();
            while (it.hasNext()) {
                arrayList.add(L.b(dVarG, ((Number) it.next()).intValue()));
            }
            super(c2374pK1, listL0, listZ0, listH1, new C2447j(arrayList));
            this.f36034g = gVar;
            this.f36035h = s().h().c(new C2448k(this));
            this.f36036i = s().h().c(new C2449l(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(a aVar) {
            return aVar.m(p027bc.d.f27378o, k.f27404a.c(), p363zb.d.WHEN_GET_ALL_DESCRIPTORS);
        }

        private final void G(Qb.f fVar, Collection collection, List list) {
            s().c().n().a().v(fVar, collection, new ArrayList(list), H(), new C0475a(list));
        }

        private final C2450m H() {
            return this.f36037j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection J(a aVar) {
            return aVar.f36034g.g(aVar.H());
        }

        @Override // p098gc.w
        protected boolean A(g0 g0Var) {
            n.g(g0Var, "function");
            return s().c().t().b(this.f36037j, g0Var);
        }

        public void I(Qb.f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            p349yb.a.a(s().c().p(), bVar, H(), fVar);
        }

        @Override // p098gc.w, p027bc.l, p027bc.k
        public Collection a(Qb.f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            I(fVar, bVar);
            return super.a(fVar, bVar);
        }

        @Override // p098gc.w, p027bc.l, p027bc.k
        public Collection c(Qb.f fVar, p363zb.b bVar) {
            n.g(fVar, "name");
            n.g(bVar, "location");
            I(fVar, bVar);
            return super.c(fVar, bVar);
        }

        @Override // p027bc.l, p027bc.n
        public Collection e(p027bc.d dVar, Function1 function1) {
            n.g(dVar, "kindFilter");
            n.g(function1, "nameFilter");
            return (Collection) this.f36035h.invoke();
        }

        @Override // p098gc.w, p027bc.l, p027bc.n
        public InterfaceC2934h f(Qb.f fVar, p363zb.b bVar) {
            InterfaceC2931e interfaceC2931eI;
            n.g(fVar, "name");
            n.g(bVar, "location");
            I(fVar, bVar);
            c cVar = H().f36020H;
            return (cVar == null || (interfaceC2931eI = cVar.i(fVar)) == null) ? super.f(fVar, bVar) : interfaceC2931eI;
        }

        @Override // p098gc.w
        protected void j(Collection collection, Function1 function1) {
            n.g(collection, "result");
            n.g(function1, "nameFilter");
            c cVar = H().f36020H;
            Collection collectionD = cVar != null ? cVar.d() : null;
            if (collectionD == null) {
                collectionD = AbstractC1199u.l();
            }
            collection.addAll(collectionD);
        }

        @Override // p098gc.w
        protected void n(Qb.f fVar, List list) {
            n.g(fVar, "name");
            n.g(list, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f36036i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((S) it.next()).q().a(fVar, p363zb.d.FOR_ALREADY_TRACKED));
            }
            list.addAll(s().c().c().c(fVar, this.f36037j));
            G(fVar, arrayList, list);
        }

        @Override // p098gc.w
        protected void o(Qb.f fVar, List list) {
            n.g(fVar, "name");
            n.g(list, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f36036i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((S) it.next()).q().c(fVar, p363zb.d.FOR_ALREADY_TRACKED));
            }
            G(fVar, arrayList, list);
        }

        @Override // p098gc.w
        protected Qb.b p(Qb.f fVar) {
            n.g(fVar, "name");
            return this.f36037j.f36032y.d(fVar);
        }

        @Override // p098gc.w
        protected Set v() {
            List listM = H().f36018F.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                Set setG = ((S) it.next()).q().g();
                if (setG == null) {
                    return null;
                }
                AbstractC1199u.B(linkedHashSet, setG);
            }
            return linkedHashSet;
        }

        @Override // p098gc.w
        protected Set w() {
            List listM = H().f36018F.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                AbstractC1199u.B(linkedHashSet, ((S) it.next()).q().b());
            }
            linkedHashSet.addAll(s().c().c().d(this.f36037j));
            return linkedHashSet;
        }

        @Override // p098gc.w
        protected Set x() {
            List listM = H().f36018F.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listM.iterator();
            while (it.hasNext()) {
                AbstractC1199u.B(linkedHashSet, ((S) it.next()).q().d());
            }
            return linkedHashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(List list) {
            return list;
        }
    }
}
