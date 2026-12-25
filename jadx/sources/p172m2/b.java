package p172m2;

import java.util.Objects;
import p102h2.AbstractC2461e;
import p102h2.InterfaceC2473q;
import p102h2.v;
import p102h2.y;

/* JADX INFO: loaded from: classes.dex */
final class b extends AbstractC2461e {

    /* JADX INFO: renamed from: m2.b$b, reason: collision with other inner class name */
    private static final class C0515b implements AbstractC2461e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f39218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f39219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f39220c;

        private long c(InterfaceC2473q interfaceC2473q) {
            while (interfaceC2473q.j() < interfaceC2473q.getLength() - 6 && !v.h(interfaceC2473q, this.f39218a, this.f39219b, this.f39220c)) {
                interfaceC2473q.k(1);
            }
            if (interfaceC2473q.j() < interfaceC2473q.getLength() - 6) {
                return this.f39220c.f37041a;
            }
            interfaceC2473q.k((int) (interfaceC2473q.getLength() - interfaceC2473q.j()));
            return this.f39218a.f37054j;
        }

        @Override // p102h2.AbstractC2461e.f
        public AbstractC2461e.C0481e a(InterfaceC2473q interfaceC2473q, long j10) {
            long position = interfaceC2473q.getPosition();
            long jC = c(interfaceC2473q);
            long j11 = interfaceC2473q.j();
            interfaceC2473q.k(Math.max(6, this.f39218a.f37047c));
            long jC2 = c(interfaceC2473q);
            long j12 = interfaceC2473q.j();
            if (jC > j10 || jC2 <= j10) {
                return jC2 <= j10 ? AbstractC2461e.C0481e.f(jC2, j12) : AbstractC2461e.C0481e.d(jC, position);
            }
            return AbstractC2461e.C0481e.e(j11);
        }

        private C0515b(y yVar, int i10) {
            this.f39218a = yVar;
            this.f39219b = i10;
            this.f39220c = new v.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final y yVar, int i10, long j10, long j11) {
        super(new AbstractC2461e.d() { // from class: m2.a
            @Override // p102h2.AbstractC2461e.d
            public final long a(long j12) {
                return yVar.i(j12);
            }
        }, new C0515b(yVar, i10), yVar.f(), 0L, yVar.f37054j, j10, j11, yVar.d(), Math.max(6, yVar.f37047c));
        Objects.requireNonNull(yVar);
    }
}
