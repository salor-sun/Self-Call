package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g f7285e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7288c;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0103a f7289b = new C0103a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f7290c = c(0.0f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final float f7291d = c(0.5f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final float f7292e = c(-1.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final float f7293f = c(1.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f7294a;

        /* JADX INFO: renamed from: I0.g$a$a, reason: collision with other inner class name */
        public static final class C0103a {
            public /* synthetic */ C0103a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final float a() {
                return a.f7292e;
            }

            private C0103a() {
            }
        }

        private /* synthetic */ a(float f10) {
            this.f7294a = f10;
        }

        public static final /* synthetic */ a b(float f10) {
            return new a(f10);
        }

        public static float c(float f10) {
            if (!((0.0f <= f10 && f10 <= 1.0f) || f10 == -1.0f)) {
                D0.a.c("topRatio should be in [0..1] range or -1");
            }
            return f10;
        }

        public static boolean d(float f10, Object obj) {
            return (obj instanceof a) && Float.compare(f10, ((a) obj).h()) == 0;
        }

        public static final boolean e(float f10, float f11) {
            return Float.compare(f10, f11) == 0;
        }

        public static int f(float f10) {
            return Float.hashCode(f10);
        }

        public static String g(float f10) {
            if (f10 == f7290c) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f7291d) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f7292e) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f7293f) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public boolean equals(Object obj) {
            return d(this.f7294a, obj);
        }

        public final /* synthetic */ float h() {
            return this.f7294a;
        }

        public int hashCode() {
            return f(this.f7294a);
        }

        public String toString() {
            return g(this.f7294a);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f7285e;
        }

        private b() {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f7284d = new b(defaultConstructorMarker);
        f7285e = new g(a.f7289b.a(), d.f7299b.a(), c.f7295b.a(), defaultConstructorMarker);
    }

    public /* synthetic */ g(float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10, i11);
    }

    public final float b() {
        return this.f7286a;
    }

    public final int c() {
        return this.f7288c;
    }

    public final int d() {
        return this.f7287b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return a.e(this.f7286a, gVar.f7286a) && d.e(this.f7287b, gVar.f7287b) && c.f(this.f7288c, gVar.f7288c);
    }

    public int hashCode() {
        return (((a.f(this.f7286a) * 31) + d.f(this.f7287b)) * 31) + c.g(this.f7288c);
    }

    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.g(this.f7286a)) + ", trim=" + ((Object) d.i(this.f7287b)) + ",mode=" + ((Object) c.h(this.f7288c)) + ')';
    }

    private g(float f10, int i10, int i11) {
        this.f7286a = f10;
        this.f7287b = i10;
        this.f7288c = i11;
    }

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7295b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7296c = d(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7297d = d(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7298a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return c.f7296c;
            }

            public final int b() {
                return c.f7297d;
            }

            private a() {
            }
        }

        private /* synthetic */ c(int i10) {
            this.f7298a = i10;
        }

        public static final /* synthetic */ c c(int i10) {
            return new c(i10);
        }

        public static boolean e(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).i();
        }

        public static final boolean f(int i10, int i11) {
            return i10 == i11;
        }

        public static int g(int i10) {
            return Integer.hashCode(i10);
        }

        public static String h(int i10) {
            return "Mode(value=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return e(this.f7298a, obj);
        }

        public int hashCode() {
            return g(this.f7298a);
        }

        public final /* synthetic */ int i() {
            return this.f7298a;
        }

        public String toString() {
            return h(this.f7298a);
        }

        private static int d(int i10) {
            return i10;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7299b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7300c = c(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7301d = c(16);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f7302e = c(17);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f7303f = c(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7304a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return d.f7302e;
            }

            private a() {
            }
        }

        private /* synthetic */ d(int i10) {
            this.f7304a = i10;
        }

        public static final /* synthetic */ d b(int i10) {
            return new d(i10);
        }

        public static boolean d(int i10, Object obj) {
            return (obj instanceof d) && i10 == ((d) obj).j();
        }

        public static final boolean e(int i10, int i11) {
            return i10 == i11;
        }

        public static int f(int i10) {
            return Integer.hashCode(i10);
        }

        public static final boolean g(int i10) {
            return (i10 & 1) > 0;
        }

        public static final boolean h(int i10) {
            return (i10 & 16) > 0;
        }

        public static String i(int i10) {
            if (i10 == f7300c) {
                return "LineHeightStyle.Trim.FirstLineTop";
            }
            if (i10 == f7301d) {
                return "LineHeightStyle.Trim.LastLineBottom";
            }
            if (i10 == f7302e) {
                return "LineHeightStyle.Trim.Both";
            }
            return i10 == f7303f ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return d(this.f7304a, obj);
        }

        public int hashCode() {
            return f(this.f7304a);
        }

        public final /* synthetic */ int j() {
            return this.f7304a;
        }

        public String toString() {
            return i(this.f7304a);
        }

        private static int c(int i10) {
            return i10;
        }
    }
}
