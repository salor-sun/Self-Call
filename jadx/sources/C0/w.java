package C0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2382a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2383b = j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2384c = j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2385d = j(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2386e = j(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2387f = j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2388g = j(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2389h = j(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2390i = j(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2391j = j(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f2392k = j(9);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return w.f2385d;
        }

        public final int b() {
            return w.f2392k;
        }

        public final int c() {
            return w.f2389h;
        }

        public final int d() {
            return w.f2386e;
        }

        public final int e() {
            return w.f2391j;
        }

        public final int f() {
            return w.f2390i;
        }

        public final int g() {
            return w.f2387f;
        }

        public final int h() {
            return w.f2384c;
        }

        public final int i() {
            return w.f2388g;
        }

        private a() {
        }
    }

    public static final boolean k(int i10, int i11) {
        return i10 == i11;
    }

    public static int l(int i10) {
        return Integer.hashCode(i10);
    }

    public static String m(int i10) {
        if (k(i10, f2383b)) {
            return "Unspecified";
        }
        if (k(i10, f2384c)) {
            return "Text";
        }
        if (k(i10, f2385d)) {
            return "Ascii";
        }
        if (k(i10, f2386e)) {
            return "Number";
        }
        if (k(i10, f2387f)) {
            return "Phone";
        }
        if (k(i10, f2388g)) {
            return "Uri";
        }
        if (k(i10, f2389h)) {
            return "Email";
        }
        if (k(i10, f2390i)) {
            return "Password";
        }
        if (k(i10, f2391j)) {
            return "NumberPassword";
        }
        return k(i10, f2392k) ? "Decimal" : "Invalid";
    }

    private static int j(int i10) {
        return i10;
    }
}
