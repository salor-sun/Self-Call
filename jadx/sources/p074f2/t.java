package p074f2;

import G1.AbstractC0879a;
import G1.InterfaceC0887i;
import G1.Y;
import android.content.Context;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f35359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f35360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35362d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f35365g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35368j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f35371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35372n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35373o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35363e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35364f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35366h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35367i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f35369k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC0887i f35370l = InterfaceC0887i.f6170a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f35374a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35375b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f35374a = -9223372036854775807L;
            this.f35375b = -9223372036854775807L;
        }

        public long f() {
            return this.f35374a;
        }

        public long g() {
            return this.f35375b;
        }
    }

    public interface b {
        boolean A(long j10, long j11, long j12, boolean z10, boolean z11);

        boolean K(long j10, long j11, boolean z10);

        boolean y(long j10, long j11);
    }

    public t(Context context, b bVar, long j10) {
        this.f35359a = bVar;
        this.f35361c = j10;
        this.f35360b = new w(context);
    }

    private long b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f35369k));
        return this.f35362d ? j13 - (Y.U0(this.f35370l.e()) - j11) : j13;
    }

    private void f(int i10) {
        this.f35363e = Math.min(this.f35363e, i10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    private boolean q(long j10, long j11, long j12) {
        if (this.f35367i != -9223372036854775807L && !this.f35368j) {
            return false;
        }
        int i10 = this.f35363e;
        if (i10 == 0) {
            return this.f35362d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 != 3) {
            throw new IllegalStateException();
        }
        long jU0 = Y.U0(this.f35370l.e()) - this.f35365g;
        if (this.f35362d) {
            if (!this.f35373o) {
                long j13 = this.f35364f;
                if (j13 != -9223372036854775807L && j13 != j10) {
                    if (this.f35359a.y(j11, jU0)) {
                        return true;
                    }
                }
            } else if (this.f35359a.y(j11, jU0)) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        if (this.f35363e == 0) {
            this.f35363e = 1;
        }
    }

    public int c(long j10, long j11, long j12, long j13, boolean z10, boolean z11, a aVar) {
        aVar.h();
        if (this.f35362d && this.f35364f == -9223372036854775807L) {
            this.f35364f = j11;
        }
        if (this.f35366h != j10) {
            this.f35360b.h(j10);
            this.f35366h = j10;
        }
        aVar.f35374a = b(j11, j12, j10);
        if (z10 && !z11) {
            return 3;
        }
        if (!this.f35371m) {
            this.f35372n = true;
            if (this.f35359a.A(aVar.f35374a, j11, j12, z11, true)) {
                return 4;
            }
            return (!this.f35362d || aVar.f35374a >= 30000) ? 5 : 3;
        }
        if (q(j11, aVar.f35374a, j13)) {
            return 0;
        }
        if (!this.f35362d || j11 == this.f35364f) {
            return 5;
        }
        long jA = this.f35370l.a();
        aVar.f35375b = this.f35360b.b((aVar.f35374a * 1000) + jA);
        aVar.f35374a = (aVar.f35375b - jA) / 1000;
        boolean z12 = (this.f35367i == -9223372036854775807L || this.f35368j) ? false : true;
        if (this.f35359a.A(aVar.f35374a, j11, j12, z11, z12)) {
            return 4;
        }
        if (this.f35359a.K(aVar.f35374a, j12, z11)) {
            return z12 ? 3 : 2;
        }
        return aVar.f35374a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z10) {
        if (z10 && (this.f35363e == 3 || (!this.f35371m && this.f35372n))) {
            this.f35367i = -9223372036854775807L;
            return true;
        }
        if (this.f35367i == -9223372036854775807L) {
            return false;
        }
        if (this.f35370l.e() < this.f35367i) {
            return true;
        }
        this.f35367i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z10) {
        this.f35368j = z10;
        this.f35367i = this.f35361c > 0 ? this.f35370l.e() + this.f35361c : -9223372036854775807L;
    }

    public boolean g() {
        boolean z10 = this.f35363e != 3;
        this.f35363e = 3;
        this.f35365g = Y.U0(this.f35370l.e());
        return z10;
    }

    public void h() {
        this.f35362d = true;
        this.f35365g = Y.U0(this.f35370l.e());
        this.f35360b.k();
    }

    public void i() {
        this.f35362d = false;
        this.f35367i = -9223372036854775807L;
        this.f35360b.l();
    }

    public void j(int i10) {
        if (i10 == 0) {
            this.f35363e = 1;
        } else if (i10 == 1) {
            this.f35363e = 0;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            f(2);
        }
    }

    public void k() {
        this.f35360b.j();
        this.f35366h = -9223372036854775807L;
        this.f35364f = -9223372036854775807L;
        f(1);
        this.f35367i = -9223372036854775807L;
    }

    public void l(int i10) {
        this.f35360b.o(i10);
    }

    public void m(InterfaceC0887i interfaceC0887i) {
        this.f35370l = interfaceC0887i;
    }

    public void n(float f10) {
        this.f35360b.g(f10);
    }

    public void o(Surface surface) {
        this.f35371m = surface != null;
        this.f35372n = false;
        this.f35360b.m(surface);
        f(1);
    }

    public void p(float f10) {
        AbstractC0879a.a(f10 > 0.0f);
        if (f10 == this.f35369k) {
            return;
        }
        this.f35369k = f10;
        this.f35360b.i(f10);
    }
}
