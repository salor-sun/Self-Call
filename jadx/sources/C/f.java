package C;

import B.A;
import B.B;
import B0.AbstractC0689h;
import K0.r;
import K0.t;
import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p338y0.C3206d;
import p338y0.C3224m;
import p338y0.C3230p;
import p338y0.M0;
import p338y0.N0;
import p338y0.R0;
import p338y0.S0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3206d f2259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC0689h.b f2260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f2265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f2266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private K0.d f2268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private R0 f2269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C3230p f2270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private t f2271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private N0 f2272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f2275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f2276r;

    private final class a implements K0.d {
    }

    public /* synthetic */ f(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, int i10, boolean z10, int i11, int i12, List list, A a10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3206d, r10, bVar, i10, z10, i11, i12, list, a10);
    }

    private final C3224m d(long j10, t tVar) {
        C3230p c3230pK = k(tVar);
        return new C3224m(c3230pK, c.a(j10, this.f2262d, this.f2261c, c3230pK.b()), c.b(this.f2262d, this.f2261c, this.f2263e), this.f2261c, null);
    }

    private final void f() {
        this.f2270l = null;
        this.f2272n = null;
        this.f2274p = -1;
        this.f2273o = -1;
        this.f2275q = null;
    }

    private final void g() {
        i(b.f2242a.d());
        this.f2270l = null;
        this.f2272n = null;
        this.f2274p = -1;
        this.f2273o = -1;
    }

    private final boolean h(N0 n10, long j10, t tVar) {
        if (n10 == null || n10.v().l().a() || tVar != n10.k().d()) {
            return true;
        }
        if (K0.b.f(j10, n10.k().a())) {
            return false;
        }
        return K0.b.l(j10) != K0.b.l(n10.k().a()) || K0.b.n(j10) != K0.b.n(n10.k().a()) || ((float) K0.b.k(j10)) < n10.v().k() || n10.v().i();
    }

    private final void i(long j10) {
        this.f2276r = j10 | (this.f2276r << 2);
    }

    private final C3230p k(t tVar) {
        C3230p c3230p = this.f2270l;
        if (c3230p == null || tVar != this.f2271m || c3230p.a()) {
            this.f2271m = tVar;
            C3206d c3206d = this.f2259a;
            R0 r0C = S0.c(this.f2269k, tVar);
            K0.d dVar = this.f2268j;
            n.d(dVar);
            AbstractC0689h.b bVar = this.f2260b;
            List listL = this.f2265g;
            if (listL == null) {
                listL = AbstractC1199u.l();
            }
            c3230p = new C3230p(c3206d, r0C, listL, dVar, bVar);
        }
        this.f2270l = c3230p;
        return c3230p;
    }

    private final void l(R0 r10) {
        boolean zG = r10.G(this.f2269k);
        this.f2269k = r10;
        if (zG) {
            return;
        }
        g();
    }

    private final N0 m(t tVar, long j10, C3224m c3224m) {
        float fMin = Math.min(c3224m.l().b(), c3224m.B());
        C3206d c3206d = this.f2259a;
        R0 r10 = this.f2269k;
        List listL = this.f2265g;
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        int i10 = this.f2263e;
        boolean z10 = this.f2262d;
        int i11 = this.f2261c;
        K0.d dVar = this.f2268j;
        n.d(dVar);
        return new N0(new M0(c3206d, r10, listL, i10, z10, i11, dVar, tVar, this.f2260b, j10, (DefaultConstructorMarker) null), c3224m, K0.c.d(j10, r.c((((long) B.a(fMin)) << 32) | (((long) B.a(c3224m.k())) & 4294967295L))), null);
    }

    private final long o(long j10, t tVar) {
        d.a aVar = d.f2247h;
        d dVar = this.f2266h;
        R0 r10 = this.f2269k;
        K0.d dVar2 = this.f2268j;
        n.d(dVar2);
        d dVarA = aVar.a(dVar, tVar, r10, dVar2, this.f2260b);
        this.f2266h = dVarA;
        return dVarA.c(j10, this.f2264f);
    }

    public final K0.d a() {
        return this.f2268j;
    }

    public final N0 b() {
        return this.f2272n;
    }

    public final N0 c() {
        N0 n10 = this.f2272n;
        if (n10 != null) {
            return n10;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final boolean e(long j10, t tVar) {
        i(b.f2242a.a());
        if (this.f2264f > 1) {
            j10 = o(j10, tVar);
        }
        if (h(this.f2272n, j10, tVar)) {
            this.f2272n = m(tVar, j10, d(j10, tVar));
            return true;
        }
        N0 n10 = this.f2272n;
        n.d(n10);
        if (K0.b.f(j10, n10.k().a())) {
            return false;
        }
        N0 n11 = this.f2272n;
        n.d(n11);
        this.f2272n = m(tVar, j10, n11.v());
        return true;
    }

    public final void j(K0.d dVar) {
        K0.d dVar2 = this.f2268j;
        long jD = dVar != null ? C.a.d(dVar) : C.a.f2240a.a();
        if (dVar2 == null) {
            this.f2268j = dVar;
            this.f2267i = jD;
        } else if (dVar == null || !C.a.e(this.f2267i, jD)) {
            this.f2268j = dVar;
            this.f2267i = jD;
            i(b.f2242a.b());
            f();
        }
    }

    public final void n(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, int i10, boolean z10, int i11, int i12, List list, A a10) {
        this.f2259a = c3206d;
        l(r10);
        this.f2260b = bVar;
        this.f2261c = i10;
        this.f2262d = z10;
        this.f2263e = i11;
        this.f2264f = i12;
        this.f2265g = list;
        i(b.f2242a.c());
        f();
    }

    public String toString() {
        M0 m0K;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MultiParagraphLayoutCache(textLayoutResult=");
        Object objA = "null";
        sb2.append(this.f2272n != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) C.a.h(this.f2267i));
        sb2.append(", history=");
        sb2.append(this.f2276r);
        sb2.append(", constraints=");
        N0 n10 = this.f2272n;
        if (n10 != null && (m0K = n10.k()) != null) {
            objA = K0.b.a(m0K.a());
        }
        sb2.append(objA);
        sb2.append(')');
        return sb2.toString();
    }

    private f(C3206d c3206d, R0 r10, AbstractC0689h.b bVar, int i10, boolean z10, int i11, int i12, List list, A a10) {
        this.f2259a = c3206d;
        this.f2260b = bVar;
        this.f2261c = i10;
        this.f2262d = z10;
        this.f2263e = i11;
        this.f2264f = i12;
        this.f2265g = list;
        this.f2267i = C.a.f2240a.a();
        this.f2269k = r10;
        this.f2273o = -1;
        this.f2274p = -1;
    }
}
