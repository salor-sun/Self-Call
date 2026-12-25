package androidx.media3.exoplayer.hls;

import D1.A;
import D1.F;
import E2.r;
import G1.AbstractC0879a;
import G1.Y;
import I1.B;
import Q1.C1256l;
import Q1.u;
import Q1.w;
import S1.m;
import Z1.AbstractC1591a;
import Z1.C;
import Z1.C1601k;
import Z1.D;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.M;
import Z1.f0;
import android.os.Looper;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC1591a implements m.e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final u f24795A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final p046d2.k f24796B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f24797C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int f24798D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f24799E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final m f24800F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final long f24801G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final long f24802H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private A.g f24803I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private B f24804J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private A f24805K;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final R1.e f24806x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final R1.d f24807y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final InterfaceC1600j f24808z;

    public static final class Factory implements M {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final /* synthetic */ int f24809r = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final R1.d f24810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private R1.e f24811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r.a f24812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f24813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f24814g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private S1.l f24815h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private m.a f24816i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private InterfaceC1600j f24817j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private w f24818k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private p046d2.k f24819l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f24820m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f24821n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f24822o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f24823p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f24824q;

        public Factory(I1.f.a aVar) {
            this(new R1.b(aVar));
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource f(A a10) {
            AbstractC0879a.e(a10.f2669b);
            if (this.f24811d == null) {
                this.f24811d = new R1.c();
            }
            r.a aVar = this.f24812e;
            if (aVar != null) {
                this.f24811d.a(aVar);
            }
            this.f24811d.b(this.f24813f);
            this.f24811d.c(this.f24814g);
            R1.e eVar = this.f24811d;
            S1.l eVar2 = this.f24815h;
            List list = a10.f2669b.f2774e;
            if (!list.isEmpty()) {
                eVar2 = new S1.e(eVar2, list);
            }
            R1.d dVar = this.f24810c;
            InterfaceC1600j interfaceC1600j = this.f24817j;
            u uVarA = this.f24818k.a(a10);
            p046d2.k kVar = this.f24819l;
            return new HlsMediaSource(a10, dVar, eVar, interfaceC1600j, null, uVarA, kVar, this.f24816i.a(this.f24810c, kVar, eVar2, null), this.f24823p, this.f24820m, this.f24821n, this.f24822o, this.f24824q);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f24813f = z10;
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory c(int i10) {
            this.f24814g = i10;
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory d(w wVar) {
            this.f24818k = (w) AbstractC0879a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory e(p046d2.k kVar) {
            this.f24819l = (p046d2.k) AbstractC0879a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f24812e = aVar;
            return this;
        }

        public Factory(R1.d dVar) {
            this.f24810c = (R1.d) AbstractC0879a.e(dVar);
            this.f24818k = new C1256l();
            this.f24815h = new S1.a();
            this.f24816i = S1.c.f15662F;
            this.f24819l = new p046d2.j();
            this.f24817j = new C1601k();
            this.f24821n = 1;
            this.f24823p = -9223372036854775807L;
            this.f24820m = true;
            b(true);
        }
    }

    static {
        F.a("media3.exoplayer.hls");
    }

    private f0 H(S1.f fVar, long j10, long j11, d dVar) {
        long jD = fVar.f15699h - this.f24800F.d();
        long j12 = fVar.f15706o ? jD + fVar.f15712u : -9223372036854775807L;
        long jL = L(fVar);
        long j13 = this.f24803I.f2752a;
        O(fVar, Y.s(j13 != -9223372036854775807L ? Y.U0(j13) : N(fVar, jL), jL, fVar.f15712u + jL));
        return new f0(j10, j11, -9223372036854775807L, j12, fVar.f15712u, jD, M(fVar, jL), true, !fVar.f15706o, fVar.f15695d == 2 && fVar.f15697f, dVar, f(), this.f24803I);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    private f0 I(S1.f fVar, long j10, long j11, d dVar) {
        long j12;
        if (fVar.f15696e == -9223372036854775807L || fVar.f15709r.isEmpty()) {
            j12 = 0;
        } else if (fVar.f15698g) {
            j12 = fVar.f15696e;
        } else {
            long j13 = fVar.f15696e;
            if (j13 == fVar.f15712u) {
                j12 = fVar.f15696e;
            } else {
                j12 = K(fVar.f15709r, j13).f15765u;
            }
        }
        long j14 = j12;
        long j15 = fVar.f15712u;
        return new f0(j10, j11, -9223372036854775807L, j15, j15, 0L, j14, true, false, true, dVar, f(), null);
    }

    private static S1.f.d J(List list, long j10) {
        S1.f.d dVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            S1.f.d dVar2 = (S1.f.d) list.get(i10);
            long j11 = dVar2.f15765u;
            if (j11 > j10 || !dVar2.f15753B) {
                if (j11 > j10) {
                    break;
                }
            } else {
                dVar = dVar2;
            }
        }
        return dVar;
    }

    private static S1.f.C0220f K(List list, long j10) {
        return (S1.f.C0220f) list.get(Y.i(list, Long.valueOf(j10), true, true));
    }

    private long L(S1.f fVar) {
        if (fVar.f15707p) {
            return Y.U0(Y.l0(this.f24801G)) - fVar.e();
        }
        return 0L;
    }

    private long M(S1.f fVar, long j10) {
        long jU0 = fVar.f15696e;
        if (jU0 == -9223372036854775807L) {
            jU0 = (fVar.f15712u + j10) - Y.U0(this.f24803I.f2752a);
        }
        if (fVar.f15698g) {
            return jU0;
        }
        S1.f.d dVarJ = J(fVar.f15710s, jU0);
        if (dVarJ != null) {
            return dVarJ.f15765u;
        }
        if (fVar.f15709r.isEmpty()) {
            return 0L;
        }
        S1.f.C0220f c0220fK = K(fVar.f15709r, jU0);
        S1.f.d dVarJ2 = J(c0220fK.f15759C, jU0);
        return dVarJ2 != null ? dVarJ2.f15765u : c0220fK.f15765u;
    }

    private static long N(S1.f fVar, long j10) {
        long j11;
        S1.f.h hVar = fVar.f15713v;
        long j12 = fVar.f15696e;
        if (j12 != -9223372036854775807L) {
            j11 = fVar.f15712u - j12;
        } else {
            long j13 = hVar.f15774d;
            if (j13 == -9223372036854775807L || fVar.f15705n == -9223372036854775807L) {
                long j14 = hVar.f15773c;
                j11 = j14 != -9223372036854775807L ? j14 : fVar.f15704m * 3;
            } else {
                j11 = j13;
            }
        }
        return j11 + j10;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    private void O(S1.f fVar, long j10) {
        boolean z10;
        A.g gVar = f().f2671d;
        if (gVar.f2755d == -3.4028235E38f && gVar.f2756e == -3.4028235E38f) {
            S1.f.h hVar = fVar.f15713v;
            if (hVar.f15773c == -9223372036854775807L && hVar.f15774d == -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f24803I = new A.g.a().k(Y.B1(j10)).j(z10 ? 1.0f : this.f24803I.f2755d).h(z10 ? 1.0f : this.f24803I.f2756e).f();
    }

    @Override // Z1.AbstractC1591a
    protected void E(B b10) {
        this.f24804J = b10;
        this.f24795A.d((Looper) AbstractC0879a.e(Looper.myLooper()), C());
        this.f24795A.g();
        this.f24800F.g(((A.h) AbstractC0879a.e(f().f2669b)).f2770a, z(null), this);
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
        this.f24800F.stop();
        this.f24795A.a();
    }

    @Override // S1.m.e
    public void a(S1.f fVar) {
        long jB1 = fVar.f15707p ? Y.B1(fVar.f15699h) : -9223372036854775807L;
        int i10 = fVar.f15695d;
        long j10 = (i10 == 2 || i10 == 1) ? jB1 : -9223372036854775807L;
        d dVar = new d((S1.i) AbstractC0879a.e(this.f24800F.e()), fVar);
        F(this.f24800F.j() ? H(fVar, j10, jB1, dVar) : I(fVar, j10, jB1, dVar));
    }

    @Override // Z1.D
    public synchronized void b(A a10) {
        this.f24805K = a10;
    }

    @Override // Z1.D
    public boolean c(A a10) {
        A aF = f();
        A.h hVar = (A.h) AbstractC0879a.e(aF.f2669b);
        A.h hVar2 = a10.f2669b;
        return hVar2 != null && hVar2.f2770a.equals(hVar.f2770a) && hVar2.f2774e.equals(hVar.f2774e) && Objects.equals(hVar2.f2772c, hVar.f2772c) && aF.f2671d.equals(a10.f2671d);
    }

    @Override // Z1.D
    public synchronized A f() {
        return this.f24805K;
    }

    @Override // Z1.D
    public void g(C c10) {
        ((g) c10).D();
    }

    @Override // Z1.D
    public void k() {
        this.f24800F.l();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        L.a aVarZ = z(bVar);
        return new g(this.f24806x, this.f24800F, this.f24807y, this.f24804J, null, this.f24795A, x(bVar), this.f24796B, aVarZ, bVar2, this.f24808z, this.f24797C, this.f24798D, this.f24799E, C(), this.f24802H);
    }

    private HlsMediaSource(A a10, R1.d dVar, R1.e eVar, InterfaceC1600j interfaceC1600j, p046d2.e eVar2, u uVar, p046d2.k kVar, m mVar, long j10, boolean z10, int i10, boolean z11, long j11) {
        this.f24805K = a10;
        this.f24803I = a10.f2671d;
        this.f24807y = dVar;
        this.f24806x = eVar;
        this.f24808z = interfaceC1600j;
        this.f24795A = uVar;
        this.f24796B = kVar;
        this.f24800F = mVar;
        this.f24801G = j10;
        this.f24797C = z10;
        this.f24798D = i10;
        this.f24799E = z11;
        this.f24802H = j11;
    }
}
