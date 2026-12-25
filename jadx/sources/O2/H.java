package O2;

import G1.Y;
import p102h2.AbstractC2461e;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class H extends AbstractC2461e {

    private static final class a implements AbstractC2461e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G1.M f11867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G1.H f11868b = new G1.H();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f11870d;

        public a(int i10, G1.M m10, int i11) {
            this.f11869c = i10;
            this.f11867a = m10;
            this.f11870d = i11;
        }

        private AbstractC2461e.C0481e c(G1.H h10, long j10, long j11) {
            int iA;
            int iA2;
            int iJ = h10.j();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (h10.a() >= 188 && (iA2 = (iA = M.a(h10.f(), h10.g(), iJ)) + 188) <= iJ) {
                long jC = M.c(h10, iA, this.f11869c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f11867a.b(jC);
                    if (jB > j10) {
                        return j14 == -9223372036854775807L ? AbstractC2461e.C0481e.d(jB, j11) : AbstractC2461e.C0481e.e(j11 + j13);
                    }
                    if (100000 + jB > j10) {
                        return AbstractC2461e.C0481e.e(j11 + ((long) iA));
                    }
                    j13 = iA;
                    j14 = jB;
                }
                h10.b0(iA2);
                j12 = iA2;
            }
            return j14 != -9223372036854775807L ? AbstractC2461e.C0481e.f(j14, j11 + j12) : AbstractC2461e.C0481e.f36975d;
        }

        @Override // p102h2.AbstractC2461e.f
        public AbstractC2461e.C0481e a(InterfaceC2473q interfaceC2473q, long j10) {
            long position = interfaceC2473q.getPosition();
            int iMin = (int) Math.min(this.f11870d, interfaceC2473q.getLength() - position);
            this.f11868b.X(iMin);
            interfaceC2473q.o(this.f11868b.f(), 0, iMin);
            return c(this.f11868b, j10, position);
        }

        @Override // p102h2.AbstractC2461e.f
        public void b() {
            this.f11868b.Y(Y.f6145f);
        }
    }

    public H(G1.M m10, long j10, long j11, int i10, int i11) {
        super(new AbstractC2461e.b(), new a(i10, m10, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
