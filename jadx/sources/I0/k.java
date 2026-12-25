package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7323b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7324c = h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7325d = h(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7326e = h(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f7327f = h(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f7328g = h(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f7329h = h(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7330a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return k.f7326e;
        }

        public final int b() {
            return k.f7327f;
        }

        public final int c() {
            return k.f7328g;
        }

        public final int d() {
            return k.f7324c;
        }

        public final int e() {
            return k.f7325d;
        }

        public final int f() {
            return k.f7329h;
        }

        private a() {
        }
    }

    private /* synthetic */ k(int i10) {
        this.f7330a = i10;
    }

    public static final /* synthetic */ k g(int i10) {
        return new k(i10);
    }

    public static boolean i(int i10, Object obj) {
        return (obj instanceof k) && i10 == ((k) obj).m();
    }

    public static final boolean j(int i10, int i11) {
        return i10 == i11;
    }

    public static int k(int i10) {
        return Integer.hashCode(i10);
    }

    public static String l(int i10) {
        if (j(i10, f7324c)) {
            return "Ltr";
        }
        if (j(i10, f7325d)) {
            return "Rtl";
        }
        if (j(i10, f7326e)) {
            return "Content";
        }
        if (j(i10, f7327f)) {
            return "ContentOrLtr";
        }
        if (j(i10, f7328g)) {
            return "ContentOrRtl";
        }
        return j(i10, f7329h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return i(this.f7330a, obj);
    }

    public int hashCode() {
        return k(this.f7330a);
    }

    public final /* synthetic */ int m() {
        return this.f7330a;
    }

    public String toString() {
        return l(this.f7330a);
    }

    public static int h(int i10) {
        return i10;
    }
}
