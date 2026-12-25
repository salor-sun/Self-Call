package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5756i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f5757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P1 f5759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0877z0 f5760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f5761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f5763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5764h = true;

    public X0(D d10, Object obj, boolean z10, P1 p10, InterfaceC0877z0 interfaceC0877z0, Function1 function1, boolean z11) {
        this.f5757a = d10;
        this.f5758b = z10;
        this.f5759c = p10;
        this.f5760d = interfaceC0877z0;
        this.f5761e = function1;
        this.f5762f = z11;
        this.f5763g = obj;
    }

    public final boolean a() {
        return this.f5764h;
    }

    public final D b() {
        return this.f5757a;
    }

    public final Function1 c() {
        return this.f5761e;
    }

    public final Object d() {
        if (this.f5758b) {
            return null;
        }
        InterfaceC0877z0 interfaceC0877z0 = this.f5760d;
        if (interfaceC0877z0 != null) {
            return interfaceC0877z0.getValue();
        }
        Object obj = this.f5763g;
        if (obj != null) {
            return obj;
        }
        AbstractC0867w.u("Unexpected form of a provided value");
        throw new Ma.g();
    }

    public final P1 e() {
        return this.f5759c;
    }

    public final InterfaceC0877z0 f() {
        return this.f5760d;
    }

    public final Object g() {
        return this.f5763g;
    }

    public final X0 h() {
        this.f5764h = false;
        return this;
    }

    public final boolean i() {
        return this.f5762f;
    }

    public final boolean j() {
        return (this.f5758b || g() != null) && !this.f5762f;
    }
}
