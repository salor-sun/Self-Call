package Ab;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashMap;
import java.util.Map;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2943q;
import p251rb.x0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC2946u f651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC2946u f652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC2946u f653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f654d;

    static class a extends p251rb.r {
        a(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "fromPackage";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "myPackage";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "visibleFromPackage";
            } else {
                objArr[2] = "isVisible";
            }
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
            return y.d(interfaceC2943q, interfaceC2939m);
        }
    }

    static class b extends p251rb.r {
        b(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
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
            return y.e(gVar, interfaceC2943q, interfaceC2939m);
        }
    }

    static class c extends p251rb.r {
        c(x0 x0Var) {
            super(x0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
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
            return y.e(gVar, interfaceC2943q, interfaceC2939m);
        }
    }

    static {
        a aVar = new a(p307vb.a.f44774c);
        f651a = aVar;
        b bVar = new b(p307vb.c.f44776c);
        f652b = bVar;
        c cVar = new c(p307vb.b.f44775c);
        f653c = cVar;
        f654d = new HashMap();
        f(aVar);
        f(bVar);
        f(cVar);
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        if (interfaceC2939m == null) {
            a(2);
        }
        if (interfaceC2939m2 == null) {
            a(3);
        }
        p251rb.N n10 = (p251rb.N) Ub.i.r(interfaceC2939m, p251rb.N.class, false);
        p251rb.N n11 = (p251rb.N) Ub.i.r(interfaceC2939m2, p251rb.N.class, false);
        return (n11 == null || n10 == null || !n10.f().equals(n11.f())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(p041cc.g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m) {
        if (interfaceC2943q == null) {
            a(0);
        }
        if (interfaceC2939m == null) {
            a(1);
        }
        if (d(Ub.i.M(interfaceC2943q), interfaceC2939m)) {
            return true;
        }
        return AbstractC2945t.f42550c.e(gVar, interfaceC2943q, interfaceC2939m, false);
    }

    private static void f(AbstractC2946u abstractC2946u) {
        f654d.put(abstractC2946u.b(), abstractC2946u);
    }

    public static AbstractC2946u g(x0 x0Var) {
        if (x0Var == null) {
            a(4);
        }
        AbstractC2946u abstractC2946u = (AbstractC2946u) f654d.get(x0Var);
        if (abstractC2946u != null) {
            return abstractC2946u;
        }
        AbstractC2946u abstractC2946uJ = AbstractC2945t.j(x0Var);
        if (abstractC2946uJ == null) {
            a(5);
        }
        return abstractC2946uJ;
    }
}
