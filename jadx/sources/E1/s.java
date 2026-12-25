package E1;

import G1.AbstractC0879a;
import G1.Y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class s implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f4495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o.a f4497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o.a f4498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o.a f4499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o.a f4500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f4502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f4503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ShortBuffer f4504m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ByteBuffer f4505n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f4507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4508q;

    public s() {
        this(false);
    }

    private boolean a() {
        return Math.abs(this.f4495d - 1.0f) < 1.0E-4f && Math.abs(this.f4496e - 1.0f) < 1.0E-4f && this.f4498g.f4458a == this.f4497f.f4458a;
    }

    @Override // E1.o
    public boolean b() {
        if (this.f4498g.f4458a != -1) {
            return this.f4493b || !a();
        }
        return false;
    }

    @Override // E1.o
    public boolean c() {
        if (!this.f4508q) {
            return false;
        }
        r rVar = this.f4502k;
        return rVar == null || rVar.k() == 0;
    }

    @Override // E1.o
    public ByteBuffer d() {
        int iK;
        r rVar = this.f4502k;
        if (rVar != null && (iK = rVar.k()) > 0) {
            if (this.f4503l.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f4503l = byteBufferOrder;
                this.f4504m = byteBufferOrder.asShortBuffer();
            } else {
                this.f4503l.clear();
                this.f4504m.clear();
            }
            rVar.j(this.f4504m);
            this.f4507p += (long) iK;
            this.f4503l.limit(iK);
            this.f4505n = this.f4503l;
        }
        ByteBuffer byteBuffer = this.f4505n;
        this.f4505n = o.f4456a;
        return byteBuffer;
    }

    @Override // E1.o
    public o.a e(o.a aVar) throws o.b {
        if (aVar.f4460c != 2) {
            throw new o.b(aVar);
        }
        int i10 = this.f4494c;
        if (i10 == -1) {
            i10 = aVar.f4458a;
        }
        this.f4497f = aVar;
        o.a aVar2 = new o.a(i10, aVar.f4459b, 2);
        this.f4498g = aVar2;
        this.f4501j = true;
        return aVar2;
    }

    @Override // E1.o
    public void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            r rVar = (r) AbstractC0879a.e(this.f4502k);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f4506o += (long) iRemaining;
            rVar.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // E1.o
    public void flush() {
        if (b()) {
            o.a aVar = this.f4497f;
            this.f4499h = aVar;
            o.a aVar2 = this.f4498g;
            this.f4500i = aVar2;
            if (this.f4501j) {
                this.f4502k = new r(aVar.f4458a, aVar.f4459b, this.f4495d, this.f4496e, aVar2.f4458a);
            } else {
                r rVar = this.f4502k;
                if (rVar != null) {
                    rVar.i();
                }
            }
        }
        this.f4505n = o.f4456a;
        this.f4506o = 0L;
        this.f4507p = 0L;
        this.f4508q = false;
    }

    @Override // E1.o
    public void g() {
        r rVar = this.f4502k;
        if (rVar != null) {
            rVar.s();
        }
        this.f4508q = true;
    }

    public long h(long j10) {
        if (this.f4507p < 1024) {
            return (long) (((double) this.f4495d) * j10);
        }
        long jL = this.f4506o - ((long) ((r) AbstractC0879a.e(this.f4502k)).l());
        int i10 = this.f4500i.f4458a;
        int i11 = this.f4499h.f4458a;
        return i10 == i11 ? Y.l1(j10, jL, this.f4507p) : Y.l1(j10, jL * ((long) i10), this.f4507p * ((long) i11));
    }

    public void i(float f10) {
        AbstractC0879a.a(f10 > 0.0f);
        if (this.f4496e != f10) {
            this.f4496e = f10;
            this.f4501j = true;
        }
    }

    public void j(float f10) {
        AbstractC0879a.a(f10 > 0.0f);
        if (this.f4495d != f10) {
            this.f4495d = f10;
            this.f4501j = true;
        }
    }

    @Override // E1.o
    public void reset() {
        this.f4495d = 1.0f;
        this.f4496e = 1.0f;
        o.a aVar = o.a.f4457e;
        this.f4497f = aVar;
        this.f4498g = aVar;
        this.f4499h = aVar;
        this.f4500i = aVar;
        ByteBuffer byteBuffer = o.f4456a;
        this.f4503l = byteBuffer;
        this.f4504m = byteBuffer.asShortBuffer();
        this.f4505n = byteBuffer;
        this.f4494c = -1;
        this.f4501j = false;
        this.f4502k = null;
        this.f4506o = 0L;
        this.f4507p = 0L;
        this.f4508q = false;
    }

    s(boolean z10) {
        this.f4495d = 1.0f;
        this.f4496e = 1.0f;
        o.a aVar = o.a.f4457e;
        this.f4497f = aVar;
        this.f4498g = aVar;
        this.f4499h = aVar;
        this.f4500i = aVar;
        ByteBuffer byteBuffer = o.f4456a;
        this.f4503l = byteBuffer;
        this.f4504m = byteBuffer.asShortBuffer();
        this.f4505n = byteBuffer;
        this.f4494c = -1;
        this.f4493b = z10;
    }
}
