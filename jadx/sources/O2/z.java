package O2;

import G1.Y;
import p102h2.AbstractC2461e;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class z extends AbstractC2461e {

    private static final class b implements AbstractC2461e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G1.M f12249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G1.H f12250b;

        private AbstractC2461e.C0481e c(G1.H h10, long j10, long j11) {
            int iG = -1;
            int iG2 = -1;
            long j12 = -9223372036854775807L;
            while (h10.a() >= 4) {
                if (z.k(h10.f(), h10.g()) != 442) {
                    h10.c0(1);
                } else {
                    h10.c0(4);
                    long jL = A.l(h10);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f12249a.b(jL);
                        if (jB > j10) {
                            return j12 == -9223372036854775807L ? AbstractC2461e.C0481e.d(jB, j11) : AbstractC2461e.C0481e.e(j11 + ((long) iG2));
                        }
                        if (100000 + jB > j10) {
                            return AbstractC2461e.C0481e.e(j11 + ((long) h10.g()));
                        }
                        iG2 = h10.g();
                        j12 = jB;
                    }
                    d(h10);
                    iG = h10.g();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC2461e.C0481e.f(j12, j11 + ((long) iG)) : AbstractC2461e.C0481e.f36975d;
        }

        private static void d(G1.H h10) {
            int iK;
            int iJ = h10.j();
            if (h10.a() < 10) {
                h10.b0(iJ);
                return;
            }
            h10.c0(9);
            int iM = h10.M() & 7;
            if (h10.a() < iM) {
                h10.b0(iJ);
                return;
            }
            h10.c0(iM);
            if (h10.a() < 4) {
                h10.b0(iJ);
                return;
            }
            if (z.k(h10.f(), h10.g()) == 443) {
                h10.c0(4);
                int iU = h10.U();
                if (h10.a() < iU) {
                    h10.b0(iJ);
                    return;
                }
                h10.c0(iU);
            }
            while (h10.a() >= 4 && (iK = z.k(h10.f(), h10.g())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                h10.c0(4);
                if (h10.a() < 2) {
                    h10.b0(iJ);
                    return;
                }
                h10.b0(Math.min(h10.j(), h10.g() + h10.U()));
            }
        }

        @Override // p102h2.AbstractC2461e.f
        public AbstractC2461e.C0481e a(InterfaceC2473q interfaceC2473q, long j10) {
            long position = interfaceC2473q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC2473q.getLength() - position);
            this.f12250b.X(iMin);
            interfaceC2473q.o(this.f12250b.f(), 0, iMin);
            return c(this.f12250b, j10, position);
        }

        @Override // p102h2.AbstractC2461e.f
        public void b() {
            this.f12250b.Y(Y.f6145f);
        }

        private b(G1.M m10) {
            this.f12249a = m10;
            this.f12250b = new G1.H();
        }
    }

    public z(G1.M m10, long j10, long j11) {
        super(new AbstractC2461e.b(), new b(m10), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
