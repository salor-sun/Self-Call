package C2;

import G1.AbstractC0879a;
import G1.H;
import java.util.Arrays;
import p102h2.AbstractC2474s;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f2423a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H f2424b = new H(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2425c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2427e;

    e() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f2426d = 0;
        do {
            int i13 = this.f2426d;
            int i14 = i10 + i13;
            f fVar = this.f2423a;
            if (i14 >= fVar.f2434g) {
                break;
            }
            int[] iArr = fVar.f2437j;
            this.f2426d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f2423a;
    }

    public H c() {
        return this.f2424b;
    }

    public boolean d(InterfaceC2473q interfaceC2473q) {
        int i10;
        AbstractC0879a.g(interfaceC2473q != null);
        if (this.f2427e) {
            this.f2427e = false;
            this.f2424b.X(0);
        }
        while (!this.f2427e) {
            if (this.f2425c < 0) {
                if (!this.f2423a.c(interfaceC2473q) || !this.f2423a.a(interfaceC2473q, true)) {
                    return false;
                }
                f fVar = this.f2423a;
                int iA = fVar.f2435h;
                if ((fVar.f2429b & 1) == 1 && this.f2424b.j() == 0) {
                    iA += a(0);
                    i10 = this.f2426d;
                } else {
                    i10 = 0;
                }
                if (!AbstractC2474s.f(interfaceC2473q, iA)) {
                    return false;
                }
                this.f2425c = i10;
            }
            int iA2 = a(this.f2425c);
            int i11 = this.f2425c + this.f2426d;
            if (iA2 > 0) {
                H h10 = this.f2424b;
                h10.d(h10.j() + iA2);
                if (!AbstractC2474s.e(interfaceC2473q, this.f2424b.f(), this.f2424b.j(), iA2)) {
                    return false;
                }
                H h11 = this.f2424b;
                h11.a0(h11.j() + iA2);
                this.f2427e = this.f2423a.f2437j[i11 + (-1)] != 255;
            }
            if (i11 == this.f2423a.f2434g) {
                i11 = -1;
            }
            this.f2425c = i11;
        }
        return true;
    }

    public void e() {
        this.f2423a.b();
        this.f2424b.X(0);
        this.f2425c = -1;
        this.f2427e = false;
    }

    public void f() {
        if (this.f2424b.f().length == 65025) {
            return;
        }
        H h10 = this.f2424b;
        h10.Z(Arrays.copyOf(h10.f(), Math.max(65025, this.f2424b.j())), this.f2424b.j());
    }
}
