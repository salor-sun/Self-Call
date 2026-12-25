package P1;

import D1.C0739v;
import G1.Y;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i f12711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f12712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f12713c;

    public static abstract class a extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f12714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f12715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List f12716f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f12717g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f12718h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final long f12719i;

        public a(i iVar, long j10, long j11, long j12, long j13, List list, long j14, long j15, long j16) {
            super(iVar, j10, j11);
            this.f12714d = j12;
            this.f12715e = j13;
            this.f12716f = list;
            this.f12719i = j14;
            this.f12717g = j15;
            this.f12718h = j16;
        }

        public long c(long j10, long j11) {
            long jG = g(j10);
            return jG != -1 ? jG : (int) (i((j11 - this.f12718h) + this.f12719i, j10) - d(j10, j11));
        }

        public long d(long j10, long j11) {
            if (g(j10) == -1) {
                long j12 = this.f12717g;
                if (j12 != -9223372036854775807L) {
                    return Math.max(e(), i((j11 - this.f12718h) - j12, j10));
                }
            }
            return e();
        }

        public long e() {
            return this.f12714d;
        }

        public long f(long j10, long j11) {
            if (this.f12716f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j10, j11) + c(j10, j11);
            return (j(jD) + h(jD, j10)) - this.f12719i;
        }

        public abstract long g(long j10);

        public final long h(long j10, long j11) {
            List list = this.f12716f;
            if (list != null) {
                return (((d) list.get((int) (j10 - this.f12714d))).f12725b * 1000000) / this.f12712b;
            }
            long jG = g(j11);
            return (jG == -1 || j10 != (e() + jG) - 1) ? (this.f12715e * 1000000) / this.f12712b : j11 - j(j10);
        }

        public long i(long j10, long j11) {
            long jE = e();
            long jG = g(j11);
            if (jG != 0) {
                if (this.f12716f != null) {
                    long j12 = (jG + jE) - 1;
                    long j13 = jE;
                    while (j13 <= j12) {
                        long j14 = ((j12 - j13) / 2) + j13;
                        long j15 = j(j14);
                        if (j15 < j10) {
                            j13 = j14 + 1;
                        } else {
                            if (j15 <= j10) {
                                return j14;
                            }
                            j12 = j14 - 1;
                        }
                    }
                    return j13 == jE ? j13 : j12;
                }
                long j16 = this.f12714d + (j10 / ((this.f12715e * 1000000) / this.f12712b));
                if (j16 >= jE) {
                    return jG == -1 ? j16 : Math.min(j16, (jE + jG) - 1);
                }
            }
            return jE;
        }

        public final long j(long j10) {
            List list = this.f12716f;
            return Y.l1(list != null ? ((d) list.get((int) (j10 - this.f12714d))).f12724a - this.f12713c : (j10 - this.f12714d) * this.f12715e, 1000000L, this.f12712b);
        }

        public abstract i k(j jVar, long j10);

        public boolean l() {
            return this.f12716f != null;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final List f12720j;

        public b(i iVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
            super(iVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f12720j = list2;
        }

        @Override // P1.k.a
        public long g(long j10) {
            return this.f12720j.size();
        }

        @Override // P1.k.a
        public i k(j jVar, long j10) {
            return (i) this.f12720j.get((int) (j10 - this.f12714d));
        }

        @Override // P1.k.a
        public boolean l() {
            return true;
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final n f12721j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final n f12722k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f12723l;

        public c(i iVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, n nVar, n nVar2, long j16, long j17) {
            super(iVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f12721j = nVar;
            this.f12722k = nVar2;
            this.f12723l = j13;
        }

        @Override // P1.k
        public i a(j jVar) {
            n nVar = this.f12721j;
            if (nVar == null) {
                return super.a(jVar);
            }
            C0739v c0739v = jVar.f12698b;
            return new i(nVar.a(c0739v.f3343a, 0L, c0739v.f3352j, 0L), 0L, -1L);
        }

        @Override // P1.k.a
        public long g(long j10) {
            List list = this.f12716f;
            if (list != null) {
                return list.size();
            }
            long j11 = this.f12723l;
            if (j11 != -1) {
                return (j11 - this.f12714d) + 1;
            }
            if (j10 != -9223372036854775807L) {
                return p052d8.a.a(BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f12712b)), BigInteger.valueOf(this.f12715e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // P1.k.a
        public i k(j jVar, long j10) {
            List list = this.f12716f;
            long j11 = list != null ? ((d) list.get((int) (j10 - this.f12714d))).f12724a : (j10 - this.f12714d) * this.f12715e;
            n nVar = this.f12722k;
            C0739v c0739v = jVar.f12698b;
            return new i(nVar.a(c0739v.f3343a, j10, c0739v.f3352j, j11), 0L, -1L);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f12724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f12725b;

        public d(long j10, long j11) {
            this.f12724a = j10;
            this.f12725b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f12724a == dVar.f12724a && this.f12725b == dVar.f12725b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((int) this.f12724a) * 31) + ((int) this.f12725b);
        }
    }

    public k(i iVar, long j10, long j11) {
        this.f12711a = iVar;
        this.f12712b = j10;
        this.f12713c = j11;
    }

    public i a(j jVar) {
        return this.f12711a;
    }

    public long b() {
        return Y.l1(this.f12713c, 1000000L, this.f12712b);
    }

    public static class e extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f12726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f12727e;

        public e(i iVar, long j10, long j11, long j12, long j13) {
            super(iVar, j10, j11);
            this.f12726d = j12;
            this.f12727e = j13;
        }

        public i c() {
            long j10 = this.f12727e;
            if (j10 <= 0) {
                return null;
            }
            return new i(null, this.f12726d, j10);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
