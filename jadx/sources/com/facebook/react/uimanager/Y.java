package com.facebook.react.uimanager;

import com.facebook.yoga.YogaValue;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Y implements X {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final com.facebook.yoga.c f30143x = C2095d0.f30172a.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f30145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2113m0 f30147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30148e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f30150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Y f30151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Y f30152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f30153j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Y f30155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f30156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f30157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f30158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f30159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f30160q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float[] f30162s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.facebook.yoga.r f30164u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f30165v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f30166w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30149f = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f30154k = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean[] f30163t = new boolean[9];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C2109k0 f30161r = new C2109k0(0.0f);

    static {
        G5.b.a("ReactShadowNodeImpl", G5.a.ERROR);
    }

    public Y() {
        float[] fArr = new float[9];
        this.f30162s = fArr;
        if (Q()) {
            this.f30164u = null;
            return;
        }
        com.facebook.yoga.r rVarA = (com.facebook.yoga.r) R0.b().b();
        rVarA = rVarA == null ? com.facebook.yoga.s.a(f30143x) : rVarA;
        this.f30164u = rVarA;
        rVarA.B(this);
        Arrays.fill(fArr, Float.NaN);
    }

    private int n0() {
        E eU = U();
        if (eU == E.NONE) {
            return this.f30154k;
        }
        if (eU == E.LEAF) {
            return this.f30154k + 1;
        }
        return 1;
    }

    private void t1(int i10) {
        if (U() != E.PARENT) {
            for (Y parent = getParent(); parent != null; parent = parent.getParent()) {
                parent.f30154k += i10;
                if (parent.U() == E.PARENT) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    private void u1() {
        for (int i10 = 0; i10 <= 8; i10++) {
            if (i10 == 0 || i10 == 2 || i10 == 4 || i10 == 5) {
                if (com.facebook.yoga.g.a(this.f30162s[i10]) && com.facebook.yoga.g.a(this.f30162s[6]) && com.facebook.yoga.g.a(this.f30162s[8])) {
                    this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30161r.b(i10));
                } else if (this.f30163t[i10]) {
                    this.f30164u.h0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
                } else {
                    this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
                }
            } else if (i10 == 1 || i10 == 3) {
                if (com.facebook.yoga.g.a(this.f30162s[i10]) && com.facebook.yoga.g.a(this.f30162s[7]) && com.facebook.yoga.g.a(this.f30162s[8])) {
                    this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30161r.b(i10));
                } else if (this.f30163t[i10]) {
                    this.f30164u.h0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
                } else {
                    this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
                }
            } else if (com.facebook.yoga.g.a(this.f30162s[i10])) {
                this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30161r.b(i10));
            } else if (this.f30163t[i10]) {
                this.f30164u.h0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
            } else {
                this.f30164u.g0(com.facebook.yoga.j.f(i10), this.f30162s[i10]);
            }
        }
    }

    @Override // com.facebook.react.uimanager.X
    public int A() {
        return this.f30157n;
    }

    public void A0(v0 v0Var) {
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public Y I(int i10) {
        ArrayList arrayList = this.f30150g;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i10 + " out of bounds: node has no children");
        }
        Y y10 = (Y) arrayList.remove(i10);
        y10.f30151h = null;
        if (this.f30164u != null && !w0()) {
            this.f30164u.r(i10);
        }
        y0();
        int iN0 = y10.n0();
        this.f30154k -= iN0;
        t1(-iN0);
        return y10;
    }

    @Override // com.facebook.react.uimanager.X
    public final float C() {
        return this.f30164u.k();
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final Y B(int i10) {
        A5.a.c(this.f30156m);
        Y y10 = (Y) this.f30156m.remove(i10);
        y10.f30155l = null;
        return y10;
    }

    public void D0(com.facebook.yoga.a aVar) {
        this.f30164u.u(aVar);
    }

    public void E0(com.facebook.yoga.a aVar) {
        this.f30164u.v(aVar);
    }

    @Override // com.facebook.react.uimanager.X
    public final void F(boolean z10) {
        A5.a.b(getParent() == null, "Must remove from no opt parent first");
        A5.a.b(this.f30155l == null, "Must remove from native parent first");
        A5.a.b(n() == 0, "Must remove all native children first");
        this.f30153j = z10;
    }

    public void F0(com.facebook.yoga.a aVar) {
        this.f30164u.w(aVar);
    }

    @Override // com.facebook.react.uimanager.X
    public final void G(Z z10) {
        D0.g(this, z10);
        z0();
    }

    public void G0(com.facebook.yoga.b bVar) {
        this.f30164u.y(bVar);
    }

    @Override // com.facebook.react.uimanager.X
    public int H() {
        return this.f30160q;
    }

    public void H0(int i10, float f10) {
        this.f30164u.A(com.facebook.yoga.j.f(i10), f10);
    }

    public void I0(float f10) {
        this.f30164u.M(com.facebook.yoga.m.COLUMN, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void J() {
        if (!Q()) {
            this.f30164u.e();
        } else if (getParent() != null) {
            getParent().J();
        }
    }

    public void J0(float f10) {
        this.f30164u.N(com.facebook.yoga.m.COLUMN, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final void K(String str) {
        this.f30145b = str;
    }

    public void K0(int i10, float f10) {
        this.f30161r.c(i10, f10);
        u1();
    }

    @Override // com.facebook.react.uimanager.X
    public final YogaValue L() {
        return this.f30164u.f();
    }

    public void L0(com.facebook.yoga.i iVar) {
        this.f30164u.D(iVar);
    }

    @Override // com.facebook.react.uimanager.X
    public Iterable M() {
        if (v0()) {
            return null;
        }
        return this.f30150g;
    }

    public void M0(float f10) {
        this.f30164u.F(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final int N() {
        return this.f30144a;
    }

    public void N0() {
        this.f30164u.G();
    }

    @Override // com.facebook.react.uimanager.X
    public final void O() {
        ArrayList arrayList = this.f30156m;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Y) this.f30156m.get(size)).f30155l = null;
            }
            this.f30156m.clear();
        }
    }

    public void O0(float f10) {
        this.f30164u.H(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void P() {
        Z(Float.NaN, Float.NaN);
    }

    public void P0(com.facebook.yoga.l lVar) {
        this.f30164u.I(lVar);
    }

    @Override // com.facebook.react.uimanager.X
    public boolean Q() {
        return false;
    }

    public void Q0(com.facebook.yoga.x xVar) {
        this.f30164u.o0(xVar);
    }

    @Override // com.facebook.react.uimanager.X
    public void R(float f10) {
        this.f30164u.l0(f10);
    }

    public void R0(float f10) {
        this.f30164u.M(com.facebook.yoga.m.ALL, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public int S() {
        return this.f30159p;
    }

    public void S0(float f10) {
        this.f30164u.M(com.facebook.yoga.m.ALL, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final C2113m0 T() {
        return (C2113m0) A5.a.c(this.f30147d);
    }

    public void T0(com.facebook.yoga.n nVar) {
        this.f30164u.S(nVar);
    }

    @Override // com.facebook.react.uimanager.X
    public E U() {
        if (Q() || d0()) {
            return E.NONE;
        }
        return p0() ? E.LEAF : E.PARENT;
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final void x(Y y10) {
        this.f30152i = y10;
    }

    @Override // com.facebook.react.uimanager.X
    public final int V() {
        A5.a.a(this.f30146c != 0);
        return this.f30146c;
    }

    public void V0(int i10, float f10) {
        this.f30164u.T(com.facebook.yoga.j.f(i10), f10);
    }

    @Override // com.facebook.react.uimanager.X
    public boolean W(float f10, float f11) {
        if (!o0()) {
            return false;
        }
        float fC = C();
        float fZ = z();
        float f12 = f10 + fC;
        int iRound = Math.round(f12);
        float f13 = f11 + fZ;
        int iRound2 = Math.round(f13);
        return (Math.round(fC) == this.f30157n && Math.round(fZ) == this.f30158o && Math.round(f12 + e0()) - iRound == this.f30159p && Math.round(f13 + h()) - iRound2 == this.f30160q) ? false : true;
    }

    public void W0(int i10) {
        this.f30164u.U(com.facebook.yoga.j.f(i10));
    }

    @Override // com.facebook.react.uimanager.X
    public final boolean X() {
        return this.f30148e;
    }

    public void X0(int i10, float f10) {
        this.f30164u.V(com.facebook.yoga.j.f(i10), f10);
    }

    public void Y0(com.facebook.yoga.o oVar) {
        this.f30164u.a0(oVar);
    }

    @Override // com.facebook.react.uimanager.X
    public void Z(float f10, float f11) {
        this.f30164u.d(f10, f11);
    }

    public void Z0(com.facebook.yoga.u uVar) {
        this.f30164u.f0(uVar);
    }

    @Override // com.facebook.react.uimanager.X
    public void a() {
        com.facebook.yoga.r rVar = this.f30164u;
        if (rVar != null) {
            rVar.t();
            R0.b().a(this.f30164u);
        }
    }

    @Override // com.facebook.react.uimanager.X
    public void a0(G g10) {
    }

    public void a1(int i10, float f10) {
        this.f30162s[i10] = f10;
        this.f30163t[i10] = !com.facebook.yoga.g.a(f10);
        u1();
    }

    public void b1(int i10, float f10) {
        this.f30164u.i0(com.facebook.yoga.j.f(i10), f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final int c() {
        ArrayList arrayList = this.f30150g;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public void c1(int i10, float f10) {
        this.f30164u.j0(com.facebook.yoga.j.f(i10), f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final void d() {
        this.f30149f = false;
        if (o0()) {
            x0();
        }
    }

    @Override // com.facebook.react.uimanager.X
    public final boolean d0() {
        return this.f30153j;
    }

    public void d1(com.facebook.yoga.v vVar) {
        this.f30164u.k0(vVar);
    }

    @Override // com.facebook.react.uimanager.X
    public void e(float f10) {
        this.f30164u.O(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final float e0() {
        return this.f30164u.j();
    }

    public void e1(float f10) {
        this.f30164u.M(com.facebook.yoga.m.ROW, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void f(int i10, int i11) {
        this.f30165v = Integer.valueOf(i10);
        this.f30166w = Integer.valueOf(i11);
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void v(Y y10, int i10) {
        if (this.f30150g == null) {
            this.f30150g = new ArrayList(4);
        }
        this.f30150g.add(i10, y10);
        y10.f30151h = this;
        if (this.f30164u != null && !w0()) {
            com.facebook.yoga.r rVar = y10.f30164u;
            if (rVar == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + y10.toString() + "' to a '" + toString() + "')");
            }
            this.f30164u.c(rVar, i10);
        }
        y0();
        int iN0 = y10.n0();
        this.f30154k += iN0;
        t1(iN0);
    }

    public void f1(float f10) {
        this.f30164u.N(com.facebook.yoga.m.ROW, f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void g(com.facebook.yoga.h hVar) {
        this.f30164u.C(hVar);
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final void p(Y y10, int i10) {
        A5.a.a(U() == E.PARENT);
        A5.a.a(y10.U() != E.NONE);
        if (this.f30156m == null) {
            this.f30156m = new ArrayList(4);
        }
        this.f30156m.add(i10, y10);
        y10.f30155l = this;
    }

    public void g1(float f10) {
        this.f30164u.x(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public Integer getHeightMeasureSpec() {
        return this.f30166w;
    }

    @Override // com.facebook.react.uimanager.X
    public final com.facebook.yoga.h getLayoutDirection() {
        return this.f30164u.g();
    }

    @Override // com.facebook.react.uimanager.X
    public Integer getWidthMeasureSpec() {
        return this.f30165v;
    }

    @Override // com.facebook.react.uimanager.X
    public final float h() {
        return this.f30164u.h();
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final Y b(int i10) {
        ArrayList arrayList = this.f30150g;
        if (arrayList != null) {
            return (Y) arrayList.get(i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index " + i10 + " out of bounds: node has no children");
    }

    public void h1() {
        this.f30164u.Q();
    }

    @Override // com.facebook.react.uimanager.X
    public final boolean i() {
        return this.f30149f || o0() || t0();
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final Y b0() {
        Y y10 = this.f30152i;
        return y10 != null ? y10 : c0();
    }

    public void i1(float f10) {
        this.f30164u.R(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void j(float f10, float f11, v0 v0Var, G g10) {
        if (this.f30149f) {
            A0(v0Var);
        }
        if (o0()) {
            float fC = C();
            float fZ = z();
            float f12 = f10 + fC;
            int iRound = Math.round(f12);
            float f13 = f11 + fZ;
            int iRound2 = Math.round(f13);
            int iRound3 = Math.round(f12 + e0());
            int iRound4 = Math.round(f13 + h());
            int iRound5 = Math.round(fC);
            int iRound6 = Math.round(fZ);
            int i10 = iRound3 - iRound;
            int i11 = iRound4 - iRound2;
            boolean z10 = (iRound5 == this.f30157n && iRound6 == this.f30158o && i10 == this.f30159p && i11 == this.f30160q) ? false : true;
            this.f30157n = iRound5;
            this.f30158o = iRound6;
            this.f30159p = i10;
            this.f30160q = i11;
            if (z10) {
                if (g10 != null) {
                    g10.l(this);
                } else {
                    v0Var.P(getParent().N(), N(), A(), t(), S(), H(), getLayoutDirection());
                }
            }
        }
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final int m(Y y10) {
        int iN0 = 0;
        for (int i10 = 0; i10 < c(); i10++) {
            Y yB = b(i10);
            if (y10 == yB) {
                return iN0;
            }
            iN0 += yB.n0();
        }
        throw new RuntimeException("Child " + y10.N() + " was not a child of " + this.f30144a);
    }

    public void j1(float f10) {
        this.f30164u.W(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void k() {
        if (c() == 0) {
            return;
        }
        int iN0 = 0;
        for (int iC = c() - 1; iC >= 0; iC--) {
            if (this.f30164u != null && !w0()) {
                this.f30164u.r(iC);
            }
            Y yB = b(iC);
            yB.f30151h = null;
            iN0 += yB.n0();
            yB.a();
        }
        ((ArrayList) A5.a.c(this.f30150g)).clear();
        y0();
        this.f30154k -= iN0;
        t1(-iN0);
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final Y c0() {
        return this.f30155l;
    }

    public void k1(float f10) {
        this.f30164u.X(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void l(int i10, float f10) {
        this.f30162s[i10] = f10;
        this.f30163t[i10] = false;
        u1();
    }

    public final float l0(int i10) {
        return this.f30164u.i(com.facebook.yoga.j.f(i10));
    }

    public void l1(float f10) {
        this.f30164u.Y(f10);
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final Y getParent() {
        return this.f30151h;
    }

    public void m1(float f10) {
        this.f30164u.Z(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final int n() {
        ArrayList arrayList = this.f30156m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public void n1(float f10) {
        this.f30164u.b0(f10);
    }

    public final boolean o0() {
        com.facebook.yoga.r rVar = this.f30164u;
        return rVar != null && rVar.n();
    }

    public void o1(float f10) {
        this.f30164u.c0(f10);
    }

    public boolean p0() {
        return false;
    }

    public void p1(float f10) {
        this.f30164u.d0(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public final void q(int i10) {
        this.f30146c = i10;
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final int Y(Y y10) {
        ArrayList arrayList = this.f30150g;
        if (arrayList == null) {
            return -1;
        }
        return arrayList.indexOf(y10);
    }

    public void q1(float f10) {
        this.f30164u.e0(f10);
    }

    @Override // com.facebook.react.uimanager.X
    public void r(C2113m0 c2113m0) {
        this.f30147d = c2113m0;
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final int o(Y y10) {
        A5.a.c(this.f30156m);
        return this.f30156m.indexOf(y10);
    }

    public void r1() {
        this.f30164u.m0();
    }

    @Override // com.facebook.react.uimanager.X
    public final YogaValue s() {
        return this.f30164u.m();
    }

    @Override // com.facebook.react.uimanager.X
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public boolean E(Y y10) {
        for (Y parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent == y10) {
                return true;
            }
        }
        return false;
    }

    public void s1(float f10) {
        this.f30164u.n0(f10);
    }

    public void setFlex(float f10) {
        this.f30164u.E(f10);
    }

    public void setFlexGrow(float f10) {
        this.f30164u.K(f10);
    }

    public void setFlexShrink(float f10) {
        this.f30164u.L(f10);
    }

    public void setShouldNotifyOnLayout(boolean z10) {
        this.f30148e = z10;
    }

    @Override // com.facebook.react.uimanager.X
    public int t() {
        return this.f30158o;
    }

    public final boolean t0() {
        com.facebook.yoga.r rVar = this.f30164u;
        return rVar != null && rVar.o();
    }

    public String toString() {
        return "[" + this.f30145b + " " + N() + "]";
    }

    @Override // com.facebook.react.uimanager.X
    public void u(Object obj) {
    }

    public boolean u0() {
        return this.f30164u.p();
    }

    public boolean v0() {
        return false;
    }

    @Override // com.facebook.react.uimanager.X
    public final String w() {
        return (String) A5.a.c(this.f30145b);
    }

    public boolean w0() {
        return u0();
    }

    public final void x0() {
        com.facebook.yoga.r rVar = this.f30164u;
        if (rVar != null) {
            rVar.q();
        }
    }

    @Override // com.facebook.react.uimanager.X
    public void y(int i10) {
        this.f30144a = i10;
    }

    public void y0() {
        if (this.f30149f) {
            return;
        }
        this.f30149f = true;
        Y parent = getParent();
        if (parent != null) {
            parent.y0();
        }
    }

    @Override // com.facebook.react.uimanager.X
    public final float z() {
        return this.f30164u.l();
    }

    public void z0() {
    }
}
