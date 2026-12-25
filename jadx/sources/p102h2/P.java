package p102h2;

import G1.AbstractC0879a;

/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f36885a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36891g;

    public void a(O o10, O.a aVar) {
        if (this.f36887c > 0) {
            o10.a(this.f36888d, this.f36889e, this.f36890f, this.f36891g, aVar);
            this.f36887c = 0;
        }
    }

    public void b() {
        this.f36886b = false;
        this.f36887c = 0;
    }

    public void c(O o10, long j10, int i10, int i11, int i12, O.a aVar) {
        AbstractC0879a.h(this.f36891g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f36886b) {
            int i13 = this.f36887c;
            int i14 = i13 + 1;
            this.f36887c = i14;
            if (i13 == 0) {
                this.f36888d = j10;
                this.f36889e = i10;
                this.f36890f = 0;
            }
            this.f36890f += i11;
            this.f36891g = i12;
            if (i14 >= 16) {
                a(o10, aVar);
            }
        }
    }

    public void d(InterfaceC2473q interfaceC2473q) {
        if (this.f36886b) {
            return;
        }
        interfaceC2473q.o(this.f36885a, 0, 10);
        interfaceC2473q.d();
        if (AbstractC2458b.j(this.f36885a) == 0) {
            return;
        }
        this.f36886b = true;
    }
}
