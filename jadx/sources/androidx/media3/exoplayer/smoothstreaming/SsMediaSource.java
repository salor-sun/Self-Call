package androidx.media3.exoplayer.smoothstreaming;

import D1.A;
import D1.F;
import E2.r;
import G1.AbstractC0879a;
import G1.Y;
import I1.B;
import I1.f;
import Q1.C1256l;
import Q1.u;
import Q1.w;
import Z1.AbstractC1591a;
import Z1.C;
import Z1.C1601k;
import Z1.C1614y;
import Z1.D;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.M;
import Z1.f0;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p046d2.e;
import p046d2.j;
import p046d2.k;
import p046d2.m;
import p046d2.n;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource extends AbstractC1591a implements m.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final b.a f25228A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC1600j f25229B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final u f25230C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final k f25231D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final long f25232E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final L.a f25233F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final o.a f25234G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final ArrayList f25235H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private f f25236I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private m f25237J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private n f25238K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private B f25239L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f25240M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private Y1.a f25241N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Handler f25242O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private A f25243P;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f25244x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Uri f25245y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f.a f25246z;

    public static final class Factory implements M {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ int f25247j = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b.a f25248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f.a f25249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private InterfaceC1600j f25250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w f25251f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k f25252g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f25253h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private o.a f25254i;

        public Factory(f.a aVar) {
            this(new androidx.media3.exoplayer.smoothstreaming.a.C0339a(aVar), aVar);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SsMediaSource f(A a10) {
            AbstractC0879a.e(a10.f2669b);
            o.a bVar = this.f25254i;
            if (bVar == null) {
                bVar = new Y1.b();
            }
            List list = a10.f2669b.f2774e;
            return new SsMediaSource(a10, null, this.f25249d, !list.isEmpty() ? new W1.b(bVar, list) : bVar, this.f25248c, this.f25250e, null, this.f25251f.a(a10), this.f25252g, this.f25253h);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f25248c.b(z10);
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory d(w wVar) {
            this.f25251f = (w) AbstractC0879a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory e(k kVar) {
            this.f25252g = (k) AbstractC0879a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f25248c.a((r.a) AbstractC0879a.e(aVar));
            return this;
        }

        public Factory(b.a aVar, f.a aVar2) {
            this.f25248c = (b.a) AbstractC0879a.e(aVar);
            this.f25249d = aVar2;
            this.f25251f = new C1256l();
            this.f25252g = new j();
            this.f25253h = 30000L;
            this.f25250e = new C1601k();
            b(true);
        }
    }

    static {
        F.a("media3.exoplayer.smoothstreaming");
    }

    private void M() {
        f0 f0Var;
        for (int i10 = 0; i10 < this.f25235H.size(); i10++) {
            ((d) this.f25235H.get(i10)).x(this.f25241N);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (Y1.a.b bVar : this.f25241N.f18799f) {
            if (bVar.f18815k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.f18815k - 1) + bVar.c(bVar.f18815k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j10 = this.f25241N.f18797d ? -9223372036854775807L : 0L;
            Y1.a aVar = this.f25241N;
            boolean z10 = aVar.f18797d;
            f0Var = new f0(j10, 0L, 0L, 0L, true, z10, z10, aVar, f());
        } else {
            Y1.a aVar2 = this.f25241N;
            if (aVar2.f18797d) {
                long j11 = aVar2.f18801h;
                if (j11 != -9223372036854775807L && j11 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j11);
                }
                long j12 = jMax2;
                long j13 = jMax - j12;
                long jU0 = j13 - Y.U0(this.f25232E);
                if (jU0 < 5000000) {
                    jU0 = Math.min(5000000L, j13 / 2);
                }
                f0Var = new f0(-9223372036854775807L, j13, j12, jU0, true, true, true, this.f25241N, f());
            } else {
                long j14 = aVar2.f18800g;
                if (j14 == -9223372036854775807L) {
                    j14 = jMax - jMax2;
                }
                long j15 = j14;
                f0Var = new f0(jMax2 + j15, j15, jMax2, 0L, true, false, false, this.f25241N, f());
            }
        }
        F(f0Var);
    }

    private void N() {
        if (this.f25241N.f18797d) {
            this.f25242O.postDelayed(new Runnable() { // from class: X1.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18439q.O();
                }
            }, Math.max(0L, (this.f25240M + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.f25237J.i()) {
            return;
        }
        o oVar = new o(this.f25236I, new I1.n.b().i(this.f25245y).b(1).a(), 4, this.f25234G);
        this.f25237J.n(oVar, this, this.f25231D.b(oVar.f34180c));
    }

    @Override // Z1.AbstractC1591a
    protected void E(B b10) {
        this.f25239L = b10;
        this.f25230C.d(Looper.myLooper(), C());
        this.f25230C.g();
        if (this.f25244x) {
            this.f25238K = new n.a();
            M();
            return;
        }
        this.f25236I = this.f25246z.a();
        m mVar = new m("SsMediaSource");
        this.f25237J = mVar;
        this.f25238K = mVar;
        this.f25242O = Y.C();
        O();
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
        this.f25241N = this.f25244x ? this.f25241N : null;
        this.f25236I = null;
        this.f25240M = 0L;
        m mVar = this.f25237J;
        if (mVar != null) {
            mVar.l();
            this.f25237J = null;
        }
        Handler handler = this.f25242O;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f25242O = null;
        }
        this.f25230C.a();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void p(o oVar, long j10, long j11, boolean z10) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f25231D.c(oVar.f34178a);
        this.f25233F.l(c1614y, oVar.f34180c);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void w(o oVar, long j10, long j11) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f25231D.c(oVar.f34178a);
        this.f25233F.o(c1614y, oVar.f34180c);
        this.f25241N = (Y1.a) oVar.e();
        this.f25240M = j10 - j11;
        M();
        N();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public m.c t(o oVar, long j10, long j11, IOException iOException, int i10) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        long jA = this.f25231D.a(new k.c(c1614y, new Z1.B(oVar.f34180c), iOException, i10));
        m.c cVarH = jA == -9223372036854775807L ? m.f34161g : m.h(false, jA);
        boolean zC = cVarH.c();
        this.f25233F.s(c1614y, oVar.f34180c, iOException, !zC);
        if (!zC) {
            this.f25231D.c(oVar.f34178a);
        }
        return cVarH;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void n(o oVar, long j10, long j11, int i10) {
        this.f25233F.u(i10 == 0 ? new C1614y(oVar.f34178a, oVar.f34179b, j10) : new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a()), oVar.f34180c, i10);
    }

    @Override // Z1.D
    public synchronized void b(A a10) {
        this.f25243P = a10;
    }

    @Override // Z1.D
    public boolean c(A a10) {
        A.h hVar = (A.h) AbstractC0879a.e(f().f2669b);
        A.h hVar2 = a10.f2669b;
        return hVar2 != null && hVar2.f2770a.equals(hVar.f2770a) && hVar2.f2774e.equals(hVar.f2774e) && Objects.equals(hVar2.f2772c, hVar.f2772c);
    }

    @Override // Z1.D
    public synchronized A f() {
        return this.f25243P;
    }

    @Override // Z1.D
    public void g(C c10) {
        ((d) c10).w();
        this.f25235H.remove(c10);
    }

    @Override // Z1.D
    public void k() {
        this.f25238K.b();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        L.a aVarZ = z(bVar);
        d dVar = new d(this.f25241N, this.f25228A, this.f25239L, this.f25229B, null, this.f25230C, x(bVar), this.f25231D, aVarZ, this.f25238K, bVar2);
        this.f25235H.add(dVar);
        return dVar;
    }

    private SsMediaSource(A a10, Y1.a aVar, f.a aVar2, o.a aVar3, b.a aVar4, InterfaceC1600j interfaceC1600j, e eVar, u uVar, k kVar, long j10) {
        AbstractC0879a.g(aVar == null || !aVar.f18797d);
        this.f25243P = a10;
        A.h hVar = (A.h) AbstractC0879a.e(a10.f2669b);
        this.f25241N = aVar;
        this.f25245y = hVar.f2770a.equals(Uri.EMPTY) ? null : Y.I(hVar.f2770a);
        this.f25246z = aVar2;
        this.f25234G = aVar3;
        this.f25228A = aVar4;
        this.f25229B = interfaceC1600j;
        this.f25230C = uVar;
        this.f25231D = kVar;
        this.f25232E = j10;
        this.f25233F = z(null);
        this.f25244x = aVar != null;
        this.f25235H = new ArrayList();
    }
}
