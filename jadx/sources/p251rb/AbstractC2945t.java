package p251rb;

import Na.X;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import p126ic.E;
import p126ic.S;
import p293ub.Q;

/* JADX INFO: renamed from: rb.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2945t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC2946u f42548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC2946u f42549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC2946u f42550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC2946u f42551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AbstractC2946u f42552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC2946u f42553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC2946u f42554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AbstractC2946u f42555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AbstractC2946u f42556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set f42557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f42558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AbstractC2946u f42559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final p041cc.g f42560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p041cc.g f42561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p041cc.g f42562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final p224pc.l f42563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map f42564q;

    /* JADX INFO: renamed from: rb.t$a */
    static class a implements p041cc.g {
        a() {
        }

        @Override // p041cc.g
        public S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: rb.t$b */
    static class b implements p041cc.g {
        b() {
        }

        @Override // p041cc.g
        public S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: rb.t$c */
    static class c implements p041cc.g {
        c() {
        }

        @Override // p041cc.g
        public S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: rb.t$d */
    static class d extends r {
        d(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(InterfaceC2939m interfaceC2939m) {
            if (interfaceC2939m == null) {
                g(0);
            }
            return Ub.i.j(interfaceC2939m) != i0.f42541a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == 0) {
                g(1);
            }
            if (interfaceC2939m == null) {
                g(2);
            }
            if (Ub.i.J(interfaceC2943q) && h(interfaceC2939m)) {
                return AbstractC2945t.f(interfaceC2943q, interfaceC2939m);
            }
            if (interfaceC2943q instanceof InterfaceC2938l) {
                InterfaceC2935i interfaceC2935iB = ((InterfaceC2938l) interfaceC2943q).b();
                if (z10 && Ub.i.G(interfaceC2935iB) && Ub.i.J(interfaceC2935iB) && (interfaceC2939m instanceof InterfaceC2938l) && Ub.i.J(interfaceC2939m.b()) && AbstractC2945t.f(interfaceC2943q, interfaceC2939m)) {
                    return true;
                }
            }
            while (interfaceC2943q != 0) {
                interfaceC2943q = interfaceC2943q.b();
                if (((interfaceC2943q instanceof InterfaceC2931e) && !Ub.i.x(interfaceC2943q)) || (interfaceC2943q instanceof N)) {
                    break;
                }
            }
            if (interfaceC2943q == 0) {
                return false;
            }
            while (interfaceC2939m != null) {
                if (interfaceC2943q == interfaceC2939m) {
                    return true;
                }
                if (interfaceC2939m instanceof N) {
                    return (interfaceC2943q instanceof N) && ((N) interfaceC2943q).f().equals(((N) interfaceC2939m).f()) && Ub.i.b(interfaceC2939m, interfaceC2943q);
                }
                interfaceC2939m = interfaceC2939m.b();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: rb.t$e */
    static class e extends r {
        e(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            InterfaceC2939m interfaceC2939mQ;
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            if (AbstractC2945t.f42548a.e(gVar, interfaceC2943q, interfaceC2939m, z10)) {
                if (gVar == AbstractC2945t.f42561n) {
                    return true;
                }
                if (gVar != AbstractC2945t.f42560m && (interfaceC2939mQ = Ub.i.q(interfaceC2943q, InterfaceC2931e.class)) != null && (gVar instanceof p041cc.h)) {
                    return ((p041cc.h) gVar).y().a().equals(interfaceC2939mQ.a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: rb.t$f */
    static class f extends r {
        f(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2931e interfaceC2931e) {
            if (interfaceC2943q == null) {
                g(2);
            }
            if (interfaceC2931e == null) {
                g(3);
            }
            if (gVar == AbstractC2945t.f42562o) {
                return false;
            }
            if (!(interfaceC2943q instanceof InterfaceC2928b) || (interfaceC2943q instanceof InterfaceC2938l) || gVar == AbstractC2945t.f42561n) {
                return true;
            }
            if (gVar == AbstractC2945t.f42560m || gVar == null) {
                return false;
            }
            S type = gVar.getType();
            return Ub.i.I(type, interfaceC2931e) || E.a(type);
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            InterfaceC2931e interfaceC2931e;
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            InterfaceC2931e interfaceC2931e2 = (InterfaceC2931e) Ub.i.q(interfaceC2943q, InterfaceC2931e.class);
            InterfaceC2931e interfaceC2931e3 = (InterfaceC2931e) Ub.i.r(interfaceC2939m, InterfaceC2931e.class, false);
            if (interfaceC2931e3 == null) {
                return false;
            }
            if (interfaceC2931e2 != null && Ub.i.x(interfaceC2931e2) && (interfaceC2931e = (InterfaceC2931e) Ub.i.q(interfaceC2931e2, InterfaceC2931e.class)) != null && Ub.i.H(interfaceC2931e3, interfaceC2931e)) {
                return true;
            }
            InterfaceC2943q interfaceC2943qM = Ub.i.M(interfaceC2943q);
            InterfaceC2931e interfaceC2931e4 = (InterfaceC2931e) Ub.i.q(interfaceC2943qM, InterfaceC2931e.class);
            if (interfaceC2931e4 == null) {
                return false;
            }
            if (Ub.i.H(interfaceC2931e3, interfaceC2931e4) && h(gVar, interfaceC2943qM, interfaceC2931e3)) {
                return true;
            }
            return e(gVar, interfaceC2943q, interfaceC2931e3.b(), z10);
        }
    }

    /* JADX INFO: renamed from: rb.t$g */
    static class g extends r {
        g(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            if (Ub.i.g(interfaceC2939m).O0(Ub.i.g(interfaceC2943q))) {
                return AbstractC2945t.f42563p.a(interfaceC2943q, interfaceC2939m);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: rb.t$h */
    static class h extends r {
        h(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: rb.t$i */
    static class i extends r {
        i(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: rb.t$j */
    static class j extends r {
        j(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: rb.t$k */
    static class k extends r {
        k(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: rb.t$l */
    static class l extends r {
        l(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p251rb.AbstractC2946u
        public boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
            if (interfaceC2943q == null) {
                g(0);
            }
            if (interfaceC2939m == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(w0.e.f42573c);
        f42548a = dVar;
        e eVar = new e(w0.f.f42574c);
        f42549b = eVar;
        f fVar = new f(w0.g.f42575c);
        f42550c = fVar;
        g gVar = new g(w0.b.f42570c);
        f42551d = gVar;
        h hVar = new h(w0.h.f42576c);
        f42552e = hVar;
        i iVar = new i(w0.d.f42572c);
        f42553f = iVar;
        j jVar = new j(w0.a.f42569c);
        f42554g = jVar;
        k kVar = new k(w0.c.f42571c);
        f42555h = kVar;
        l lVar = new l(w0.i.f42577c);
        f42556i = lVar;
        f42557j = Collections.unmodifiableSet(X.g(dVar, eVar, gVar, iVar));
        HashMap mapE = p266sc.a.e(4);
        mapE.put(eVar, 0);
        mapE.put(dVar, 0);
        mapE.put(gVar, 1);
        mapE.put(fVar, 1);
        mapE.put(hVar, 2);
        f42558k = Collections.unmodifiableMap(mapE);
        f42559l = hVar;
        f42560m = new a();
        f42561n = new b();
        f42562o = new c();
        Iterator it = ServiceLoader.load(p224pc.l.class, p224pc.l.class.getClassLoader()).iterator();
        f42563p = it.hasNext() ? (p224pc.l) it.next() : pc.l.a.f41553a;
        f42564q = new HashMap();
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer d(AbstractC2946u abstractC2946u, AbstractC2946u abstractC2946u2) {
        if (abstractC2946u == null) {
            a(12);
        }
        if (abstractC2946u2 == null) {
            a(13);
        }
        Integer numA = abstractC2946u.a(abstractC2946u2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = abstractC2946u2.a(abstractC2946u);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static InterfaceC2943q e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
        InterfaceC2943q interfaceC2943qE;
        if (interfaceC2943q == null) {
            a(8);
        }
        if (interfaceC2939m == null) {
            a(9);
        }
        for (InterfaceC2943q interfaceC2943q2 = (InterfaceC2943q) interfaceC2943q.a(); interfaceC2943q2 != null && interfaceC2943q2.g() != f42553f; interfaceC2943q2 = (InterfaceC2943q) Ub.i.q(interfaceC2943q2, InterfaceC2943q.class)) {
            if (!interfaceC2943q2.g().e(gVar, interfaceC2943q2, interfaceC2939m, z10)) {
                return interfaceC2943q2;
            }
        }
        if (!(interfaceC2943q instanceof Q) || (interfaceC2943qE = e(gVar, ((Q) interfaceC2943q).X(), interfaceC2939m, z10)) == null) {
            return null;
        }
        return interfaceC2943qE;
    }

    public static boolean f(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        if (interfaceC2939m == null) {
            a(6);
        }
        if (interfaceC2939m2 == null) {
            a(7);
        }
        i0 i0VarJ = Ub.i.j(interfaceC2939m2);
        if (i0VarJ != i0.f42541a) {
            return i0VarJ.equals(Ub.i.j(interfaceC2939m));
        }
        return false;
    }

    public static boolean g(AbstractC2946u abstractC2946u) {
        if (abstractC2946u == null) {
            a(14);
        }
        return abstractC2946u == f42548a || abstractC2946u == f42549b;
    }

    public static boolean h(InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10) {
        if (interfaceC2943q == null) {
            a(2);
        }
        if (interfaceC2939m == null) {
            a(3);
        }
        return e(f42561n, interfaceC2943q, interfaceC2939m, z10) == null;
    }

    private static void i(AbstractC2946u abstractC2946u) {
        f42564q.put(abstractC2946u.b(), abstractC2946u);
    }

    public static AbstractC2946u j(x0 x0Var) {
        if (x0Var == null) {
            a(15);
        }
        AbstractC2946u abstractC2946u = (AbstractC2946u) f42564q.get(x0Var);
        if (abstractC2946u != null) {
            return abstractC2946u;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + x0Var);
    }
}
