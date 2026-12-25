package S1;

import D1.J;
import G1.AbstractC0879a;
import G1.Y;
import I1.n;
import I1.w;
import Z1.B;
import Z1.C1614y;
import Z1.L;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p023b8.AbstractC1940x;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m, d2.m.b {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final m.a f15662F = new m.a() { // from class: S1.b
        @Override // S1.m.a
        public final m a(R1.d dVar, p046d2.k kVar, l lVar, p046d2.e eVar) {
            return new c(dVar, kVar, lVar, eVar);
        }
    };

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private i f15663A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Uri f15664B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private f f15665C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f15666D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f15667E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final R1.d f15668q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f15669r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p046d2.k f15670s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final HashMap f15671t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CopyOnWriteArrayList f15672u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final double f15673v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private L.a f15674w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p046d2.m f15675x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f15676y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private m.e f15677z;

    private class b implements m.b {
        private b() {
        }

        @Override // S1.m.b
        public void b() {
            c.this.f15672u.remove(this);
        }

        @Override // S1.m.b
        public boolean f(Uri uri, d2.k.c cVar, boolean z10) {
            C0219c c0219c;
            if (c.this.f15665C == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List list = ((i) Y.l(c.this.f15663A)).f15778e;
                int i10 = 0;
                for (int i11 = 0; i11 < list.size(); i11++) {
                    C0219c c0219c2 = (C0219c) c.this.f15671t.get(((i.b) list.get(i11)).f15791a);
                    if (c0219c2 != null && jElapsedRealtime < c0219c2.f15688x) {
                        i10++;
                    }
                }
                d2.k.b bVarD = c.this.f15670s.d(new d2.k.a(1, 0, c.this.f15663A.f15778e.size(), i10), cVar);
                if (bVarD != null && bVarD.f34152a == 2 && (c0219c = (C0219c) c.this.f15671t.get(uri)) != null) {
                    c0219c.h(bVarD.f34153b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S1.c$c, reason: collision with other inner class name */
    final class C0219c implements d2.m.b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private boolean f15679A;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Uri f15681q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p046d2.m f15682r = new p046d2.m("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final I1.f f15683s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private f f15684t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f15685u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f15686v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private long f15687w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private long f15688x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f15689y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private IOException f15690z;

        public C0219c(Uri uri) {
            this.f15681q = uri;
            this.f15683s = c.this.f15668q.a(4);
        }

        public static /* synthetic */ void a(C0219c c0219c, Uri uri) {
            c0219c.f15689y = false;
            c0219c.o(uri);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j10) {
            this.f15688x = SystemClock.elapsedRealtime() + j10;
            return this.f15681q.equals(c.this.f15664B) && !c.this.P();
        }

        private Uri i() {
            f fVar = this.f15684t;
            if (fVar != null) {
                f.h hVar = fVar.f15713v;
                if (hVar.f15771a != -9223372036854775807L || hVar.f15775e) {
                    Uri.Builder builderBuildUpon = this.f15681q.buildUpon();
                    f fVar2 = this.f15684t;
                    if (fVar2.f15713v.f15775e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar2.f15702k + ((long) fVar2.f15709r.size())));
                        f fVar3 = this.f15684t;
                        if (fVar3.f15705n != -9223372036854775807L) {
                            List list = fVar3.f15710s;
                            int size = list.size();
                            if (!list.isEmpty() && ((f.d) AbstractC1940x.d(list)).f15754C) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    f.h hVar2 = this.f15684t.f15713v;
                    if (hVar2.f15771a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", hVar2.f15772b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f15681q;
        }

        private void o(Uri uri) {
            o.a aVarA = c.this.f15669r.a(c.this.f15663A, this.f15684t);
            n nVarA = new n.b().i(uri).b(1).a();
            c.u(c.this);
            o oVar = new o(this.f15683s, nVarA, 4, aVarA);
            this.f15682r.n(oVar, this, c.this.f15670s.b(oVar.f34180c));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(final Uri uri) {
            this.f15688x = 0L;
            if (this.f15689y || this.f15682r.j() || this.f15682r.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f15687w) {
                o(uri);
            } else {
                this.f15689y = true;
                c.this.f15676y.postDelayed(new Runnable() { // from class: S1.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.C0219c.a(this.f15691q, uri);
                    }
                }, this.f15687w - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(f fVar, C1614y c1614y) {
            boolean z10;
            long j10;
            f fVar2 = this.f15684t;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f15685u = jElapsedRealtime;
            f fVarJ = c.this.J(fVar2, fVar);
            this.f15684t = fVarJ;
            IOException dVar = null;
            if (fVarJ != fVar2) {
                this.f15690z = null;
                this.f15686v = jElapsedRealtime;
                c.this.W(this.f15681q, fVarJ);
            } else if (!fVarJ.f15706o) {
                long size = fVar.f15702k + ((long) fVar.f15709r.size());
                f fVar3 = this.f15684t;
                if (size < fVar3.f15702k) {
                    dVar = new m.c(this.f15681q);
                    z10 = true;
                } else {
                    z10 = false;
                    if (jElapsedRealtime - this.f15686v > Y.B1(fVar3.f15704m) * c.this.f15673v) {
                        dVar = new m.d(this.f15681q);
                    }
                }
                if (dVar != null) {
                    this.f15690z = dVar;
                    c.this.R(this.f15681q, new d2.k.c(c1614y, new B(4), dVar, 1), z10);
                }
            }
            f fVar4 = this.f15684t;
            if (!fVar4.f15713v.f15775e) {
                j10 = fVar4 != fVar2 ? fVar4.f15704m : fVar4.f15704m / 2;
            } else if (fVar4 == fVar2) {
                long j11 = fVar4.f15705n;
                j10 = j11 != -9223372036854775807L ? j11 / 2 : fVar4.f15704m / 2;
            } else {
                j10 = 0;
            }
            this.f15687w = (jElapsedRealtime + Y.B1(j10)) - c1614y.f19493f;
            if (this.f15684t.f15706o) {
                return;
            }
            if (this.f15681q.equals(c.this.f15664B) || this.f15679A) {
                q(i());
            }
        }

        public void A(boolean z10) {
            this.f15679A = z10;
        }

        public f j() {
            return this.f15684t;
        }

        public boolean k() {
            return this.f15679A;
        }

        public boolean l() {
            int i10;
            if (this.f15684t == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, Y.B1(this.f15684t.f15712u));
            f fVar = this.f15684t;
            return fVar.f15706o || (i10 = fVar.f15695d) == 2 || i10 == 1 || this.f15685u + jMax > jElapsedRealtime;
        }

        public void m(boolean z10) {
            q(z10 ? i() : this.f15681q);
        }

        public void r() throws IOException {
            this.f15682r.b();
            IOException iOException = this.f15690z;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void p(o oVar, long j10, long j11, boolean z10) {
            C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
            c.this.f15670s.c(oVar.f34178a);
            c.this.f15674w.l(c1614y, 4);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void w(o oVar, long j10, long j11) {
            j jVar = (j) oVar.e();
            C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
            if (jVar instanceof f) {
                y((f) jVar, c1614y);
                c.this.f15674w.o(c1614y, 4);
            } else {
                this.f15690z = J.c("Loaded playlist has unexpected type.", null);
                c.this.f15674w.s(c1614y, 4, this.f15690z, true);
            }
            c.this.f15670s.c(oVar.f34178a);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public d2.m.c t(o oVar, long j10, long j11, IOException iOException, int i10) {
            d2.m.c cVarH;
            C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
            boolean z10 = iOException instanceof k.a;
            if ((oVar.f().getQueryParameter("_HLS_msn") != null) || z10) {
                int i11 = iOException instanceof w ? ((w) iOException).f7476t : Integer.MAX_VALUE;
                if (z10 || i11 == 400 || i11 == 503) {
                    this.f15687w = SystemClock.elapsedRealtime();
                    m(false);
                    ((L.a) Y.l(c.this.f15674w)).s(c1614y, oVar.f34180c, iOException, true);
                    return p046d2.m.f34160f;
                }
            }
            d2.k.c cVar = new d2.k.c(c1614y, new B(oVar.f34180c), iOException, i10);
            if (c.this.R(this.f15681q, cVar, false)) {
                long jA = c.this.f15670s.a(cVar);
                cVarH = jA != -9223372036854775807L ? p046d2.m.h(false, jA) : p046d2.m.f34161g;
            } else {
                cVarH = p046d2.m.f34160f;
            }
            boolean zC = cVarH.c();
            c.this.f15674w.s(c1614y, oVar.f34180c, iOException, !zC);
            if (!zC) {
                c.this.f15670s.c(oVar.f34178a);
            }
            return cVarH;
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public void n(o oVar, long j10, long j11, int i10) {
            c.this.f15674w.u(i10 == 0 ? new C1614y(oVar.f34178a, oVar.f34179b, j10) : new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a()), oVar.f34180c, i10);
        }

        public void z() {
            this.f15682r.l();
        }
    }

    public c(R1.d dVar, p046d2.k kVar, l lVar, p046d2.e eVar) {
        this(dVar, kVar, lVar, eVar, 3.5d);
    }

    private void H(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = (Uri) list.get(i10);
            this.f15671t.put(uri, new C0219c(uri));
        }
    }

    private static f.C0220f I(f fVar, f fVar2) {
        int i10 = (int) (fVar2.f15702k - fVar.f15702k);
        List list = fVar.f15709r;
        if (i10 < list.size()) {
            return (f.C0220f) list.get(i10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f J(f fVar, f fVar2) {
        if (fVar2.f(fVar)) {
            return fVar2.c(L(fVar, fVar2), K(fVar, fVar2));
        }
        return fVar2.f15706o ? fVar.d() : fVar;
    }

    private int K(f fVar, f fVar2) {
        f.C0220f c0220fI;
        if (fVar2.f15700i) {
            return fVar2.f15701j;
        }
        f fVar3 = this.f15665C;
        return (fVar == null || (c0220fI = I(fVar, fVar2)) == null) ? fVar3 != null ? fVar3.f15701j : 0 : (fVar.f15701j + c0220fI.f15764t) - ((f.C0220f) fVar2.f15709r.get(0)).f15764t;
    }

    private long L(f fVar, f fVar2) {
        if (fVar2.f15707p) {
            return fVar2.f15699h;
        }
        f fVar3 = this.f15665C;
        long j10 = fVar3 != null ? fVar3.f15699h : 0L;
        if (fVar != null) {
            int size = fVar.f15709r.size();
            f.C0220f c0220fI = I(fVar, fVar2);
            if (c0220fI != null) {
                return fVar.f15699h + c0220fI.f15765u;
            }
            if (size == fVar2.f15702k - fVar.f15702k) {
                return fVar.e();
            }
        }
        return j10;
    }

    private Uri M(Uri uri) {
        f.e eVar;
        f fVar = this.f15665C;
        if (fVar == null || !fVar.f15713v.f15775e || (eVar = (f.e) fVar.f15711t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(eVar.f15756b));
        int i10 = eVar.f15757c;
        if (i10 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return builderBuildUpon.build();
    }

    private boolean N(Uri uri) {
        List list = this.f15663A.f15778e;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (uri.equals(((i.b) list.get(i10)).f15791a)) {
                return true;
            }
        }
        return false;
    }

    private void O(Uri uri) {
        C0219c c0219c = (C0219c) this.f15671t.get(uri);
        f fVarJ = c0219c.j();
        if (c0219c.k()) {
            return;
        }
        c0219c.A(true);
        if (fVarJ == null || fVarJ.f15706o) {
            return;
        }
        c0219c.m(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P() {
        List list = this.f15663A.f15778e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i10 = 0; i10 < size; i10++) {
            C0219c c0219c = (C0219c) AbstractC0879a.e((C0219c) this.f15671t.get(((i.b) list.get(i10)).f15791a));
            if (jElapsedRealtime > c0219c.f15688x) {
                Uri uri = c0219c.f15681q;
                this.f15664B = uri;
                c0219c.q(M(uri));
                return true;
            }
        }
        return false;
    }

    private void Q(Uri uri) {
        if (uri.equals(this.f15664B) || !N(uri)) {
            return;
        }
        f fVar = this.f15665C;
        if (fVar == null || !fVar.f15706o) {
            this.f15664B = uri;
            C0219c c0219c = (C0219c) this.f15671t.get(uri);
            f fVar2 = c0219c.f15684t;
            if (fVar2 == null || !fVar2.f15706o) {
                c0219c.q(M(uri));
            } else {
                this.f15665C = fVar2;
                this.f15677z.a(fVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R(Uri uri, d2.k.c cVar, boolean z10) {
        Iterator it = this.f15672u.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 |= !((m.b) it.next()).f(uri, cVar, z10);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(Uri uri, f fVar) {
        if (uri.equals(this.f15664B)) {
            if (this.f15665C == null) {
                this.f15666D = !fVar.f15706o;
                this.f15667E = fVar.f15699h;
            }
            this.f15665C = fVar;
            this.f15677z.a(fVar);
        }
        Iterator it = this.f15672u.iterator();
        while (it.hasNext()) {
            ((m.b) it.next()).b();
        }
    }

    static /* synthetic */ p046d2.e u(c cVar) {
        cVar.getClass();
        return null;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void p(o oVar, long j10, long j11, boolean z10) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f15670s.c(oVar.f34178a);
        this.f15674w.l(c1614y, 4);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void w(o oVar, long j10, long j11) {
        j jVar = (j) oVar.e();
        boolean z10 = jVar instanceof f;
        i iVarE = z10 ? i.e(jVar.f15797a) : (i) jVar;
        this.f15663A = iVarE;
        this.f15664B = ((i.b) iVarE.f15778e.get(0)).f15791a;
        this.f15672u.add(new b());
        H(iVarE.f15777d);
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        C0219c c0219c = (C0219c) this.f15671t.get(this.f15664B);
        if (z10) {
            c0219c.y((f) jVar, c1614y);
        } else {
            c0219c.m(false);
        }
        this.f15670s.c(oVar.f34178a);
        this.f15674w.o(c1614y, 4);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public d2.m.c t(o oVar, long j10, long j11, IOException iOException, int i10) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        long jA = this.f15670s.a(new d2.k.c(c1614y, new B(oVar.f34180c), iOException, i10));
        boolean z10 = jA == -9223372036854775807L;
        this.f15674w.s(c1614y, oVar.f34180c, iOException, z10);
        if (z10) {
            this.f15670s.c(oVar.f34178a);
        }
        return z10 ? p046d2.m.f34161g : p046d2.m.h(false, jA);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void n(o oVar, long j10, long j11, int i10) {
        this.f15674w.u(i10 == 0 ? new C1614y(oVar.f34178a, oVar.f34179b, j10) : new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a()), oVar.f34180c, i10);
    }

    @Override // S1.m
    public void a(Uri uri) {
        C0219c c0219c = (C0219c) this.f15671t.get(uri);
        if (c0219c != null) {
            c0219c.A(false);
        }
    }

    @Override // S1.m
    public void b(Uri uri) throws IOException {
        ((C0219c) this.f15671t.get(uri)).r();
    }

    @Override // S1.m
    public void c(m.b bVar) {
        this.f15672u.remove(bVar);
    }

    @Override // S1.m
    public long d() {
        return this.f15667E;
    }

    @Override // S1.m
    public i e() {
        return this.f15663A;
    }

    @Override // S1.m
    public void f(Uri uri) {
        ((C0219c) this.f15671t.get(uri)).m(true);
    }

    @Override // S1.m
    public void g(Uri uri, L.a aVar, m.e eVar) {
        this.f15676y = Y.C();
        this.f15674w = aVar;
        this.f15677z = eVar;
        o oVar = new o(this.f15668q.a(4), new n.b().i(uri).b(1).a(), 4, this.f15669r.b());
        AbstractC0879a.g(this.f15675x == null);
        p046d2.m mVar = new p046d2.m("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f15675x = mVar;
        mVar.n(oVar, this, this.f15670s.b(oVar.f34180c));
    }

    @Override // S1.m
    public boolean h(Uri uri) {
        return ((C0219c) this.f15671t.get(uri)).l();
    }

    @Override // S1.m
    public void i(m.b bVar) {
        AbstractC0879a.e(bVar);
        this.f15672u.add(bVar);
    }

    @Override // S1.m
    public boolean j() {
        return this.f15666D;
    }

    @Override // S1.m
    public boolean k(Uri uri, long j10) {
        C0219c c0219c = (C0219c) this.f15671t.get(uri);
        if (c0219c != null) {
            return !c0219c.h(j10);
        }
        return false;
    }

    @Override // S1.m
    public void l() throws IOException {
        p046d2.m mVar = this.f15675x;
        if (mVar != null) {
            mVar.b();
        }
        Uri uri = this.f15664B;
        if (uri != null) {
            b(uri);
        }
    }

    @Override // S1.m
    public f m(Uri uri, boolean z10) {
        f fVarJ = ((C0219c) this.f15671t.get(uri)).j();
        if (fVarJ != null && z10) {
            Q(uri);
            O(uri);
        }
        return fVarJ;
    }

    @Override // S1.m
    public void stop() {
        this.f15664B = null;
        this.f15665C = null;
        this.f15663A = null;
        this.f15667E = -9223372036854775807L;
        this.f15675x.l();
        this.f15675x = null;
        Iterator it = this.f15671t.values().iterator();
        while (it.hasNext()) {
            ((C0219c) it.next()).z();
        }
        this.f15676y.removeCallbacksAndMessages(null);
        this.f15676y = null;
        this.f15671t.clear();
    }

    public c(R1.d dVar, p046d2.k kVar, l lVar, p046d2.e eVar, double d10) {
        this.f15668q = dVar;
        this.f15669r = lVar;
        this.f15670s = kVar;
        this.f15673v = d10;
        this.f15672u = new CopyOnWriteArrayList();
        this.f15671t = new HashMap();
        this.f15667E = -9223372036854775807L;
    }
}
