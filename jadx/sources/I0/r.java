package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r f7345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r f7346e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7348b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return r.f7345d;
        }

        private a() {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f7344c = new a(defaultConstructorMarker);
        b.a aVar = b.f7349b;
        f7345d = new r(aVar.a(), false, defaultConstructorMarker);
        f7346e = new r(aVar.b(), true, defaultConstructorMarker);
    }

    public /* synthetic */ r(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public final int b() {
        return this.f7347a;
    }

    public final boolean c() {
        return this.f7348b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return b.g(this.f7347a, rVar.f7347a) && this.f7348b == rVar.f7348b;
    }

    public int hashCode() {
        return (b.h(this.f7347a) * 31) + Boolean.hashCode(this.f7348b);
    }

    public String toString() {
        if (p026bb.n.c(this, f7345d)) {
            return "TextMotion.Static";
        }
        return p026bb.n.c(this, f7346e) ? "TextMotion.Animated" : "Invalid";
    }

    private r(int i10, boolean z10) {
        this.f7347a = i10;
        this.f7348b = z10;
    }

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7349b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7350c = e(1);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7351d = e(2);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f7352e = e(3);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7353a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return b.f7351d;
            }

            public final int b() {
                return b.f7350c;
            }

            public final int c() {
                return b.f7352e;
            }

            private a() {
            }
        }

        private /* synthetic */ b(int i10) {
            this.f7353a = i10;
        }

        public static final /* synthetic */ b d(int i10) {
            return new b(i10);
        }

        public static boolean f(int i10, Object obj) {
            return (obj instanceof b) && i10 == ((b) obj).j();
        }

        public static final boolean g(int i10, int i11) {
            return i10 == i11;
        }

        public static int h(int i10) {
            return Integer.hashCode(i10);
        }

        public static String i(int i10) {
            if (g(i10, f7350c)) {
                return "Linearity.Linear";
            }
            if (g(i10, f7351d)) {
                return "Linearity.FontHinting";
            }
            return g(i10, f7352e) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return f(this.f7353a, obj);
        }

        public int hashCode() {
            return h(this.f7353a);
        }

        public final /* synthetic */ int j() {
            return this.f7353a;
        }

        public String toString() {
            return i(this.f7353a);
        }

        private static int e(int i10) {
            return i10;
        }
    }
}
