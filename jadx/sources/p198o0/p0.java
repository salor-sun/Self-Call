package p198o0;

import Ma.D;
import Q.M;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f40324i = M.f13140l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M f40325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f40326b = f.f40338r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f40327c = g.f40339r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f40328d = h.f40340r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f40329e = b.f40334r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function1 f40330f = c.f40335r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function1 f40331g = d.f40336r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function1 f40332h = e.f40337r;

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f40333r = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(Object obj) {
            n.e(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
            return Boolean.valueOf(!((o0) obj).y0());
        }
    }

    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f40334r = new b();

        b() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.u1(i10, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f40335r = new c();

        c() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.u1(i10, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class d extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f40336r = new d();

        d() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.q1(i10, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class e extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final e f40337r = new e();

        e() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.q1(i10, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class f extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final f f40338r = new f();

        f() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.s1(i10, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class g extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final g f40339r = new g();

        g() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                I.w1(i10, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    static final class h extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final h f40340r = new h();

        h() {
            super(1);
        }

        public final void a(I i10) {
            if (i10.y0()) {
                i10.R0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((I) obj);
            return D.f10906a;
        }
    }

    public p0(Function1 function1) {
        this.f40325a = new M(function1);
    }

    public static /* synthetic */ void c(p0 p0Var, I i10, boolean z10, p012ab.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        p0Var.b(i10, z10, aVar);
    }

    public static /* synthetic */ void e(p0 p0Var, I i10, boolean z10, p012ab.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        p0Var.d(i10, z10, aVar);
    }

    public static /* synthetic */ void g(p0 p0Var, I i10, boolean z10, p012ab.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        p0Var.f(i10, z10, aVar);
    }

    public final void a() {
        this.f40325a.g(a.f40333r);
    }

    public final void b(I i10, boolean z10, p012ab.a aVar) {
        if (!z10 || i10.h0() == null) {
            h(i10, this.f40330f, aVar);
        } else {
            h(i10, this.f40331g, aVar);
        }
    }

    public final void d(I i10, boolean z10, p012ab.a aVar) {
        if (!z10 || i10.h0() == null) {
            h(i10, this.f40329e, aVar);
        } else {
            h(i10, this.f40332h, aVar);
        }
    }

    public final void f(I i10, boolean z10, p012ab.a aVar) {
        if (!z10 || i10.h0() == null) {
            h(i10, this.f40327c, aVar);
        } else {
            h(i10, this.f40326b, aVar);
        }
    }

    public final void h(o0 o0Var, Function1 function1, p012ab.a aVar) {
        this.f40325a.j(o0Var, function1, aVar);
    }

    public final void i(I i10, p012ab.a aVar) {
        h(i10, this.f40328d, aVar);
    }

    public final void j() {
        this.f40325a.p();
    }

    public final void k() {
        this.f40325a.q();
        this.f40325a.f();
    }
}
