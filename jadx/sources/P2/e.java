package P2;

import G1.Y;
import p102h2.J;
import p102h2.K;

/* JADX INFO: loaded from: classes.dex */
final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f12784e;

    public e(c cVar, int i10, long j10, long j11) {
        this.f12780a = cVar;
        this.f12781b = i10;
        this.f12782c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f12773e);
        this.f12783d = j12;
        this.f12784e = a(j12);
    }

    private long a(long j10) {
        return Y.l1(j10 * ((long) this.f12781b), 1000000L, this.f12780a.f12771c);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        long jS = Y.s((((long) this.f12780a.f12771c) * j10) / (((long) this.f12781b) * 1000000), 0L, this.f12783d - 1);
        long j11 = this.f12782c + (((long) this.f12780a.f12773e) * jS);
        long jA = a(jS);
        K k10 = new K(jA, j11);
        if (jA >= j10 || jS == this.f12783d - 1) {
            return new J.a(k10);
        }
        long j12 = jS + 1;
        return new J.a(k10, new K(a(j12), this.f12782c + (((long) this.f12780a.f12773e) * j12)));
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // p102h2.J
    public long m() {
        return this.f12784e;
    }
}
