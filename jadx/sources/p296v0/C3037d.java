package p296v0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: v0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3037d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44390b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f44391c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44392d = d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44393a;

    /* JADX INFO: renamed from: v0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return C3037d.f44392d;
        }

        public final int b() {
            return C3037d.f44391c;
        }

        private a() {
        }
    }

    private /* synthetic */ C3037d(int i10) {
        this.f44393a = i10;
    }

    public static final /* synthetic */ C3037d c(int i10) {
        return new C3037d(i10);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof C3037d) && i10 == ((C3037d) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return Integer.hashCode(i10);
    }

    public static String h(int i10) {
        if (f(i10, f44391c)) {
            return "Polite";
        }
        return f(i10, f44392d) ? "Assertive" : "Unknown";
    }

    public boolean equals(Object obj) {
        return e(this.f44393a, obj);
    }

    public int hashCode() {
        return g(this.f44393a);
    }

    public final /* synthetic */ int i() {
        return this.f44393a;
    }

    public String toString() {
        return h(this.f44393a);
    }

    private static int d(int i10) {
        return i10;
    }
}
