package C2;

import D1.J;
import G1.AbstractC0879a;
import G1.H;
import p102h2.AbstractC2474s;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f2437j = new int[255];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final H f2438k = new H(255);

    f() {
    }

    public boolean a(InterfaceC2473q interfaceC2473q, boolean z10) throws J {
        b();
        this.f2438k.X(27);
        if (!AbstractC2474s.c(interfaceC2473q, this.f2438k.f(), 0, 27, z10) || this.f2438k.O() != 1332176723) {
            return false;
        }
        int iM = this.f2438k.M();
        this.f2428a = iM;
        if (iM != 0) {
            if (z10) {
                return false;
            }
            throw J.d("unsupported bit stream revision");
        }
        this.f2429b = this.f2438k.M();
        this.f2430c = this.f2438k.A();
        this.f2431d = this.f2438k.C();
        this.f2432e = this.f2438k.C();
        this.f2433f = this.f2438k.C();
        int iM2 = this.f2438k.M();
        this.f2434g = iM2;
        this.f2435h = iM2 + 27;
        this.f2438k.X(iM2);
        if (!AbstractC2474s.c(interfaceC2473q, this.f2438k.f(), 0, this.f2434g, z10)) {
            return false;
        }
        for (int i10 = 0; i10 < this.f2434g; i10++) {
            this.f2437j[i10] = this.f2438k.M();
            this.f2436i += this.f2437j[i10];
        }
        return true;
    }

    public void b() {
        this.f2428a = 0;
        this.f2429b = 0;
        this.f2430c = 0L;
        this.f2431d = 0L;
        this.f2432e = 0L;
        this.f2433f = 0L;
        this.f2434g = 0;
        this.f2435h = 0;
        this.f2436i = 0;
    }

    public boolean c(InterfaceC2473q interfaceC2473q) {
        return d(interfaceC2473q, -1L);
    }

    public boolean d(InterfaceC2473q interfaceC2473q, long j10) {
        AbstractC0879a.a(interfaceC2473q.getPosition() == interfaceC2473q.j());
        this.f2438k.X(4);
        while (true) {
            if ((j10 != -1 && interfaceC2473q.getPosition() + 4 >= j10) || !AbstractC2474s.c(interfaceC2473q, this.f2438k.f(), 0, 4, true)) {
                break;
            }
            this.f2438k.b0(0);
            if (this.f2438k.O() == 1332176723) {
                interfaceC2473q.d();
                return true;
            }
            interfaceC2473q.m(1);
        }
        do {
            if (j10 != -1 && interfaceC2473q.getPosition() >= j10) {
                break;
            }
        } while (interfaceC2473q.a(1) != -1);
        return false;
    }
}
