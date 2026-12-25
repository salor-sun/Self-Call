package androidx.compose.ui.platform;

import android.os.Build;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p044d0.AbstractC2330b;
import p044d0.AbstractC2333e;
import p044d0.C2331c;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements p198o0.m0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f22241D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p001a0.k0 f22243F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f22244G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f22245H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f22247J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f22248K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f22249L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private C2331c f22251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p001a0.f0 f22252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AndroidComposeView f22253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Function2 f22254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p012ab.a f22255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f22256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f22257w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float[] f22259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22260z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f22258x = p001a0.i0.c(null, 1, null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private K0.d f22238A = K0.f.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private K0.t f22239B = K0.t.Ltr;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p029c0.a f22240C = new p029c0.a();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f22242E = androidx.compose.ui.graphics.i.f21920a.a();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f22246I = true;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Function1 f22250M = new a();

    static final class a extends p026bb.p implements Function1 {
        a() {
            super(1);
        }

        public final void a(p029c0.f fVar) {
            E0 e10 = E0.this;
            p001a0.S sF = fVar.T0().F();
            Function2 function2 = e10.f22254t;
            if (function2 != null) {
                function2.w(sF, fVar.T0().H());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((p029c0.f) obj);
            return Ma.D.f10906a;
        }
    }

    public E0(C2331c c2331c, p001a0.f0 f0Var, AndroidComposeView androidComposeView, Function2 function2, p012ab.a aVar) {
        this.f22251q = c2331c;
        this.f22252r = f0Var;
        this.f22253s = androidComposeView;
        this.f22254t = function2;
        this.f22255u = aVar;
        long j10 = Integer.MAX_VALUE;
        this.f22256v = K0.r.c((j10 & 4294967295L) | (j10 << 32));
    }

    private final float[] m() {
        float[] fArrC = this.f22259y;
        if (fArrC == null) {
            fArrC = p001a0.i0.c(null, 1, null);
            this.f22259y = fArrC;
        }
        if (!this.f22245H) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.f22245H = false;
        float[] fArrN = n();
        if (this.f22246I) {
            return fArrN;
        }
        if (L0.a(fArrN, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] n() {
        s();
        return this.f22258x;
    }

    private final void o(boolean z10) {
        if (z10 != this.f22260z) {
            this.f22260z = z10;
            this.f22253s.C0(this, z10);
        }
    }

    private final void r() {
        if (Build.VERSION.SDK_INT >= 26) {
            p1.f22497a.a(this.f22253s);
        } else {
            this.f22253s.invalidate();
        }
    }

    private final void s() {
        if (this.f22244G) {
            C2331c c2331c = this.f22251q;
            long jA = (c2331c.p() & 9223372034707292159L) == 9205357640488583168L ? Z.l.a(K0.s.c(this.f22256v)) : c2331c.p();
            p001a0.i0.i(this.f22258x, Float.intBitsToFloat((int) (jA >> 32)), Float.intBitsToFloat((int) (jA & 4294967295L)), c2331c.x(), c2331c.y(), 1.0f, c2331c.q(), c2331c.r(), c2331c.s(), c2331c.t(), c2331c.u(), 1.0f);
            this.f22244G = false;
            this.f22246I = p001a0.j0.a(this.f22258x);
        }
    }

    private final void t() {
        p012ab.a aVar;
        p001a0.k0 k0Var = this.f22243F;
        if (k0Var == null) {
            return;
        }
        AbstractC2333e.b(this.f22251q, k0Var);
        if (!(k0Var instanceof a0.k0.a) || Build.VERSION.SDK_INT >= 33 || (aVar = this.f22255u) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // p198o0.m0
    public float[] a() {
        return n();
    }

    @Override // p198o0.m0
    public void b(Z.c cVar, boolean z10) {
        float[] fArrM = z10 ? m() : n();
        if (this.f22246I) {
            return;
        }
        if (fArrM == null) {
            cVar.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            p001a0.i0.g(fArrM, cVar);
        }
    }

    @Override // p198o0.m0
    public long c(long j10, boolean z10) {
        float[] fArrN;
        if (z10) {
            fArrN = m();
            if (fArrN == null) {
                return Z.e.f19049b.a();
            }
        } else {
            fArrN = n();
        }
        return this.f22246I ? j10 : p001a0.i0.f(fArrN, j10);
    }

    @Override // p198o0.m0
    public void d(long j10) {
        if (K0.r.e(j10, this.f22256v)) {
            return;
        }
        if (this.f22253s.w0()) {
            this.f22253s.w(T.g.f16477a.a());
        }
        this.f22256v = j10;
        invalidate();
    }

    @Override // p198o0.m0
    public void destroy() {
        p(0.0f);
        q(false);
        this.f22254t = null;
        this.f22255u = null;
        this.f22257w = true;
        o(false);
        p001a0.f0 f0Var = this.f22252r;
        if (f0Var != null) {
            f0Var.a(this.f22251q);
            this.f22253s.H0(this);
        }
    }

    @Override // p198o0.m0
    public void e(p001a0.S s10, C2331c c2331c) {
        j();
        this.f22249L = this.f22251q.v() > 0.0f;
        p029c0.d dVarT0 = this.f22240C.T0();
        dVarT0.I(s10);
        dVarT0.E(c2331c);
        AbstractC2333e.a(this.f22240C, this.f22251q);
    }

    @Override // p198o0.m0
    public boolean f(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (this.f22251q.l()) {
            return V0.c(this.f22251q.o(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // p198o0.m0
    public void g(androidx.compose.ui.graphics.g gVar) {
        int iB;
        p012ab.a aVar;
        int iL = gVar.L() | this.f22241D;
        this.f22239B = gVar.K();
        this.f22238A = gVar.I();
        int i10 = iL & 4096;
        if (i10 != 0) {
            this.f22242E = gVar.h0();
        }
        if ((iL & 1) != 0) {
            this.f22251q.Z(gVar.s());
        }
        if ((iL & 2) != 0) {
            this.f22251q.a0(gVar.F());
        }
        if ((iL & 4) != 0) {
            this.f22251q.J(gVar.a());
        }
        if ((iL & 8) != 0) {
            this.f22251q.f0(gVar.C());
        }
        if ((iL & 16) != 0) {
            this.f22251q.g0(gVar.A());
        }
        if ((iL & 32) != 0) {
            this.f22251q.b0(gVar.Q());
            if (gVar.Q() > 0.0f && !this.f22249L && (aVar = this.f22255u) != null) {
                aVar.invoke();
            }
        }
        if ((iL & 64) != 0) {
            this.f22251q.K(gVar.b());
        }
        if ((iL & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            this.f22251q.d0(gVar.U());
        }
        if ((iL & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0) {
            this.f22251q.X(gVar.i());
        }
        if ((iL & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
            this.f22251q.V(gVar.D());
        }
        if ((iL & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
            this.f22251q.W(gVar.h());
        }
        if ((iL & 2048) != 0) {
            this.f22251q.M(gVar.l());
        }
        if (i10 != 0) {
            if (androidx.compose.ui.graphics.i.c(this.f22242E, androidx.compose.ui.graphics.i.f21920a.a())) {
                this.f22251q.R(Z.e.f19049b.b());
            } else {
                this.f22251q.R(Z.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.i.e(this.f22242E) * ((int) (this.f22256v & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.i.d(this.f22242E) * ((int) (this.f22256v >> 32)))) << 32)));
            }
        }
        if ((iL & 16384) != 0) {
            this.f22251q.N(gVar.y());
        }
        if ((131072 & iL) != 0) {
            C2331c c2331c = this.f22251q;
            gVar.P();
            c2331c.U(null);
        }
        if ((262144 & iL) != 0) {
            this.f22251q.O(gVar.z());
        }
        if ((524288 & iL) != 0) {
            this.f22251q.L(gVar.o());
        }
        if ((32768 & iL) != 0) {
            C2331c c2331c2 = this.f22251q;
            int iH = gVar.H();
            androidx.compose.ui.graphics.d.a aVar2 = androidx.compose.ui.graphics.d.f21870a;
            if (androidx.compose.ui.graphics.d.e(iH, aVar2.a())) {
                iB = AbstractC2330b.f33988a.a();
            } else if (androidx.compose.ui.graphics.d.e(iH, aVar2.c())) {
                iB = AbstractC2330b.f33988a.c();
            } else {
                if (!androidx.compose.ui.graphics.d.e(iH, aVar2.b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iB = AbstractC2330b.f33988a.b();
            }
            c2331c2.P(iB);
        }
        boolean z10 = true;
        if ((iL & 7963) != 0) {
            this.f22244G = true;
            this.f22245H = true;
        }
        if (p026bb.n.c(this.f22243F, gVar.N())) {
            z10 = false;
        } else {
            this.f22243F = gVar.N();
            t();
        }
        this.f22241D = gVar.L();
        if (iL != 0 || z10) {
            r();
            if (this.f22253s.w0()) {
                this.f22253s.w(l());
            }
        }
    }

    @Override // p198o0.m0
    public void h(Function2 function2, p012ab.a aVar) {
        p001a0.f0 f0Var = this.f22252r;
        if (f0Var == null) {
            p156l0.a.c("currently reuse is only supported when we manage the layer lifecycle");
            throw new Ma.g();
        }
        if (!this.f22251q.z()) {
            p156l0.a.a("layer should have been released before reuse");
        }
        this.f22251q = f0Var.b();
        this.f22257w = false;
        this.f22254t = function2;
        this.f22255u = aVar;
        this.f22244G = false;
        this.f22245H = false;
        this.f22246I = true;
        p001a0.i0.h(this.f22258x);
        float[] fArr = this.f22259y;
        if (fArr != null) {
            p001a0.i0.h(fArr);
        }
        this.f22242E = androidx.compose.ui.graphics.i.f21920a.a();
        this.f22249L = false;
        long j10 = Integer.MAX_VALUE;
        this.f22256v = K0.r.c((j10 & 4294967295L) | (j10 << 32));
        this.f22243F = null;
        this.f22241D = 0;
    }

    @Override // p198o0.m0
    public void i(long j10) {
        if (this.f22253s.w0()) {
            this.f22253s.w(T.g.f16477a.a());
        }
        this.f22251q.e0(j10);
        r();
    }

    @Override // p198o0.m0
    public void invalidate() {
        if (this.f22260z || this.f22257w) {
            return;
        }
        this.f22253s.invalidate();
        o(true);
    }

    @Override // p198o0.m0
    public void j() {
        if (this.f22253s.w0() && l() != 0.0f) {
            this.f22253s.w(l());
        }
        if (this.f22260z) {
            if (!androidx.compose.ui.graphics.i.c(this.f22242E, androidx.compose.ui.graphics.i.f21920a.a()) && !K0.r.e(this.f22251q.w(), this.f22256v)) {
                C2331c c2331c = this.f22251q;
                float fD = androidx.compose.ui.graphics.i.d(this.f22242E) * ((int) (this.f22256v >> 32));
                c2331c.R(Z.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.i.e(this.f22242E) * ((int) (this.f22256v & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)));
            }
            this.f22251q.E(this.f22238A, this.f22239B, this.f22256v, this.f22250M);
            o(false);
        }
    }

    public float l() {
        return this.f22247J;
    }

    public void p(float f10) {
        this.f22247J = f10;
    }

    public void q(boolean z10) {
        this.f22248K = z10;
    }
}
