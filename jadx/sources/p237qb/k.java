package p237qb;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.enums.EnumEntries;
import p026bb.E;
import p026bb.n;
import p026bb.x;
import p112hc.m;
import p209ob.i;
import p251rb.H;
import p293ub.F;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ p125ib.k[] f42233k = {E.j(new x(k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f42234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p012ab.a f42235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p112hc.i f42236j;

    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;


        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f42241u = Ta.a.a(a());
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H f42242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f42243b;

        public b(H h10, boolean z10) {
            n.g(h10, "ownerModuleDescriptor");
            this.f42242a = h10;
            this.f42243b = z10;
        }

        public final H a() {
            return this.f42242a;
        }

        public final boolean b() {
            return this.f42243b;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42244a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f42244a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p112hc.n nVar, a aVar) {
        super(nVar);
        n.g(nVar, "storageManager");
        n.g(aVar, "kind");
        this.f42234h = aVar;
        this.f42236j = nVar.c(new h(this, nVar));
        int i10 = c.f42244a[aVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                f(false);
            } else {
                if (i10 != 3) {
                    throw new Ma.n();
                }
                f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u J0(k kVar, p112hc.n nVar) {
        F fS = kVar.s();
        n.f(fS, "getBuiltInsModule(...)");
        return new u(fS, nVar, new j(kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b K0(k kVar) {
        p012ab.a aVar = kVar.f42235i;
        if (aVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        b bVar = (b) aVar.invoke();
        kVar.f42235i = null;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b O0(H h10, boolean z10) {
        return new b(h10, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p209ob.i
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List w() {
        Iterable iterableW = super.w();
        n.f(iterableW, "getClassDescriptorFactories(...)");
        p112hc.n nVarV = V();
        n.f(nVarV, "getStorageManager(...)");
        F fS = s();
        n.f(fS, "getBuiltInsModule(...)");
        return AbstractC1199u.E0(iterableW, new g(nVarV, fS, null, 4, null));
    }

    public final u M0() {
        return (u) m.a(this.f42236j, this, f42233k[0]);
    }

    @Override // p209ob.i
    protected p279tb.c N() {
        return M0();
    }

    public final void N0(H h10, boolean z10) {
        n.g(h10, "moduleDescriptor");
        P0(new i(h10, z10));
    }

    public final void P0(p012ab.a aVar) {
        n.g(aVar, "computation");
        this.f42235i = aVar;
    }

    @Override // p209ob.i
    protected p279tb.a g() {
        return M0();
    }
}
