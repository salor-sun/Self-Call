package O2;

import G1.AbstractC0879a;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC2472p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p102h2.u f11836l = new p102h2.u() { // from class: O2.B
        @Override // p102h2.u
        public final InterfaceC2472p[] f() {
            return C.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G1.M f11837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f11838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f11839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f11840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11844h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z f11845i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p102h2.r f11846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11847k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC1217m f11848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G1.M f11849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final G1.G f11850c = new G1.G(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11853f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11854g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f11855h;

        public a(InterfaceC1217m interfaceC1217m, G1.M m10) {
            this.f11848a = interfaceC1217m;
            this.f11849b = m10;
        }

        private void b() {
            this.f11850c.r(8);
            this.f11851d = this.f11850c.g();
            this.f11852e = this.f11850c.g();
            this.f11850c.r(6);
            this.f11854g = this.f11850c.h(8);
        }

        private void c() {
            this.f11855h = 0L;
            if (this.f11851d) {
                this.f11850c.r(4);
                long jH = ((long) this.f11850c.h(3)) << 30;
                this.f11850c.r(1);
                long jH2 = jH | ((long) (this.f11850c.h(15) << 15));
                this.f11850c.r(1);
                long jH3 = jH2 | ((long) this.f11850c.h(15));
                this.f11850c.r(1);
                if (!this.f11853f && this.f11852e) {
                    this.f11850c.r(4);
                    long jH4 = ((long) this.f11850c.h(3)) << 30;
                    this.f11850c.r(1);
                    long jH5 = jH4 | ((long) (this.f11850c.h(15) << 15));
                    this.f11850c.r(1);
                    long jH6 = jH5 | ((long) this.f11850c.h(15));
                    this.f11850c.r(1);
                    this.f11849b.b(jH6);
                    this.f11853f = true;
                }
                this.f11855h = this.f11849b.b(jH3);
            }
        }

        public void a(G1.H h10) {
            h10.q(this.f11850c.f6104a, 0, 3);
            this.f11850c.p(0);
            b();
            h10.q(this.f11850c.f6104a, 0, this.f11854g);
            this.f11850c.p(0);
            c();
            this.f11848a.f(this.f11855h, 4);
            this.f11848a.b(h10);
            this.f11848a.d(false);
        }

        public void d() {
            this.f11853f = false;
            this.f11848a.c();
        }
    }

    public C() {
        this(new G1.M(0L));
    }

    public static /* synthetic */ InterfaceC2472p[] c() {
        return new InterfaceC2472p[]{new C()};
    }

    private void e(long j10) {
        if (this.f11847k) {
            return;
        }
        this.f11847k = true;
        if (this.f11840d.c() == -9223372036854775807L) {
            this.f11846j.g(new h2.J.b(this.f11840d.c()));
            return;
        }
        z zVar = new z(this.f11840d.d(), this.f11840d.c(), j10);
        this.f11845i = zVar;
        this.f11846j.g(zVar.b());
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        boolean z10 = this.f11837a.f() == -9223372036854775807L;
        if (!z10) {
            long jD = this.f11837a.d();
            z10 = (jD == -9223372036854775807L || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            this.f11837a.i(j11);
        }
        z zVar = this.f11845i;
        if (zVar != null) {
            zVar.h(j11);
        }
        for (int i10 = 0; i10 < this.f11838b.size(); i10++) {
            ((a) this.f11838b.valueAt(i10)).d();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        this.f11846j = rVar;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        byte[] bArr = new byte[14];
        interfaceC2473q.o(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC2473q.k(bArr[13] & 7);
        interfaceC2473q.o(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        InterfaceC1217m c1218n;
        AbstractC0879a.i(this.f11846j);
        long length = interfaceC2473q.getLength();
        if (length != -1 && !this.f11840d.e()) {
            return this.f11840d.g(interfaceC2473q, i10);
        }
        e(length);
        z zVar = this.f11845i;
        if (zVar != null && zVar.d()) {
            return this.f11845i.c(interfaceC2473q, i10);
        }
        interfaceC2473q.d();
        long j10 = length != -1 ? length - interfaceC2473q.j() : -1L;
        if ((j10 != -1 && j10 < 4) || !interfaceC2473q.c(this.f11839c.f(), 0, 4, true)) {
            return -1;
        }
        this.f11839c.b0(0);
        int iV = this.f11839c.v();
        if (iV == 441) {
            return -1;
        }
        if (iV == 442) {
            interfaceC2473q.o(this.f11839c.f(), 0, 10);
            this.f11839c.b0(9);
            interfaceC2473q.m((this.f11839c.M() & 7) + 14);
            return 0;
        }
        if (iV == 443) {
            interfaceC2473q.o(this.f11839c.f(), 0, 2);
            this.f11839c.b0(0);
            interfaceC2473q.m(this.f11839c.U() + 6);
            return 0;
        }
        if (((iV & (-256)) >> 8) != 1) {
            interfaceC2473q.m(1);
            return 0;
        }
        int i11 = iV & 255;
        a aVar = (a) this.f11838b.get(i11);
        if (!this.f11841e) {
            if (aVar == null) {
                if (i11 == 189) {
                    c1218n = new C1207c("video/mp2p");
                    this.f11842f = true;
                    this.f11844h = interfaceC2473q.getPosition();
                } else if ((iV & 224) == 192) {
                    c1218n = new t("video/mp2p");
                    this.f11842f = true;
                    this.f11844h = interfaceC2473q.getPosition();
                } else if ((iV & 240) == 224) {
                    c1218n = new C1218n("video/mp2p");
                    this.f11843g = true;
                    this.f11844h = interfaceC2473q.getPosition();
                } else {
                    c1218n = null;
                }
                if (c1218n != null) {
                    c1218n.e(this.f11846j, new L.d(i11, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER));
                    aVar = new a(c1218n, this.f11837a);
                    this.f11838b.put(i11, aVar);
                }
            }
            if (interfaceC2473q.getPosition() > ((this.f11842f && this.f11843g) ? this.f11844h + 8192 : 1048576L)) {
                this.f11841e = true;
                this.f11846j.r();
            }
        }
        interfaceC2473q.o(this.f11839c.f(), 0, 2);
        this.f11839c.b0(0);
        int iU = this.f11839c.U() + 6;
        if (aVar == null) {
            interfaceC2473q.m(iU);
        } else {
            this.f11839c.X(iU);
            interfaceC2473q.readFully(this.f11839c.f(), 0, iU);
            this.f11839c.b0(6);
            aVar.a(this.f11839c);
            G1.H h10 = this.f11839c;
            h10.a0(h10.b());
        }
        return 0;
    }

    public C(G1.M m10) {
        this.f11837a = m10;
        this.f11839c = new G1.H(4096);
        this.f11838b = new SparseArray();
        this.f11840d = new A();
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
