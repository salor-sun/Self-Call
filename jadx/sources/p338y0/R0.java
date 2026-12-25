package p338y0;

import B0.AbstractC0689h;
import B0.p;
import B0.q;
import B0.r;
import E0.e;
import I0.d;
import I0.i;
import I0.j;
import I0.k;
import I0.o;
import K0.v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.P;
import p001a0.Z;
import p001a0.w0;
import p026bb.n;
import p029c0.g;

/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f45567d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final R0 f45568e = new R0(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777215, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H0 f45569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f45570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f45571c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final R0 a() {
            return R0.f45568e;
        }

        private a() {
        }
    }

    public /* synthetic */ R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, i iVar, k kVar, long j14, I0.q qVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, iVar, kVar, j14, qVar2);
    }

    public static /* synthetic */ R0 c(R0 r10, long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, i iVar, k kVar, long j14, I0.q qVar2, int i10, Object obj) {
        long jG = (i10 & 1) != 0 ? r10.f45569a.g() : j10;
        return r10.b(jG, (i10 & 2) != 0 ? r10.f45569a.k() : j11, (i10 & 4) != 0 ? r10.f45569a.n() : rVar, (i10 & 8) != 0 ? r10.f45569a.l() : pVar, (i10 & 16) != 0 ? r10.f45569a.m() : qVar, (i10 & 32) != 0 ? r10.f45569a.i() : abstractC0689h, (i10 & 64) != 0 ? r10.f45569a.j() : str, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? r10.f45569a.o() : j12, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? r10.f45569a.e() : aVar, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? r10.f45569a.u() : pVar2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? r10.f45569a.p() : eVar, (i10 & 2048) != 0 ? r10.f45569a.d() : j13, (i10 & 4096) != 0 ? r10.f45569a.s() : jVar, (i10 & 8192) != 0 ? r10.f45569a.r() : w0Var, (i10 & 16384) != 0 ? i.h(r10.f45570b.h()) : iVar, (i10 & 32768) != 0 ? k.g(r10.f45570b.i()) : kVar, (i10 & 65536) != 0 ? r10.f45570b.e() : j14, (i10 & 131072) != 0 ? r10.f45570b.j() : qVar2);
    }

    public final j A() {
        return this.f45569a.s();
    }

    public final int B() {
        return this.f45570b.i();
    }

    public final I0.p C() {
        return this.f45569a.u();
    }

    public final I0.q D() {
        return this.f45570b.j();
    }

    public final I0.r E() {
        return this.f45570b.k();
    }

    public final boolean F(R0 r10) {
        return this == r10 || this.f45569a.w(r10.f45569a);
    }

    public final boolean G(R0 r10) {
        if (this != r10) {
            return n.c(this.f45570b, r10.f45570b) && this.f45569a.v(r10.f45569a);
        }
        return true;
    }

    public final R0 H(A a10) {
        return new R0(M(), L().l(a10));
    }

    public final R0 I(R0 r10) {
        return (r10 == null || n.c(r10, f45568e)) ? this : new R0(M().x(r10.M()), L().l(r10.L()));
    }

    public final R0 J(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, g gVar, int i10, int i11, long j14, I0.q qVar2, I0.g gVar2, int i12, int i13, F f10, I0.r rVar2) {
        H0 h10 = this.f45569a;
        if (f10 != null) {
            f10.b();
        }
        H0 h0B = J0.b(h10, j10, null, Float.NaN, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, null, gVar);
        A a10 = B.a(this.f45570b, i10, i11, j14, qVar2, f10 != null ? f10.a() : null, gVar2, i12, i13, rVar2);
        return (this.f45569a == h0B && this.f45570b == a10) ? this : new R0(h0B, a10);
    }

    public final A L() {
        return this.f45570b;
    }

    public final H0 M() {
        return this.f45569a;
    }

    public final /* synthetic */ R0 b(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, i iVar, k kVar, long j14, I0.q qVar2) {
        o oVarT = Z.m(j10, this.f45569a.g()) ? this.f45569a.t() : o.f7333a.b(j10);
        this.f45569a.q();
        return new R0(new H0(oVarT, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, (E) null, this.f45569a.h(), (DefaultConstructorMarker) null), new A(iVar != null ? iVar.n() : i.f7309b.g(), kVar != null ? kVar.m() : k.f7323b.f(), j14, qVar2, this.f45570b.g(), t(), r(), p(), E(), null), this.f45571c);
    }

    public final float d() {
        return this.f45569a.c();
    }

    public final long e() {
        return this.f45569a.d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R0)) {
            return false;
        }
        R0 r10 = (R0) obj;
        return n.c(this.f45569a, r10.f45569a) && n.c(this.f45570b, r10.f45570b) && n.c(this.f45571c, r10.f45571c);
    }

    public final I0.a f() {
        return this.f45569a.e();
    }

    public final P g() {
        return this.f45569a.f();
    }

    public final long h() {
        return this.f45569a.g();
    }

    public int hashCode() {
        int iHashCode = ((this.f45569a.hashCode() * 31) + this.f45570b.hashCode()) * 31;
        F f10 = this.f45571c;
        return iHashCode + (f10 != null ? f10.hashCode() : 0);
    }

    public final g i() {
        return this.f45569a.h();
    }

    public final AbstractC0689h j() {
        return this.f45569a.i();
    }

    public final String k() {
        return this.f45569a.j();
    }

    public final long l() {
        return this.f45569a.k();
    }

    public final p m() {
        return this.f45569a.l();
    }

    public final q n() {
        return this.f45569a.m();
    }

    public final r o() {
        return this.f45569a.n();
    }

    public final int p() {
        return this.f45570b.c();
    }

    public final long q() {
        return this.f45569a.o();
    }

    public final int r() {
        return this.f45570b.d();
    }

    public final long s() {
        return this.f45570b.e();
    }

    public final I0.g t() {
        return this.f45570b.f();
    }

    public String toString() {
        return "TextStyle(color=" + ((Object) Z.t(h())) + ", brush=" + g() + ", alpha=" + d() + ", fontSize=" + ((Object) v.j(l())) + ", fontWeight=" + o() + ", fontStyle=" + m() + ", fontSynthesis=" + n() + ", fontFamily=" + j() + ", fontFeatureSettings=" + k() + ", letterSpacing=" + ((Object) v.j(q())) + ", baselineShift=" + f() + ", textGeometricTransform=" + C() + ", localeList=" + u() + ", background=" + ((Object) Z.t(e())) + ", textDecoration=" + A() + ", shadow=" + x() + ", drawStyle=" + i() + ", textAlign=" + ((Object) i.m(z())) + ", textDirection=" + ((Object) k.l(B())) + ", lineHeight=" + ((Object) v.j(s())) + ", textIndent=" + D() + ", platformStyle=" + this.f45571c + ", lineHeightStyle=" + t() + ", lineBreak=" + ((Object) I0.e.k(r())) + ", hyphens=" + ((Object) d.i(p())) + ", textMotion=" + E() + ')';
    }

    public final e u() {
        return this.f45569a.p();
    }

    public final A v() {
        return this.f45570b;
    }

    public final F w() {
        return this.f45571c;
    }

    public final w0 x() {
        return this.f45569a.r();
    }

    public final H0 y() {
        return this.f45569a;
    }

    public final int z() {
        return this.f45570b.h();
    }

    public /* synthetic */ R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, g gVar, int i10, int i11, long j14, I0.q qVar2, F f10, I0.g gVar2, int i12, int i13, I0.r rVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, gVar, i10, i11, j14, qVar2, f10, gVar2, i12, i13, rVar2);
    }

    public R0(H0 h10, A a10, F f10) {
        this.f45569a = h10;
        this.f45570b = a10;
        this.f45571c = f10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public R0(H0 h10, A a10) {
        this(h10, a10, S0.b(null, a10.g()));
        h10.q();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, i iVar, k kVar, long j14, I0.q qVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jE = (i10 & 1) != 0 ? Z.f19739b.e() : j10;
        long jA = (i10 & 2) != 0 ? v.f8105b.a() : j11;
        r rVar2 = (i10 & 4) != 0 ? null : rVar;
        p pVar3 = (i10 & 8) != 0 ? null : pVar;
        q qVar3 = (i10 & 16) != 0 ? null : qVar;
        AbstractC0689h abstractC0689h2 = (i10 & 32) != 0 ? null : abstractC0689h;
        String str2 = (i10 & 64) != 0 ? null : str;
        long jA2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? v.f8105b.a() : j12;
        I0.a aVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : aVar;
        I0.p pVar4 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : pVar2;
        e eVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : eVar;
        long jE2 = (i10 & 2048) != 0 ? Z.f19739b.e() : j13;
        j jVar2 = (i10 & 4096) != 0 ? null : jVar;
        long j15 = jE;
        w0 w0Var2 = (i10 & 8192) != 0 ? null : w0Var;
        i iVar2 = (i10 & 16384) != 0 ? null : iVar;
        k kVar2 = (i10 & 32768) != 0 ? null : kVar;
        long jA3 = (i10 & 65536) != 0 ? v.f8105b.a() : j14;
        long j16 = jA;
        r rVar3 = rVar2;
        j jVar3 = jVar2;
        p pVar5 = pVar3;
        q qVar4 = qVar3;
        AbstractC0689h abstractC0689h3 = abstractC0689h2;
        String str3 = str2;
        long j17 = jA2;
        I0.a aVar3 = aVar2;
        I0.p pVar6 = pVar4;
        e eVar3 = eVar2;
        long j18 = jE2;
        this(j15, j16, rVar3, pVar5, qVar4, abstractC0689h3, str3, j17, aVar3, pVar6, eVar3, j18, jVar3, w0Var2, iVar2, kVar2, jA3, (i10 & 131072) != 0 ? null : qVar2, null);
    }

    private R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, i iVar, k kVar, long j14, I0.q qVar2) {
        H0 h10 = new H0(j10, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, (E) null, (g) null, (DefaultConstructorMarker) null);
        this(h10, new A(iVar != null ? iVar.n() : i.f7309b.g(), kVar != null ? kVar.m() : k.f7323b.f(), j14, qVar2, null, null, I0.e.f7263b.b(), d.f7258b.c(), null, null), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, g gVar, int i10, int i11, long j14, I0.q qVar2, F f10, I0.g gVar2, int i12, int i13, I0.r rVar2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        long jE = (i14 & 1) != 0 ? Z.f19739b.e() : j10;
        long jA = (i14 & 2) != 0 ? v.f8105b.a() : j11;
        r rVar3 = (i14 & 4) != 0 ? null : rVar;
        p pVar3 = (i14 & 8) != 0 ? null : pVar;
        q qVar3 = (i14 & 16) != 0 ? null : qVar;
        AbstractC0689h abstractC0689h2 = (i14 & 32) != 0 ? null : abstractC0689h;
        String str2 = (i14 & 64) != 0 ? null : str;
        long jA2 = (i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? v.f8105b.a() : j12;
        I0.a aVar2 = (i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : aVar;
        I0.p pVar4 = (i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : pVar2;
        e eVar2 = (i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : eVar;
        long jE2 = (i14 & 2048) != 0 ? Z.f19739b.e() : j13;
        j jVar2 = (i14 & 4096) != 0 ? null : jVar;
        long j15 = jE;
        w0 w0Var2 = (i14 & 8192) != 0 ? null : w0Var;
        g gVar3 = (i14 & 16384) != 0 ? null : gVar;
        int iG = (i14 & 32768) != 0 ? i.f7309b.g() : i10;
        int iF = (i14 & 65536) != 0 ? k.f7323b.f() : i11;
        long jA3 = (i14 & 131072) != 0 ? v.f8105b.a() : j14;
        I0.q qVar4 = (i14 & 262144) != 0 ? null : qVar2;
        F f11 = (i14 & 524288) != 0 ? null : f10;
        I0.g gVar4 = (i14 & 1048576) != 0 ? null : gVar2;
        int iB = (i14 & 2097152) != 0 ? I0.e.f7263b.b() : i12;
        int iC = (i14 & 4194304) != 0 ? d.f7258b.c() : i13;
        long j16 = jA;
        r rVar4 = rVar3;
        j jVar3 = jVar2;
        p pVar5 = pVar3;
        q qVar5 = qVar3;
        AbstractC0689h abstractC0689h3 = abstractC0689h2;
        String str3 = str2;
        long j17 = jA2;
        I0.a aVar3 = aVar2;
        I0.p pVar6 = pVar4;
        e eVar3 = eVar2;
        long j18 = jE2;
        this(j15, j16, rVar4, pVar5, qVar5, abstractC0689h3, str3, j17, aVar3, pVar6, eVar3, j18, jVar3, w0Var2, gVar3, iG, iF, jA3, qVar4, f11, gVar4, iB, iC, (i14 & 8388608) != 0 ? null : rVar2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private R0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, I0.a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, g gVar, int i10, int i11, long j14, I0.q qVar2, F f10, I0.g gVar2, int i12, int i13, I0.r rVar2) {
        this(new H0(j10, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, (E) null, gVar, (DefaultConstructorMarker) null), new A(i10, i11, j14, qVar2, f10 != null ? f10.a() : null, gVar2, i12, i13, rVar2, null), f10);
        if (f10 != null) {
            f10.b();
        }
    }
}
