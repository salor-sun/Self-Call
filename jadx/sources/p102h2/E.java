package p102h2;

import G1.AbstractC0879a;
import G1.C0900w;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class E implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0900w f36847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0900w f36848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f36849c;

    public E(long[] jArr, long[] jArr2, long j10) {
        AbstractC0879a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f36847a = new C0900w(length);
            this.f36848b = new C0900w(length);
        } else {
            int i10 = length + 1;
            C0900w c0900w = new C0900w(i10);
            this.f36847a = c0900w;
            C0900w c0900w2 = new C0900w(i10);
            this.f36848b = c0900w2;
            c0900w.a(0L);
            c0900w2.a(0L);
        }
        this.f36847a.b(jArr);
        this.f36848b.b(jArr2);
        this.f36849c = j10;
    }

    public void a(long j10, long j11) {
        if (this.f36848b.d() == 0 && j10 > 0) {
            this.f36847a.a(0L);
            this.f36848b.a(0L);
        }
        this.f36847a.a(j11);
        this.f36848b.a(j10);
    }

    public boolean b(long j10, long j11) {
        if (this.f36848b.d() == 0) {
            return false;
        }
        C0900w c0900w = this.f36848b;
        return j10 - c0900w.c(c0900w.d() - 1) < j11;
    }

    public long c(long j10) {
        if (this.f36848b.d() == 0) {
            return -9223372036854775807L;
        }
        return this.f36848b.c(Y.h(this.f36847a, j10, true, true));
    }

    public void d(long j10) {
        this.f36849c = j10;
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        if (this.f36848b.d() == 0) {
            return new J.a(K.f36869c);
        }
        int iH = Y.h(this.f36848b, j10, true, true);
        K k10 = new K(this.f36848b.c(iH), this.f36847a.c(iH));
        if (k10.f36870a == j10 || iH == this.f36848b.d() - 1) {
            return new J.a(k10);
        }
        int i10 = iH + 1;
        return new J.a(k10, new K(this.f36848b.c(i10), this.f36847a.c(i10)));
    }

    @Override // p102h2.J
    public boolean j() {
        return this.f36848b.d() > 0;
    }

    @Override // p102h2.J
    public long m() {
        return this.f36849c;
    }
}
