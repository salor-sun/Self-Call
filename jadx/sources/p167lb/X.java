package p167lb;

import Lb.o;
import Ma.j;
import Ma.m;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Ub.i;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.E;
import p026bb.J;
import p026bb.n;
import p026bb.x;
import p027bc.f;
import p070ec.K;
import p098gc.C2450m;
import p125ib.k;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p209ob.e;
import p251rb.AbstractC2950y;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.h0;
import p251rb.m0;
import p293ub.C3020k;
import p293ub.C3025p;
import p308vc.q;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends AbstractC2614d0 implements p125ib.d, Y, X0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Class f38998t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Lazy f38999u;

    public final class a extends AbstractC2614d0.b {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final /* synthetic */ k[] f39000w = {E.j(new x(a.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), E.j(new x(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0)), E.j(new x(a.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0)), E.j(new x(a.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0)), E.j(new x(a.class, "constructors", "getConstructors()Ljava/util/Collection;", 0)), E.j(new x(a.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0)), E.j(new x(a.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0)), E.j(new x(a.class, "supertypes", "getSupertypes()Ljava/util/List;", 0)), E.j(new x(a.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0)), E.j(new x(a.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0)), E.j(new x(a.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a1.a f39001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a1.a f39002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a1.a f39003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final a1.a f39004g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final a1.a f39005h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a1.a f39006i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Lazy f39007j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final a1.a f39008k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final a1.a f39009l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final a1.a f39010m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final a1.a f39011n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final a1.a f39012o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final a1.a f39013p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final a1.a f39014q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final a1.a f39015r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final a1.a f39016s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final a1.a f39017t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final a1.a f39018u;

        public a() {
            super();
            this.f39001d = a1.b(new C(X.this));
            this.f39002e = a1.b(new N(this));
            this.f39003f = a1.b(new O(X.this, this));
            this.f39004g = a1.b(new P(X.this));
            this.f39005h = a1.b(new Q(X.this));
            this.f39006i = a1.b(new S(this));
            this.f39007j = j.a(m.PUBLICATION, new T(this, X.this));
            this.f39008k = a1.b(new U(this, X.this));
            this.f39009l = a1.b(new V(this, X.this));
            this.f39010m = a1.b(new W(this));
            this.f39011n = a1.b(new D(X.this));
            this.f39012o = a1.b(new E(X.this));
            this.f39013p = a1.b(new F(X.this));
            this.f39014q = a1.b(new G(X.this));
            this.f39015r = a1.b(new H(this));
            this.f39016s = a1.b(new I(this));
            this.f39017t = a1.b(new J(this));
            this.f39018u = a1.b(new K(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List A(a aVar) {
            return j1.e(aVar.N());
        }

        private final String B(Class cls) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                n.d(simpleName);
                return q.S0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                n.d(simpleName);
                return q.R0(simpleName, '$', null, 2, null);
            }
            n.d(simpleName);
            return q.S0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(X x10) {
            Collection collectionN = x10.N();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionN, 10));
            Iterator it = collectionN.iterator();
            while (it.hasNext()) {
                arrayList.add(new C2624i0(x10, (InterfaceC2938l) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List D(a aVar) {
            return AbstractC1199u.F0(aVar.L(), aVar.M());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection E(X x10) {
            return x10.Q(x10.h0(), AbstractC2614d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(X x10) {
            return x10.Q(x10.i0(), AbstractC2614d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2931e G(X x10) {
            Qb.b bVarE0 = x10.e0();
            p321wb.k kVarB = ((a) x10.f0().getValue()).b();
            InterfaceC2931e interfaceC2931eB = (bVarE0.i() && x10.c().isAnnotationPresent(Metadata.class)) ? kVarB.a().b(bVarE0) : AbstractC2950y.b(kVarB.b(), bVarE0);
            return interfaceC2931eB == null ? x10.c0(bVarE0, kVarB) : interfaceC2931eB;
        }

        private final Collection M() {
            Object objB = this.f39012o.b(this, f39000w[10]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        private final Collection O() {
            Object objB = this.f39013p.b(this, f39000w[11]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        private final Collection P() {
            Object objB = this.f39014q.b(this, f39000w[12]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection T(X x10) {
            return x10.Q(x10.h0(), AbstractC2614d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection U(X x10) {
            return x10.Q(x10.i0(), AbstractC2614d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List V(a aVar) {
            Collection collectionA = bc.n.a.a(aVar.N().Y(), null, null, 3, null);
            ArrayList<InterfaceC2939m> arrayList = new ArrayList();
            for (Object obj : collectionA) {
                if (!i.B((InterfaceC2939m) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC2939m interfaceC2939m : arrayList) {
                InterfaceC2931e interfaceC2931e = interfaceC2939m instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939m : null;
                Class clsQ = interfaceC2931e != null ? j1.q(interfaceC2931e) : null;
                X x10 = clsQ != null ? new X(clsQ) : null;
                if (x10 != null) {
                    arrayList2.add(x10);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object W(a aVar, X x10) throws IllegalAccessException {
            InterfaceC2931e interfaceC2931eN = aVar.N();
            if (interfaceC2931eN.l() != EnumC2932f.OBJECT) {
                return null;
            }
            Object obj = ((!interfaceC2931eN.f0() || e.a(p209ob.d.f40787a, interfaceC2931eN)) ? x10.c().getDeclaredField("INSTANCE") : x10.c().getEnclosingClass().getDeclaredField(interfaceC2931eN.getName().f())).get(null);
            n.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String X(X x10) {
            if (x10.c().isAnonymousClass()) {
                return null;
            }
            Qb.b bVarE0 = x10.e0();
            if (bVarE0.i()) {
                return null;
            }
            return bVarE0.a().a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List Y(a aVar) {
            Collection<InterfaceC2931e> collectionE = aVar.N().E();
            n.f(collectionE, "getSealedSubclasses(...)");
            ArrayList arrayList = new ArrayList();
            for (InterfaceC2931e interfaceC2931e : collectionE) {
                n.e(interfaceC2931e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class clsQ = j1.q(interfaceC2931e);
                X x10 = clsQ != null ? new X(clsQ) : null;
                if (x10 != null) {
                    arrayList.add(x10);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String Z(X x10, a aVar) {
            if (x10.c().isAnonymousClass()) {
                return null;
            }
            Qb.b bVarE0 = x10.e0();
            if (bVarE0.i()) {
                return aVar.B(x10.c());
            }
            String strF = bVarE0.h().f();
            n.f(strF, "asString(...)");
            return strF;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List a0(a aVar, X x10) {
            Collection<S> collectionM = aVar.N().n().m();
            n.f(collectionM, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionM.size());
            for (S s10 : collectionM) {
                n.d(s10);
                arrayList.add(new U0(s10, new L(s10, aVar, x10)));
            }
            if (!p209ob.i.v0(aVar.N())) {
                if (arrayList.isEmpty()) {
                    AbstractC2530d0 abstractC2530d0I = Yb.e.m(aVar.N()).i();
                    n.f(abstractC2530d0I, "getAnyType(...)");
                    arrayList.add(new U0(abstractC2530d0I, M.f38962q));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        EnumC2932f enumC2932fL = i.e(((U0) it.next()).E()).l();
                        n.f(enumC2932fL, "getKind(...)");
                        if (enumC2932fL == EnumC2932f.INTERFACE || enumC2932fL == EnumC2932f.ANNOTATION_CLASS) {
                        }
                    }
                    AbstractC2530d0 abstractC2530d0I2 = Yb.e.m(aVar.N()).i();
                    n.f(abstractC2530d0I2, "getAnyType(...)");
                    arrayList.add(new U0(abstractC2530d0I2, M.f38962q));
                }
            }
            return p266sc.a.c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type b0(S s10, a aVar, X x10) {
            InterfaceC2934h interfaceC2934hR = s10.U0().r();
            if (!(interfaceC2934hR instanceof InterfaceC2931e)) {
                throw new Y0("Supertype not a class: " + interfaceC2934hR);
            }
            Class clsQ = j1.q((InterfaceC2931e) interfaceC2934hR);
            if (clsQ == null) {
                throw new Y0("Unsupported superclass of " + aVar + ": " + interfaceC2934hR);
            }
            if (n.c(x10.c().getSuperclass(), clsQ)) {
                Type genericSuperclass = x10.c().getGenericSuperclass();
                n.d(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = x10.c().getInterfaces();
            n.f(interfaces, "getInterfaces(...)");
            int iD0 = AbstractC1193n.d0(interfaces, clsQ);
            if (iD0 >= 0) {
                Type type = x10.c().getGenericInterfaces()[iD0];
                n.d(type);
                return type;
            }
            throw new Y0("No superclass of " + aVar + " in Java reflection for " + interfaceC2934hR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type c0() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d0(a aVar, X x10) {
            List<m0> listU = aVar.N().u();
            n.f(listU, "getDeclaredTypeParameters(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listU, 10));
            for (m0 m0Var : listU) {
                n.d(m0Var);
                arrayList.add(new W0(x10, m0Var));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List x(a aVar) {
            return AbstractC1199u.F0(aVar.H(), aVar.I());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List y(a aVar) {
            return AbstractC1199u.F0(aVar.L(), aVar.O());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List z(a aVar) {
            return AbstractC1199u.F0(aVar.M(), aVar.P());
        }

        public final Collection H() {
            Object objB = this.f39015r.b(this, f39000w[13]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final Collection I() {
            Object objB = this.f39016s.b(this, f39000w[14]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final List J() {
            Object objB = this.f39002e.b(this, f39000w[1]);
            n.f(objB, "getValue(...)");
            return (List) objB;
        }

        public final Collection K() {
            Object objB = this.f39005h.b(this, f39000w[4]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final Collection L() {
            Object objB = this.f39011n.b(this, f39000w[9]);
            n.f(objB, "getValue(...)");
            return (Collection) objB;
        }

        public final InterfaceC2931e N() {
            Object objB = this.f39001d.b(this, f39000w[0]);
            n.f(objB, "getValue(...)");
            return (InterfaceC2931e) objB;
        }

        public final String Q() {
            return (String) this.f39004g.b(this, f39000w[3]);
        }

        public final String R() {
            return (String) this.f39003f.b(this, f39000w[2]);
        }

        public final List S() {
            Object objB = this.f39009l.b(this, f39000w[7]);
            n.f(objB, "getValue(...)");
            return (List) objB;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39020a;

        static {
            int[] iArr = new int[Kb.a.EnumC0130a.values().length];
            try {
                iArr[Kb.a.EnumC0130a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kb.a.EnumC0130a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kb.a.EnumC0130a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Kb.a.EnumC0130a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Kb.a.EnumC0130a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Kb.a.EnumC0130a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f39020a = iArr;
        }
    }

    public static final class c extends f {
        c(C3020k c3020k, p112hc.n nVar) {
            super(nVar, c3020k);
        }

        @Override // p027bc.f
        protected List j() {
            return AbstractC1199u.l();
        }
    }

    /* synthetic */ class d extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final d f39021z = new d();

        d() {
            super(2, K.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Z w(K k10, o oVar) {
            n.g(k10, "p0");
            n.g(oVar, "p1");
            return k10.u(oVar);
        }
    }

    public X(Class cls) {
        n.g(cls, "jClass");
        this.f38998t = cls;
        this.f38999u = j.a(m.PUBLICATION, new B(this));
    }

    private final InterfaceC2931e b0(Qb.b bVar, p321wb.k kVar) {
        C3020k c3020k = new C3020k(new C3025p(kVar.b(), bVar.f()), bVar.h(), p251rb.E.FINAL, EnumC2932f.CLASS, AbstractC1199u.e(kVar.b().p().h().r()), h0.f42540a, false, kVar.a().u());
        c3020k.R0(new c(c3020k, kVar.a().u()), Na.X.d(), null);
        return c3020k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2931e c0(Qb.b bVar, p321wb.k kVar) {
        Kb.a aVarD;
        if (c().isSynthetic()) {
            return b0(bVar, kVar);
        }
        p321wb.f fVarA = p321wb.f.f45077c.a(c());
        Kb.a.EnumC0130a enumC0130aC = (fVarA == null || (aVarD = fVarA.d()) == null) ? null : aVarD.c();
        switch (enumC0130aC == null ? -1 : b.f39020a[enumC0130aC.ordinal()]) {
            case -1:
            case 6:
                throw new Y0("Unresolved class: " + c() + " (kind = " + enumC0130aC + ')');
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
            default:
                throw new Ma.n();
            case 1:
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return b0(bVar, kVar);
            case 5:
                throw new Y0("Unknown class: " + c() + " (kind = " + enumC0130aC + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a d0(X x10) {
        return x10.new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Qb.b e0() {
        return f1.f39054a.c(c());
    }

    @Override // p125ib.d
    public String A() {
        return ((a) this.f38999u.getValue()).R();
    }

    @Override // p167lb.AbstractC2614d0
    public Collection N() {
        InterfaceC2931e interfaceC2931eG = g();
        if (interfaceC2931eG.l() == EnumC2932f.INTERFACE || interfaceC2931eG.l() == EnumC2932f.OBJECT) {
            return AbstractC1199u.l();
        }
        Collection collectionI = interfaceC2931eG.i();
        n.f(collectionI, "getConstructors(...)");
        return collectionI;
    }

    @Override // p167lb.AbstractC2614d0
    public Collection O(Qb.f fVar) {
        n.g(fVar, "name");
        p027bc.k kVarH0 = h0();
        p363zb.d dVar = p363zb.d.FROM_REFLECTION;
        return AbstractC1199u.F0(kVarH0.a(fVar, dVar), i0().a(fVar, dVar));
    }

    @Override // p167lb.AbstractC2614d0
    public Z P(int i10) {
        Class<?> declaringClass;
        if (n.c(c().getSimpleName(), "DefaultImpls") && (declaringClass = c().getDeclaringClass()) != null && declaringClass.isInterface()) {
            p125ib.d dVarE = Za.a.e(declaringClass);
            n.e(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((X) dVarE).P(i10);
        }
        InterfaceC2931e interfaceC2931eG = g();
        C2450m c2450m = interfaceC2931eG instanceof C2450m ? (C2450m) interfaceC2931eG : null;
        if (c2450m != null) {
            Lb.c cVarL1 = c2450m.l1();
            Sb.i.f fVar = Ob.a.f12412j;
            n.f(fVar, "classLocalVariable");
            o oVar = (o) Nb.f.b(cVarL1, fVar, i10);
            if (oVar != null) {
                return (Z) j1.h(c(), oVar, c2450m.k1().g(), c2450m.k1().j(), c2450m.n1(), d.f39021z);
            }
        }
        return null;
    }

    @Override // p167lb.AbstractC2614d0
    public Collection S(Qb.f fVar) {
        n.g(fVar, "name");
        p027bc.k kVarH0 = h0();
        p363zb.d dVar = p363zb.d.FROM_REFLECTION;
        return AbstractC1199u.F0(kVarH0.c(fVar, dVar), i0().c(fVar, dVar));
    }

    @Override // p026bb.InterfaceC1947e
    public Class c() {
        return this.f38998t;
    }

    public boolean equals(Object obj) {
        return (obj instanceof X) && n.c(Za.a.c(this), Za.a.c((p125ib.d) obj));
    }

    public final Lazy f0() {
        return this.f38999u;
    }

    @Override // p167lb.Y
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e g() {
        return ((a) this.f38999u.getValue()).N();
    }

    @Override // p125ib.b
    public List getAnnotations() {
        return ((a) this.f38999u.getValue()).J();
    }

    public final p027bc.k h0() {
        return g().r().q();
    }

    @Override // p125ib.d
    public int hashCode() {
        return Za.a.c(this).hashCode();
    }

    @Override // p125ib.d
    public Collection i() {
        return ((a) this.f38999u.getValue()).K();
    }

    public final p027bc.k i0() {
        p027bc.k kVarQ0 = g().q0();
        n.f(kVarQ0, "getStaticScope(...)");
        return kVarQ0;
    }

    @Override // p125ib.d
    public List m() {
        return ((a) this.f38999u.getValue()).S();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        Qb.b bVarE0 = e0();
        Qb.c cVarF = bVarE0.f();
        if (cVarF.c()) {
            str = "";
        } else {
            str = cVarF.a() + '.';
        }
        sb2.append(str + q.G(bVarE0.g().a(), '.', '$', false, 4, null));
        return sb2.toString();
    }

    @Override // p125ib.d
    public boolean x() {
        return g().x();
    }

    @Override // p125ib.d
    public boolean y(Object obj) {
        Integer numG = AbstractC3126f.g(c());
        if (numG != null) {
            return J.k(obj, numG.intValue());
        }
        Class clsK = AbstractC3126f.k(c());
        if (clsK == null) {
            clsK = c();
        }
        return clsK.isInstance(obj);
    }

    @Override // p125ib.d
    public String z() {
        return ((a) this.f38999u.getValue()).Q();
    }
}
