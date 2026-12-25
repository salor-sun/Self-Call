package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7258b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7259c = e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7260d = e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f7261e = e(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7262a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return d.f7260d;
        }

        public final int b() {
            return d.f7259c;
        }

        public final int c() {
            return d.f7261e;
        }

        private a() {
        }
    }

    private /* synthetic */ d(int i10) {
        this.f7262a = i10;
    }

    public static final /* synthetic */ d d(int i10) {
        return new d(i10);
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).j();
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String i(int i10) {
        if (g(i10, f7259c)) {
            return "Hyphens.None";
        }
        if (g(i10, f7260d)) {
            return "Hyphens.Auto";
        }
        return g(i10, f7261e) ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f7262a, obj);
    }

    public int hashCode() {
        return h(this.f7262a);
    }

    public final /* synthetic */ int j() {
        return this.f7262a;
    }

    public String toString() {
        return i(this.f7262a);
    }

    private static int e(int i10) {
        return i10;
    }
}
