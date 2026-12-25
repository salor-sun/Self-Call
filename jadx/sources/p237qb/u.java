package p237qb;

import Bb.j;
import Eb.C0784n;
import Eb.C0795z;
import Jb.B;
import Jb.C;
import Jb.F;
import Ma.v;
import Na.AbstractC1199u;
import Na.X;
import Qb.f;
import Ub.o;
import Yb.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import p026bb.D;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p070ec.L;
import p098gc.C2450m;
import p112hc.g;
import p112hc.i;
import p112hc.m;
import p125ib.k;
import p126ic.AbstractC2530d0;
import p126ic.G0;
import p126ic.S;
import p126ic.Y;
import p251rb.AbstractC2944s;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2950y;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.M;
import p251rb.g0;
import p251rb.h0;
import p251rb.t0;
import p265sb.h;
import p293ub.C3020k;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements p279tb.a, p279tb.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ k[] f42256i = {E.j(new x(u.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0)), E.j(new x(u.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), E.j(new x(u.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f42257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p237qb.d f42258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f42259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S f42260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f42261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p112hc.a f42262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f42263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f42264h;

    private enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f42271w = Ta.a.a(a());
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42272a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f42272a = iArr;
        }
    }

    public static final class c extends p293ub.H {
        c(H h10, Qb.c cVar) {
            super(h10, cVar);
        }

        @Override // p251rb.N
        /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
        public bc.k.b q() {
            return bc.k.b.f27407b;
        }
    }

    public static final class d extends p266sc.b.AbstractC0580b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f42273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ D f42274b;

        d(String str, D d10) {
            this.f42273a = str;
            this.f42274b = d10;
        }

        @Override // sc.b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(InterfaceC2931e interfaceC2931e) {
            n.g(interfaceC2931e, "javaClassDescriptor");
            String strA = B.a(F.f7918a, interfaceC2931e, this.f42273a);
            x xVar = x.f42278a;
            if (xVar.f().contains(strA)) {
                this.f42274b.f27317q = a.HIDDEN;
            } else if (xVar.i().contains(strA)) {
                this.f42274b.f27317q = a.VISIBLE;
            } else if (xVar.c().contains(strA)) {
                this.f42274b.f27317q = a.DEPRECATED_LIST_METHODS;
            } else if (xVar.d().contains(strA)) {
                this.f42274b.f27317q = a.DROP;
            }
            return this.f42274b.f27317q == null;
        }

        @Override // sc.b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = (a) this.f42274b.f27317q;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    public u(H h10, p112hc.n nVar, p012ab.a aVar) {
        n.g(h10, "moduleDescriptor");
        n.g(nVar, "storageManager");
        n.g(aVar, "settingsComputation");
        this.f42257a = h10;
        this.f42258b = p237qb.d.f42216a;
        this.f42259c = nVar.c(aVar);
        this.f42260d = q(nVar);
        this.f42261e = nVar.c(new l(this, nVar));
        this.f42262f = nVar.a();
        this.f42263g = nVar.c(new m(this));
        this.f42264h = nVar.i(new n(this));
    }

    private final a A(InterfaceC2951z interfaceC2951z) {
        InterfaceC2939m interfaceC2939mB = interfaceC2951z.b();
        n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objB = p266sc.b.b(AbstractC1199u.e((InterfaceC2931e) interfaceC2939mB), new t(this), new d(C.c(interfaceC2951z, false, false, 3, null), new D()));
        n.f(objB, "dfs(...)");
        return (a) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable B(u uVar, InterfaceC2931e interfaceC2931e) {
        Collection collectionM = interfaceC2931e.n().m();
        n.f(collectionM, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionM.iterator();
        while (it.hasNext()) {
            InterfaceC2934h interfaceC2934hR = ((S) it.next()).U0().r();
            InterfaceC2931e interfaceC2931eZ = null;
            InterfaceC2934h interfaceC2934hA = interfaceC2934hR != null ? interfaceC2934hR.a() : null;
            InterfaceC2931e interfaceC2931e2 = interfaceC2934hA instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hA : null;
            if (interfaceC2931e2 != null && (interfaceC2931eZ = uVar.z(interfaceC2931e2)) == null) {
                interfaceC2931eZ = interfaceC2931e2;
            }
            if (interfaceC2931eZ != null) {
                arrayList.add(interfaceC2931eZ);
            }
        }
        return arrayList;
    }

    private final h C() {
        return (h) m.a(this.f42263g, this, f42256i[2]);
    }

    private final k.b D() {
        return (k.b) m.a(this.f42259c, this, f42256i[0]);
    }

    private final boolean E(g0 g0Var, boolean z10) {
        InterfaceC2939m interfaceC2939mB = g0Var.b();
        n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strC = C.c(g0Var, false, false, 3, null);
        if (z10 ^ x.f42278a.g().contains(B.a(F.f7918a, (InterfaceC2931e) interfaceC2939mB, strC))) {
            return true;
        }
        Boolean boolE = p266sc.b.e(AbstractC1199u.e(g0Var), r.f42253a, new s(this));
        n.f(boolE, "ifAny(...)");
        return boolE.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(InterfaceC2928b interfaceC2928b) {
        return interfaceC2928b.a().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Boolean G(u uVar, InterfaceC2928b interfaceC2928b) {
        boolean z10;
        if (interfaceC2928b.l() == InterfaceC2928b.a.DECLARATION) {
            p237qb.d dVar = uVar.f42258b;
            InterfaceC2939m interfaceC2939mB = interfaceC2928b.b();
            n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (dVar.c((InterfaceC2931e) interfaceC2939mB)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final boolean H(InterfaceC2938l interfaceC2938l, InterfaceC2931e interfaceC2931e) {
        if (interfaceC2938l.k().size() != 1) {
            return false;
        }
        List listK = interfaceC2938l.k();
        n.f(listK, "getValueParameters(...)");
        InterfaceC2934h interfaceC2934hR = ((t0) AbstractC1199u.I0(listK)).getType().U0().r();
        return n.c(interfaceC2934hR != null ? e.p(interfaceC2934hR) : null, e.p(interfaceC2931e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h I(u uVar) {
        return h.f43060m.a(AbstractC1199u.e(p265sb.g.c(uVar.f42257a.p(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC2530d0 o(u uVar, p112hc.n nVar) {
        return AbstractC2950y.d(uVar.D().a(), g.f42220d.a(), new M(nVar, uVar.D().a())).r();
    }

    private final g0 p(C2450m c2450m, g0 g0Var) {
        InterfaceC2951z.a aVarA = g0Var.A();
        aVarA.j(c2450m);
        aVarA.s(AbstractC2945t.f42552e);
        aVarA.c(c2450m.r());
        aVarA.q(c2450m.Q0());
        InterfaceC2951z interfaceC2951zBuild = aVarA.build();
        n.d(interfaceC2951zBuild);
        return (g0) interfaceC2951zBuild;
    }

    private final S q(p112hc.n nVar) {
        C3020k c3020k = new C3020k(new c(this.f42257a, new Qb.c("java.io")), f.l("Serializable"), p251rb.E.ABSTRACT, EnumC2932f.INTERFACE, AbstractC1199u.e(new Y(nVar, new o(this))), h0.f42540a, false, nVar);
        c3020k.R0(bc.k.b.f27407b, X.d(), null);
        AbstractC2530d0 abstractC2530d0R = c3020k.r();
        n.f(abstractC2530d0R, "getDefaultType(...)");
        return abstractC2530d0R;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S r(u uVar) {
        AbstractC2530d0 abstractC2530d0I = uVar.f42257a.p().i();
        n.f(abstractC2530d0I, "getAnyType(...)");
        return abstractC2530d0I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h s(u uVar, Pair pair) {
        n.g(pair, "<destruct>");
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        return h.f43060m.a(AbstractC1199u.e(p265sb.g.b(uVar.f42257a.p(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    private final Collection t(InterfaceC2931e interfaceC2931e, Function1 function1) {
        C0784n c0784nZ = z(interfaceC2931e);
        if (c0784nZ == null) {
            return AbstractC1199u.l();
        }
        Collection collectionG = this.f42258b.g(e.o(c0784nZ), p237qb.b.f42194h.a());
        InterfaceC2931e interfaceC2931e2 = (InterfaceC2931e) AbstractC1199u.w0(collectionG);
        if (interfaceC2931e2 == null) {
            return AbstractC1199u.l();
        }
        sc.k.b bVar = p266sc.k.f43166s;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionG, 10));
        Iterator it = collectionG.iterator();
        while (it.hasNext()) {
            arrayList.add(e.o((InterfaceC2931e) it.next()));
        }
        p266sc.k kVarB = bVar.b(arrayList);
        boolean zC = this.f42258b.c(interfaceC2931e);
        p027bc.k kVarB0 = ((InterfaceC2931e) this.f42262f.a(e.o(c0784nZ), new q(c0784nZ, interfaceC2931e2))).b0();
        n.f(kVarB0, "getUnsubstitutedMemberScope(...)");
        Iterable iterable = (Iterable) function1.c(kVarB0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            g0 g0Var = (g0) obj;
            if (g0Var.l() == InterfaceC2928b.a.DECLARATION && g0Var.g().d() && !p209ob.i.l0(g0Var)) {
                Collection collectionD = g0Var.d();
                n.f(collectionD, "getOverriddenDescriptors(...)");
                Collection collection = collectionD;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            InterfaceC2939m interfaceC2939mB = ((InterfaceC2951z) it2.next()).b();
                            n.f(interfaceC2939mB, "getContainingDeclaration(...)");
                            if (kVarB.contains(e.o(interfaceC2939mB))) {
                            }
                        }
                    }
                }
                if (!E(g0Var, zC)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e u(C0784n c0784n, InterfaceC2931e interfaceC2931e) {
        j jVar = j.f2162a;
        n.f(jVar, "EMPTY");
        return c0784n.W0(jVar, interfaceC2931e);
    }

    private final AbstractC2530d0 v() {
        return (AbstractC2530d0) m.a(this.f42261e, this, f42256i[1]);
    }

    private static final boolean w(InterfaceC2938l interfaceC2938l, G0 g10, InterfaceC2938l interfaceC2938l2) {
        return o.x(interfaceC2938l, interfaceC2938l2.c(g10)) == o.i.a.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection x(f fVar, p027bc.k kVar) {
        n.g(kVar, "it");
        return kVar.a(fVar, p363zb.d.FROM_BUILTINS);
    }

    private final C0784n z(InterfaceC2931e interfaceC2931e) {
        Qb.b bVarN;
        Qb.c cVarA;
        if (p209ob.i.b0(interfaceC2931e) || !p209ob.i.C0(interfaceC2931e)) {
            return null;
        }
        Qb.d dVarP = e.p(interfaceC2931e);
        if (dVarP.f() && (bVarN = p237qb.c.f42196a.n(dVarP)) != null && (cVarA = bVarN.a()) != null) {
            InterfaceC2931e interfaceC2931eD = AbstractC2944s.d(D().a(), cVarA, p363zb.d.FROM_BUILTINS);
            if (interfaceC2931eD instanceof C0784n) {
                return (C0784n) interfaceC2931eD;
            }
        }
        return null;
    }

    @Override // p279tb.a
    public Collection a(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "classDescriptor");
        Qb.d dVarP = e.p(interfaceC2931e);
        x xVar = x.f42278a;
        if (xVar.j(dVarP)) {
            return AbstractC1199u.o(v(), this.f42260d);
        }
        return xVar.k(dVarP) ? AbstractC1199u.e(this.f42260d) : AbstractC1199u.l();
    }

    @Override // p279tb.c
    public boolean b(InterfaceC2931e interfaceC2931e, g0 g0Var) {
        n.g(interfaceC2931e, "classDescriptor");
        n.g(g0Var, "functionDescriptor");
        C0784n c0784nZ = z(interfaceC2931e);
        if (c0784nZ == null || !g0Var.getAnnotations().k(p279tb.d.a())) {
            return true;
        }
        if (!D().b()) {
            return false;
        }
        String strC = C.c(g0Var, false, false, 3, null);
        C0795z c0795zB1 = c0784nZ.b0();
        f name = g0Var.getName();
        n.f(name, "getName(...)");
        Collection collectionA = c0795zB1.a(name, p363zb.d.FROM_BUILTINS);
        if ((collectionA instanceof Collection) && collectionA.isEmpty()) {
            return false;
        }
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            if (n.c(C.c((g0) it.next(), false, false, 3, null), strC)) {
                return true;
            }
        }
        return false;
    }

    @Override // p279tb.a
    public Collection c(f fVar, InterfaceC2931e interfaceC2931e) {
        h hVar;
        n.g(fVar, "name");
        n.g(interfaceC2931e, "classDescriptor");
        if (n.c(fVar, p237qb.a.f42192e.a()) && (interfaceC2931e instanceof C2450m) && p209ob.i.f0(interfaceC2931e)) {
            C2450m c2450m = (C2450m) interfaceC2931e;
            List listL0 = c2450m.l1().L0();
            n.f(listL0, "getFunctionList(...)");
            if (listL0 == null || !listL0.isEmpty()) {
                Iterator it = listL0.iterator();
                while (it.hasNext()) {
                    if (n.c(L.b(c2450m.k1().g(), ((Lb.j) it.next()).h0()), p237qb.a.f42192e.a())) {
                        return AbstractC1199u.l();
                    }
                }
            }
            return AbstractC1199u.e(p(c2450m, (g0) AbstractC1199u.H0(v().q().a(fVar, p363zb.d.FROM_BUILTINS))));
        }
        if (!D().b()) {
            return AbstractC1199u.l();
        }
        Collection<g0> collectionT = t(interfaceC2931e, new p(fVar));
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : collectionT) {
            InterfaceC2939m interfaceC2939mB = g0Var.b();
            n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC2951z interfaceC2951zC = g0Var.c(y.a((InterfaceC2931e) interfaceC2939mB, interfaceC2931e).c());
            n.e(interfaceC2951zC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC2951z.a aVarA = ((g0) interfaceC2951zC).A();
            aVarA.j(interfaceC2931e);
            aVarA.q(interfaceC2931e.Q0());
            aVarA.l();
            int i10 = b.f42272a[A(g0Var).ordinal()];
            g0 g0Var2 = null;
            if (i10 != 1) {
                if (i10 == 2) {
                    f name = g0Var.getName();
                    if (n.c(name, v.f42275a)) {
                        hVar = (h) this.f42264h.c(v.a(g0Var.getName().f(), "first"));
                    } else {
                        if (!n.c(name, v.f42276b)) {
                            throw new IllegalStateException(("Unexpected name: " + g0Var.getName()).toString());
                        }
                        hVar = (h) this.f42264h.c(v.a(g0Var.getName().f(), "last"));
                    }
                    aVarA.n(hVar);
                } else if (i10 == 3) {
                    aVarA.n(C());
                } else if (i10 != 4) {
                    if (i10 != 5) {
                        throw new Ma.n();
                    }
                    Ma.D d10 = Ma.D.f10906a;
                }
                InterfaceC2951z interfaceC2951zBuild = aVarA.build();
                n.d(interfaceC2951zBuild);
                g0Var2 = (g0) interfaceC2951zBuild;
            } else if (!p251rb.F.a(interfaceC2931e)) {
                aVarA.e();
                InterfaceC2951z interfaceC2951zBuild2 = aVarA.build();
                n.d(interfaceC2951zBuild2);
                g0Var2 = (g0) interfaceC2951zBuild2;
            }
            if (g0Var2 != null) {
                arrayList.add(g0Var2);
            }
        }
        return arrayList;
    }

    @Override // p279tb.a
    public Collection e(InterfaceC2931e interfaceC2931e) {
        n.g(interfaceC2931e, "classDescriptor");
        if (interfaceC2931e.l() != EnumC2932f.CLASS || !D().b()) {
            return AbstractC1199u.l();
        }
        C0784n c0784nZ = z(interfaceC2931e);
        if (c0784nZ == null) {
            return AbstractC1199u.l();
        }
        InterfaceC2931e interfaceC2931eF = p237qb.d.f(this.f42258b, e.o(c0784nZ), p237qb.b.f42194h.a(), null, 4, null);
        if (interfaceC2931eF == null) {
            return AbstractC1199u.l();
        }
        G0 g0C = y.a(interfaceC2931eF, c0784nZ).c();
        List listY0 = c0784nZ.i();
        ArrayList<InterfaceC2930d> arrayList = new ArrayList();
        for (Object obj : listY0) {
            InterfaceC2930d interfaceC2930d = (InterfaceC2930d) obj;
            if (interfaceC2930d.g().d()) {
                Collection collectionI = interfaceC2931eF.i();
                n.f(collectionI, "getConstructors(...)");
                Collection collection = collectionI;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            InterfaceC2930d interfaceC2930d2 = (InterfaceC2930d) it.next();
                            n.d(interfaceC2930d2);
                            if (w(interfaceC2930d2, g0C, interfaceC2930d)) {
                            }
                        }
                    }
                }
                if (!H(interfaceC2930d, interfaceC2931e) && !p209ob.i.l0(interfaceC2930d) && !x.f42278a.e().contains(B.a(F.f7918a, c0784nZ, C.c(interfaceC2930d, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
        for (InterfaceC2930d interfaceC2930d3 : arrayList) {
            InterfaceC2951z.a aVarA = interfaceC2930d3.A();
            aVarA.j(interfaceC2931e);
            aVarA.c(interfaceC2931e.r());
            aVarA.l();
            aVarA.i(g0C.j());
            if (!x.f42278a.h().contains(B.a(F.f7918a, c0784nZ, C.c(interfaceC2930d3, false, false, 3, null)))) {
                aVarA.n(C());
            }
            InterfaceC2951z interfaceC2951zBuild = aVarA.build();
            n.e(interfaceC2951zBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((InterfaceC2930d) interfaceC2951zBuild);
        }
        return arrayList2;
    }

    @Override // p279tb.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set d(InterfaceC2931e interfaceC2931e) {
        C0795z c0795zB1;
        Set setB;
        n.g(interfaceC2931e, "classDescriptor");
        if (!D().b()) {
            return X.d();
        }
        C0784n c0784nZ = z(interfaceC2931e);
        return (c0784nZ == null || (c0795zB1 = c0784nZ.b0()) == null || (setB = c0795zB1.b()) == null) ? X.d() : setB;
    }
}
