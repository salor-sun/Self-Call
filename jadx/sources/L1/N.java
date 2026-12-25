package L1;

import G1.InterfaceC0887i;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class N implements H {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0887i f8497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f8498r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f8499s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f8500t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private D1.M f8501u = D1.M.f2939d;

    public N(InterfaceC0887i interfaceC0887i) {
        this.f8497q = interfaceC0887i;
    }

    @Override // L1.H
    public long I() {
        long j10 = this.f8499s;
        if (!this.f8498r) {
            return j10;
        }
        long jE = this.f8497q.e() - this.f8500t;
        D1.M m10 = this.f8501u;
        return j10 + (m10.f2942a == 1.0f ? Y.U0(jE) : m10.b(jE));
    }

    public void a(long j10) {
        this.f8499s = j10;
        if (this.f8498r) {
            this.f8500t = this.f8497q.e();
        }
    }

    public void b() {
        if (this.f8498r) {
            return;
        }
        this.f8500t = this.f8497q.e();
        this.f8498r = true;
    }

    public void c() {
        if (this.f8498r) {
            a(I());
            this.f8498r = false;
        }
    }

    @Override // L1.H
    public D1.M e() {
        return this.f8501u;
    }

    @Override // L1.H
    public void f(D1.M m10) {
        if (this.f8498r) {
            a(I());
        }
        this.f8501u = m10;
    }
}
