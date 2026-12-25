package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.I0;
import p126ic.J0;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.g0;
import p251rb.m0;
import p251rb.u0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U extends p027bc.l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f4683m = {p026bb.E.j(new p026bb.x(U.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0)), p026bb.E.j(new p026bb.x(U.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0)), p026bb.E.j(new p026bb.x(U.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Db.k f4684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U f4685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p112hc.i f4686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p112hc.i f4687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p112hc.g f4688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p112hc.h f4689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p112hc.g f4690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p112hc.i f4691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p112hc.i f4692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p112hc.i f4693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p112hc.g f4694l;

    protected static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p126ic.S f4695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p126ic.S f4696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f4697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f4698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f4699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f4700f;

        public a(p126ic.S s10, p126ic.S s11, List list, List list2, boolean z10, List list3) {
            p026bb.n.g(s10, "returnType");
            p026bb.n.g(list, "valueParameters");
            p026bb.n.g(list2, "typeParameters");
            p026bb.n.g(list3, "errors");
            this.f4695a = s10;
            this.f4696b = s11;
            this.f4697c = list;
            this.f4698d = list2;
            this.f4699e = z10;
            this.f4700f = list3;
        }

        public final List a() {
            return this.f4700f;
        }

        public final boolean b() {
            return this.f4699e;
        }

        public final p126ic.S c() {
            return this.f4696b;
        }

        public final p126ic.S d() {
            return this.f4695a;
        }

        public final List e() {
            return this.f4698d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f4695a, aVar.f4695a) && p026bb.n.c(this.f4696b, aVar.f4696b) && p026bb.n.c(this.f4697c, aVar.f4697c) && p026bb.n.c(this.f4698d, aVar.f4698d) && this.f4699e == aVar.f4699e && p026bb.n.c(this.f4700f, aVar.f4700f);
        }

        public final List f() {
            return this.f4697c;
        }

        public int hashCode() {
            int iHashCode = this.f4695a.hashCode() * 31;
            p126ic.S s10 = this.f4696b;
            return ((((((((iHashCode + (s10 == null ? 0 : s10.hashCode())) * 31) + this.f4697c.hashCode()) * 31) + this.f4698d.hashCode()) * 31) + Boolean.hashCode(this.f4699e)) * 31) + this.f4700f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f4695a + ", receiverType=" + this.f4696b + ", valueParameters=" + this.f4697c + ", typeParameters=" + this.f4698d + ", hasStableParameterNames=" + this.f4699e + ", errors=" + this.f4700f + ')';
        }
    }

    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4702b;

        public b(List list, boolean z10) {
            p026bb.n.g(list, "descriptors");
            this.f4701a = list;
            this.f4702b = z10;
        }

        public final List a() {
            return this.f4701a;
        }

        public final boolean b() {
            return this.f4702b;
        }
    }

    public /* synthetic */ U(Db.k kVar, U u10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i10 & 2) != 0 ? null : u10);
    }

    private final p293ub.K E(Hb.n nVar) {
        Cb.f fVarM1 = Cb.f.m1(R(), Db.h.a(this.f4684b, nVar), p251rb.E.FINAL, Ab.V.d(nVar.g()), !nVar.H(), nVar.getName(), this.f4684b.a().t().a(nVar), U(nVar));
        p026bb.n.f(fVarM1, "create(...)");
        return fVarM1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p251rb.Z F(U u10, Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        U u11 = u10.f4685c;
        if (u11 != null) {
            return (p251rb.Z) u11.f4689g.c(fVar);
        }
        Hb.n nVarB = ((InterfaceC0773c) u10.f4687e.invoke()).b(fVar);
        if (nVarB == null || nVarB.M()) {
            return null;
        }
        return u10.a0(nVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection G(U u10, Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        U u11 = u10.f4685c;
        if (u11 != null) {
            return (Collection) u11.f4688f.c(fVar);
        }
        ArrayList arrayList = new ArrayList();
        for (Hb.r rVar : ((InterfaceC0773c) u10.f4687e.invoke()).c(fVar)) {
            Cb.e eVarZ = u10.Z(rVar);
            if (u10.V(eVarZ)) {
                u10.f4684b.a().h().a(rVar, eVarZ);
                arrayList.add(eVarZ);
            }
        }
        u10.y(arrayList, fVar);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0773c H(U u10) {
        return u10.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set I(U u10) {
        return u10.x(p027bc.d.f27385v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection J(U u10, Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) u10.f4688f.c(fVar));
        u10.e0(linkedHashSet);
        u10.B(linkedHashSet, fVar);
        return AbstractC1199u.U0(u10.f4684b.a().r().p(u10.f4684b, linkedHashSet));
    }

    private final Set M() {
        return (Set) p112hc.m.a(this.f4693k, this, f4683m[2]);
    }

    private final Set P() {
        return (Set) p112hc.m.a(this.f4691i, this, f4683m[0]);
    }

    private final Set S() {
        return (Set) p112hc.m.a(this.f4692j, this, f4683m[1]);
    }

    private final p126ic.S T(Hb.n nVar) {
        p126ic.S sP = this.f4684b.g().p(nVar.getType(), Fb.b.b(I0.COMMON, false, false, null, 7, null));
        if ((!p209ob.i.t0(sP) && !p209ob.i.w0(sP)) || !U(nVar) || !nVar.R()) {
            return sP;
        }
        p126ic.S sN = J0.n(sP);
        p026bb.n.f(sN, "makeNotNullable(...)");
        return sN;
    }

    private final boolean U(Hb.n nVar) {
        return nVar.H() && nVar.T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W(U u10, Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        ArrayList arrayList = new ArrayList();
        p266sc.a.a(arrayList, u10.f4689g.c(fVar));
        u10.C(fVar, arrayList);
        return Ub.i.t(u10.R()) ? AbstractC1199u.U0(arrayList) : AbstractC1199u.U0(u10.f4684b.a().r().p(u10.f4684b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set X(U u10) {
        return u10.D(p027bc.d.f27386w, null);
    }

    private final p251rb.Z a0(Hb.n nVar) {
        p026bb.D d10 = new p026bb.D();
        p293ub.K kE = E(nVar);
        d10.f27317q = kE;
        kE.c1(null, null, null, null);
        ((p293ub.K) d10.f27317q).i1(T(nVar), AbstractC1199u.l(), O(), null, AbstractC1199u.l());
        InterfaceC2939m interfaceC2939mR = R();
        InterfaceC2931e interfaceC2931e = interfaceC2939mR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mR : null;
        if (interfaceC2931e != null) {
            d10.f27317q = this.f4684b.a().w().h(interfaceC2931e, (p293ub.K) d10.f27317q, this.f4684b);
        }
        Object obj = d10.f27317q;
        if (Ub.i.K((u0) obj, ((p293ub.K) obj).getType())) {
            ((p293ub.K) d10.f27317q).S0(new I(this, nVar, d10));
        }
        this.f4684b.a().h().c(nVar, (p251rb.Z) d10.f27317q);
        return (p251rb.Z) d10.f27317q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p112hc.j b0(U u10, Hb.n nVar, p026bb.D d10) {
        return u10.f4684b.e().h(new J(u10, nVar, d10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Wb.g c0(U u10, Hb.n nVar, p026bb.D d10) {
        return u10.f4684b.a().g().a(nVar, (p251rb.Z) d10.f27317q);
    }

    private final void e0(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strC = Jb.C.c((g0) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strC, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection collectionB = Ub.r.b(list, T.f4682q);
                set.removeAll(list);
                set.addAll(collectionB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2927a f0(g0 g0Var) {
        p026bb.n.g(g0Var, "$this$selectMostSpecificInEachOverridableGroup");
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection t(U u10) {
        return u10.w(p027bc.d.f27378o, p027bc.k.f27404a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set u(U u10) {
        return u10.v(p027bc.d.f27383t, null);
    }

    protected final p126ic.S A(Hb.r rVar, Db.k kVar) {
        p026bb.n.g(rVar, "method");
        p026bb.n.g(kVar, "c");
        return kVar.g().p(rVar.e(), Fb.b.b(I0.COMMON, rVar.S().r(), false, null, 6, null));
    }

    protected abstract void B(Collection collection, Qb.f fVar);

    protected abstract void C(Qb.f fVar, Collection collection);

    protected abstract Set D(p027bc.d dVar, Function1 function1);

    protected final p112hc.i K() {
        return this.f4686d;
    }

    protected final Db.k L() {
        return this.f4684b;
    }

    protected final p112hc.i N() {
        return this.f4687e;
    }

    protected abstract p251rb.c0 O();

    protected final U Q() {
        return this.f4685c;
    }

    protected abstract InterfaceC2939m R();

    protected boolean V(Cb.e eVar) {
        p026bb.n.g(eVar, "<this>");
        return true;
    }

    protected abstract a Y(Hb.r rVar, List list, p126ic.S s10, List list2);

    protected final Cb.e Z(Hb.r rVar) {
        p026bb.n.g(rVar, "method");
        Cb.e eVarW1 = Cb.e.w1(R(), Db.h.a(this.f4684b, rVar), rVar.getName(), this.f4684b.a().t().a(rVar), ((InterfaceC0773c) this.f4687e.invoke()).f(rVar.getName()) != null && rVar.k().isEmpty());
        p026bb.n.f(eVarW1, "createJavaMethod(...)");
        Db.k kVarI = Db.c.i(this.f4684b, eVarW1, rVar, 0, 4, null);
        List typeParameters = rVar.getTypeParameters();
        List arrayList = new ArrayList(AbstractC1199u.w(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            m0 m0VarA = kVarI.f().a((Hb.y) it.next());
            p026bb.n.d(m0VarA);
            arrayList.add(m0VarA);
        }
        b bVarD0 = d0(kVarI, eVarW1, rVar.k());
        a aVarY = Y(rVar, arrayList, A(rVar, kVarI), bVarD0.a());
        p126ic.S sC = aVarY.c();
        eVarW1.v1(sC != null ? Ub.h.i(eVarW1, sC, p265sb.h.f43060m.b()) : null, O(), AbstractC1199u.l(), aVarY.e(), aVarY.f(), aVarY.d(), p251rb.E.f42487q.a(false, rVar.C(), !rVar.H()), Ab.V.d(rVar.g()), aVarY.c() != null ? Na.O.f(Ma.v.a(Cb.e.f2586W, AbstractC1199u.j0(bVarD0.a()))) : Na.O.i());
        eVarW1.z1(aVarY.b(), bVarD0.b());
        if (!aVarY.a().isEmpty()) {
            kVarI.a().s().a(eVarW1, aVarY.a());
        }
        return eVarW1;
    }

    @Override // p027bc.l, p027bc.k
    public Collection a(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return !b().contains(fVar) ? AbstractC1199u.l() : (Collection) this.f4690h.c(fVar);
    }

    @Override // p027bc.l, p027bc.k
    public Set b() {
        return P();
    }

    @Override // p027bc.l, p027bc.k
    public Collection c(Qb.f fVar, p363zb.b bVar) {
        p026bb.n.g(fVar, "name");
        p026bb.n.g(bVar, "location");
        return !d().contains(fVar) ? AbstractC1199u.l() : (Collection) this.f4694l.c(fVar);
    }

    @Override // p027bc.l, p027bc.k
    public Set d() {
        return S();
    }

    protected final b d0(Db.k kVar, InterfaceC2951z interfaceC2951z, List list) {
        Pair pairA;
        Qb.f name;
        p026bb.n.g(kVar, "c");
        InterfaceC2951z interfaceC2951z2 = interfaceC2951z;
        p026bb.n.g(interfaceC2951z2, "function");
        p026bb.n.g(list, "jValueParameters");
        Iterable<Na.K> iterableA1 = AbstractC1199u.a1(list);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterableA1, 10));
        boolean z10 = false;
        for (Na.K k10 : iterableA1) {
            int iA = k10.a();
            Hb.B b10 = (Hb.B) k10.b();
            p265sb.h hVarA = Db.h.a(kVar, b10);
            Fb.a aVarB = Fb.b.b(I0.COMMON, false, false, null, 7, null);
            if (b10.a()) {
                Hb.x type = b10.getType();
                Hb.f fVar = type instanceof Hb.f ? (Hb.f) type : null;
                if (fVar == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + b10);
                }
                p126ic.S sL = kVar.g().l(fVar, aVarB, true);
                pairA = Ma.v.a(sL, kVar.d().p().k(sL));
            } else {
                pairA = Ma.v.a(kVar.g().p(b10.getType(), aVarB), null);
            }
            p126ic.S s10 = (p126ic.S) pairA.getFirst();
            p126ic.S s11 = (p126ic.S) pairA.getSecond();
            if (p026bb.n.c(interfaceC2951z2.getName().f(), "equals") && list.size() == 1 && p026bb.n.c(kVar.d().p().J(), s10)) {
                name = Qb.f.l("other");
            } else {
                name = b10.getName();
                if (name == null) {
                    z10 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(iA);
                    name = Qb.f.l(sb2.toString());
                    p026bb.n.f(name, "identifier(...)");
                }
            }
            boolean z11 = z10;
            p026bb.n.d(name);
            arrayList.add(new p293ub.V(interfaceC2951z2, null, iA, hVarA, name, s10, false, false, false, s11, kVar.a().t().a(b10)));
            interfaceC2951z2 = interfaceC2951z;
            z10 = z11;
        }
        return new b(AbstractC1199u.U0(arrayList), z10);
    }

    @Override // p027bc.l, p027bc.n
    public Collection e(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        p026bb.n.g(function1, "nameFilter");
        return (Collection) this.f4686d.invoke();
    }

    @Override // p027bc.l, p027bc.k
    public Set g() {
        return M();
    }

    public String toString() {
        return "Lazy scope for " + R();
    }

    protected abstract Set v(p027bc.d dVar, Function1 function1);

    protected final List w(p027bc.d dVar, Function1 function1) {
        p026bb.n.g(dVar, "kindFilter");
        p026bb.n.g(function1, "nameFilter");
        p363zb.d dVar2 = p363zb.d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (dVar.a(p027bc.d.f27366c.c())) {
            for (Qb.f fVar : v(dVar, function1)) {
                if (((Boolean) function1.c(fVar)).booleanValue()) {
                    p266sc.a.a(linkedHashSet, f(fVar, dVar2));
                }
            }
        }
        if (dVar.a(p027bc.d.f27366c.d()) && !dVar.l().contains(bc.c.a.f27363a)) {
            for (Qb.f fVar2 : x(dVar, function1)) {
                if (((Boolean) function1.c(fVar2)).booleanValue()) {
                    linkedHashSet.addAll(a(fVar2, dVar2));
                }
            }
        }
        if (dVar.a(p027bc.d.f27366c.i()) && !dVar.l().contains(bc.c.a.f27363a)) {
            for (Qb.f fVar3 : D(dVar, function1)) {
                if (((Boolean) function1.c(fVar3)).booleanValue()) {
                    linkedHashSet.addAll(c(fVar3, dVar2));
                }
            }
        }
        return AbstractC1199u.U0(linkedHashSet);
    }

    protected abstract Set x(p027bc.d dVar, Function1 function1);

    protected void y(Collection collection, Qb.f fVar) {
        p026bb.n.g(collection, "result");
        p026bb.n.g(fVar, "name");
    }

    protected abstract InterfaceC0773c z();

    public U(Db.k kVar, U u10) {
        p026bb.n.g(kVar, "c");
        this.f4684b = kVar;
        this.f4685c = u10;
        this.f4686d = kVar.e().f(new H(this), AbstractC1199u.l());
        this.f4687e = kVar.e().c(new K(this));
        this.f4688f = kVar.e().i(new L(this));
        this.f4689g = kVar.e().e(new M(this));
        this.f4690h = kVar.e().i(new N(this));
        this.f4691i = kVar.e().c(new O(this));
        this.f4692j = kVar.e().c(new P(this));
        this.f4693k = kVar.e().c(new Q(this));
        this.f4694l = kVar.e().i(new S(this));
    }
}
