package C2;

import G1.AbstractC0879a;
import G1.Y;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p102h2.AbstractC2474s;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.K;

/* JADX INFO: loaded from: classes.dex */
final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f2400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f2403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f2405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f2411l;

    private final class b implements J {
        private b() {
        }

        @Override // p102h2.J
        public J.a f(long j10) {
            return new J.a(new K(j10, Y.s((a.this.f2401b + BigInteger.valueOf(a.this.f2403d.c(j10)).multiply(BigInteger.valueOf(a.this.f2402c - a.this.f2401b)).divide(BigInteger.valueOf(a.this.f2405f)).longValue()) - 30000, a.this.f2401b, a.this.f2402c - 1)));
        }

        @Override // p102h2.J
        public boolean j() {
            return true;
        }

        @Override // p102h2.J
        public long m() {
            return a.this.f2403d.b(a.this.f2405f);
        }
    }

    public a(i iVar, long j10, long j11, long j12, long j13, boolean z10) {
        AbstractC0879a.a(j10 >= 0 && j11 > j10);
        this.f2403d = iVar;
        this.f2401b = j10;
        this.f2402c = j11;
        if (j12 == j11 - j10 || z10) {
            this.f2405f = j13;
            this.f2404e = 4;
        } else {
            this.f2404e = 0;
        }
        this.f2400a = new f();
    }

    private long i(InterfaceC2473q interfaceC2473q) throws IOException {
        if (this.f2408i == this.f2409j) {
            return -1L;
        }
        long position = interfaceC2473q.getPosition();
        if (!this.f2400a.d(interfaceC2473q, this.f2409j)) {
            long j10 = this.f2408i;
            if (j10 != position) {
                return j10;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f2400a.a(interfaceC2473q, false);
        interfaceC2473q.d();
        long j11 = this.f2407h;
        f fVar = this.f2400a;
        long j12 = fVar.f2430c;
        long j13 = j11 - j12;
        int i10 = fVar.f2435h + fVar.f2436i;
        if (0 <= j13 && j13 < 72000) {
            return -1L;
        }
        if (j13 < 0) {
            this.f2409j = position;
            this.f2411l = j12;
        } else {
            this.f2408i = interfaceC2473q.getPosition() + ((long) i10);
            this.f2410k = this.f2400a.f2430c;
        }
        long j14 = this.f2409j;
        long j15 = this.f2408i;
        if (j14 - j15 < 100000) {
            this.f2409j = j15;
            return j15;
        }
        long position2 = interfaceC2473q.getPosition() - (((long) i10) * (j13 <= 0 ? 2L : 1L));
        long j16 = this.f2409j;
        long j17 = this.f2408i;
        return Y.s(position2 + ((j13 * (j16 - j17)) / (this.f2411l - this.f2410k)), j17, j16 - 1);
    }

    private void k(InterfaceC2473q interfaceC2473q) throws D1.J {
        while (true) {
            this.f2400a.c(interfaceC2473q);
            this.f2400a.a(interfaceC2473q, false);
            f fVar = this.f2400a;
            if (fVar.f2430c > this.f2407h) {
                interfaceC2473q.d();
                return;
            } else {
                interfaceC2473q.m(fVar.f2435h + fVar.f2436i);
                this.f2408i = interfaceC2473q.getPosition();
                this.f2410k = this.f2400a.f2430c;
            }
        }
    }

    @Override // C2.g
    public long b(InterfaceC2473q interfaceC2473q) throws IOException {
        int i10 = this.f2404e;
        if (i10 == 0) {
            long position = interfaceC2473q.getPosition();
            this.f2406g = position;
            this.f2404e = 1;
            long j10 = this.f2402c - 65307;
            if (j10 > position) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 == 2) {
                long jI = i(interfaceC2473q);
                if (jI != -1) {
                    return jI;
                }
                this.f2404e = 3;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(interfaceC2473q);
            this.f2404e = 4;
            return -(this.f2410k + 2);
        }
        this.f2405f = j(interfaceC2473q);
        this.f2404e = 4;
        return this.f2406g;
    }

    @Override // C2.g
    public void d(long j10) {
        this.f2407h = Y.s(j10, 0L, this.f2405f - 1);
        this.f2404e = 2;
        this.f2408i = this.f2401b;
        this.f2409j = this.f2402c;
        this.f2410k = 0L;
        this.f2411l = this.f2405f;
    }

    @Override // C2.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b c() {
        if (this.f2405f != 0) {
            return new b();
        }
        return null;
    }

    long j(InterfaceC2473q interfaceC2473q) throws D1.J, EOFException {
        this.f2400a.b();
        if (!this.f2400a.c(interfaceC2473q)) {
            throw new EOFException();
        }
        this.f2400a.a(interfaceC2473q, false);
        f fVar = this.f2400a;
        interfaceC2473q.m(fVar.f2435h + fVar.f2436i);
        long j10 = this.f2400a.f2430c;
        while (true) {
            f fVar2 = this.f2400a;
            if ((fVar2.f2429b & 4) == 4 || !fVar2.c(interfaceC2473q) || interfaceC2473q.getPosition() >= this.f2402c || !this.f2400a.a(interfaceC2473q, true)) {
                break;
            }
            f fVar3 = this.f2400a;
            if (!AbstractC2474s.f(interfaceC2473q, fVar3.f2435h + fVar3.f2436i)) {
                break;
            }
            j10 = this.f2400a.f2430c;
        }
        return j10;
    }
}
