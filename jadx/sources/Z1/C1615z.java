package Z1;

import G1.AbstractC0879a;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;

/* JADX INFO: renamed from: Z1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1615z implements C, C.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final D.b f19495q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f19496r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p046d2.b f19497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private D f19498t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C f19499u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C.a f19500v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f19501w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f19502x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f19503y = -9223372036854775807L;

    /* JADX INFO: renamed from: Z1.z$a */
    public interface a {
        void a(D.b bVar, IOException iOException);

        void b(D.b bVar);
    }

    public C1615z(D.b bVar, p046d2.b bVar2, long j10) {
        this.f19495q = bVar;
        this.f19497s = bVar2;
        this.f19496r = j10;
    }

    private long s(long j10) {
        long j11 = this.f19503y;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        C c10 = this.f19499u;
        return c10 != null && c10.a(c1849q0);
    }

    public void b(D.b bVar) {
        long jS = s(this.f19496r);
        C cU = ((D) AbstractC0879a.e(this.f19498t)).u(bVar, this.f19497s, jS);
        this.f19499u = cU;
        if (this.f19500v != null) {
            cU.m(this, jS);
        }
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return ((C) G1.Y.l(this.f19499u)).c();
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        C c10 = this.f19499u;
        return c10 != null && c10.d();
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        return ((C) G1.Y.l(this.f19499u)).e(j10, m10);
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        return ((C) G1.Y.l(this.f19499u)).h();
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
        ((C) G1.Y.l(this.f19499u)).i(j10);
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f19503y;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f19496r) ? j10 : j11;
        this.f19503y = -9223372036854775807L;
        return ((C) G1.Y.l(this.f19499u)).j(aArr, zArr, c0VarArr, zArr2, j12);
    }

    @Override // Z1.C
    public long k(long j10) {
        return ((C) G1.Y.l(this.f19499u)).k(j10);
    }

    @Override // Z1.C
    public long l() {
        return ((C) G1.Y.l(this.f19499u)).l();
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f19500v = aVar;
        C c10 = this.f19499u;
        if (c10 != null) {
            c10.m(this, s(this.f19496r));
        }
    }

    @Override // Z1.C.a
    public void n(C c10) {
        ((C.a) G1.Y.l(this.f19500v)).n(this);
        a aVar = this.f19501w;
        if (aVar != null) {
            aVar.b(this.f19495q);
        }
    }

    public long p() {
        return this.f19503y;
    }

    @Override // Z1.C
    public void q() throws IOException {
        try {
            C c10 = this.f19499u;
            if (c10 != null) {
                c10.q();
                return;
            }
            D d10 = this.f19498t;
            if (d10 != null) {
                d10.k();
            }
        } catch (IOException e10) {
            a aVar = this.f19501w;
            if (aVar == null) {
                throw e10;
            }
            if (this.f19502x) {
                return;
            }
            this.f19502x = true;
            aVar.a(this.f19495q, e10);
        }
    }

    public long r() {
        return this.f19496r;
    }

    @Override // Z1.d0.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void g(C c10) {
        ((C.a) G1.Y.l(this.f19500v)).g(this);
    }

    @Override // Z1.C
    public n0 u() {
        return ((C) G1.Y.l(this.f19499u)).u();
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        ((C) G1.Y.l(this.f19499u)).v(j10, z10);
    }

    public void w(long j10) {
        this.f19503y = j10;
    }

    public void x() {
        if (this.f19499u != null) {
            ((D) AbstractC0879a.e(this.f19498t)).g(this.f19499u);
        }
    }

    public void y(D d10) {
        AbstractC0879a.g(this.f19498t == null);
        this.f19498t = d10;
    }
}
