package p102h2;

import G1.AbstractC0879a;
import G1.Y;

/* JADX INFO: renamed from: h2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2461e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f36956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f36957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f36958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36959d;

    /* JADX INFO: renamed from: h2.e$a */
    public static class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f36960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f36962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f36963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f36964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f36965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f36966g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f36960a = dVar;
            this.f36961b = j10;
            this.f36962c = j11;
            this.f36963d = j12;
            this.f36964e = j13;
            this.f36965f = j14;
            this.f36966g = j15;
        }

        @Override // p102h2.J
        public J.a f(long j10) {
            return new J.a(new K(j10, c.h(this.f36960a.a(j10), this.f36962c, this.f36963d, this.f36964e, this.f36965f, this.f36966g)));
        }

        @Override // p102h2.J
        public boolean j() {
            return true;
        }

        public long k(long j10) {
            return this.f36960a.a(j10);
        }

        @Override // p102h2.J
        public long m() {
            return this.f36961b;
        }
    }

    /* JADX INFO: renamed from: h2.e$c */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f36967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f36969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f36970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f36971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f36972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f36973g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f36974h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f36967a = j10;
            this.f36968b = j11;
            this.f36970d = j12;
            this.f36971e = j13;
            this.f36972f = j14;
            this.f36973g = j15;
            this.f36969c = j16;
            this.f36974h = h(j11, j12, j13, j14, j15, j16);
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return Y.s(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f36973g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f36972f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f36974h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f36967a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f36968b;
        }

        private void n() {
            this.f36974h = h(this.f36968b, this.f36970d, this.f36971e, this.f36972f, this.f36973g, this.f36969c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f36971e = j10;
            this.f36973g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f36970d = j10;
            this.f36972f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: h2.e$d */
    public interface d {
        long a(long j10);
    }

    /* JADX INFO: renamed from: h2.e$e, reason: collision with other inner class name */
    public static final class C0481e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0481e f36975d = new C0481e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f36976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f36977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f36978c;

        private C0481e(int i10, long j10, long j11) {
            this.f36976a = i10;
            this.f36977b = j10;
            this.f36978c = j11;
        }

        public static C0481e d(long j10, long j11) {
            return new C0481e(-1, j10, j11);
        }

        public static C0481e e(long j10) {
            return new C0481e(0, -9223372036854775807L, j10);
        }

        public static C0481e f(long j10, long j11) {
            return new C0481e(-2, j10, j11);
        }
    }

    protected AbstractC2461e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f36957b = fVar;
        this.f36959d = i10;
        this.f36956a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f36956a.k(j10), this.f36956a.f36962c, this.f36956a.f36963d, this.f36956a.f36964e, this.f36956a.f36965f, this.f36956a.f36966g);
    }

    public final J b() {
        return this.f36956a;
    }

    public int c(InterfaceC2473q interfaceC2473q, I i10) {
        while (true) {
            c cVar = (c) AbstractC0879a.i(this.f36958c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f36959d) {
                e(false, j10);
                return g(interfaceC2473q, j10, i10);
            }
            if (!i(interfaceC2473q, jK)) {
                return g(interfaceC2473q, jK, i10);
            }
            interfaceC2473q.d();
            C0481e c0481eA = this.f36957b.a(interfaceC2473q, cVar.m());
            int i11 = c0481eA.f36976a;
            if (i11 == -3) {
                e(false, jK);
                return g(interfaceC2473q, jK, i10);
            }
            if (i11 == -2) {
                cVar.p(c0481eA.f36977b, c0481eA.f36978c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(interfaceC2473q, c0481eA.f36978c);
                    e(true, c0481eA.f36978c);
                    return g(interfaceC2473q, c0481eA.f36978c, i10);
                }
                cVar.o(c0481eA.f36977b, c0481eA.f36978c);
            }
        }
    }

    public final boolean d() {
        return this.f36958c != null;
    }

    protected final void e(boolean z10, long j10) {
        this.f36958c = null;
        this.f36957b.b();
        f(z10, j10);
    }

    protected final int g(InterfaceC2473q interfaceC2473q, long j10, I i10) {
        if (j10 == interfaceC2473q.getPosition()) {
            return 0;
        }
        i10.f36864a = j10;
        return 1;
    }

    public final void h(long j10) {
        c cVar = this.f36958c;
        if (cVar == null || cVar.l() != j10) {
            this.f36958c = a(j10);
        }
    }

    protected final boolean i(InterfaceC2473q interfaceC2473q, long j10) {
        long position = j10 - interfaceC2473q.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC2473q.m((int) position);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: h2.e$f */
    public interface f {
        C0481e a(InterfaceC2473q interfaceC2473q, long j10);

        default void b() {
        }
    }

    /* JADX INFO: renamed from: h2.e$b */
    public static final class b implements d {
        @Override // p102h2.AbstractC2461e.d
        public long a(long j10) {
            return j10;
        }
    }

    protected void f(boolean z10, long j10) {
    }
}
