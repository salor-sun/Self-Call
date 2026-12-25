package Z;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0280a f19043a = new C0280a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f19044b = b(0);

    /* JADX INFO: renamed from: Z.a$a, reason: collision with other inner class name */
    public static final class C0280a {
        public /* synthetic */ C0280a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return a.f19044b;
        }

        private C0280a() {
        }
    }

    public static final boolean c(long j10, long j11) {
        return j10 == j11;
    }

    public static int d(long j10) {
        return Long.hashCode(j10);
    }

    public static String e(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "CornerRadius.circular(" + b.a(Float.intBitsToFloat(i10), 1) + ')';
        }
        return "CornerRadius.elliptical(" + b.a(Float.intBitsToFloat(i10), 1) + ", " + b.a(Float.intBitsToFloat(i11), 1) + ')';
    }

    public static long b(long j10) {
        return j10;
    }
}
