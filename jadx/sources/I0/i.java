package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7309b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7310c = i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7311d = i(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7312e = i(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f7313f = i(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f7314g = i(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f7315h = i(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f7316i = i(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7317a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return i.f7312e;
        }

        public final int b() {
            return i.f7315h;
        }

        public final int c() {
            return i.f7313f;
        }

        public final int d() {
            return i.f7310c;
        }

        public final int e() {
            return i.f7311d;
        }

        public final int f() {
            return i.f7314g;
        }

        public final int g() {
            return i.f7316i;
        }

        private a() {
        }
    }

    private /* synthetic */ i(int i10) {
        this.f7317a = i10;
    }

    public static final /* synthetic */ i h(int i10) {
        return new i(i10);
    }

    public static boolean j(int i10, Object obj) {
        return (obj instanceof i) && i10 == ((i) obj).n();
    }

    public static final boolean k(int i10, int i11) {
        return i10 == i11;
    }

    public static int l(int i10) {
        return Integer.hashCode(i10);
    }

    public static String m(int i10) {
        if (k(i10, f7310c)) {
            return "Left";
        }
        if (k(i10, f7311d)) {
            return "Right";
        }
        if (k(i10, f7312e)) {
            return "Center";
        }
        if (k(i10, f7313f)) {
            return "Justify";
        }
        if (k(i10, f7314g)) {
            return "Start";
        }
        if (k(i10, f7315h)) {
            return "End";
        }
        return k(i10, f7316i) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return j(this.f7317a, obj);
    }

    public int hashCode() {
        return l(this.f7317a);
    }

    public final /* synthetic */ int n() {
        return this.f7317a;
    }

    public String toString() {
        return m(this.f7317a);
    }

    public static int i(int i10) {
        return i10;
    }
}
