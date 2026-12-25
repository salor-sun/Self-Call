package p072f0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0465a f35156b = new C0465a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f35157c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f35158d = d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35159a;

    /* JADX INFO: renamed from: f0.a$a, reason: collision with other inner class name */
    public static final class C0465a {
        public /* synthetic */ C0465a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return a.f35158d;
        }

        public final int b() {
            return a.f35157c;
        }

        private C0465a() {
        }
    }

    private /* synthetic */ a(int i10) {
        this.f35159a = i10;
    }

    public static final /* synthetic */ a c(int i10) {
        return new a(i10);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof a) && i10 == ((a) obj).i();
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return Integer.hashCode(i10);
    }

    public static String h(int i10) {
        if (f(i10, f35157c)) {
            return "Touch";
        }
        return f(i10, f35158d) ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return e(this.f35159a, obj);
    }

    public int hashCode() {
        return g(this.f35159a);
    }

    public final /* synthetic */ int i() {
        return this.f35159a;
    }

    public String toString() {
        return h(this.f35159a);
    }

    public static int d(int i10) {
        return i10;
    }
}
