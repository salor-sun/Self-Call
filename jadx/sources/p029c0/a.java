package p029c0;

import K0.d;
import K0.t;
import Z.k;
import androidx.compose.ui.graphics.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1627a0;
import p001a0.AbstractC1633d0;
import p001a0.K;
import p001a0.P;
import p001a0.S;
import p001a0.Z;
import p001a0.m0;
import p001a0.n0;
import p001a0.o0;
import p001a0.y0;
import p001a0.z0;
import p026bb.n;
import p044d0.C2331c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C0375a f27548q = new C0375a(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f27549r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private m0 f27550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private m0 f27551t;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    public static final class C0375a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f27552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private t f27553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private S f27554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f27555d;

        public /* synthetic */ C0375a(d dVar, t tVar, S s10, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar, tVar, s10, j10);
        }

        public final d a() {
            return this.f27552a;
        }

        public final t b() {
            return this.f27553b;
        }

        public final S c() {
            return this.f27554c;
        }

        public final long d() {
            return this.f27555d;
        }

        public final S e() {
            return this.f27554c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0375a)) {
                return false;
            }
            C0375a c0375a = (C0375a) obj;
            return n.c(this.f27552a, c0375a.f27552a) && this.f27553b == c0375a.f27553b && n.c(this.f27554c, c0375a.f27554c) && k.f(this.f27555d, c0375a.f27555d);
        }

        public final d f() {
            return this.f27552a;
        }

        public final t g() {
            return this.f27553b;
        }

        public final long h() {
            return this.f27555d;
        }

        public int hashCode() {
            return (((((this.f27552a.hashCode() * 31) + this.f27553b.hashCode()) * 31) + this.f27554c.hashCode()) * 31) + k.j(this.f27555d);
        }

        public final void i(S s10) {
            this.f27554c = s10;
        }

        public final void j(d dVar) {
            this.f27552a = dVar;
        }

        public final void k(t tVar) {
            this.f27553b = tVar;
        }

        public final void l(long j10) {
            this.f27555d = j10;
        }

        public String toString() {
            return "DrawParams(density=" + this.f27552a + ", layoutDirection=" + this.f27553b + ", canvas=" + this.f27554c + ", size=" + ((Object) k.l(this.f27555d)) + ')';
        }

        private C0375a(d dVar, t tVar, S s10, long j10) {
            this.f27552a = dVar;
            this.f27553b = tVar;
            this.f27554c = s10;
            this.f27555d = j10;
        }

        public /* synthetic */ C0375a(d dVar, t tVar, S s10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? e.a() : dVar, (i10 & 2) != 0 ? t.Ltr : tVar, (i10 & 4) != 0 ? i.f27565a : s10, (i10 & 8) != 0 ? k.f19070b.b() : j10, null);
        }
    }

    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f27556a = p029c0.b.b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C2331c f27557b;

        b() {
        }

        @Override // p029c0.d
        public long B() {
            return a.this.z().h();
        }

        @Override // p029c0.d
        public void C(t tVar) {
            a.this.z().k(tVar);
        }

        @Override // p029c0.d
        public h D() {
            return this.f27556a;
        }

        @Override // p029c0.d
        public void E(C2331c c2331c) {
            this.f27557b = c2331c;
        }

        @Override // p029c0.d
        public S F() {
            return a.this.z().e();
        }

        @Override // p029c0.d
        public void G(long j10) {
            a.this.z().l(j10);
        }

        @Override // p029c0.d
        public C2331c H() {
            return this.f27557b;
        }

        @Override // p029c0.d
        public void I(S s10) {
            a.this.z().i(s10);
        }

        @Override // p029c0.d
        public void b(d dVar) {
            a.this.z().j(dVar);
        }

        @Override // p029c0.d
        public d getDensity() {
            return a.this.z().f();
        }

        @Override // p029c0.d
        public t getLayoutDirection() {
            return a.this.z().g();
        }
    }

    private final long H(long j10, float f10) {
        return f10 == 1.0f ? j10 : Z.k(j10, Z.n(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final m0 I() {
        m0 m0Var = this.f27550s;
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0VarA = K.a();
        m0VarA.D(n0.f19767a.a());
        this.f27550s = m0VarA;
        return m0VarA;
    }

    private final m0 K() {
        m0 m0Var = this.f27551t;
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0VarA = K.a();
        m0VarA.D(n0.f19767a.b());
        this.f27551t = m0VarA;
        return m0VarA;
    }

    private final m0 L(g gVar) {
        if (n.c(gVar, j.f27566a)) {
            return I();
        }
        if (!(gVar instanceof k)) {
            throw new Ma.n();
        }
        m0 m0VarK = K();
        k kVar = (k) gVar;
        if (m0VarK.F() != kVar.e()) {
            m0VarK.E(kVar.e());
        }
        if (!y0.e(m0VarK.r(), kVar.a())) {
            m0VarK.p(kVar.a());
        }
        if (m0VarK.x() != kVar.c()) {
            m0VarK.B(kVar.c());
        }
        if (!z0.e(m0VarK.w(), kVar.b())) {
            m0VarK.s(kVar.b());
        }
        m0VarK.u();
        kVar.d();
        if (!n.c(null, null)) {
            kVar.d();
            m0VarK.v(null);
        }
        return m0VarK;
    }

    private final m0 a(long j10, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10, int i11) {
        m0 m0VarL = L(gVar);
        long jH = H(j10, f10);
        if (!Z.m(m0VarL.b(), jH)) {
            m0VarL.t(jH);
        }
        if (m0VarL.A() != null) {
            m0VarL.z(null);
        }
        if (!n.c(m0VarL.g(), abstractC1627a0)) {
            m0VarL.c(abstractC1627a0);
        }
        if (!c.E(m0VarL.o(), i10)) {
            m0VarL.d(i10);
        }
        if (!AbstractC1633d0.d(m0VarL.C(), i11)) {
            m0VarL.q(i11);
        }
        return m0VarL;
    }

    static /* synthetic */ m0 b(a aVar, long j10, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10, int i11, int i12, Object obj) {
        return aVar.a(j10, gVar, f10, abstractC1627a0, i10, (i12 & 32) != 0 ? f.f27561h.b() : i11);
    }

    private final m0 o(P p10, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10, int i11) {
        m0 m0VarL = L(gVar);
        if (p10 != null) {
            p10.a(B(), m0VarL, f10);
        } else {
            if (m0VarL.A() != null) {
                m0VarL.z(null);
            }
            long jB = m0VarL.b();
            Z.a aVar = Z.f19739b;
            if (!Z.m(jB, aVar.a())) {
                m0VarL.t(aVar.a());
            }
            if (m0VarL.a() != f10) {
                m0VarL.e(f10);
            }
        }
        if (!n.c(m0VarL.g(), abstractC1627a0)) {
            m0VarL.c(abstractC1627a0);
        }
        if (!c.E(m0VarL.o(), i10)) {
            m0VarL.d(i10);
        }
        if (!AbstractC1633d0.d(m0VarL.C(), i11)) {
            m0VarL.q(i11);
        }
        return m0VarL;
    }

    static /* synthetic */ m0 y(a aVar, P p10, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = f.f27561h.b();
        }
        return aVar.o(p10, gVar, f10, abstractC1627a0, i10, i11);
    }

    @Override // K0.l
    public float P0() {
        return this.f27548q.f().P0();
    }

    @Override // p029c0.f
    public void R0(long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f27548q.e().j(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j12 & 4294967295L)), b(this, j10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // p029c0.f
    public d T0() {
        return this.f27549r;
    }

    @Override // p029c0.f
    public void U0(long j10, long j11, long j12, long j13, g gVar, float f10, AbstractC1627a0 abstractC1627a0, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f27548q.e().c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j12 & 4294967295L)), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), b(this, j10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // p029c0.f
    public void W(P p10, long j10, long j11, long j12, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f27548q.e().c(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), y(this, p10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // p029c0.f
    public void W0(o0 o0Var, P p10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f27548q.e().k(o0Var, y(this, p10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // p029c0.f
    public void f1(long j10, float f10, long j11, float f11, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f27548q.e().h(j11, f10, b(this, j10, gVar, f11, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // K0.d
    public float getDensity() {
        return this.f27548q.f().getDensity();
    }

    @Override // p029c0.f
    public t getLayoutDirection() {
        return this.f27548q.g();
    }

    @Override // p029c0.f
    public void i1(o0 o0Var, long j10, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        this.f27548q.e().k(o0Var, b(this, j10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    @Override // p029c0.f
    public void w0(P p10, long j10, long j11, float f10, g gVar, AbstractC1627a0 abstractC1627a0, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f27548q.e().j(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j11 & 4294967295L)), y(this, p10, gVar, f10, abstractC1627a0, i10, 0, 32, null));
    }

    public final C0375a z() {
        return this.f27548q;
    }
}
