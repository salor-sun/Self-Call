package p015b0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: b0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1884b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26383a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f26384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f26385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f26386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f26387e;

    /* JADX INFO: renamed from: b0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return AbstractC1884b.f26386d;
        }

        public final long b() {
            return AbstractC1884b.f26384b;
        }

        public final long c() {
            return AbstractC1884b.f26385c;
        }

        private a() {
        }
    }

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f26384b = d((((long) 0) & 4294967295L) | j11);
        f26385c = d((((long) 1) & 4294967295L) | j11);
        f26386d = d(j11 | (((long) 2) & 4294967295L));
        f26387e = d((j10 & 4294967295L) | (((long) 4) << 32));
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static final int f(long j10) {
        return (int) (j10 >> 32);
    }

    public static int g(long j10) {
        return Long.hashCode(j10);
    }

    public static String h(long j10) {
        if (e(j10, f26384b)) {
            return "Rgb";
        }
        if (e(j10, f26385c)) {
            return "Xyz";
        }
        if (e(j10, f26386d)) {
            return "Lab";
        }
        return e(j10, f26387e) ? "Cmyk" : "Unknown";
    }

    public static long d(long j10) {
        return j10;
    }
}
