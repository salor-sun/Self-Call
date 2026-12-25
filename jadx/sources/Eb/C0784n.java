package Eb;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p070ec.InterfaceC2380w;
import p126ic.AbstractC2525b;
import p126ic.D0;
import p126ic.I0;
import p126ic.N0;
import p126ic.r0;
import p126ic.v0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.f0;
import p251rb.k0;
import p251rb.m0;
import p251rb.q0;
import p251rb.x0;
import p293ub.AbstractC3019j;

/* JADX INFO: renamed from: Eb.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0784n extends AbstractC3019j implements Cb.c {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final a f4744O = new a(null);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final Set f4745P = Na.X.g("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC2931e f4746A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Db.k f4747B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Lazy f4748C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final EnumC2932f f4749D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p251rb.E f4750E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final x0 f4751F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f4752G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final b f4753H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C0795z f4754I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final f0 f4755J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final p027bc.g f4756K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final a0 f4757L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final p265sb.h f4758M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final p112hc.i f4759N;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Db.k f4760y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Hb.g f4761z;

    /* JADX INFO: renamed from: Eb.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Eb.n$b */
    final class b extends AbstractC2525b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p112hc.i f4762d;

        public b() {
            super(C0784n.this.f4747B.e());
            this.f4762d = C0784n.this.f4747B.e().c(new C0785o(C0784n.this));
        }

        private final p126ic.S L() {
            Qb.c cVarB;
            ArrayList arrayList;
            Qb.c cVarM = M();
            if (cVarM == null || cVarM.c() || !cVarM.h(p209ob.o.f40874z)) {
                cVarM = null;
            }
            if (cVarM == null) {
                cVarB = Ab.r.f636a.b(Yb.e.o(C0784n.this));
                if (cVarB == null) {
                    return null;
                }
            } else {
                cVarB = cVarM;
            }
            InterfaceC2931e interfaceC2931eB = Yb.e.B(C0784n.this.f4747B.d(), cVarB, p363zb.d.FROM_JAVA_LOADER);
            if (interfaceC2931eB == null) {
                return null;
            }
            int size = interfaceC2931eB.n().b().size();
            List listB = C0784n.this.n().b();
            p026bb.n.f(listB, "getParameters(...)");
            int size2 = listB.size();
            if (size2 == size) {
                arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    arrayList.add(new D0(N0.INVARIANT, ((m0) it.next()).r()));
                }
            } else {
                if (size2 != 1 || size <= 1 || cVarM != null) {
                    return null;
                }
                D0 d10 = new D0(N0.INVARIANT, ((m0) AbstractC1199u.I0(listB)).r());
                p111hb.f fVar = new p111hb.f(1, size);
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(fVar, 10));
                Iterator it2 = fVar.iterator();
                while (it2.hasNext()) {
                    ((Na.N) it2).nextInt();
                    arrayList2.add(d10);
                }
                arrayList = arrayList2;
            }
            return p126ic.V.h(r0.f37907r.k(), interfaceC2931eB, arrayList);
        }

        private final Qb.c M() {
            String str;
            p265sb.h annotations = C0784n.this.getAnnotations();
            Qb.c cVar = Ab.I.f525r;
            p026bb.n.f(cVar, "PURELY_IMPLEMENTS_ANNOTATION");
            p265sb.c cVarH = annotations.h(cVar);
            if (cVarH == null) {
                return null;
            }
            Object objJ0 = AbstractC1199u.J0(cVarH.a().values());
            Wb.x xVar = objJ0 instanceof Wb.x ? (Wb.x) objJ0 : null;
            if (xVar == null || (str = (String) xVar.b()) == null || !Qb.e.e(str)) {
                return null;
            }
            return new Qb.c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List N(C0784n c0784n) {
            return q0.g(c0784n);
        }

        @Override // p126ic.AbstractC2558v, p126ic.v0
        /* JADX INFO: renamed from: J */
        public InterfaceC2931e r() {
            return C0784n.this;
        }

        @Override // p126ic.v0
        public List b() {
            return (List) this.f4762d.invoke();
        }

        @Override // p126ic.AbstractC2553p
        protected Collection o() {
            Collection collectionM = C0784n.this.Z0().m();
            ArrayList arrayList = new ArrayList(collectionM.size());
            ArrayList<Hb.x> arrayList2 = new ArrayList(0);
            p126ic.S sL = L();
            Iterator it = collectionM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Hb.j jVar = (Hb.j) it.next();
                p126ic.S sQ = C0784n.this.f4747B.a().r().q(C0784n.this.f4747B.g().p(jVar, Fb.b.b(I0.SUPERTYPE, false, false, null, 7, null)), C0784n.this.f4747B);
                if (sQ.U0().r() instanceof rb.M.b) {
                    arrayList2.add(jVar);
                }
                if (!p026bb.n.c(sQ.U0(), sL != null ? sL.U0() : null) && !p209ob.i.c0(sQ)) {
                    arrayList.add(sQ);
                }
            }
            InterfaceC2931e interfaceC2931e = C0784n.this.f4746A;
            p266sc.a.a(arrayList, interfaceC2931e != null ? p237qb.y.a(interfaceC2931e, C0784n.this).c().p(interfaceC2931e.r(), N0.INVARIANT) : null);
            p266sc.a.a(arrayList, sL);
            if (!arrayList2.isEmpty()) {
                InterfaceC2380w interfaceC2380wC = C0784n.this.f4747B.a().c();
                InterfaceC2931e interfaceC2931eR = r();
                ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(arrayList2, 10));
                for (Hb.x xVar : arrayList2) {
                    p026bb.n.e(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((Hb.j) xVar).I());
                }
                interfaceC2380wC.b(interfaceC2931eR, arrayList3);
            }
            return !arrayList.isEmpty() ? AbstractC1199u.U0(arrayList) : AbstractC1199u.e(C0784n.this.f4747B.d().p().i());
        }

        @Override // p126ic.v0
        public boolean s() {
            return true;
        }

        public String toString() {
            String strF = C0784n.this.getName().f();
            p026bb.n.f(strF, "asString(...)");
            return strF;
        }

        @Override // p126ic.AbstractC2553p
        protected k0 w() {
            return C0784n.this.f4747B.a().v();
        }
    }

    /* JADX INFO: renamed from: Eb.n$c */
    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Yb.e.o((InterfaceC2931e) obj).a(), Yb.e.o((InterfaceC2931e) obj2).a());
        }
    }

    public /* synthetic */ C0784n(Db.k kVar, InterfaceC2939m interfaceC2939m, Hb.g gVar, InterfaceC2931e interfaceC2931e, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, interfaceC2939m, gVar, (i10 & 8) != 0 ? null : interfaceC2931e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List X0(C0784n c0784n) {
        List<Hb.y> typeParameters = c0784n.f4761z.getTypeParameters();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(typeParameters, 10));
        for (Hb.y yVar : typeParameters) {
            m0 m0VarA = c0784n.f4747B.f().a(yVar);
            if (m0VarA == null) {
                throw new AssertionError("Parameter " + yVar + " surely belongs to class " + c0784n.f4761z + ", so it must be resolved");
            }
            arrayList.add(m0VarA);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d1(C0784n c0784n) {
        Qb.b bVarN = Yb.e.n(c0784n);
        if (bVarN != null) {
            return c0784n.f4760y.a().f().a(bVarN);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0795z e1(C0784n c0784n, p140jc.g gVar) {
        p026bb.n.g(gVar, "it");
        return new C0795z(c0784n.f4747B, c0784n, c0784n.f4761z, c0784n.f4746A != null, c0784n.f4754I);
    }

    @Override // p251rb.InterfaceC2931e
    public Collection E() {
        if (this.f4750E != p251rb.E.SEALED) {
            return AbstractC1199u.l();
        }
        Fb.a aVarB = Fb.b.b(I0.COMMON, false, false, null, 7, null);
        p294uc.i iVarF = this.f4761z.F();
        ArrayList arrayList = new ArrayList();
        Iterator it = iVarF.iterator();
        while (it.hasNext()) {
            InterfaceC2934h interfaceC2934hR = this.f4747B.g().p((Hb.j) it.next(), aVarB).U0().r();
            InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
            if (interfaceC2931e != null) {
                arrayList.add(interfaceC2931e);
            }
        }
        return AbstractC1199u.N0(arrayList, new c());
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return this.f4752G;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return false;
    }

    public final C0784n W0(Bb.j jVar, InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(jVar, "javaResolverCache");
        Db.k kVar = this.f4747B;
        Db.k kVarM = Db.c.m(kVar, kVar.a().x(jVar));
        InterfaceC2939m interfaceC2939mB = b();
        p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        return new C0784n(kVarM, interfaceC2939mB, this.f4761z, interfaceC2931e);
    }

    @Override // p293ub.AbstractC3010a, p251rb.InterfaceC2931e
    public p027bc.k Y() {
        return this.f4756K;
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public List i() {
        return (List) this.f4754I.a1().invoke();
    }

    @Override // p251rb.InterfaceC2931e
    public p251rb.r0 Z() {
        return null;
    }

    public final Hb.g Z0() {
        return this.f4761z;
    }

    public final List a1() {
        return (List) this.f4748C.getValue();
    }

    @Override // p293ub.AbstractC3010a, p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public C0795z b0() {
        p027bc.k kVarB0 = super.b0();
        p026bb.n.e(kVarB0, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (C0795z) kVarB0;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.z
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public C0795z x0(p140jc.g gVar) {
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        return (C0795z) this.f4755J.c(gVar);
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        if (!p026bb.n.c(this.f4751F, AbstractC2945t.f42548a) || this.f4761z.p() != null) {
            return Ab.V.d(this.f4751F);
        }
        AbstractC2946u abstractC2946u = Ab.y.f651a;
        p026bb.n.d(abstractC2946u);
        return abstractC2946u;
    }

    @Override // p265sb.a
    public p265sb.h getAnnotations() {
        return this.f4758M;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        return this.f4749D;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        return this.f4753H;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public p027bc.k q0() {
        return this.f4757L;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return null;
    }

    public String toString() {
        return "Lazy Java class " + Yb.e.p(this);
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        return (List) this.f4759N.invoke();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public p251rb.E w() {
        return this.f4750E;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0784n(Db.k kVar, InterfaceC2939m interfaceC2939m, Hb.g gVar, InterfaceC2931e interfaceC2931e) {
        EnumC2932f enumC2932f;
        p251rb.E eA;
        super(kVar.e(), interfaceC2939m, gVar.getName(), kVar.a().t().a(gVar), false);
        p026bb.n.g(kVar, "outerContext");
        p026bb.n.g(interfaceC2939m, "containingDeclaration");
        p026bb.n.g(gVar, "jClass");
        this.f4760y = kVar;
        this.f4761z = gVar;
        this.f4746A = interfaceC2931e;
        Db.k kVarF = Db.c.f(kVar, this, gVar, 0, 4, null);
        this.f4747B = kVarF;
        kVarF.a().h().b(gVar, this);
        gVar.O();
        this.f4748C = Ma.j.b(new C0781k(this));
        if (gVar.r()) {
            enumC2932f = EnumC2932f.ANNOTATION_CLASS;
        } else if (gVar.N()) {
            enumC2932f = EnumC2932f.INTERFACE;
        } else {
            enumC2932f = gVar.x() ? EnumC2932f.ENUM_CLASS : EnumC2932f.CLASS;
        }
        this.f4749D = enumC2932f;
        if (gVar.r() || gVar.x()) {
            eA = p251rb.E.FINAL;
        } else {
            eA = p251rb.E.f42487q.a(gVar.A(), gVar.A() || gVar.C() || gVar.N(), !gVar.H());
        }
        this.f4750E = eA;
        this.f4751F = gVar.g();
        this.f4752G = (gVar.p() == null || gVar.T()) ? false : true;
        this.f4753H = new b();
        C0795z c0795z = new C0795z(kVarF, this, gVar, interfaceC2931e != null, null, 16, null);
        this.f4754I = c0795z;
        this.f4755J = f0.f42534e.a(this, kVarF.e(), kVarF.a().k().d(), new C0782l(this));
        this.f4756K = new p027bc.g(c0795z);
        this.f4757L = new a0(kVarF, gVar, this);
        this.f4758M = Db.h.a(kVarF, gVar);
        this.f4759N = kVarF.e().c(new C0783m(this));
    }
}
