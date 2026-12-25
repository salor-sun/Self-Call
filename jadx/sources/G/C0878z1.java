package G;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: G.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0878z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A1 f6072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f6073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f6075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap f6077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0827i0 f6082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6084m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6085n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6086o;

    public C0878z1(A1 a10) {
        this.f6072a = a10;
        this.f6073b = a10.y();
        int iZ = a10.z();
        this.f6074c = iZ;
        this.f6075d = a10.B();
        this.f6076e = a10.C();
        this.f6080i = iZ;
        this.f6081j = -1;
        this.f6082k = new C0827i0();
    }

    private final Object N(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return (iArr[i11 + 1] & 1073741824) != 0 ? this.f6075d[iArr[i11 + 4]] : InterfaceC0838m.f5942a.a();
    }

    private final Object P(int[] iArr, int i10) {
        if ((iArr[(i10 * 5) + 1] & 536870912) != 0) {
            return this.f6075d[C1.r(iArr, i10)];
        }
        return null;
    }

    private final Object b(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 268435456) != 0 ? this.f6075d[C1.m(iArr, i10)] : InterfaceC0838m.f5942a.a();
    }

    public final Object A(int i10) {
        return b(this.f6073b, i10);
    }

    public final Object B(int i10) {
        return C(this.f6079h, i10);
    }

    public final Object C(int i10, int i11) {
        int iT = C1.t(this.f6073b, i10);
        int i12 = i10 + 1;
        int i13 = iT + i11;
        return i13 < (i12 < this.f6074c ? this.f6073b[(i12 * 5) + 4] : this.f6076e) ? this.f6075d[i13] : InterfaceC0838m.f5942a.a();
    }

    public final int D(int i10) {
        return this.f6073b[i10 * 5];
    }

    public final Object E(int i10) {
        return P(this.f6073b, i10);
    }

    public final int F(int i10) {
        return C1.o(this.f6073b, i10);
    }

    public final boolean G(int i10) {
        return (this.f6073b[(i10 * 5) + 1] & 134217728) != 0;
    }

    public final boolean H(int i10) {
        return (this.f6073b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean I() {
        return t() || this.f6079h == this.f6080i;
    }

    public final boolean J() {
        return (this.f6073b[(this.f6079h * 5) + 1] & 1073741824) != 0;
    }

    public final boolean K(int i10) {
        return (this.f6073b[(i10 * 5) + 1] & 1073741824) != 0;
    }

    public final Object L() {
        int i10;
        if (this.f6083l > 0 || (i10 = this.f6084m) >= this.f6085n) {
            this.f6086o = false;
            return InterfaceC0838m.f5942a.a();
        }
        this.f6086o = true;
        Object[] objArr = this.f6075d;
        this.f6084m = i10 + 1;
        return objArr[i10];
    }

    public final Object M(int i10) {
        int[] iArr = this.f6073b;
        if ((iArr[(i10 * 5) + 1] & 1073741824) != 0) {
            return N(iArr, i10);
        }
        return null;
    }

    public final int O(int i10) {
        return this.f6073b[(i10 * 5) + 1] & 67108863;
    }

    public final int Q(int i10) {
        return this.f6073b[(i10 * 5) + 2];
    }

    public final void R(int i10) {
        if (!(this.f6083l == 0)) {
            AbstractC0867w.t("Cannot reposition while in an empty region");
        }
        this.f6079h = i10;
        int i11 = this.f6074c;
        int i12 = i10 < i11 ? this.f6073b[(i10 * 5) + 2] : -1;
        if (i12 != this.f6081j) {
            this.f6081j = i12;
            if (i12 < 0) {
                this.f6080i = i11;
            } else {
                this.f6080i = i12 + C1.o(this.f6073b, i12);
            }
            this.f6084m = 0;
            this.f6085n = 0;
        }
    }

    public final void S(int i10) {
        int iO = C1.o(this.f6073b, i10) + i10;
        int i11 = this.f6079h;
        if (!(i11 >= i10 && i11 <= iO)) {
            AbstractC0867w.t("Index " + i10 + " is not a parent of " + i11);
        }
        this.f6081j = i10;
        this.f6080i = iO;
        this.f6084m = 0;
        this.f6085n = 0;
    }

    public final int T() {
        if (!(this.f6083l == 0)) {
            AbstractC0867w.t("Cannot skip while in an empty region");
        }
        int[] iArr = this.f6073b;
        int i10 = this.f6079h;
        int i11 = (iArr[(i10 * 5) + 1] & 1073741824) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f6079h = i10 + C1.o(iArr, i10);
        return i11;
    }

    public final void U() {
        if (!(this.f6083l == 0)) {
            AbstractC0867w.t("Cannot skip the enclosing group while in an empty region");
        }
        this.f6079h = this.f6080i;
        this.f6084m = 0;
        this.f6085n = 0;
    }

    public final int V(int i10) {
        int iT = C1.t(this.f6073b, i10);
        int i11 = i10 + 1;
        return (i11 < this.f6074c ? this.f6073b[(i11 * 5) + 4] : this.f6076e) - iT;
    }

    public final void W() {
        if (this.f6083l <= 0) {
            int i10 = this.f6081j;
            int i11 = this.f6079h;
            if (!(this.f6073b[(i11 * 5) + 2] == i10)) {
                S0.a("Invalid slot table detected");
            }
            HashMap map = this.f6077f;
            if (map != null) {
            }
            C0827i0 c0827i0 = this.f6082k;
            int i12 = this.f6084m;
            int i13 = this.f6085n;
            if (i12 == 0 && i13 == 0) {
                c0827i0.h(-1);
            } else {
                c0827i0.h(i12);
            }
            this.f6081j = i11;
            this.f6080i = C1.o(this.f6073b, i11) + i11;
            int i14 = i11 + 1;
            this.f6079h = i14;
            this.f6084m = C1.t(this.f6073b, i11);
            this.f6085n = i11 >= this.f6074c - 1 ? this.f6076e : this.f6073b[(i14 * 5) + 4];
        }
    }

    public final void X() {
        if (this.f6083l <= 0) {
            if (!((this.f6073b[(this.f6079h * 5) + 1] & 1073741824) != 0)) {
                S0.a("Expected a node group");
            }
            W();
        }
    }

    public final C0805b a(int i10) {
        ArrayList arrayListS = this.f6072a.s();
        int iS = C1.s(arrayListS, i10, this.f6074c);
        if (iS >= 0) {
            return (C0805b) arrayListS.get(iS);
        }
        C0805b c0805b = new C0805b(i10);
        arrayListS.add(-(iS + 1), c0805b);
        return c0805b;
    }

    public final void c() {
        this.f6083l++;
    }

    public final void d() {
        this.f6078g = true;
        this.f6072a.n(this, this.f6077f);
        this.f6075d = new Object[0];
    }

    public final boolean e(int i10) {
        return (this.f6073b[(i10 * 5) + 1] & 67108864) != 0;
    }

    public final void f() {
        if (!(this.f6083l > 0)) {
            S0.a("Unbalanced begin/end empty");
        }
        this.f6083l--;
    }

    public final void g() {
        if (this.f6083l == 0) {
            if (!(this.f6079h == this.f6080i)) {
                AbstractC0867w.t("endGroup() not called at the end of a group");
            }
            int[] iArr = this.f6073b;
            int i10 = iArr[(this.f6081j * 5) + 2];
            this.f6081j = i10;
            this.f6080i = i10 < 0 ? this.f6074c : C1.o(iArr, i10) + i10;
            int iG = this.f6082k.g();
            if (iG < 0) {
                this.f6084m = 0;
                this.f6085n = 0;
            } else {
                this.f6084m = iG;
                this.f6085n = i10 >= this.f6074c - 1 ? this.f6076e : this.f6073b[((i10 + 1) * 5) + 4];
            }
        }
    }

    public final List h() {
        ArrayList arrayList = new ArrayList();
        if (this.f6083l <= 0) {
            int i10 = 0;
            int iO = this.f6079h;
            while (true) {
                int i11 = i10;
                if (iO >= this.f6080i) {
                    break;
                }
                int[] iArr = this.f6073b;
                int i12 = iO * 5;
                int i13 = iArr[i12];
                Object objP = P(iArr, iO);
                int i14 = 1;
                int i15 = this.f6073b[i12 + 1];
                if ((1073741824 & i15) == 0) {
                    i14 = i15 & 67108863;
                }
                i10 = i11 + 1;
                arrayList.add(new C0839m0(i13, objP, iO, i14, i11));
                iO += C1.o(this.f6073b, iO);
            }
        }
        return arrayList;
    }

    public final boolean i() {
        return this.f6078g;
    }

    public final int j() {
        return this.f6080i;
    }

    public final int k() {
        return this.f6079h;
    }

    public final Object l() {
        int i10 = this.f6079h;
        if (i10 < this.f6080i) {
            return b(this.f6073b, i10);
        }
        return 0;
    }

    public final int m() {
        return this.f6080i;
    }

    public final int n() {
        int i10 = this.f6079h;
        if (i10 < this.f6080i) {
            return this.f6073b[i10 * 5];
        }
        return 0;
    }

    public final Object o() {
        int i10 = this.f6079h;
        if (i10 < this.f6080i) {
            return P(this.f6073b, i10);
        }
        return null;
    }

    public final int p() {
        return C1.o(this.f6073b, this.f6079h);
    }

    public final int q() {
        return this.f6084m - C1.t(this.f6073b, this.f6081j);
    }

    public final boolean r() {
        return this.f6086o;
    }

    public final boolean s() {
        int i10 = this.f6079h;
        return i10 < this.f6080i && (this.f6073b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean t() {
        return this.f6083l > 0;
    }

    public String toString() {
        return "SlotReader(current=" + this.f6079h + ", key=" + n() + ", parent=" + this.f6081j + ", end=" + this.f6080i + ')';
    }

    public final int u() {
        return this.f6081j;
    }

    public final int v() {
        int i10 = this.f6081j;
        if (i10 >= 0) {
            return this.f6073b[(i10 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int w() {
        return this.f6085n - this.f6084m;
    }

    public final int x() {
        return this.f6074c;
    }

    public final int y() {
        return this.f6084m - C1.t(this.f6073b, this.f6081j);
    }

    public final A1 z() {
        return this.f6072a;
    }
}
