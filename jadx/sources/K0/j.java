package K0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8080b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f8081c = b(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f8082d = b(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8083a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ j(long j10) {
        this.f8083a = j10;
    }

    public static final /* synthetic */ j a(long j10) {
        return new j(j10);
    }

    public static boolean c(long j10, Object obj) {
        return (obj instanceof j) && j10 == ((j) obj).h();
    }

    public static final float d(long j10) {
        return h.j(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public static final float e(long j10) {
        return h.j(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static int f(long j10) {
        return Long.hashCode(j10);
    }

    public static String g(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) h.o(d(j10))) + ", " + ((Object) h.o(e(j10))) + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f8083a, obj);
    }

    public final /* synthetic */ long h() {
        return this.f8083a;
    }

    public int hashCode() {
        return f(this.f8083a);
    }

    public String toString() {
        return g(this.f8083a);
    }

    public static long b(long j10) {
        return j10;
    }
}
