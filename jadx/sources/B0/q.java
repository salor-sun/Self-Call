package B0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f983b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f984c = c(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f985d = c(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f986e = c(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f987f = c(65535);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f988a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return q.f987f;
        }

        private a() {
        }
    }

    private /* synthetic */ q(int i10) {
        this.f988a = i10;
    }

    public static final /* synthetic */ q b(int i10) {
        return new q(i10);
    }

    public static boolean d(int i10, Object obj) {
        return (obj instanceof q) && i10 == ((q) obj).h();
    }

    public static final boolean e(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return Integer.hashCode(i10);
    }

    public static String g(int i10) {
        if (e(i10, f984c)) {
            return "None";
        }
        if (e(i10, f985d)) {
            return "Weight";
        }
        if (e(i10, f986e)) {
            return "Style";
        }
        return e(i10, f987f) ? "All" : "Invalid";
    }

    public boolean equals(Object obj) {
        return d(this.f988a, obj);
    }

    public final /* synthetic */ int h() {
        return this.f988a;
    }

    public int hashCode() {
        return f(this.f988a);
    }

    public String toString() {
        return g(this.f988a);
    }

    public static int c(int i10) {
        return i10;
    }
}
