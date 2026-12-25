package Z1;

import D1.C0734p;
import D1.C0739v;
import D1.InterfaceC0730l;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.InterfaceC0891m;
import Q1.InterfaceC1257m;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements p102h2.O {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C0739v f19271A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C0739v f19272B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f19273C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f19275E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f19276F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f19277G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z f19278a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Q1.u f19281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q1.t.a f19282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f19283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C0739v f19284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1257m f19285h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f19294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f19295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f19296s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f19300w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f19303z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f19279b = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19286i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f19287j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f19288k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f19291n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f19290m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f19289l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h2.O.a[] f19292o = new h2.O.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f19280c = new i0(new InterfaceC0891m() { // from class: Z1.a0
        @Override // G1.InterfaceC0891m
        public final void accept(Object obj) {
            ((b0.c) obj).f19308b.a();
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f19297t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f19298u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f19299v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f19302y = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f19301x = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f19274D = true;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f19305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h2.O.a f19306c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0739v f19307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Q1.u.b f19308b;

        private c(C0739v c0739v, Q1.u.b bVar) {
            this.f19307a = c0739v;
            this.f19308b = bVar;
        }
    }

    public interface d {
        void b(C0739v c0739v);
    }

    protected b0(p046d2.b bVar, Q1.u uVar, Q1.t.a aVar) {
        this.f19281d = uVar;
        this.f19282e = aVar;
        this.f19278a = new Z(bVar);
    }

    private long E(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iG = G(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f19291n[iG]);
            if ((this.f19290m[iG] & 1) != 0) {
                return jMax;
            }
            iG--;
            if (iG == -1) {
                iG = this.f19286i - 1;
            }
        }
        return jMax;
    }

    private int G(int i10) {
        int i11 = this.f19295r + i10;
        int i12 = this.f19286i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private boolean K() {
        return this.f19296s != this.f19293p;
    }

    private boolean O(int i10) {
        InterfaceC1257m interfaceC1257m = this.f19285h;
        if (interfaceC1257m == null || interfaceC1257m.getState() == 4) {
            return true;
        }
        return (this.f19290m[i10] & 1073741824) == 0 && this.f19285h.e();
    }

    private void Q(C0739v c0739v, L1.F f10) {
        C0739v c0739v2 = this.f19284g;
        boolean z10 = c0739v2 == null;
        C0734p c0734p = c0739v2 == null ? null : c0739v2.f3361s;
        this.f19284g = c0739v;
        C0734p c0734p2 = c0739v.f3361s;
        Q1.u uVar = this.f19281d;
        f10.f8466b = uVar != null ? c0739v.c(uVar.b(c0739v)) : c0739v;
        f10.f8465a = this.f19285h;
        if (this.f19281d == null) {
            return;
        }
        if (z10 || !Objects.equals(c0734p, c0734p2)) {
            InterfaceC1257m interfaceC1257m = this.f19285h;
            InterfaceC1257m interfaceC1257mE = this.f19281d.e(this.f19282e, c0739v);
            this.f19285h = interfaceC1257mE;
            f10.f8465a = interfaceC1257mE;
            if (interfaceC1257m != null) {
                interfaceC1257m.a(this.f19282e);
            }
        }
    }

    private synchronized int R(L1.F f10, K1.f fVar, boolean z10, boolean z11, b bVar) {
        try {
            fVar.f8132u = false;
            if (!K()) {
                if (!z11 && !this.f19300w) {
                    C0739v c0739v = this.f19272B;
                    if (c0739v == null || (!z10 && c0739v == this.f19284g)) {
                        return -3;
                    }
                    Q((C0739v) AbstractC0879a.e(c0739v), f10);
                    return -5;
                }
                fVar.w(4);
                fVar.f8133v = Long.MIN_VALUE;
                return -4;
            }
            C0739v c0739v2 = ((c) this.f19280c.e(F())).f19307a;
            if (!z10 && c0739v2 == this.f19284g) {
                int iG = G(this.f19296s);
                if (!O(iG)) {
                    fVar.f8132u = true;
                    return -3;
                }
                fVar.w(this.f19290m[iG]);
                if (this.f19296s == this.f19293p - 1 && (z11 || this.f19300w)) {
                    fVar.j(536870912);
                }
                fVar.f8133v = this.f19291n[iG];
                bVar.f19304a = this.f19289l[iG];
                bVar.f19305b = this.f19288k[iG];
                bVar.f19306c = this.f19292o[iG];
                return -4;
            }
            Q(c0739v2, f10);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void W() {
        InterfaceC1257m interfaceC1257m = this.f19285h;
        if (interfaceC1257m != null) {
            interfaceC1257m.a(this.f19282e);
            this.f19285h = null;
            this.f19284g = null;
        }
    }

    private synchronized void Z() {
        this.f19296s = 0;
        this.f19278a.o();
    }

    private synchronized boolean e0(C0739v c0739v) {
        try {
            this.f19302y = false;
            if (Objects.equals(c0739v, this.f19272B)) {
                return false;
            }
            if (this.f19280c.g() || !((c) this.f19280c.f()).f19307a.equals(c0739v)) {
                this.f19272B = c0739v;
            } else {
                this.f19272B = ((c) this.f19280c.f()).f19307a;
            }
            boolean z10 = this.f19274D;
            C0739v c0739v2 = this.f19272B;
            this.f19274D = z10 & D1.I.a(c0739v2.f3357o, c0739v2.f3353k);
            this.f19275E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean i(long j10) {
        if (this.f19293p == 0) {
            return j10 > this.f19298u;
        }
        if (D() >= j10) {
            return false;
        }
        v(this.f19294q + k(j10));
        return true;
    }

    private synchronized void j(long j10, int i10, long j11, int i11, h2.O.a aVar) {
        try {
            int i12 = this.f19293p;
            if (i12 > 0) {
                int iG = G(i12 - 1);
                AbstractC0879a.a(this.f19288k[iG] + ((long) this.f19289l[iG]) <= j11);
            }
            this.f19300w = (536870912 & i10) != 0;
            this.f19299v = Math.max(this.f19299v, j10);
            int iG2 = G(this.f19293p);
            this.f19291n[iG2] = j10;
            this.f19288k[iG2] = j11;
            this.f19289l[iG2] = i11;
            this.f19290m[iG2] = i10;
            this.f19292o[iG2] = aVar;
            this.f19287j[iG2] = this.f19273C;
            if (this.f19280c.g() || !((c) this.f19280c.f()).f19307a.equals(this.f19272B)) {
                C0739v c0739v = (C0739v) AbstractC0879a.e(this.f19272B);
                Q1.u uVar = this.f19281d;
                this.f19280c.a(J(), new c(c0739v, uVar != null ? uVar.c(this.f19282e, c0739v) : Q1.u.b.f13621a));
            }
            int i13 = this.f19293p + 1;
            this.f19293p = i13;
            int i14 = this.f19286i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                h2.O.a[] aVarArr = new h2.O.a[i15];
                int i16 = this.f19295r;
                int i17 = i14 - i16;
                System.arraycopy(this.f19288k, i16, jArr2, 0, i17);
                System.arraycopy(this.f19291n, this.f19295r, jArr3, 0, i17);
                System.arraycopy(this.f19290m, this.f19295r, iArr, 0, i17);
                System.arraycopy(this.f19289l, this.f19295r, iArr2, 0, i17);
                System.arraycopy(this.f19292o, this.f19295r, aVarArr, 0, i17);
                System.arraycopy(this.f19287j, this.f19295r, jArr, 0, i17);
                int i18 = this.f19295r;
                System.arraycopy(this.f19288k, 0, jArr2, i17, i18);
                System.arraycopy(this.f19291n, 0, jArr3, i17, i18);
                System.arraycopy(this.f19290m, 0, iArr, i17, i18);
                System.arraycopy(this.f19289l, 0, iArr2, i17, i18);
                System.arraycopy(this.f19292o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f19287j, 0, jArr, i17, i18);
                this.f19288k = jArr2;
                this.f19291n = jArr3;
                this.f19290m = iArr;
                this.f19289l = iArr2;
                this.f19292o = aVarArr;
                this.f19287j = jArr;
                this.f19295r = 0;
                this.f19286i = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int k(long j10) {
        int i10 = this.f19293p;
        int iG = G(i10 - 1);
        while (i10 > this.f19296s && this.f19291n[iG] >= j10) {
            i10--;
            iG--;
            if (iG == -1) {
                iG = this.f19286i - 1;
            }
        }
        return i10;
    }

    public static b0 l(p046d2.b bVar, Q1.u uVar, Q1.t.a aVar) {
        return new b0(bVar, (Q1.u) AbstractC0879a.e(uVar), (Q1.t.a) AbstractC0879a.e(aVar));
    }

    public static b0 m(p046d2.b bVar) {
        return new b0(bVar, null, null);
    }

    private synchronized long n(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th;
        try {
            try {
                int i10 = this.f19293p;
                if (i10 != 0) {
                    long[] jArr = this.f19291n;
                    int i11 = this.f19295r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f19296s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        int iY = y(i11, i10, j10, z10);
                        if (iY == -1) {
                            return -1L;
                        }
                        return q(iY);
                    }
                }
                return -1L;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    private synchronized long o() {
        int i10 = this.f19293p;
        if (i10 == 0) {
            return -1L;
        }
        return q(i10);
    }

    private long q(int i10) {
        this.f19298u = Math.max(this.f19298u, E(i10));
        this.f19293p -= i10;
        int i11 = this.f19294q + i10;
        this.f19294q = i11;
        int i12 = this.f19295r + i10;
        this.f19295r = i12;
        int i13 = this.f19286i;
        if (i12 >= i13) {
            this.f19295r = i12 - i13;
        }
        int i14 = this.f19296s - i10;
        this.f19296s = i14;
        if (i14 < 0) {
            this.f19296s = 0;
        }
        this.f19280c.d(i11);
        if (this.f19293p != 0) {
            return this.f19288k[this.f19295r];
        }
        int i15 = this.f19295r;
        if (i15 == 0) {
            i15 = this.f19286i;
        }
        int i16 = i15 - 1;
        return this.f19288k[i16] + ((long) this.f19289l[i16]);
    }

    private long v(int i10) {
        int iJ = J() - i10;
        boolean z10 = false;
        AbstractC0879a.a(iJ >= 0 && iJ <= this.f19293p - this.f19296s);
        int i11 = this.f19293p - iJ;
        this.f19293p = i11;
        this.f19299v = Math.max(this.f19298u, E(i11));
        if (iJ == 0 && this.f19300w) {
            z10 = true;
        }
        this.f19300w = z10;
        this.f19280c.c(i10);
        int i12 = this.f19293p;
        if (i12 == 0) {
            return 0L;
        }
        int iG = G(i12 - 1);
        return this.f19288k[iG] + ((long) this.f19289l[iG]);
    }

    private int x(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f19291n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f19286i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    private int y(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f19291n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f19290m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f19286i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public final int A() {
        return this.f19294q;
    }

    public final synchronized long B() {
        return this.f19293p == 0 ? Long.MIN_VALUE : this.f19291n[this.f19295r];
    }

    public final synchronized long C() {
        return this.f19299v;
    }

    public final synchronized long D() {
        return Math.max(this.f19298u, E(this.f19296s));
    }

    public final int F() {
        return this.f19294q + this.f19296s;
    }

    public final synchronized int H(long j10, boolean z10) throws Throwable {
        Throwable th;
        try {
            try {
                int iG = G(this.f19296s);
                if (!K() || j10 < this.f19291n[iG]) {
                    return 0;
                }
                if (j10 <= this.f19299v || !z10) {
                    int iY = y(iG, this.f19293p - this.f19296s, j10, true);
                    if (iY == -1) {
                        return 0;
                    }
                    return iY;
                }
                try {
                    return this.f19293p - this.f19296s;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final synchronized C0739v I() {
        return this.f19302y ? null : this.f19272B;
    }

    public final int J() {
        return this.f19294q + this.f19293p;
    }

    protected final void L() {
        this.f19303z = true;
    }

    public final synchronized boolean M() {
        return this.f19300w;
    }

    public synchronized boolean N(boolean z10) {
        C0739v c0739v;
        boolean z11 = true;
        if (K()) {
            if (((c) this.f19280c.e(F())).f19307a != this.f19284g) {
                return true;
            }
            return O(G(this.f19296s));
        }
        if (!z10 && !this.f19300w && ((c0739v = this.f19272B) == null || c0739v == this.f19284g)) {
            z11 = false;
        }
        return z11;
    }

    public void P() throws InterfaceC1257m.a {
        InterfaceC1257m interfaceC1257m = this.f19285h;
        if (interfaceC1257m != null && interfaceC1257m.getState() == 1) {
            throw ((InterfaceC1257m.a) AbstractC0879a.e(this.f19285h.f()));
        }
    }

    public final synchronized long S() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return K() ? this.f19287j[G(this.f19296s)] : this.f19273C;
    }

    public void T() {
        s();
        W();
    }

    public int U(L1.F f10, K1.f fVar, int i10, boolean z10) {
        int iR = R(f10, fVar, (i10 & 2) != 0, z10, this.f19279b);
        if (iR == -4 && !fVar.o()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f19278a.f(fVar, this.f19279b);
                } else {
                    this.f19278a.m(fVar, this.f19279b);
                }
            }
            if (!z11) {
                this.f19296s++;
            }
        }
        return iR;
    }

    public void V() {
        Y(true);
        W();
    }

    public final void X() {
        Y(false);
    }

    public void Y(boolean z10) {
        this.f19278a.n();
        this.f19293p = 0;
        this.f19294q = 0;
        this.f19295r = 0;
        this.f19296s = 0;
        this.f19301x = true;
        this.f19297t = Long.MIN_VALUE;
        this.f19298u = Long.MIN_VALUE;
        this.f19299v = Long.MIN_VALUE;
        this.f19300w = false;
        this.f19280c.b();
        if (z10) {
            this.f19271A = null;
            this.f19272B = null;
            this.f19302y = true;
            this.f19274D = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p102h2.O
    public void a(long j10, int i10, int i11, int i12, h2.O.a aVar) {
        int i13;
        if (this.f19303z) {
            e((C0739v) AbstractC0879a.i(this.f19271A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f19301x) {
            if (!z10) {
                return;
            } else {
                this.f19301x = false;
            }
        }
        long j11 = this.f19276F + j10;
        if (!this.f19274D) {
            i13 = i10;
        } else {
            if (j11 < this.f19297t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f19275E) {
                    AbstractC0899v.i("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f19272B);
                    this.f19275E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f19277G) {
            if (!z10 || !i(j11)) {
                return;
            } else {
                this.f19277G = false;
            }
        }
        j(j11, i13, (this.f19278a.e() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    public final synchronized boolean a0(int i10) {
        Z();
        int i11 = this.f19294q;
        if (i10 >= i11 && i10 <= this.f19293p + i11) {
            this.f19297t = Long.MIN_VALUE;
            this.f19296s = i10 - i11;
            return true;
        }
        return false;
    }

    public final synchronized boolean b0(long j10, boolean z10) throws Throwable {
        b0 b0Var;
        long j11;
        int iY;
        try {
            try {
                Z();
                int iG = G(this.f19296s);
                if (!K() || j10 < this.f19291n[iG] || (j10 > this.f19299v && !z10)) {
                    return false;
                }
                if (this.f19274D) {
                    b0Var = this;
                    j11 = j10;
                    iY = b0Var.x(iG, this.f19293p - this.f19296s, j11, z10);
                } else {
                    b0Var = this;
                    j11 = j10;
                    iY = b0Var.y(iG, b0Var.f19293p - b0Var.f19296s, j11, true);
                }
                if (iY == -1) {
                    return false;
                }
                b0Var.f19297t = j11;
                b0Var.f19296s += iY;
                return true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c0(long j10) {
        if (this.f19276F != j10) {
            this.f19276F = j10;
            L();
        }
    }

    @Override // p102h2.O
    public final int d(InterfaceC0730l interfaceC0730l, int i10, boolean z10, int i11) {
        return this.f19278a.p(interfaceC0730l, i10, z10);
    }

    public final void d0(long j10) {
        this.f19297t = j10;
    }

    @Override // p102h2.O
    public final void e(C0739v c0739v) {
        C0739v c0739vZ = z(c0739v);
        this.f19303z = false;
        this.f19271A = c0739v;
        boolean zE0 = e0(c0739vZ);
        d dVar = this.f19283f;
        if (dVar == null || !zE0) {
            return;
        }
        dVar.b(c0739vZ);
    }

    public final void f0(d dVar) {
        this.f19283f = dVar;
    }

    @Override // p102h2.O
    public final void g(G1.H h10, int i10, int i11) {
        this.f19278a.q(h10, i10);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void g0(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f19296s + i10 <= this.f19293p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z10 = false;
        }
        AbstractC0879a.a(z10);
        this.f19296s += i10;
    }

    public final void h0(long j10) {
        this.f19273C = j10;
    }

    public final void i0() {
        this.f19277G = true;
    }

    public synchronized long p() {
        int i10 = this.f19296s;
        if (i10 == 0) {
            return -1L;
        }
        return q(i10);
    }

    public final void r(long j10, boolean z10, boolean z11) {
        this.f19278a.b(n(j10, z10, z11));
    }

    public final void s() {
        this.f19278a.b(o());
    }

    public final void t() {
        this.f19278a.b(p());
    }

    public final void u(long j10) {
        if (this.f19293p == 0) {
            return;
        }
        AbstractC0879a.a(j10 > D());
        w(this.f19294q + k(j10));
    }

    public final void w(int i10) {
        this.f19278a.c(v(i10));
    }

    protected C0739v z(C0739v c0739v) {
        return (this.f19276F == 0 || c0739v.f3362t == Long.MAX_VALUE) ? c0739v : c0739v.b().C0(c0739v.f3362t + this.f19276F).P();
    }
}
