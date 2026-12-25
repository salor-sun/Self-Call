package I0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0102a f7250b = new C0102a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f7251c = c(0.5f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f7252d = c(-0.5f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f7253e = c(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7254a;

    /* JADX INFO: renamed from: I0.a$a, reason: collision with other inner class name */
    public static final class C0102a {
        public /* synthetic */ C0102a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a() {
            return a.f7253e;
        }

        private C0102a() {
        }
    }

    private /* synthetic */ a(float f10) {
        this.f7254a = f10;
    }

    public static final /* synthetic */ a b(float f10) {
        return new a(f10);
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
        return "BaselineShift(multiplier=" + f10 + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f7254a, obj);
    }

    public final /* synthetic */ float h() {
        return this.f7254a;
    }

    public int hashCode() {
        return f(this.f7254a);
    }

    public String toString() {
        return g(this.f7254a);
    }

    public static float c(float f10) {
        return f10;
    }
}
