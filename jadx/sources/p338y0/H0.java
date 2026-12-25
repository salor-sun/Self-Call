package p338y0;

import B0.AbstractC0689h;
import B0.p;
import B0.q;
import B0.r;
import E0.e;
import I0.a;
import I0.j;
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
public final class H0 implements C3206d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f45522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f45523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f45524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f45525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f45526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0689h f45527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f45528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f45529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f45530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I0.p f45531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e f45532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f45533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final j f45534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final w0 f45535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final g f45536o;

    public /* synthetic */ H0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, e10, gVar);
    }

    public static /* synthetic */ H0 b(H0 h10, long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar, int i10, Object obj) {
        E e11;
        long jG = (i10 & 1) != 0 ? h10.g() : j10;
        long j14 = (i10 & 2) != 0 ? h10.f45523b : j11;
        r rVar2 = (i10 & 4) != 0 ? h10.f45524c : rVar;
        p pVar3 = (i10 & 8) != 0 ? h10.f45525d : pVar;
        q qVar2 = (i10 & 16) != 0 ? h10.f45526e : qVar;
        AbstractC0689h abstractC0689h2 = (i10 & 32) != 0 ? h10.f45527f : abstractC0689h;
        String str2 = (i10 & 64) != 0 ? h10.f45528g : str;
        long j15 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? h10.f45529h : j12;
        a aVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? h10.f45530i : aVar;
        I0.p pVar4 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? h10.f45531j : pVar2;
        e eVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? h10.f45532k : eVar;
        long j16 = jG;
        long j17 = (i10 & 2048) != 0 ? h10.f45533l : j13;
        j jVar2 = (i10 & 4096) != 0 ? h10.f45534m : jVar;
        w0 w0Var2 = (i10 & 8192) != 0 ? h10.f45535n : w0Var;
        j jVar3 = jVar2;
        if ((i10 & 16384) != 0) {
            h10.getClass();
            e11 = null;
        } else {
            e11 = e10;
        }
        return h10.a(j16, j14, rVar2, pVar3, qVar2, abstractC0689h2, str2, j15, aVar2, pVar4, eVar2, j17, jVar3, w0Var2, e11, (i10 & 32768) != 0 ? h10.f45536o : gVar);
    }

    public final H0 a(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar) {
        return new H0(Z.m(j10, g()) ? this.f45522a : o.f7333a.b(j10), j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, e10, gVar, (DefaultConstructorMarker) null);
    }

    public final float c() {
        return this.f45522a.a();
    }

    public final long d() {
        return this.f45533l;
    }

    public final a e() {
        return this.f45530i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h10 = (H0) obj;
        return v(h10) && w(h10);
    }

    public final P f() {
        return this.f45522a.i();
    }

    public final long g() {
        return this.f45522a.b();
    }

    public final g h() {
        return this.f45536o;
    }

    public int hashCode() {
        int iS = Z.s(g()) * 31;
        P pF = f();
        int iHashCode = (((((iS + (pF != null ? pF.hashCode() : 0)) * 31) + Float.hashCode(c())) * 31) + v.i(this.f45523b)) * 31;
        r rVar = this.f45524c;
        int iHashCode2 = (iHashCode + (rVar != null ? rVar.hashCode() : 0)) * 31;
        p pVar = this.f45525d;
        int iG = (iHashCode2 + (pVar != null ? p.g(pVar.i()) : 0)) * 31;
        q qVar = this.f45526e;
        int iF = (iG + (qVar != null ? q.f(qVar.h()) : 0)) * 31;
        AbstractC0689h abstractC0689h = this.f45527f;
        int iHashCode3 = (iF + (abstractC0689h != null ? abstractC0689h.hashCode() : 0)) * 31;
        String str = this.f45528g;
        int iHashCode4 = (((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + v.i(this.f45529h)) * 31;
        a aVar = this.f45530i;
        int iF2 = (iHashCode4 + (aVar != null ? a.f(aVar.h()) : 0)) * 31;
        I0.p pVar2 = this.f45531j;
        int iHashCode5 = (iF2 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31;
        e eVar = this.f45532k;
        int iHashCode6 = (((iHashCode5 + (eVar != null ? eVar.hashCode() : 0)) * 31) + Z.s(this.f45533l)) * 31;
        j jVar = this.f45534m;
        int iHashCode7 = (iHashCode6 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        w0 w0Var = this.f45535n;
        int iHashCode8 = (iHashCode7 + (w0Var != null ? w0Var.hashCode() : 0)) * 961;
        g gVar = this.f45536o;
        return iHashCode8 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final AbstractC0689h i() {
        return this.f45527f;
    }

    public final String j() {
        return this.f45528g;
    }

    public final long k() {
        return this.f45523b;
    }

    public final p l() {
        return this.f45525d;
    }

    public final q m() {
        return this.f45526e;
    }

    public final r n() {
        return this.f45524c;
    }

    public final long o() {
        return this.f45529h;
    }

    public final e p() {
        return this.f45532k;
    }

    public final E q() {
        return null;
    }

    public final w0 r() {
        return this.f45535n;
    }

    public final j s() {
        return this.f45534m;
    }

    public final o t() {
        return this.f45522a;
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) Z.t(g())) + ", brush=" + f() + ", alpha=" + c() + ", fontSize=" + ((Object) v.j(this.f45523b)) + ", fontWeight=" + this.f45524c + ", fontStyle=" + this.f45525d + ", fontSynthesis=" + this.f45526e + ", fontFamily=" + this.f45527f + ", fontFeatureSettings=" + this.f45528g + ", letterSpacing=" + ((Object) v.j(this.f45529h)) + ", baselineShift=" + this.f45530i + ", textGeometricTransform=" + this.f45531j + ", localeList=" + this.f45532k + ", background=" + ((Object) Z.t(this.f45533l)) + ", textDecoration=" + this.f45534m + ", shadow=" + this.f45535n + ", platformStyle=" + ((Object) null) + ", drawStyle=" + this.f45536o + ')';
    }

    public final I0.p u() {
        return this.f45531j;
    }

    public final boolean v(H0 h10) {
        if (this == h10) {
            return true;
        }
        return v.e(this.f45523b, h10.f45523b) && n.c(this.f45524c, h10.f45524c) && n.c(this.f45525d, h10.f45525d) && n.c(this.f45526e, h10.f45526e) && n.c(this.f45527f, h10.f45527f) && n.c(this.f45528g, h10.f45528g) && v.e(this.f45529h, h10.f45529h) && n.c(this.f45530i, h10.f45530i) && n.c(this.f45531j, h10.f45531j) && n.c(this.f45532k, h10.f45532k) && Z.m(this.f45533l, h10.f45533l) && n.c(null, null);
    }

    public final boolean w(H0 h10) {
        return n.c(this.f45522a, h10.f45522a) && n.c(this.f45534m, h10.f45534m) && n.c(this.f45535n, h10.f45535n) && n.c(this.f45536o, h10.f45536o);
    }

    public final H0 x(H0 h10) {
        return h10 == null ? this : J0.b(this, h10.f45522a.b(), h10.f45522a.i(), h10.f45522a.a(), h10.f45523b, h10.f45524c, h10.f45525d, h10.f45526e, h10.f45527f, h10.f45528g, h10.f45529h, h10.f45530i, h10.f45531j, h10.f45532k, h10.f45533l, h10.f45534m, h10.f45535n, null, h10.f45536o);
    }

    public /* synthetic */ H0(o oVar, long j10, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j11, a aVar, I0.p pVar2, e eVar, long j12, j jVar, w0 w0Var, E e10, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, j10, rVar, pVar, qVar, abstractC0689h, str, j11, aVar, pVar2, eVar, j12, jVar, w0Var, e10, gVar);
    }

    private H0(o oVar, long j10, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j11, a aVar, I0.p pVar2, e eVar, long j12, j jVar, w0 w0Var, E e10, g gVar) {
        this.f45522a = oVar;
        this.f45523b = j10;
        this.f45524c = rVar;
        this.f45525d = pVar;
        this.f45526e = qVar;
        this.f45527f = abstractC0689h;
        this.f45528g = str;
        this.f45529h = j11;
        this.f45530i = aVar;
        this.f45531j = pVar2;
        this.f45532k = eVar;
        this.f45533l = j12;
        this.f45534m = jVar;
        this.f45535n = w0Var;
        this.f45536o = gVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ H0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jE = (i10 & 1) != 0 ? Z.f19739b.e() : j10;
        long jA = (i10 & 2) != 0 ? v.f8105b.a() : j11;
        r rVar2 = (i10 & 4) != 0 ? null : rVar;
        p pVar3 = (i10 & 8) != 0 ? null : pVar;
        q qVar2 = (i10 & 16) != 0 ? null : qVar;
        AbstractC0689h abstractC0689h2 = (i10 & 32) != 0 ? null : abstractC0689h;
        String str2 = (i10 & 64) != 0 ? null : str;
        long jA2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? v.f8105b.a() : j12;
        a aVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : aVar;
        I0.p pVar4 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : pVar2;
        e eVar2 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : eVar;
        long jE2 = (i10 & 2048) != 0 ? Z.f19739b.e() : j13;
        j jVar2 = (i10 & 4096) != 0 ? null : jVar;
        long j14 = jE;
        w0 w0Var2 = (i10 & 8192) != 0 ? null : w0Var;
        E e11 = (i10 & 16384) != 0 ? null : e10;
        long j15 = jA;
        r rVar3 = rVar2;
        j jVar3 = jVar2;
        p pVar5 = pVar3;
        q qVar3 = qVar2;
        AbstractC0689h abstractC0689h3 = abstractC0689h2;
        String str3 = str2;
        long j16 = jA2;
        a aVar3 = aVar2;
        I0.p pVar6 = pVar4;
        e eVar3 = eVar2;
        long j17 = jE2;
        this(j14, j15, rVar3, pVar5, qVar3, abstractC0689h3, str3, j16, aVar3, pVar6, eVar3, j17, jVar3, w0Var2, e11, (i10 & 32768) != 0 ? null : gVar, (DefaultConstructorMarker) null);
    }

    private H0(long j10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar) {
        this(o.f7333a.b(j10), j11, rVar, pVar, qVar, abstractC0689h, str, j12, aVar, pVar2, eVar, j13, jVar, w0Var, e10, gVar, (DefaultConstructorMarker) null);
    }
}
