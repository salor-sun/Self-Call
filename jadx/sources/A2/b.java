package A2;

import G1.Y;
import java.math.RoundingMode;
import p102h2.E;
import p102h2.J;

/* JADX INFO: loaded from: classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f53a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f54b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E f56d;

    public b(long j10, long j11, long j12) {
        this.f56d = new E(new long[]{j11}, new long[]{0}, j10);
        this.f53a = j11;
        this.f54b = j12;
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f55c = -2147483647;
            return;
        }
        long jO1 = Y.o1(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jO1 > 0 && jO1 <= 2147483647L) {
            i10 = (int) jO1;
        }
        this.f55c = i10;
    }

    public boolean a(long j10) {
        return this.f56d.b(j10, 100000L);
    }

    public void b(long j10, long j11) {
        if (a(j10)) {
            return;
        }
        this.f56d.a(j10, j11);
    }

    @Override // A2.g
    public long c(long j10) {
        return this.f56d.c(j10);
    }

    void d(long j10) {
        this.f56d.d(j10);
    }

    @Override // A2.g
    public long e() {
        return this.f53a;
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        return this.f56d.f(j10);
    }

    @Override // A2.g
    public long i() {
        return this.f54b;
    }

    @Override // p102h2.J
    public boolean j() {
        return this.f56d.j();
    }

    @Override // A2.g
    public int l() {
        return this.f55c;
    }

    @Override // p102h2.J
    public long m() {
        return this.f56d.m();
    }
}
