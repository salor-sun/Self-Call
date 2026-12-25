package Z1;

import D1.C0739v;
import D1.InterfaceC0730l;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.C0890l;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.C1849q0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p102h2.C2470n;

/* JADX INFO: loaded from: classes.dex */
final class W implements C, p102h2.r, d2.m.b, d2.m.f, b0.d {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final Map f19161h0 = N();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final C0739v f19162i0 = new C0739v.b().j0("icy").y0("application/x-icy").P();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f19163A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C0739v f19164B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final long f19165C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final p046d2.m f19166D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Q f19167E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C0890l f19168F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Runnable f19169G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Runnable f19170H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Handler f19171I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private C.a f19172J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private p284u2.b f19173K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private b0[] f19174L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private e[] f19175M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f19176N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f19177O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f19178P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f19179Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private f f19180R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p102h2.J f19181S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f19182T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f19183U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f19184V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f19185W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f19186X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f19187Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private int f19188Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f19189a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f19190b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f19191c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f19192d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f19193e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f19194f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f19195g0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f19196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final I1.f f19197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Q1.u f19198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p046d2.k f19199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final L.a f19200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Q1.t.a f19201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f19202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p046d2.b f19203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final String f19204y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f19205z;

    class a extends p102h2.A {
        a(p102h2.J j10) {
            super(j10);
        }

        @Override // p102h2.A, p102h2.J
        public long m() {
            return W.this.f19182T;
        }
    }

    final class b implements d2.m.e, C1613x.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f19208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final I1.A f19209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Q f19210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p102h2.r f19211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C0890l f19212f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f19214h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f19216j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private p102h2.O f19218l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f19219m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p102h2.I f19213g = new p102h2.I();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f19215i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f19207a = C1614y.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private I1.n f19217k = i(0);

        public b(Uri uri, I1.f fVar, Q q10, p102h2.r rVar, C0890l c0890l) {
            this.f19208b = uri;
            this.f19209c = new I1.A(fVar);
            this.f19210d = q10;
            this.f19211e = rVar;
            this.f19212f = c0890l;
        }

        private I1.n i(long j10) {
            return new I1.n.b().i(this.f19208b).h(j10).f(W.this.f19204y).b(6).e(W.f19161h0).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j10, long j11) {
            this.f19213g.f36864a = j10;
            this.f19216j = j11;
            this.f19215i = true;
            this.f19219m = false;
        }

        @Override // Z1.C1613x.a
        public void a(G1.H h10) {
            long jMax = !this.f19219m ? this.f19216j : Math.max(W.this.P(true), this.f19216j);
            int iA = h10.a();
            p102h2.O o10 = (p102h2.O) AbstractC0879a.e(this.f19218l);
            o10.c(h10, iA);
            o10.a(jMax, 1, iA, 0, null);
            this.f19219m = true;
        }

