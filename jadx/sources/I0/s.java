package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7354a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f7355b = f(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7356c = f(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7357d = f(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7358e = f(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f7359f = f(5);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return s.f7355b;
        }

        public final int b() {
            return s.f7356c;
        }

        public final int c() {
            return s.f7359f;
        }

        public final int d() {
            return s.f7358e;
        }

        public final int e() {
            return s.f7357d;
        }

        private a() {
        }
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String i(int i10) {
        if (g(i10, f7355b)) {
            return "Clip";
        }
        if (g(i10, f7356c)) {
            return "Ellipsis";
        }
        if (g(i10, f7359f)) {
            return "MiddleEllipsis";
        }
        if (g(i10, f7357d)) {
            return "Visible";
        }
        return g(i10, f7358e) ? "StartEllipsis" : "Invalid";
    }

    public static int f(int i10) {
        return i10;
    }
}
