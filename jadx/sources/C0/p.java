package C0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2353b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2354c = j(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2355d = j(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2356e = j(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2357f = j(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2358g = j(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2359h = j(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2360i = j(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2361j = j(6);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f2362k = j(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2363a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return p.f2355d;
        }

        public final int b() {
            return p.f2362k;
        }

        public final int c() {
            return p.f2357f;
        }

        public final int d() {
            return p.f2361j;
        }

        public final int e() {
            return p.f2356e;
        }

        public final int f() {
            return p.f2360i;
        }

        public final int g() {
            return p.f2358g;
        }

        public final int h() {
            return p.f2359h;
        }

        private a() {
        }
    }

    private /* synthetic */ p(int i10) {
        this.f2363a = i10;
    }

    public static final /* synthetic */ p i(int i10) {
        return new p(i10);
    }

    public static boolean k(int i10, Object obj) {
        return (obj instanceof p) && i10 == ((p) obj).o();
    }

    public static final boolean l(int i10, int i11) {
        return i10 == i11;
    }

    public static int m(int i10) {
        return Integer.hashCode(i10);
    }

    public static String n(int i10) {
        if (l(i10, f2354c)) {
            return "Unspecified";
        }
        if (l(i10, f2356e)) {
            return "None";
        }
        if (l(i10, f2355d)) {
            return "Default";
        }
        if (l(i10, f2357f)) {
            return "Go";
        }
        if (l(i10, f2358g)) {
            return "Search";
        }
        if (l(i10, f2359h)) {
            return "Send";
        }
        if (l(i10, f2360i)) {
            return "Previous";
        }
        if (l(i10, f2361j)) {
            return "Next";
        }
        return l(i10, f2362k) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return k(this.f2363a, obj);
    }

    public int hashCode() {
        return m(this.f2363a);
    }

    public final /* synthetic */ int o() {
        return this.f2363a;
    }

    public String toString() {
        return n(this.f2363a);
    }

    private static int j(int i10) {
        return i10;
    }
}
