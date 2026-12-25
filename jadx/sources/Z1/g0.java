package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import androidx.media3.exoplayer.C1849q0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements C, d2.m.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final boolean f19367A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f19368B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    byte[] f19369C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f19370D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final I1.n f19371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final I1.f.a f19372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final I1.B f19373s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p046d2.k f19374t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L.a f19375u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final n0 f19376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ArrayList f19377w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f19378x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final p046d2.m f19379y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final C0739v f19380z;

    private final class b implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f19381q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f19382r;

        private b() {
        }

        private void a() {
            if (this.f19382r) {
                return;
            }
            g0.this.f19375u.j(D1.I.k(g0.this.f19380z.f3357o), g0.this.f19380z, 0, null, 0L);
            this.f19382r = true;
        }

        @Override // Z1.c0
        public void b() throws IOException {
            g0 g0Var = g0.this;
            if (g0Var.f19367A) {
                return;
            }
            g0Var.f19379y.b();
        }

        public void c() {
            if (this.f19381q == 2) {
                this.f19381q = 1;
            }
        }

        @Override // Z1.c0
        public boolean g() {
            return g0.this.f19368B;
        }

        @Override // Z1.c0
        public int r(long j10) {
            a();
            if (j10 <= 0 || this.f19381q == 2) {
                return 0;
            }
            this.f19381q = 2;
            return 1;
        }

        @Override // Z1.c0
        public int s(L1.F f10, K1.f fVar, int i10) {
            a();
            g0 g0Var = g0.this;
            boolean z10 = g0Var.f19368B;
            if (z10 && g0Var.f19369C == null) {
                this.f19381q = 2;
            }
            int i11 = this.f19381q;
            if (i11 == 2) {
                fVar.j(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                f10.f8466b = g0Var.f19380z;
                this.f19381q = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            AbstractC0879a.e(g0Var.f19369C);
            fVar.j(1);
            fVar.f8133v = 0L;
            if ((i10 & 4) == 0) {
                fVar.y(g0.this.f19370D);
                ByteBuffer byteBuffer = fVar.f8131t;
                g0 g0Var2 = g0.this;
                byteBuffer.put(g0Var2.f19369C, 0, g0Var2.f19370D);
            }
            if ((i10 & 1) == 0) {
                this.f19381q = 2;
            }
            return -4;
        }
    }

    public g0(I1.n nVar, I1.f.a aVar, I1.B b10, C0739v c0739v, long j10, p046d2.k kVar, L.a aVar2, boolean z10, p060e2.a aVar3) {
        this.f19371q = nVar;
        this.f19372r = aVar;
        this.f19373s = b10;
        this.f19380z = c0739v;
        this.f19378x = j10;
        this.f19374t = kVar;
        this.f19375u = aVar2;
        this.f19367A = z10;
        this.f19376v = new n0(new D1.X(c0739v));
        this.f19379y = aVar3 != null ? new p046d2.m(aVar3) : new p046d2.m("SingleSampleMediaPeriod");
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        if (this.f19368B || this.f19379y.j() || this.f19379y.i()) {
            return false;
        }
        I1.f fVarA = this.f19372r.a();
        I1.B b10 = this.f19373s;
        if (b10 != null) {
            fVarA.i(b10);
        }
        this.f19379y.n(new c(this.f19371q, fVarA), this, this.f19374t.b(1));
        return true;
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return (this.f19368B || this.f19379y.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f19379y.j();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void p(c cVar, long j10, long j11, boolean z10) {
        I1.A a10 = cVar.f19386c;
        C1614y c1614y = new C1614y(cVar.f19384a, cVar.f19385b, a10.q(), a10.r(), j10, j11, a10.p());
        this.f19374t.c(cVar.f19384a);
        this.f19375u.m(c1614y, 1, -1, null, 0, null, 0L, this.f19378x);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void w(c cVar, long j10, long j11) {
        this.f19370D = (int) cVar.f19386c.p();
        this.f19369C = (byte[]) AbstractC0879a.e(cVar.f19387d);
        this.f19368B = true;
        I1.A a10 = cVar.f19386c;
        C1614y c1614y = new C1614y(cVar.f19384a, cVar.f19385b, a10.q(), a10.r(), j10, j11, this.f19370D);
        this.f19374t.c(cVar.f19384a);
        this.f19375u.p(c1614y, 1, -1, this.f19380z, 0, null, 0L, this.f19378x);
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return this.f19368B ? Long.MIN_VALUE : 0L;
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < aArr.length; i10++) {
            c0 c0Var = c0VarArr[i10];
            if (c0Var != null && (aArr[i10] == null || !zArr[i10])) {
                this.f19377w.remove(c0Var);
                c0VarArr[i10] = null;
            }
            if (c0VarArr[i10] == null && aArr[i10] != null) {
                b bVar = new b();
                this.f19377w.add(bVar);
                c0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) {
        for (int i10 = 0; i10 < this.f19377w.size(); i10++) {
            ((b) this.f19377w.get(i10)).c();
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        aVar.n(this);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public d2.m.c t(c cVar, long j10, long j11, IOException iOException, int i10) {
        d2.m.c cVarH;
        I1.A a10 = cVar.f19386c;
        C1614y c1614y = new C1614y(cVar.f19384a, cVar.f19385b, a10.q(), a10.r(), j10, j11, a10.p());
        long jA = this.f19374t.a(new d2.k.c(c1614y, new B(1, -1, this.f19380z, 0, null, 0L, G1.Y.B1(this.f19378x)), iOException, i10));
        boolean z10 = jA == -9223372036854775807L || i10 >= this.f19374t.b(1);
        if (this.f19367A && z10) {
            AbstractC0899v.j("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f19368B = true;
            cVarH = p046d2.m.f34160f;
        } else {
            cVarH = jA != -9223372036854775807L ? p046d2.m.h(false, jA) : p046d2.m.f34161g;
        }
        d2.m.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f19375u.r(c1614y, 1, -1, this.f19380z, 0, null, 0L, this.f19378x, iOException, !zC);
        if (!zC) {
            this.f19374t.c(cVar.f19384a);
        }
        return cVar2;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void n(c cVar, long j10, long j11, int i10) {
        I1.A a10 = cVar.f19386c;
        this.f19375u.v(i10 == 0 ? new C1614y(cVar.f19384a, cVar.f19385b, j10) : new C1614y(cVar.f19384a, cVar.f19385b, a10.q(), a10.r(), j10, j11, a10.p()), 1, -1, this.f19380z, 0, null, 0L, this.f19378x, i10);
    }

    public void s() {
        this.f19379y.l();
    }

    @Override // Z1.C
    public n0 u() {
        return this.f19376v;
    }

    static final class c implements d2.m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19384a = C1614y.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I1.n f19385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final I1.A f19386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f19387d;

        public c(I1.n nVar, I1.f fVar) {
            this.f19385b = nVar;
            this.f19386c = new I1.A(fVar);
        }

        @Override // d2.m.e
        public void b() {
            this.f19386c.s();
            try {
                this.f19386c.g(this.f19385b);
                int i10 = 0;
                while (i10 != -1) {
                    int iP = (int) this.f19386c.p();
                    byte[] bArr = this.f19387d;
                    if (bArr == null) {
                        this.f19387d = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
                    } else if (iP == bArr.length) {
                        this.f19387d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    I1.A a10 = this.f19386c;
                    byte[] bArr2 = this.f19387d;
                    i10 = a10.read(bArr2, iP, bArr2.length - iP);
                }
            } finally {
                I1.m.a(this.f19386c);
            }
        }

        @Override // d2.m.e
        public void c() {
        }
    }

    @Override // Z1.C
    public void q() {
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        return j10;
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
    }
}
