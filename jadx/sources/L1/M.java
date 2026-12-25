package L1;

import G1.AbstractC0879a;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final M f8490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f8491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M f8492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f8493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f8494g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8496b;

    static {
        M m10 = new M(0L, 0L);
        f8490c = m10;
        f8491d = new M(Long.MAX_VALUE, Long.MAX_VALUE);
        f8492e = new M(Long.MAX_VALUE, 0L);
        f8493f = new M(0L, Long.MAX_VALUE);
        f8494g = m10;
    }

    public M(long j10, long j11) {
        AbstractC0879a.a(j10 >= 0);
        AbstractC0879a.a(j11 >= 0);
        this.f8495a = j10;
        this.f8496b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j10, long j11, long j12) {
        long j13 = this.f8495a;
        if (j13 == 0 && this.f8496b == 0) {
            return j10;
        }
        long jW1 = Y.w1(j10, j13, Long.MIN_VALUE);
        long jF = Y.f(j10, this.f8496b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jW1 <= j11 && j11 <= jF;
        if (jW1 <= j12 && j12 <= jF) {
            z10 = true;
        }
        if (z11 && z10) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z11) {
            if (z10) {
                return j12;
            }
            return jW1;
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M.class == obj.getClass()) {
            M m10 = (M) obj;
            if (this.f8495a == m10.f8495a && this.f8496b == m10.f8496b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f8495a) * 31) + ((int) this.f8496b);
    }
}
