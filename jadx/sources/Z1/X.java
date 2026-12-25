package Z1;

import D1.C0739v;
import G1.AbstractC0879a;
import M1.K1;
import Q1.C1256l;
import android.net.Uri;
import android.os.Looper;
import java.util.Objects;
import p102h2.C2469m;

/* JADX INFO: loaded from: classes.dex */
public final class X extends AbstractC1591a implements W.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p046d2.k f19229A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final int f19230B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final int f19231C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final C0739v f19232D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p009a8.q f19233E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f19234F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f19235G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f19236H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f19237I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private I1.B f19238J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private D1.A f19239K;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final I1.f.a f19240x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Q.a f19241y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Q1.u f19242z;

    class a extends AbstractC1612w {
        a(D1.V v10) {
            super(v10);
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            super.k(i10, bVar, z10);
            bVar.f2997f = true;
            return bVar;
        }

        @Override // Z1.AbstractC1612w, D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            super.s(i10, dVar, j10);
            dVar.f3029k = true;
            return dVar;
        }
    }

    public static final class b implements M {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final I1.f.a f19244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Q.a f19245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Q1.w f19246e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p046d2.k f19247f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f19248g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p009a8.q f19249h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f19250i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private C0739v f19251j;

        public b(I1.f.a aVar) {
            this(aVar, new C2469m());
        }

        public static /* synthetic */ Q g(p102h2.u uVar, K1 k10) {
            return new C1594d(uVar);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public X f(D1.A a10) {
            AbstractC0879a.e(a10.f2669b);
            return new X(a10, this.f19244c, this.f19245d, this.f19246e.a(a10), this.f19247f, this.f19248g, this.f19250i, this.f19251j, this.f19249h, null);
        }

        b i(int i10, C0739v c0739v) {
            this.f19250i = i10;
            this.f19251j = (C0739v) AbstractC0879a.e(c0739v);
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b d(Q1.w wVar) {
            this.f19246e = (Q1.w) AbstractC0879a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b e(p046d2.k kVar) {
            this.f19247f = (p046d2.k) AbstractC0879a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(I1.f.a aVar, final p102h2.u uVar) {
            this(aVar, new Q.a() { // from class: Z1.Y
                @Override // Z1.Q.a
                public final Q a(K1 k10) {
                    return X.b.g(uVar, k10);
                }
            });
        }

        public b(I1.f.a aVar, Q.a aVar2) {
            this(aVar, aVar2, new C1256l(), new p046d2.j(), 1048576);
        }

        public b(I1.f.a aVar, Q.a aVar2, Q1.w wVar, p046d2.k kVar, int i10) {
            this.f19244c = aVar;
            this.f19245d = aVar2;
            this.f19246e = wVar;
            this.f19247f = kVar;
            this.f19248g = i10;
        }
    }

    /* synthetic */ X(D1.A a10, I1.f.a aVar, Q.a aVar2, Q1.u uVar, p046d2.k kVar, int i10, int i11, C0739v c0739v, p009a8.q qVar, a aVar3) {
        this(a10, aVar, aVar2, uVar, kVar, i10, i11, c0739v, qVar);
    }

    private D1.A.h H() {
        return (D1.A.h) AbstractC0879a.e(f().f2669b);
    }

    private void I() {
        D1.V f0Var = new f0(this.f19235G, this.f19236H, false, this.f19237I, null, f());
        if (this.f19234F) {
            f0Var = new a(f0Var);
        }
        F(f0Var);
    }

    @Override // Z1.AbstractC1591a
    protected void E(I1.B b10) {
        this.f19238J = b10;
        this.f19242z.d((Looper) AbstractC0879a.e(Looper.myLooper()), C());
        this.f19242z.g();
        I();
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
        this.f19242z.a();
    }

    @Override // Z1.D
    public synchronized void b(D1.A a10) {
        this.f19239K = a10;
    }

    @Override // Z1.D
    public boolean c(D1.A a10) {
        D1.A.h hVarH = H();
        D1.A.h hVar = a10.f2669b;
        return hVar != null && hVar.f2770a.equals(hVarH.f2770a) && hVar.f2779j == hVarH.f2779j && Objects.equals(hVar.f2775f, hVarH.f2775f);
    }

    @Override // Z1.D
    public synchronized D1.A f() {
        return this.f19239K;
    }

    @Override // Z1.D
    public void g(C c10) {
        ((W) c10).f0();
    }

    @Override // Z1.W.c
    public void i(long j10, p102h2.J j11, boolean z10) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f19235G;
        }
        boolean zJ = j11.j();
        if (!this.f19234F && this.f19235G == j10 && this.f19236H == zJ && this.f19237I == z10) {
            return;
        }
        this.f19235G = j10;
        this.f19236H = zJ;
        this.f19237I = z10;
        this.f19234F = false;
        I();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        I1.f fVarA = this.f19240x.a();
        I1.B b10 = this.f19238J;
        if (b10 != null) {
            fVarA.i(b10);
        }
        D1.A.h hVarH = H();
        Uri uri = hVarH.f2770a;
        Q qA = this.f19241y.a(C());
        Q1.u uVar = this.f19242z;
        Q1.t.a aVarX = x(bVar);
        p046d2.k kVar = this.f19229A;
        L.a aVarZ = z(bVar);
        String str = hVarH.f2775f;
        int i10 = this.f19230B;
        int i11 = this.f19231C;
        C0739v c0739v = this.f19232D;
        long jU0 = G1.Y.U0(hVarH.f2779j);
        p009a8.q qVar = this.f19233E;
        return new W(uri, fVarA, qA, uVar, aVarX, kVar, aVarZ, this, bVar2, str, i10, i11, c0739v, jU0, qVar != null ? (p060e2.a) qVar.get() : null);
    }

    private X(D1.A a10, I1.f.a aVar, Q.a aVar2, Q1.u uVar, p046d2.k kVar, int i10, int i11, C0739v c0739v, p009a8.q qVar) {
        this.f19239K = a10;
        this.f19240x = aVar;
        this.f19241y = aVar2;
        this.f19242z = uVar;
        this.f19229A = kVar;
        this.f19230B = i10;
        this.f19232D = c0739v;
        this.f19231C = i11;
        this.f19234F = true;
        this.f19235G = -9223372036854775807L;
        this.f19233E = qVar;
    }

    @Override // Z1.D
    public void k() {
    }
}
