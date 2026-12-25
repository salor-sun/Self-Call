package G1;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f6126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f6129d = new ThreadLocal();

    public M(long j10) {
        i(j10);
    }

    public static long h(long j10) {
        return Y.l1(j10, 1000000L, 90000L);
    }

    public static long k(long j10) {
        return Y.l1(j10, 90000L, 1000000L);
    }

    public static long l(long j10) {
        return k(j10) % 8589934592L;
    }

    public synchronized long a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long jLongValue = this.f6126a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) AbstractC0879a.e((Long) this.f6129d.get())).longValue();
                }
                this.f6127b = jLongValue - j10;
                notifyAll();
            }
            this.f6128c = j10;
            return j10 + this.f6127b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f6128c;
            if (j11 != -9223372036854775807L) {
                long jK = k(j11);
                long j12 = (4294967296L + jK) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jK) < Math.abs(j10 - jK)) {
                    j10 = j13;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f6128c;
            if (j11 != -9223372036854775807L) {
                long jK = k(j11);
                long j12 = jK / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 += (j12 + 1) * 8589934592L;
                if (j13 >= jK) {
                    j10 = j13;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j10;
        j10 = this.f6126a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long e() {
        long j10;
        try {
            j10 = this.f6128c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != -9223372036854775807L ? j10 + this.f6127b : d();
    }

    public synchronized long f() {
        return this.f6127b;
    }

    public synchronized boolean g() {
        return this.f6127b != -9223372036854775807L;
    }

    public synchronized void i(long j10) {
        this.f6126a = j10;
        this.f6127b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f6128c = -9223372036854775807L;
    }

    public synchronized void j(boolean z10, long j10, long j11) {
        try {
            AbstractC0879a.g(this.f6126a == 9223372036854775806L);
            if (g()) {
                return;
            }
            if (z10) {
                this.f6129d.set(Long.valueOf(j10));
            } else {
                long jElapsedRealtime = 0;
                long j12 = j11;
                while (!g()) {
                    if (j11 == 0) {
                        wait();
                    } else {
                        AbstractC0879a.g(j12 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j12);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j11 && !g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j11 + " milliseconds");
                        }
                        j12 = j11 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