        @Override // d2.m.e
        public void b() {
            int iC = 0;
            while (iC == 0 && !this.f19214h) {
                try {
                    long j10 = this.f19213g.f36864a;
                    I1.n nVarI = i(j10);
                    this.f19217k = nVarI;
                    long jG = this.f19209c.g(nVarI);
                    if (this.f19214h) {
                        if (iC != 1 && this.f19210d.e() != -1) {
                            this.f19213g.f36864a = this.f19210d.e();
                        }
                        I1.m.a(this.f19209c);
                        return;
                    }
                    if (jG != -1) {
                        jG += j10;
                        W.this.Y();
                    }
                    long j11 = jG;
                    W.this.f19173K = p284u2.b.d(this.f19209c.h());
                    InterfaceC0730l c1613x = this.f19209c;
                    if (W.this.f19173K != null && W.this.f19173K.f43433f != -1) {
                        c1613x = new C1613x(this.f19209c, W.this.f19173K.f43433f, this);
                        p102h2.O oQ = W.this.Q();
                        this.f19218l = oQ;
                        oQ.e(W.f19162i0);
                    }
                    this.f19210d.f(c1613x, this.f19208b, this.f19209c.h(), j10, j11, this.f19211e);
                    if (W.this.f19173K != null) {
                        this.f19210d.d();
                    }
                    if (this.f19215i) {
                        this.f19210d.b(j10, this.f19216j);
                        this.f19215i = false;
                    }
                    while (iC == 0 && !this.f19214h) {
                        try {
                            this.f19212f.a();
                            iC = this.f19210d.c(this.f19213g);
                            long jE = this.f19210d.e();
                            if (jE > W.this.f19205z + j10) {
                                this.f19212f.d();
                                W.this.f19171I.post(W.this.f19170H);
                                j10 = jE;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iC == 1) {
                        iC = 0;
                    } else if (this.f19210d.e() != -1) {
                        this.f19213g.f36864a = this.f19210d.e();
                    }
                    I1.m.a(this.f19209c);
                } catch (Throwable th) {
                    if (iC != 1 && this.f19210d.e() != -1) {
                        this.f19213g.f36864a = this.f19210d.e();
                    }
                    I1.m.a(this.f19209c);
                    throw th;
                }
            }
        }

        @Override // d2.m.e
        public void c() {
            this.f19214h = true;
        }
    }

    interface c {
        void i(long j10, p102h2.J j11, boolean z10);
    }

    private final class d implements c0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f19221q;

        public d(int i10) {
            this.f19221q = i10;
        }

        @Override // Z1.c0
        public void b() throws IOException {
            W.this.X(this.f19221q);
        }

        @Override // Z1.c0
        public boolean g() {
            return W.this.S(this.f19221q);
        }

        @Override // Z1.c0
        public int r(long j10) {
            return W.this.i0(this.f19221q, j10);
        }

        @Override // Z1.c0
        public int s(L1.F f10, K1.f fVar, int i10) {
            return W.this.e0(this.f19221q, f10, fVar, i10);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19224b;

        public e(int i10, boolean z10) {
            this.f19223a = i10;
            this.f19224b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f19223a == eVar.f19223a && this.f19224b == eVar.f19224b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f19223a * 31) + (this.f19224b ? 1 : 0);
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n0 f19225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f19226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f19227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f19228d;

        public f(n0 n0Var, boolean[] zArr) {
            this.f19225a = n0Var;
            this.f19226b = zArr;
            int i10 = n0Var.f19435a;
            this.f19227c = new boolean[i10];
            this.f19228d = new boolean[i10];
        }
    }

    public W(Uri uri, I1.f fVar, Q q10, Q1.u uVar, Q1.t.a aVar, p046d2.k kVar, L.a aVar2, c cVar, p046d2.b bVar, String str, int i10, int i11, C0739v c0739v, long j10, p060e2.a aVar3) {
        this.f19196q = uri;
        this.f19197r = fVar;
        this.f19198s = uVar;
        this.f19201v = aVar;
        this.f19199t = kVar;
        this.f19200u = aVar2;
        this.f19202w = cVar;
        this.f19203x = bVar;
        this.f19204y = str;
        this.f19205z = i10;
        this.f19163A = i11;
        this.f19164B = c0739v;
        this.f19166D = aVar3 != null ? new p046d2.m(aVar3) : new p046d2.m("ProgressiveMediaPeriod");
        this.f19167E = q10;
        this.f19165C = j10;
        this.f19168F = new C0890l();
        this.f19169G = new Runnable() { // from class: Z1.T
            @Override // java.lang.Runnable
            public final void run() {
                this.f19157q.T();
            }
        };
        this.f19170H = new Runnable() { // from class: Z1.U
            @Override // java.lang.Runnable
            public final void run() {
                W.y(this.f19158q);
            }
        };
        this.f19171I = G1.Y.C();
        this.f19175M = new e[0];
        this.f19174L = new b0[0];
        this.f19191c0 = -9223372036854775807L;
        this.f19184V = 1;
    }

    private void L() {
        AbstractC0879a.g(this.f19177O);
        AbstractC0879a.e(this.f19180R);
        AbstractC0879a.e(this.f19181S);
    }

    private boolean M(b bVar, int i10) {
        p102h2.J j10;
        if (this.f19189a0 || !((j10 = this.f19181S) == null || j10.m() == -9223372036854775807L)) {
            this.f19193e0 = i10;
            return true;
        }
        if (this.f19177O && !k0()) {
            this.f19192d0 = true;
            return false;
        }
        this.f19186X = this.f19177O;
        this.f19190b0 = 0L;
        this.f19193e0 = 0;
        for (b0 b0Var : this.f19174L) {
            b0Var.X();
        }
        bVar.j(0L, 0L);
        return true;
    }

    private static Map N() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int O() {
        int iJ = 0;
        for (b0 b0Var : this.f19174L) {
            iJ += b0Var.J();
        }
        return iJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long P(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f19174L.length; i10++) {
            if (z10 || ((f) AbstractC0879a.e(this.f19180R)).f19227c[i10]) {
                jMax = Math.max(jMax, this.f19174L[i10].C());
            }
        }
        return jMax;
    }

    private boolean R() {
        return this.f19191c0 != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (this.f19195g0 || this.f19177O || !this.f19176N || this.f19181S == null) {
            return;
        }
        for (b0 b0Var : this.f19174L) {
            if (b0Var.I() == null) {
                return;
            }
        }
        this.f19168F.d();
        int length = this.f19174L.length;
        D1.X[] xArr = new D1.X[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            C0739v c0739vP = (C0739v) AbstractC0879a.e(this.f19174L[i10].I());
            String str = c0739vP.f3357o;
            boolean zO = D1.I.o(str);
            boolean z10 = zO || D1.I.t(str);
            zArr[i10] = z10;
            this.f19178P = z10 | this.f19178P;
            this.f19179Q = this.f19165C != -9223372036854775807L && length == 1 && D1.I.q(str);
            p284u2.b bVar = this.f19173K;
            if (bVar != null) {
                if (zO || this.f19175M[i10].f19224b) {
                    D1.H h10 = c0739vP.f3354l;
                    c0739vP = c0739vP.b().r0(h10 == null ? new D1.H(bVar) : h10.a(bVar)).P();
                }
                if (zO && c0739vP.f3350h == -1 && c0739vP.f3351i == -1 && bVar.f43428a != -1) {
                    c0739vP = c0739vP.b().S(bVar.f43428a).P();
                }
            }
            C0739v c0739vC = c0739vP.c(this.f19198s.b(c0739vP));
            xArr[i10] = new D1.X(Integer.toString(i10), c0739vC);
            this.f19187Y = c0739vC.f3363u | this.f19187Y;
        }
        this.f19180R = new f(new n0(xArr), zArr);
        if (this.f19179Q && this.f19182T == -9223372036854775807L) {
            this.f19182T = this.f19165C;
            this.f19181S = new a(this.f19181S);
        }
        this.f19202w.i(this.f19182T, this.f19181S, this.f19183U);
        this.f19177O = true;
        ((C.a) AbstractC0879a.e(this.f19172J)).n(this);
    }

    private void U(int i10) {
        L();
        f fVar = this.f19180R;
        boolean[] zArr = fVar.f19228d;
        if (zArr[i10]) {
            return;
        }
        C0739v c0739vC = fVar.f19225a.b(i10).c(0);
        this.f19200u.j(D1.I.k(c0739vC.f3357o), c0739vC, 0, null, this.f19190b0);
        zArr[i10] = true;
    }

    private void V(int i10) {
        L();
        if (this.f19192d0) {
            if (!this.f19178P || this.f19180R.f19226b[i10]) {
                if (this.f19174L[i10].N(false)) {
                    return;
                }
                this.f19191c0 = 0L;
                this.f19192d0 = false;
                this.f19186X = true;
                this.f19190b0 = 0L;
                this.f19193e0 = 0;
                for (b0 b0Var : this.f19174L) {
                    b0Var.X();
                }
                ((C.a) AbstractC0879a.e(this.f19172J)).g(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        this.f19171I.post(new Runnable() { // from class: Z1.S
            @Override // java.lang.Runnable
            public final void run() {
                this.f19156q.f19189a0 = true;
            }
        });
    }

    private p102h2.O d0(e eVar) {
        int length = this.f19174L.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (eVar.equals(this.f19175M[i10])) {
                return this.f19174L[i10];
            }
        }
        if (this.f19176N) {
            AbstractC0899v.i("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f19223a + ") after finishing tracks.");
            return new C2470n();
        }
        b0 b0VarL = b0.l(this.f19203x, this.f19198s, this.f19201v);
        b0VarL.f0(this);
        int i11 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f19175M, i11);
        eVarArr[length] = eVar;
        this.f19175M = (e[]) G1.Y.m(eVarArr);
        b0[] b0VarArr = (b0[]) Arrays.copyOf(this.f19174L, i11);
        b0VarArr[length] = b0VarL;
        this.f19174L = (b0[]) G1.Y.m(b0VarArr);
        return b0VarL;
    }

    private boolean g0(boolean[] zArr, long j10, boolean z10) {
        int length = this.f19174L.length;
        for (int i10 = 0; i10 < length; i10++) {
            b0 b0Var = this.f19174L[i10];
            if (b0Var.F() != 0 || !z10) {
                if (!(this.f19179Q ? b0Var.a0(b0Var.A()) : b0Var.b0(j10, this.f19194f0)) && (zArr[i10] || !this.f19178P)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(p102h2.J j10) {
        this.f19181S = this.f19173K == null ? j10 : new h2.J.b(-9223372036854775807L);
        this.f19182T = j10.m();
        boolean z10 = !this.f19189a0 && j10.m() == -9223372036854775807L;
        this.f19183U = z10;
        this.f19184V = z10 ? 7 : 1;
        if (this.f19177O) {
            this.f19202w.i(this.f19182T, j10, z10);
        } else {
            T();
        }
    }

    private void j0() {
        b bVar = new b(this.f19196q, this.f19197r, this.f19167E, this, this.f19168F);
        if (this.f19177O) {
            AbstractC0879a.g(R());
            long j10 = this.f19182T;
            if (j10 != -9223372036854775807L && this.f19191c0 > j10) {
                this.f19194f0 = true;
                this.f19191c0 = -9223372036854775807L;
                return;
            }
            bVar.j(((p102h2.J) AbstractC0879a.e(this.f19181S)).f(this.f19191c0).f36865a.f36871b, this.f19191c0);
            for (b0 b0Var : this.f19174L) {
                b0Var.d0(this.f19191c0);
            }
            this.f19191c0 = -9223372036854775807L;
        }
        this.f19193e0 = O();
        this.f19166D.n(bVar, this, this.f19199t.b(this.f19184V));
    }

    private boolean k0() {
        return this.f19186X || R();
    }

    public static /* synthetic */ void y(W w10) {
        if (w10.f19195g0) {
            return;
        }
        ((C.a) AbstractC0879a.e(w10.f19172J)).g(w10);
    }

    p102h2.O Q() {
        return d0(new e(0, true));
    }

    boolean S(int i10) {
        return !k0() && this.f19174L[i10].N(this.f19194f0);
    }

    void W() throws IOException {
        this.f19166D.k(this.f19199t.b(this.f19184V));
    }

    void X(int i10) throws IOException {
        this.f19174L[i10].P();
        W();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void p(b bVar, long j10, long j11, boolean z10) {
        I1.A a10 = bVar.f19209c;
        C1614y c1614y = new C1614y(bVar.f19207a, bVar.f19217k, a10.q(), a10.r(), j10, j11, a10.p());
        this.f19199t.c(bVar.f19207a);
        this.f19200u.m(c1614y, 1, -1, null, 0, null, bVar.f19216j, this.f19182T);
        if (z10) {
            return;
        }
        for (b0 b0Var : this.f19174L) {
            b0Var.X();
        }
        if (this.f19188Z > 0) {
            ((C.a) AbstractC0879a.e(this.f19172J)).g(this);
        }
    }

    @Override // Z1.C, Z1.d0
    public boolean a(C1849q0 c1849q0) {
        if (this.f19194f0 || this.f19166D.i() || this.f19192d0) {
            return false;
        }
        if ((this.f19177O || this.f19164B != null) && this.f19188Z == 0) {
            return false;
        }
        boolean zF = this.f19168F.f();
        if (this.f19166D.j()) {
            return zF;
        }
        j0();
        return true;
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void w(b bVar, long j10, long j11) {
        if (this.f19182T == -9223372036854775807L && this.f19181S != null) {
            long jP = P(true);
            long j12 = jP == Long.MIN_VALUE ? 0L : jP + 10000;
            this.f19182T = j12;
            this.f19202w.i(j12, this.f19181S, this.f19183U);
        }
        I1.A a10 = bVar.f19209c;
        C1614y c1614y = new C1614y(bVar.f19207a, bVar.f19217k, a10.q(), a10.r(), j10, j11, a10.p());
        this.f19199t.c(bVar.f19207a);
        this.f19200u.p(c1614y, 1, -1, null, 0, null, bVar.f19216j, this.f19182T);
        this.f19194f0 = true;
        ((C.a) AbstractC0879a.e(this.f19172J)).g(this);
    }

    @Override // Z1.b0.d
    public void b(C0739v c0739v) {
        this.f19171I.post(this.f19169G);
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public d2.m.c t(b bVar, long j10, long j11, IOException iOException, int i10) {
        b bVar2;
        d2.m.c cVarH;
        I1.A a10 = bVar.f19209c;
        C1614y c1614y = new C1614y(bVar.f19207a, bVar.f19217k, a10.q(), a10.r(), j10, j11, a10.p());
        long jA = this.f19199t.a(new d2.k.c(c1614y, new B(1, -1, null, 0, null, G1.Y.B1(bVar.f19216j), G1.Y.B1(this.f19182T)), iOException, i10));
        if (jA == -9223372036854775807L) {
            cVarH = p046d2.m.f34161g;
            bVar2 = bVar;
        } else {
            int iO = O();
            bVar2 = bVar;
            cVarH = M(bVar2, iO) ? p046d2.m.h(iO > this.f19193e0, jA) : p046d2.m.f34160f;
        }
        boolean zC = cVarH.c();
        this.f19200u.r(c1614y, 1, -1, null, 0, null, bVar2.f19216j, this.f19182T, iOException, !zC);
        if (!zC) {
            this.f19199t.c(bVar2.f19207a);
        }
        return cVarH;
    }

    @Override // Z1.C, Z1.d0
    public long c() {
        return h();
    }

    @Override // d2.m.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void n(b bVar, long j10, long j11, int i10) {
        I1.A a10 = bVar.f19209c;
        this.f19200u.v(i10 == 0 ? new C1614y(bVar.f19207a, bVar.f19217k, j10) : new C1614y(bVar.f19207a, bVar.f19217k, a10.q(), a10.r(), j10, j11, a10.p()), 1, -1, null, 0, null, bVar.f19216j, this.f19182T, i10);
    }

    @Override // Z1.C, Z1.d0
    public boolean d() {
        return this.f19166D.j() && this.f19168F.e();
    }

    @Override // Z1.C
    public long e(long j10, L1.M m10) {
        L();
        if (!this.f19181S.j()) {
            return 0L;
        }
        h2.J.a aVarF = this.f19181S.f(j10);
        return m10.a(j10, aVarF.f36865a.f36870a, aVarF.f36866b.f36870a);
    }

    int e0(int i10, L1.F f10, K1.f fVar, int i11) {
        if (k0()) {
            return -3;
        }
        U(i10);
        int iU = this.f19174L[i10].U(f10, fVar, i11, this.f19194f0);
        if (iU == -3) {
            V(i10);
        }
        return iU;
    }

    @Override // p102h2.r
    public p102h2.O f(int i10, int i11) {
        return d0(new e(i10, false));
    }

    public void f0() {
        if (this.f19177O) {
            for (b0 b0Var : this.f19174L) {
                b0Var.T();
            }
        }
        this.f19166D.m(this);
        this.f19171I.removeCallbacksAndMessages(null);
        this.f19172J = null;
        this.f19195g0 = true;
    }

    @Override // p102h2.r
    public void g(final p102h2.J j10) {
        this.f19171I.post(new Runnable() { // from class: Z1.V
            @Override // java.lang.Runnable
            public final void run() {
                this.f19159q.h0(j10);
            }
        });
    }

    @Override // Z1.C, Z1.d0
    public long h() {
        long jP;
        L();
        if (this.f19194f0 || this.f19188Z == 0) {
            return Long.MIN_VALUE;
        }
        if (R()) {
            return this.f19191c0;
        }
        if (this.f19178P) {
            int length = this.f19174L.length;
            jP = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                f fVar = this.f19180R;
                if (fVar.f19226b[i10] && fVar.f19227c[i10] && !this.f19174L[i10].M()) {
                    jP = Math.min(jP, this.f19174L[i10].C());
                }
            }
        } else {
            jP = Long.MAX_VALUE;
        }
        if (jP == Long.MAX_VALUE) {
            jP = P(false);
        }
        return jP == Long.MIN_VALUE ? this.f19190b0 : jP;
    }

    int i0(int i10, long j10) throws Throwable {
        if (k0()) {
            return 0;
        }
        U(i10);
        b0 b0Var = this.f19174L[i10];
        int iH = b0Var.H(j10, this.f19194f0);
        b0Var.g0(iH);
        if (iH == 0) {
            V(i10);
        }
        return iH;
    }

    @Override // Z1.C
    public long j(p031c2.A[] aArr, boolean[] zArr, c0[] c0VarArr, boolean[] zArr2, long j10) {
        p031c2.A a10;
        L();
        f fVar = this.f19180R;
        n0 n0Var = fVar.f19225a;
        boolean[] zArr3 = fVar.f19227c;
        int i10 = this.f19188Z;
        int i11 = 0;
        for (int i12 = 0; i12 < aArr.length; i12++) {
            c0 c0Var = c0VarArr[i12];
            if (c0Var != null && (aArr[i12] == null || !zArr[i12])) {
                int i13 = ((d) c0Var).f19221q;
                AbstractC0879a.g(zArr3[i13]);
                this.f19188Z--;
                zArr3[i13] = false;
                c0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.f19185W ? j10 == 0 || this.f19179Q : i10 != 0;
        for (int i14 = 0; i14 < aArr.length; i14++) {
            if (c0VarArr[i14] == null && (a10 = aArr[i14]) != null) {
                AbstractC0879a.g(a10.length() == 1);
                AbstractC0879a.g(a10.f(0) == 0);
                int iD = n0Var.d(a10.l());
                AbstractC0879a.g(!zArr3[iD]);
                this.f19188Z++;
                zArr3[iD] = true;
                this.f19187Y = a10.p().f3363u | this.f19187Y;
                c0VarArr[i14] = new d(iD);
                zArr2[i14] = true;
                if (!z10) {
                    b0 b0Var = this.f19174L[iD];
                    z10 = (b0Var.F() == 0 || b0Var.b0(j10, true)) ? false : true;
                }
            }
        }
        if (this.f19188Z == 0) {
            this.f19192d0 = false;
            this.f19186X = false;
            this.f19187Y = false;
            if (this.f19166D.j()) {
                b0[] b0VarArr = this.f19174L;
                int length = b0VarArr.length;
                while (i11 < length) {
                    b0VarArr[i11].s();
                    i11++;
                }
                this.f19166D.f();
            } else {
                this.f19194f0 = false;
                b0[] b0VarArr2 = this.f19174L;
                int length2 = b0VarArr2.length;
                while (i11 < length2) {
                    b0VarArr2[i11].X();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = k(j10);
            while (i11 < c0VarArr.length) {
                if (c0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f19185W = true;
        return j10;
    }

    @Override // Z1.C
    public long k(long j10) {
        L();
        boolean[] zArr = this.f19180R.f19226b;
        if (!this.f19181S.j()) {
            j10 = 0;
        }
        int i10 = 0;
        this.f19186X = false;
        boolean z10 = this.f19190b0 == j10;
        this.f19190b0 = j10;
        if (R()) {
            this.f19191c0 = j10;
            return j10;
        }
        if (this.f19184V == 7 || ((!this.f19194f0 && !this.f19166D.j()) || !g0(zArr, j10, z10))) {
            this.f19192d0 = false;
            this.f19191c0 = j10;
            this.f19194f0 = false;
            this.f19187Y = false;
            if (this.f19166D.j()) {
                b0[] b0VarArr = this.f19174L;
                int length = b0VarArr.length;
                while (i10 < length) {
                    b0VarArr[i10].s();
                    i10++;
                }
                this.f19166D.f();
                return j10;
            }
            this.f19166D.g();
            b0[] b0VarArr2 = this.f19174L;
            int length2 = b0VarArr2.length;
            while (i10 < length2) {
                b0VarArr2[i10].X();
                i10++;
            }
        }
        return j10;
    }

    @Override // Z1.C
    public long l() {
        if (this.f19187Y) {
            this.f19187Y = false;
            return this.f19190b0;
        }
        if (!this.f19186X) {
            return -9223372036854775807L;
        }
        if (!this.f19194f0 && O() <= this.f19193e0) {
            return -9223372036854775807L;
        }
        this.f19186X = false;
        return this.f19190b0;
    }

    @Override // Z1.C
    public void m(C.a aVar, long j10) {
        this.f19172J = aVar;
        if (this.f19164B == null) {
            this.f19168F.f();
            j0();
        } else {
            f(this.f19163A, 3).e(this.f19164B);
            h0(new p102h2.E(new long[]{0}, new long[]{0}, -9223372036854775807L));
            r();
            this.f19191c0 = j10;
        }
    }

    @Override // d2.m.f
    public void o() {
        for (b0 b0Var : this.f19174L) {
            b0Var.V();
        }
        this.f19167E.a();
    }

    @Override // Z1.C
    public void q() throws IOException {
        W();
        if (this.f19194f0 && !this.f19177O) {
            throw D1.J.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // p102h2.r
    public void r() {
        this.f19176N = true;
        this.f19171I.post(this.f19169G);
    }

    @Override // Z1.C
    public n0 u() {
        L();
        return this.f19180R.f19225a;
    }

    @Override // Z1.C
    public void v(long j10, boolean z10) {
        if (this.f19179Q) {
            return;
        }
        L();
        if (R()) {
            return;
        }
        boolean[] zArr = this.f19180R.f19227c;
        int length = this.f19174L.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f19174L[i10].r(j10, z10, zArr[i10]);
        }
    }

    @Override // Z1.C, Z1.d0
    public void i(long j10) {
    }
}
