package p044d0;

import K0.d;
import K0.r;
import K0.s;
import K0.t;
import Ma.D;
import Z.g;
import Z.j;
import Z.k;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.graphics.c;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1627a0;
import p001a0.E;
import p001a0.K;
import p001a0.L;
import p001a0.M;
import p001a0.S;
import p001a0.Y;
import p001a0.Z;
import p001a0.k0;
import p001a0.m0;
import p001a0.o0;
import p001a0.u0;
import p026bb.n;
import p026bb.p;
import p029c0.e;
import p029c0.f;
import p225q.P;
import p225q.c0;

/* JADX INFO: renamed from: d0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2331c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final K f33993A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f33994y = new a(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final boolean f33995z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2332d f33996a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Outline f34001f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f34003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f34005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k0 f34006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private o0 f34007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o0 f34008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p029c0.a f34010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private m0 f34011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f34012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C2329a f34013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f34014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f34015t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f34016u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f34017v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f34018w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RectF f34019x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f33997b = e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f33998c = t.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function1 f33999d = C0442c.f34021r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f34000e = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34002g = true;

    /* JADX INFO: renamed from: d0.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: d0.c$b */
    static final class b extends p implements Function1 {
        b() {
            super(1);
        }

        public final void a(f fVar) {
            o0 o0Var = C2331c.this.f34007l;
            if (!C2331c.this.f34009n || !C2331c.this.l() || o0Var == null) {
                C2331c.this.i(fVar);
                return;
            }
            C2331c c2331c = C2331c.this;
            int iB = Y.f19736a.b();
            p029c0.d dVarT0 = fVar.T0();
            long jB = dVarT0.B();
            dVarT0.F().l();
            try {
                dVarT0.D().a(o0Var, iB);
                c2331c.i(fVar);
            } finally {
                dVarT0.F().g();
                dVarT0.G(jB);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((f) obj);
            return D.f10906a;
        }
    }

    static {
        K k10;
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        boolean zC = n.c(lowerCase, "robolectric");
        f33995z = zC;
        if (zC) {
            k10 = L.f33962a;
        } else if (Build.VERSION.SDK_INT >= 28) {
            k10 = N.f33964a;
        } else {
            k10 = W.f33970a.a() ? M.f33963a : L.f33962a;
        }
        f33993A = k10;
    }

    public C2331c(InterfaceC2332d interfaceC2332d) {
        this.f33996a = interfaceC2332d;
        Z.e.a aVar = Z.e.f19049b;
        this.f34003h = aVar.c();
        this.f34004i = k.f19070b.a();
        this.f34013r = new C2329a();
        interfaceC2332d.m(false);
        this.f34015t = K0.n.f8087b.b();
        this.f34016u = r.f8097b.a();
        this.f34017v = aVar.b();
    }

    private final Outline A() {
        Outline outline = this.f34001f;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.f34001f = outline2;
        return outline2;
    }

    private final RectF B() {
        RectF rectF = this.f34019x;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.f34019x = rectF2;
        return rectF2;
    }

    private final void C() {
        this.f34012q++;
    }

    private final void D() {
        this.f34012q--;
        f();
    }

    private final void F() {
        this.f33996a.O(this.f33997b, this.f33998c, this, this.f34000e);
    }

    private final void G() {
        if (this.f33996a.B()) {
            return;
        }
        try {
            F();
        } catch (Throwable unused) {
        }
    }

    private final void I() {
        this.f34006k = null;
        this.f34007l = null;
        this.f34004i = k.f19070b.a();
        this.f34003h = Z.e.f19049b.c();
        this.f34005j = 0.0f;
        this.f34002g = true;
        this.f34009n = false;
    }

    private final void S(long j10, long j11) {
        this.f33996a.z(K0.n.g(j10), K0.n.h(j10), j11);
    }

    private final void c0(long j10) {
        if (r.e(this.f34016u, j10)) {
            return;
        }
        this.f34016u = j10;
        S(this.f34015t, j10);
        if (this.f34004i == 9205357640488583168L) {
            this.f34002g = true;
            e();
        }
    }

    private final void d(C2331c c2331c) {
        if (this.f34013r.i(c2331c)) {
            c2331c.C();
        }
    }

    private final void e() {
        if (this.f34002g) {
            Outline outline = null;
            if (this.f34018w || v() > 0.0f) {
                o0 o0Var = this.f34007l;
                if (o0Var != null) {
                    RectF rectFB = B();
                    if (!(o0Var instanceof L)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((L) o0Var).j().computeBounds(rectFB, false);
                    Outline outlineI0 = i0(o0Var);
                    if (outlineI0 != null) {
                        outlineI0.setAlpha(j());
                        outline = outlineI0;
                    }
                    this.f33996a.M(outline, r.c((4294967295L & ((long) Math.round(rectFB.height()))) | (((long) Math.round(rectFB.width())) << 32)));
                    if (this.f34009n && this.f34018w) {
                        this.f33996a.m(false);
                        this.f33996a.v();
                    } else {
                        this.f33996a.m(this.f34018w);
                    }
                } else {
                    this.f33996a.m(this.f34018w);
                    k.f19070b.b();
                    Outline outlineA = A();
                    long jC = s.c(this.f34016u);
                    long j10 = this.f34003h;
                    long j11 = this.f34004i;
                    long j12 = j11 == 9205357640488583168L ? jC : j11;
                    int i10 = (int) (j10 >> 32);
                    int i11 = (int) (j10 & 4294967295L);
                    outlineA.setRoundRect(Math.round(Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i10) + Float.intBitsToFloat((int) (j12 >> 32))), Math.round(Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 & 4294967295L))), this.f34005j);
                    outlineA.setAlpha(j());
                    this.f33996a.M(outlineA, s.b(j12));
                }
            } else {
                this.f33996a.m(false);
                this.f33996a.M(null, r.f8097b.a());
            }
        }
        this.f34002g = false;
    }

    private final void f() {
        if (this.f34014s && this.f34012q == 0) {
            g();
        }
    }

    private final void h0(Canvas canvas) {
        Canvas canvas2;
        float fG = K0.n.g(this.f34015t);
        float fH = K0.n.h(this.f34015t);
        float fG2 = K0.n.g(this.f34015t) + ((int) (this.f34016u >> 32));
        float fH2 = K0.n.h(this.f34015t) + ((int) (this.f34016u & 4294967295L));
        float fJ = j();
        AbstractC1627a0 abstractC1627a0M = m();
        int iK = k();
        if (fJ < 1.0f || !c.E(iK, c.f21844a.B()) || AbstractC2330b.e(n(), AbstractC2330b.f33988a.c())) {
            m0 m0VarA = this.f34011p;
            if (m0VarA == null) {
                m0VarA = K.a();
                this.f34011p = m0VarA;
            }
            m0VarA.e(fJ);
            m0VarA.d(iK);
            m0VarA.c(abstractC1627a0M);
            canvas2 = canvas;
            canvas2.saveLayer(fG, fH, fG2, fH2, m0VarA.y());
        } else {
            canvas.save();
            canvas2 = canvas;
        }
        canvas2.translate(fG, fH);
        canvas2.concat(this.f33996a.J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[LOOP:0: B:20:0x0054->B:30:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e A[EDGE_INSN: B:34:0x008e->B:31:0x008e BREAK  A[LOOP:0: B:20:0x0054->B:30:0x008b], SYNTHETIC] */
    public final void i(f fVar) {
        C2329a c2329a = this.f34013r;
        c2329a.f33984b = c2329a.f33983a;
        P p10 = c2329a.f33985c;
        if (p10 != null && p10.e()) {
            P pB = c2329a.f33986d;
            if (pB == null) {
                pB = c0.b();
                c2329a.f33986d = pB;
            }
            pB.j(p10);
            p10.m();
        }
        c2329a.f33987e = true;
        this.f33999d.c(fVar);
        c2329a.f33987e = false;
        C2331c c2331c = c2329a.f33984b;
        if (c2331c != null) {
            c2331c.D();
        }
        P p11 = c2329a.f33986d;
        if (p11 == null || !p11.e()) {
            return;
        }
        Object[] objArr = p11.f41724b;
        long[] jArr = p11.f41723a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((C2331c) objArr[(i10 << 3) + i12]).D();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        p11.m();
    }

    private final Outline i0(o0 o0Var) {
        Outline outline;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || o0Var.a()) {
            Outline outlineA = A();
            if (i10 >= 30) {
                Q.f33966a.a(outlineA, o0Var);
            } else {
                if (!(o0Var instanceof L)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineA.setConvexPath(((L) o0Var).j());
            }
            this.f34009n = !outlineA.canClip();
            outline = outlineA;
        } else {
            Outline outline2 = this.f34001f;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.f34009n = true;
            this.f33996a.L(true);
            outline = null;
        }
        this.f34007l = o0Var;
        return outline;
    }

    public final void E(d dVar, t tVar, long j10, Function1 function1) {
        c0(j10);
        this.f33997b = dVar;
        this.f33998c = tVar;
        this.f33999d = function1;
        this.f33996a.L(true);
        F();
    }

    public final void H() {
        if (this.f34014s) {
            return;
        }
        this.f34014s = true;
        f();
    }

    public final void J(float f10) {
        if (this.f33996a.a() == f10) {
            return;
        }
        this.f33996a.e(f10);
    }

    public final void K(long j10) {
        if (Z.m(j10, this.f33996a.H())) {
            return;
        }
        this.f33996a.j(j10);
    }

    public final void L(int i10) {
        if (c.E(this.f33996a.o(), i10)) {
            return;
        }
        this.f33996a.d(i10);
    }

    public final void M(float f10) {
        if (this.f33996a.l() == f10) {
            return;
        }
        this.f33996a.p(f10);
    }

    public final void N(boolean z10) {
        if (this.f34018w != z10) {
            this.f34018w = z10;
            this.f34002g = true;
            e();
        }
    }

    public final void O(AbstractC1627a0 abstractC1627a0) {
        if (n.c(this.f33996a.g(), abstractC1627a0)) {
            return;
        }
        this.f33996a.c(abstractC1627a0);
    }

    public final void P(int i10) {
        if (AbstractC2330b.e(this.f33996a.y(), i10)) {
            return;
        }
        this.f33996a.P(i10);
    }

    public final void Q(o0 o0Var) {
        I();
        this.f34007l = o0Var;
        e();
    }

    public final void R(long j10) {
        if (Z.e.j(this.f34017v, j10)) {
            return;
        }
        this.f34017v = j10;
        this.f33996a.N(j10);
    }

    public final void T(long j10, long j11) {
        Y(j10, j11, 0.0f);
    }

    public final void U(u0 u0Var) {
        this.f33996a.b();
        if (n.c(null, u0Var)) {
            return;
        }
        this.f33996a.x(u0Var);
    }

    public final void V(float f10) {
        if (this.f33996a.D() == f10) {
            return;
        }
        this.f33996a.q(f10);
    }

    public final void W(float f10) {
        if (this.f33996a.h() == f10) {
            return;
        }
        this.f33996a.r(f10);
    }

    public final void X(float f10) {
        if (this.f33996a.i() == f10) {
            return;
        }
        this.f33996a.u(f10);
    }

    public final void Y(long j10, long j11, float f10) {
        if (Z.e.j(this.f34003h, j10) && k.f(this.f34004i, j11) && this.f34005j == f10 && this.f34007l == null) {
            return;
        }
        I();
        this.f34003h = j10;
        this.f34004i = j11;
        this.f34005j = f10;
        e();
    }

    public final void Z(float f10) {
        if (this.f33996a.s() == f10) {
            return;
        }
        this.f33996a.k(f10);
    }

    public final void a0(float f10) {
        if (this.f33996a.F() == f10) {
            return;
        }
        this.f33996a.w(f10);
    }

    public final void b0(float f10) {
        if (this.f33996a.Q() == f10) {
            return;
        }
        this.f33996a.t(f10);
        this.f34002g = true;
        e();
    }

    public final void d0(long j10) {
        if (Z.m(j10, this.f33996a.I())) {
            return;
        }
        this.f33996a.n(j10);
    }

    public final void e0(long j10) {
        if (K0.n.f(this.f34015t, j10)) {
            return;
        }
        this.f34015t = j10;
        S(j10, this.f34016u);
    }

    public final void f0(float f10) {
        if (this.f33996a.C() == f10) {
            return;
        }
        this.f33996a.E(f10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[LOOP:0: B:10:0x0020->B:20:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[EDGE_INSN: B:25:0x005a->B:21:0x005a BREAK  A[LOOP:0: B:10:0x0020->B:20:0x0057], SYNTHETIC] */
    public final void g() {
        C2329a c2329a = this.f34013r;
        C2331c c2331c = c2329a.f33983a;
        if (c2331c != null) {
            c2331c.D();
            c2329a.f33983a = null;
        }
        P p10 = c2329a.f33985c;
        if (p10 != null) {
            Object[] objArr = p10.f41724b;
            long[] jArr = p10.f41723a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((C2331c) objArr[(i10 << 3) + i12]).D();
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            p10.m();
        }
        this.f33996a.v();
    }

    public final void g0(float f10) {
        if (this.f33996a.A() == f10) {
            return;
        }
        this.f33996a.f(f10);
    }

    public final void h(S s10, C2331c c2331c) {
        if (this.f34014s) {
            return;
        }
        e();
        G();
        boolean z10 = v() > 0.0f;
        if (z10) {
            s10.i();
        }
        Canvas canvasC = E.c(s10);
        boolean zIsHardwareAccelerated = canvasC.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            h0(canvasC);
        }
        boolean z11 = !zIsHardwareAccelerated && this.f34018w;
        if (z11) {
            s10.l();
            k0 k0VarO = o();
            if (k0VarO instanceof k0.b) {
                S.d(s10, ((k0.b) k0VarO).a(), 0, 2, null);
            } else if (k0VarO instanceof k0.c) {
                o0 o0VarA = this.f34008m;
                if (o0VarA != null) {
                    o0VarA.r();
                } else {
                    o0VarA = M.a();
                    this.f34008m = o0VarA;
                }
                o0.c(o0VarA, ((k0.c) k0VarO).b(), null, 2, null);
                S.e(s10, o0VarA, 0, 2, null);
            } else {
                if (!(k0VarO instanceof k0.a)) {
                    throw new Ma.n();
                }
                S.e(s10, ((k0.a) k0VarO).b(), 0, 2, null);
            }
        }
        if (c2331c != null) {
            c2331c.d(this);
        }
        if (E.c(s10).isHardwareAccelerated() || this.f33996a.K()) {
            this.f33996a.G(s10);
        } else {
            p029c0.a aVar = this.f34010o;
            if (aVar == null) {
                aVar = new p029c0.a();
                this.f34010o = aVar;
            }
            f fVar = aVar;
            d dVar = this.f33997b;
            t tVar = this.f33998c;
            long jC = s.c(this.f34016u);
            d density = fVar.T0().getDensity();
            t layoutDirection = fVar.T0().getLayoutDirection();
            S sF = fVar.T0().F();
            long jB = fVar.T0().B();
            C2331c c2331cH = fVar.T0().H();
            p029c0.d dVarT0 = fVar.T0();
            dVarT0.b(dVar);
            dVarT0.C(tVar);
            dVarT0.I(s10);
            dVarT0.G(jC);
            dVarT0.E(this);
            s10.l();
            try {
                i(fVar);
                s10.g();
                p029c0.d dVarT1 = fVar.T0();
                dVarT1.b(density);
                dVarT1.C(layoutDirection);
                dVarT1.I(sF);
                dVarT1.G(jB);
                dVarT1.E(c2331cH);
            } catch (Throwable th) {
                s10.g();
                p029c0.d dVarT2 = fVar.T0();
                dVarT2.b(density);
                dVarT2.C(layoutDirection);
                dVarT2.I(sF);
                dVarT2.G(jB);
                dVarT2.E(c2331cH);
                throw th;
            }
        }
        if (z11) {
            s10.g();
        }
        if (z10) {
            s10.m();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasC.restore();
    }

    public final float j() {
        return this.f33996a.a();
    }

    public final int k() {
        return this.f33996a.o();
    }

    public final boolean l() {
        return this.f34018w;
    }

    public final AbstractC1627a0 m() {
        return this.f33996a.g();
    }

    public final int n() {
        return this.f33996a.y();
    }

    public final k0 o() {
        k0 bVar;
        k0 k0Var = this.f34006k;
        o0 o0Var = this.f34007l;
        if (k0Var != null) {
            return k0Var;
        }
        if (o0Var != null) {
            k0.a aVar = new k0.a(o0Var);
            this.f34006k = aVar;
            return aVar;
        }
        long jC = s.c(this.f34016u);
        long j10 = this.f34003h;
        long j11 = this.f34004i;
        if (j11 != 9205357640488583168L) {
            jC = j11;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jC >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jC & 4294967295L));
        float f10 = this.f34005j;
        if (f10 > 0.0f) {
            bVar = new k0.c(j.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, Z.a.b((((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))))));
        } else {
            bVar = new k0.b(new g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f34006k = bVar;
        return bVar;
    }

    public final long p() {
        return this.f34017v;
    }

    public final float q() {
        return this.f33996a.D();
    }

    public final float r() {
        return this.f33996a.h();
    }

    public final float s() {
        return this.f33996a.i();
    }

    public final float t() {
        return this.f33996a.s();
    }

    public final float u() {
        return this.f33996a.F();
    }

    public final float v() {
        return this.f33996a.Q();
    }

    public final long w() {
        return this.f34016u;
    }

    public final float x() {
        return this.f33996a.C();
    }

    public final float y() {
        return this.f33996a.A();
    }

    public final boolean z() {
        return this.f34014s;
    }

    /* JADX INFO: renamed from: d0.c$c, reason: collision with other inner class name */
    static final class C0442c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final C0442c f34021r = new C0442c();

        C0442c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((f) obj);
            return D.f10906a;
        }

        public final void a(f fVar) {
        }
    }
}
