package p198o0;

import Ma.D;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.p;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements o0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f40301r = new b(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f40302s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Function1 f40303t = a.f40305r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2699h0 f40304q;

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f40305r = new a();

        a() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.y0()) {
                j0Var.b().g0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((j0) obj);
            return D.f10906a;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1 a() {
            return j0.f40303t;
        }

        private b() {
        }
    }

    public j0(InterfaceC2699h0 interfaceC2699h0) {
        this.f40304q = interfaceC2699h0;
    }

    public final InterfaceC2699h0 b() {
        return this.f40304q;
    }

    @Override // p198o0.o0
    public boolean y0() {
        return this.f40304q.e0().t1();
    }
}
