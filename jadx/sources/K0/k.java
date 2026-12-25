package K0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8084a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f8085b = b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f8086c = b(9205357640488583168L);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return k.f8085b;
        }

        private a() {
        }
    }

    public static final float c(long j10) {
        return h.j(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static final float d(long j10) {
        return h.j(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public static long b(long j10) {
        return j10;
    }
}
