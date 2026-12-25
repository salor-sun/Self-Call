package p338y0;

import D0.a;
import F0.b;
import I0.h;
import I0.j;
import K0.c;
import Ma.D;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.M;
import p001a0.P;
import p001a0.S;
import p001a0.o0;
import p001a0.w0;
import p026bb.A;
import p026bb.B;
import p029c0.f;
import p029c0.g;

/* JADX INFO: renamed from: y0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3224m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3230p f45630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f45633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f45634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f45636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f45637h;

    public /* synthetic */ C3224m(C3230p c3230p, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3230p, j10, i10, i11);
    }

    public static /* synthetic */ void F(C3224m c3224m, S s10, P p10, float f10, w0 w0Var, j jVar, g gVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = Float.NaN;
        }
        c3224m.E(s10, p10, f10, (i11 & 8) != 0 ? null : w0Var, (i11 & 16) != 0 ? null : jVar, (i11 & 32) != 0 ? null : gVar, (i11 & 64) != 0 ? f.f27561h.a() : i10);
    }

    private final void G(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < e().i().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        a.a("offset(" + i10 + ") is out of bounds [0, " + e().length() + ')');
    }

    private final void H(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= e().i().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        a.a("offset(" + i10 + ") is out of bounds [0, " + e().length() + ']');
    }

    private final void I(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f45635f) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        a.a("lineIndex(" + i10 + ") is out of bounds [0, " + this.f45635f + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D d(long j10, float[] fArr, B b10, A a10, C3241v c3241v) {
        long jB = Q0.b(c3241v.n(c3241v.f() > P0.j(j10) ? c3241v.f() : P0.j(j10)), c3241v.n(c3241v.b() < P0.i(j10) ? c3241v.b() : P0.i(j10)));
        c3241v.e().n(jB, fArr, b10.f27315q);
        int iH = b10.f27315q + (P0.h(jB) * 4);
        for (int i10 = b10.f27315q; i10 < iH; i10 += 4) {
            int i11 = i10 + 1;
            float f10 = fArr[i11];
            float f11 = a10.f27314q;
            fArr[i11] = f10 + f11;
            int i12 = i10 + 3;
            fArr[i12] = fArr[i12] + f11;
        }
        b10.f27315q = iH;
        a10.f27314q += c3241v.e().getHeight();
        return D.f10906a;
    }

    private final C3206d e() {
        return this.f45630a.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D z(o0 o0Var, int i10, int i11, C3241v c3241v) {
        o0.f(o0Var, c3241v.j(c3241v.e().k(c3241v.n(i10), c3241v.n(i11))), 0L, 2, null);
        return D.f10906a;
    }

    public final List A() {
        return this.f45636g;
    }

    public final float B() {
        return this.f45633d;
    }

    public final void C(S s10, long j10, w0 w0Var, j jVar, g gVar, int i10) {
        s10.l();
        List list = this.f45637h;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3241v c3241v = (C3241v) list.get(i11);
            c3241v.e().m(s10, j10, w0Var, jVar, gVar, i10);
            s10.f(0.0f, c3241v.e().getHeight());
        }
        s10.g();
    }

    public final void E(S s10, P p10, float f10, w0 w0Var, j jVar, g gVar, int i10) {
        b.a(this, s10, p10, f10, w0Var, jVar, gVar, i10);
    }

    public final float[] c(final long j10, final float[] fArr, int i10) {
        G(P0.j(j10));
        H(P0.i(j10));
        final B b10 = new B();
        b10.f27315q = i10;
        final A a10 = new A();
        AbstractC3235s.f(this.f45637h, j10, new Function1() { // from class: y0.k
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C3224m.d(j10, fArr, b10, a10, (C3241v) obj);
            }
        });
        return fArr;
    }

    public final h f(int i10) {
        H(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(i10 == e().length() ? AbstractC1199u.n(this.f45637h) : AbstractC3235s.b(this.f45637h, i10));
        return c3241v.e().q(c3241v.n(i10));
    }

    public final Z.g g(int i10) {
        G(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.b(this.f45637h, i10));
        return c3241v.i(c3241v.e().t(c3241v.n(i10)));
    }

    public final Z.g h(int i10) {
        H(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(i10 == e().length() ? AbstractC1199u.n(this.f45637h) : AbstractC3235s.b(this.f45637h, i10));
        return c3241v.i(c3241v.e().c(c3241v.n(i10)));
    }

    public final boolean i() {
        return this.f45632c;
    }

    public final float j() {
        if (this.f45637h.isEmpty()) {
            return 0.0f;
        }
        return ((C3241v) this.f45637h.get(0)).e().d();
    }

    public final float k() {
        return this.f45634e;
    }

    public final C3230p l() {
        return this.f45630a;
    }

    public final float m() {
        if (this.f45637h.isEmpty()) {
            return 0.0f;
        }
        C3241v c3241v = (C3241v) AbstractC1199u.v0(this.f45637h);
        return c3241v.m(c3241v.e().o());
    }

    public final float n(int i10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.m(c3241v.e().s(c3241v.o(i10)));
    }

    public final int o() {
        return this.f45635f;
    }

    public final int p(int i10, boolean z10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.k(c3241v.e().f(c3241v.o(i10), z10));
    }

    public final int q(int i10) {
        int iB;
        if (i10 >= e().length()) {
            iB = AbstractC1199u.n(this.f45637h);
        } else {
            iB = i10 < 0 ? 0 : AbstractC3235s.b(this.f45637h, i10);
        }
        C3241v c3241v = (C3241v) this.f45637h.get(iB);
        return c3241v.l(c3241v.e().p(c3241v.n(i10)));
    }

    public final int r(float f10) {
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.e(this.f45637h, f10));
        return c3241v.d() == 0 ? c3241v.g() : c3241v.l(c3241v.e().j(c3241v.p(f10)));
    }

    public final float s(int i10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.e().l(c3241v.o(i10));
    }

    public final float t(int i10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.e().h(c3241v.o(i10));
    }

    public final int u(int i10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.k(c3241v.e().e(c3241v.o(i10)));
    }

    public final float v(int i10) {
        I(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(AbstractC3235s.d(this.f45637h, i10));
        return c3241v.m(c3241v.e().b(c3241v.o(i10)));
    }

    public final h w(int i10) {
        H(i10);
        C3241v c3241v = (C3241v) this.f45637h.get(i10 == e().length() ? AbstractC1199u.n(this.f45637h) : AbstractC3235s.b(this.f45637h, i10));
        return c3241v.e().a(c3241v.n(i10));
    }

    public final List x() {
        return this.f45637h;
    }

    public final o0 y(final int i10, final int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= e().i().length())) {
            a.a("Start(" + i10 + ") or End(" + i11 + ") is out of range [0.." + e().i().length() + "), or start > end!");
        }
        if (i10 == i11) {
            return M.a();
        }
        final o0 o0VarA = M.a();
        AbstractC3235s.f(this.f45637h, Q0.b(i10, i11), new Function1() { // from class: y0.l
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C3224m.z(o0VarA, i10, i11, (C3241v) obj);
            }
        });
        return o0VarA;
    }

    private C3224m(C3230p c3230p, long j10, int i10, int i11) {
        this.f45630a = c3230p;
        this.f45631b = i10;
        boolean z10 = true;
        if (!(K0.b.n(j10) == 0 && K0.b.m(j10) == 0)) {
            a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List listH = c3230p.h();
        int size = listH.size();
        int i12 = 0;
        float f10 = 0.0f;
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                z10 = false;
                break;
            }
            C3243w c3243w = (C3243w) listH.get(i13);
            InterfaceC3239u interfaceC3239uC = AbstractC3246z.c(c3243w.b(), c.b(0, K0.b.l(j10), 0, K0.b.g(j10) ? p111hb.g.e(K0.b.k(j10) - AbstractC3246z.d(f10), 0) : K0.b.k(j10), 5, null), this.f45631b - i12, i11);
            float height = f10 + interfaceC3239uC.getHeight();
            int iG = i12 + interfaceC3239uC.g();
            arrayList.add(new C3241v(interfaceC3239uC, c3243w.c(), c3243w.a(), i12, iG, f10, height));
            if (interfaceC3239uC.i() || (iG == this.f45631b && i13 != AbstractC1199u.n(this.f45630a.h()))) {
                i12 = iG;
                f10 = height;
                break;
            } else {
                i13++;
                i12 = iG;
                f10 = height;
            }
        }
        this.f45634e = f10;
        this.f45635f = i12;
        this.f45632c = z10;
        this.f45637h = arrayList;
        this.f45633d = K0.b.l(j10);
        List arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            C3241v c3241v = (C3241v) arrayList.get(i14);
            List listU = c3241v.e().u();
            ArrayList arrayList3 = new ArrayList(listU.size());
            int size3 = listU.size();
            for (int i15 = 0; i15 < size3; i15++) {
                Z.g gVar = (Z.g) listU.get(i15);
                arrayList3.add(gVar != null ? c3241v.i(gVar) : null);
            }
            AbstractC1199u.B(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.f45630a.i().size()) {
            int size4 = this.f45630a.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i16 = 0; i16 < size4; i16++) {
                arrayList4.add(null);
            }
            arrayList2 = AbstractC1199u.F0(arrayList2, arrayList4);
        }
        this.f45636g = arrayList2;
    }
}
