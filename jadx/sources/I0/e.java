package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7263b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f7267f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7268a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return e.f7264c;
        }

        public final int b() {
            return e.f7267f;
        }

        private a() {
        }
    }

    static {
        b.a aVar = b.f7269a;
        int iC = aVar.c();
        c.a aVar2 = c.f7274a;
        int iC2 = aVar2.c();
        d.a aVar3 = d.f7280a;
        f7264c = d(f.e(iC, iC2, aVar3.a()));
        f7265d = d(f.e(aVar.a(), aVar2.b(), aVar3.b()));
        f7266e = d(f.e(aVar.b(), aVar2.d(), aVar3.a()));
        f7267f = d(0);
    }

    private /* synthetic */ e(int i10) {
        this.f7268a = i10;
    }

    public static final /* synthetic */ e c(int i10) {
        return new e(i10);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof e) && i10 == ((e) obj).l();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static final int g(int i10) {
        return b.d(f.f(i10));
    }

    public static final int h(int i10) {
        return c.e(f.g(i10));
    }

    public static final int i(int i10) {
        return d.c(f.h(i10));
    }

    public static int j(int i10) {
        return Integer.hashCode(i10);
    }

    public static String k(int i10) {
        return "LineBreak(strategy=" + ((Object) b.f(g(i10))) + ", strictness=" + ((Object) c.g(h(i10))) + ", wordBreak=" + ((Object) d.e(i(i10))) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f7268a, obj);
    }

    public int hashCode() {
        return j(this.f7268a);
    }

    public final /* synthetic */ int l() {
        return this.f7268a;
    }

    public String toString() {
        return k(this.f7268a);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7269a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f7270b = d(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7271c = d(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7272d = d(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f7273e = d(0);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return b.f7272d;
            }

            public final int b() {
                return b.f7271c;
            }

            public final int c() {
                return b.f7270b;
            }

            private a() {
            }
        }

        public static final boolean e(int i10, int i11) {
            return i10 == i11;
        }

        public static String f(int i10) {
            if (e(i10, f7270b)) {
                return "Strategy.Simple";
            }
            if (e(i10, f7271c)) {
                return "Strategy.HighQuality";
            }
            if (e(i10, f7272d)) {
                return "Strategy.Balanced";
            }
            return e(i10, f7273e) ? "Strategy.Unspecified" : "Invalid";
        }

        public static int d(int i10) {
            return i10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7274a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f7275b = e(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7276c = e(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7277d = e(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f7278e = e(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f7279f = e(0);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return c.f7275b;
            }

            public final int b() {
                return c.f7276c;
            }

            public final int c() {
                return c.f7277d;
            }

            public final int d() {
                return c.f7278e;
            }

            private a() {
            }
        }

        public static final boolean f(int i10, int i11) {
            return i10 == i11;
        }

        public static String g(int i10) {
            if (f(i10, f7275b)) {
                return "Strictness.None";
            }
            if (f(i10, f7276c)) {
                return "Strictness.Loose";
            }
            if (f(i10, f7277d)) {
                return "Strictness.Normal";
            }
            if (f(i10, f7278e)) {
                return "Strictness.Strict";
            }
            return f(i10, f7279f) ? "Strictness.Unspecified" : "Invalid";
        }

        public static int e(int i10) {
            return i10;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7280a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f7281b = c(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7282c = c(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7283d = c(0);

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return d.f7281b;
            }

            public final int b() {
                return d.f7282c;
            }

            private a() {
            }
        }

        public static final boolean d(int i10, int i11) {
            return i10 == i11;
        }

        public static String e(int i10) {
            if (d(i10, f7281b)) {
                return "WordBreak.None";
            }
            if (d(i10, f7282c)) {
                return "WordBreak.Phrase";
            }
            return d(i10, f7283d) ? "WordBreak.Unspecified" : "Invalid";
        }

        public static int c(int i10) {
            return i10;
        }
    }

    public static int d(int i10) {
        return i10;
    }
}
