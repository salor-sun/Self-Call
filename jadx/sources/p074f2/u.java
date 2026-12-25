package p074f2;

import G1.AbstractC0879a;
import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f35377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f35378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Range f35379d;

    public u(float f10) {
        AbstractC0879a.a(f10 > 0.0f);
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        this.f35379d = range;
        this.f35378c = ((Double) range.getUpper()).doubleValue();
        this.f35376a = -9223372036854775807L;
        this.f35377b = -9223372036854775807L;
    }

    private double a(long j10, long j11) {
        long j12 = this.f35376a;
        if (j12 != -9223372036854775807L) {
            long j13 = this.f35377b;
            if (j13 != -9223372036854775807L && j10 != j12) {
                return (j11 - j13) / (j10 - j12);
            }
        }
        return ((Double) this.f35379d.getUpper()).doubleValue();
    }

    private void f(double d10) {
        this.f35378c = (this.f35378c * 0.800000011920929d) + (d10 * 0.20000000298023224d);
    }

    public void b(long j10, long j11) {
        AbstractC0879a.a(j10 != -9223372036854775807L);
        AbstractC0879a.a(j11 != -9223372036854775807L);
        f(((Double) this.f35379d.clamp(Double.valueOf(a(j10, j11)))).doubleValue());
        this.f35376a = j10;
        this.f35377b = j11;
    }

    public long c(long j10) {
        long j11 = this.f35376a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.f35377b + ((j10 - j11) * this.f35378c));
    }

    public void d() {
        this.f35378c = ((Double) this.f35379d.getUpper()).doubleValue();
        this.f35376a = -9223372036854775807L;
        this.f35377b = -9223372036854775807L;
    }

    public void e(float f10) {
        AbstractC0879a.a(f10 > 0.0f);
        this.f35379d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        d();
    }
}
