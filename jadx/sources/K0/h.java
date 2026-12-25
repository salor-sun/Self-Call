package K0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f8075r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f8076s = j(0.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f8077t = j(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f8078u = j(Float.NaN);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f8079q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a() {
            return h.f8078u;
        }

        private a() {
        }
    }

    private /* synthetic */ h(float f10) {
        this.f8079q = f10;
    }

    public static final /* synthetic */ h f(float f10) {
        return new h(f10);
    }

    public static int h(float f10, float f11) {
        return Float.compare(f10, f11);
    }

    public static boolean l(float f10, Object obj) {
        return (obj instanceof h) && Float.compare(f10, ((h) obj).p()) == 0;
    }

    public static final boolean m(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int n(float f10) {
        return Float.hashCode(f10);
    }

    public static String o(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return g(((h) obj).p());
    }

    public boolean equals(Object obj) {
        return l(this.f8079q, obj);
    }

    public int g(float f10) {
        return h(this.f8079q, f10);
    }

    public int hashCode() {
        return n(this.f8079q);
    }

    public final /* synthetic */ float p() {
        return this.f8079q;
    }

    public String toString() {
        return o(this.f8079q);
    }

    public static float j(float f10) {
        return f10;
    }
}
