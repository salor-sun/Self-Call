package K0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8097b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f8098c = c(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8099a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return r.f8098c;
        }

        private a() {
        }
    }

    private /* synthetic */ r(long j10) {
        this.f8099a = j10;
    }

    public static final /* synthetic */ r b(long j10) {
        return new r(j10);
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof r) && j10 == ((r) obj).h();
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static int f(long j10) {
        return Long.hashCode(j10);
    }

    public static String g(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public boolean equals(Object obj) {
        return d(this.f8099a, obj);
    }

    public final /* synthetic */ long h() {
        return this.f8099a;
    }

    public int hashCode() {
        return f(this.f8099a);
    }

    public String toString() {
        return g(this.f8099a);
    }

    public static long c(long j10) {
        return j10;
    }
}
