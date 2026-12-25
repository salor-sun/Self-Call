package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import p087g1.B;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f25469I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f25470J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    int[] f25471K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    View[] f25472L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    final SparseIntArray f25473M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    final SparseIntArray f25474N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    c f25475O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    final Rect f25476P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f25477Q;

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f25480a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f25481b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25482c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f25483d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (!this.f25483d) {
                return d(i10, i11);
            }
            int i12 = this.f25481b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iD = d(i10, i11);
            this.f25481b.put(i10, iD);
            return iD;
        }

        int c(int i10, int i11) {
            if (!this.f25482c) {
                return e(i10, i11);
            }
            int i12 = this.f25480a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iE = e(i10, i11);
            this.f25480a.put(i10, iE);
            return iE;
        }

        public int d(int i10, int i11) {
            int i12;
            int i13;
            int iC;
            int iA;
            if (!this.f25483d || (iA = a(this.f25481b, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                iC = 0;
            } else {
                i12 = this.f25481b.get(iA);
                i13 = iA + 1;
                iC = c(iA, i11) + f(iA);
                if (iC == i11) {
                    i12++;
                    iC = 0;
                }
            }
            int iF = f(i10);
            while (i13 < i10) {
                int iF2 = f(i13);
                iC += iF2;
                if (iC == i11) {
                    i12++;
                    iC = 0;
                } else if (iC > i11) {
                    i12++;
                    iC = iF2;
                }
                i13++;
            }
            return iC + iF > i11 ? i12 + 1 : i12;
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f25481b.clear();
        }

        public void h() {
            this.f25480a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f25469I = false;
        this.f25470J = -1;
        this.f25473M = new SparseIntArray();
        this.f25474N = new SparseIntArray();
        this.f25475O = new a();
        this.f25476P = new Rect();
        e3(RecyclerView.p.m0(context, attributeSet, i10, i11).f25701b);
    }

    private void N2(RecyclerView.v vVar, RecyclerView.A a10, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f25472L[i11];
            b bVar = (b) view.getLayoutParams();
            int iA3 = a3(vVar, a10, l0(view));
            bVar.f25479f = iA3;
            bVar.f25478e = i14;
            i14 += iA3;
            i11 += i13;
        }
    }

    private void O2() {
        int iO = O();
        for (int i10 = 0; i10 < iO; i10++) {
            b bVar = (b) N(i10).getLayoutParams();
            int iA = bVar.a();
            this.f25473M.put(iA, bVar.f());
            this.f25474N.put(iA, bVar.e());
        }
    }

    private void P2(int i10) {
        this.f25471K = Q2(this.f25471K, this.f25470J, i10);
    }

    static int[] Q2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void R2() {
        this.f25473M.clear();
        this.f25474N.clear();
    }

    private int S2(RecyclerView.A a10) {
        if (O() != 0 && a10.b() != 0) {
            X1();
            boolean zR2 = r2();
            View viewB2 = b2(!zR2, true);
            View viewA2 = a2(!zR2, true);
            if (viewB2 != null && viewA2 != null) {
                int iB = this.f25475O.b(l0(viewB2), this.f25470J);
                int iB2 = this.f25475O.b(l0(viewA2), this.f25470J);
                int iMax = this.f25497x ? Math.max(0, ((this.f25475O.b(a10.b() - 1, this.f25470J) + 1) - Math.max(iB, iB2)) - 1) : Math.max(0, Math.min(iB, iB2));
                if (zR2) {
                    return Math.round((iMax * (Math.abs(this.f25494u.d(viewA2) - this.f25494u.g(viewB2)) / ((this.f25475O.b(l0(viewA2), this.f25470J) - this.f25475O.b(l0(viewB2), this.f25470J)) + 1))) + (this.f25494u.m() - this.f25494u.g(viewB2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    private int T2(RecyclerView.A a10) {
        if (O() != 0 && a10.b() != 0) {
            X1();
            View viewB2 = b2(!r2(), true);
            View viewA2 = a2(!r2(), true);
            if (viewB2 != null && viewA2 != null) {
                if (!r2()) {
                    return this.f25475O.b(a10.b() - 1, this.f25470J) + 1;
                }
                return (int) (((this.f25494u.d(viewA2) - this.f25494u.g(viewB2)) / ((this.f25475O.b(l0(viewA2), this.f25470J) - this.f25475O.b(l0(viewB2), this.f25470J)) + 1)) * (this.f25475O.b(a10.b() - 1, this.f25470J) + 1));
            }
        }
        return 0;
    }

    private void U2(RecyclerView.v vVar, RecyclerView.A a10, LinearLayoutManager.a aVar, int i10) {
        boolean z10 = i10 == 1;
        int iZ2 = Z2(vVar, a10, aVar.f25501b);
        if (z10) {
            while (iZ2 > 0) {
                int i11 = aVar.f25501b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f25501b = i12;
                iZ2 = Z2(vVar, a10, i12);
            }
            return;
        }
        int iB = a10.b() - 1;
        int i13 = aVar.f25501b;
        while (i13 < iB) {
            int i14 = i13 + 1;
            int iZ3 = Z2(vVar, a10, i14);
            if (iZ3 <= iZ2) {
                break;
            }
            i13 = i14;
            iZ2 = iZ3;
        }
        aVar.f25501b = i13;
    }

    private void V2() {
        View[] viewArr = this.f25472L;
        if (viewArr == null || viewArr.length != this.f25470J) {
            this.f25472L = new View[this.f25470J];
        }
    }

    private int Y2(RecyclerView.v vVar, RecyclerView.A a10, int i10) {
        if (!a10.e()) {
            return this.f25475O.b(i10, this.f25470J);
        }
        int iF = vVar.f(i10);
        if (iF != -1) {
            return this.f25475O.b(iF, this.f25470J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int Z2(RecyclerView.v vVar, RecyclerView.A a10, int i10) {
        if (!a10.e()) {
            return this.f25475O.c(i10, this.f25470J);
        }
        int i11 = this.f25474N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = vVar.f(i10);
        if (iF != -1) {
            return this.f25475O.c(iF, this.f25470J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int a3(RecyclerView.v vVar, RecyclerView.A a10, int i10) {
        if (!a10.e()) {
            return this.f25475O.f(i10);
        }
        int i11 = this.f25473M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iF = vVar.f(i10);
        if (iF != -1) {
            return this.f25475O.f(iF);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void b3(float f10, int i10) {
        P2(Math.max(Math.round(f10 * this.f25470J), i10));
    }

    private void c3(View view, int i10, boolean z10) {
        int iP;
        int iP2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f25705b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iW2 = W2(bVar.f25478e, bVar.f25479f);
        if (this.f25492s == 1) {
            iP2 = RecyclerView.p.P(iW2, i10, i12, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iP = RecyclerView.p.P(this.f25494u.n(), c0(), i11, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iP3 = RecyclerView.p.P(iW2, i10, i11, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iP4 = RecyclerView.p.P(this.f25494u.n(), t0(), i12, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iP = iP3;
            iP2 = iP4;
        }
        d3(view, iP2, iP, z10);
    }

    private void d3(View view, int i10, int i11, boolean z10) {
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z10 ? L1(view, i10, i11, qVar) : J1(view, i10, i11, qVar)) {
            view.measure(i10, i11);
        }
    }

    private void f3() {
        int iB0;
        int iK0;
        if (p2() == 1) {
            iB0 = s0() - j0();
            iK0 = i0();
        } else {
            iB0 = b0() - h0();
            iK0 = k0();
        }
        P2(iB0 - iK0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.A a10) {
        return this.f25477Q ? T2(a10) : super.A(a10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        f3();
        V2();
        return super.A1(i10, vVar, a10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.A a10) {
        f3();
        V2();
        return super.C1(i10, vVar, a10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void E2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(Rect rect, int i10, int i11) {
        int iS;
        int iS2;
        if (this.f25471K == null) {
            super.G1(rect, i10, i11);
        }
        int iI0 = i0() + j0();
        int iK0 = k0() + h0();
        if (this.f25492s == 1) {
            iS2 = RecyclerView.p.s(i11, rect.height() + iK0, f0());
            int[] iArr = this.f25471K;
            iS = RecyclerView.p.s(i10, iArr[iArr.length - 1] + iI0, g0());
        } else {
            iS = RecyclerView.p.s(i10, rect.width() + iI0, g0());
            int[] iArr2 = this.f25471K;
            iS2 = RecyclerView.p.s(i11, iArr2[iArr2.length - 1] + iK0, f0());
        }
        F1(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return this.f25492s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q J(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View N0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.v r26, androidx.recyclerview.widget.RecyclerView.A r27) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.N0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.RecyclerView$A):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f25487D == null && !this.f25469I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(RecyclerView.v vVar, RecyclerView.A a10, B b10) {
        super.Q0(vVar, a10, b10);
        b10.u0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void R1(RecyclerView.A a10, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int iF = this.f25470J;
        for (int i10 = 0; i10 < this.f25470J && cVar.c(a10) && iF > 0; i10++) {
            int i11 = cVar.f25512d;
            cVar2.a(i11, Math.max(0, cVar.f25515g));
            iF -= this.f25475O.f(i11);
            cVar.f25512d += cVar.f25513e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int S(RecyclerView.v vVar, RecyclerView.A a10) {
        if (this.f25492s == 1) {
            return this.f25470J;
        }
        if (a10.b() < 1) {
            return 0;
        }
        return Y2(vVar, a10, a10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void T0(RecyclerView.v vVar, RecyclerView.A a10, View view, B b10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.S0(view, b10);
            return;
        }
        b bVar = (b) layoutParams;
        int iY2 = Y2(vVar, a10, bVar.a());
        if (this.f25492s == 0) {
            b10.x0(B.f.b(bVar.e(), bVar.f(), iY2, 1, false, false));
        } else {
            b10.x0(B.f.b(iY2, 1, bVar.e(), bVar.f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        this.f25475O.h();
        this.f25475O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView) {
        this.f25475O.h();
        this.f25475O.g();
    }

    int W2(int i10, int i11) {
        if (this.f25492s != 1 || !q2()) {
            int[] iArr = this.f25471K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f25471K;
        int i12 = this.f25470J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f25475O.h();
        this.f25475O.g();
    }

    public int X2() {
        return this.f25470J;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        this.f25475O.h();
        this.f25475O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f25475O.h();
        this.f25475O.g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.v vVar, RecyclerView.A a10) {
        if (a10.e()) {
            O2();
        }
        super.b1(vVar, a10);
        R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.A a10) {
        super.c1(a10);
        this.f25469I = false;
    }

    public void e3(int i10) {
        if (i10 == this.f25470J) {
            return;
        }
        this.f25469I = true;
        if (i10 >= 1) {
            this.f25470J = i10;
            this.f25475O.h();
            x1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View j2(RecyclerView.v vVar, RecyclerView.A a10, boolean z10, boolean z11) {
        int i10;
        int iO;
        int iO2 = O();
        int i11 = 1;
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
        }
        int iB = a10.b();
        X1();
        int iM = this.f25494u.m();
        int i12 = this.f25494u.i();
        View view = null;
        View view2 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            if (iL0 >= 0 && iL0 < iB && Z2(vVar, a10, iL0) == 0) {
                if (((RecyclerView.q) viewN.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewN;
                    }
                } else {
                    if (this.f25494u.g(viewN) < i12 && this.f25494u.d(viewN) >= iM) {
                        return viewN;
                    }
                    if (view == null) {
                        view = viewN;
                    }
                }
            }
            iO += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int o0(RecyclerView.v vVar, RecyclerView.A a10) {
        if (this.f25492s == 0) {
            return this.f25470J;
        }
        if (a10.b() < 1) {
            return 0;
        }
        return Y2(vVar, a10, a10.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void s2(RecyclerView.v vVar, RecyclerView.A a10, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int iI0;
        int iK0;
        int iF;
        int iF2;
        int i12;
        int iP;
        int iP2;
        View viewD;
        int iL = this.f25494u.l();
        boolean z10 = iL != 1073741824;
        int i13 = O() > 0 ? this.f25471K[this.f25470J] : 0;
        if (z10) {
            f3();
        }
        boolean z11 = cVar.f25513e == 1;
        int iZ2 = this.f25470J;
        if (!z11) {
            iZ2 = Z2(vVar, a10, cVar.f25512d) + a3(vVar, a10, cVar.f25512d);
        }
        int i14 = 0;
        while (i14 < this.f25470J && cVar.c(a10) && iZ2 > 0) {
            int i15 = cVar.f25512d;
            int iA3 = a3(vVar, a10, i15);
            if (iA3 > this.f25470J) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iA3 + " spans but GridLayoutManager has only " + this.f25470J + " spans.");
            }
            iZ2 -= iA3;
            if (iZ2 < 0 || (viewD = cVar.d(vVar)) == null) {
                break;
            }
            this.f25472L[i14] = viewD;
            i14++;
        }
        if (i14 == 0) {
            bVar.f25506b = true;
            return;
        }
        N2(vVar, a10, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.f25472L[i17];
            if (cVar.f25520l == null) {
                if (z11) {
                    i(view);
                } else {
                    j(view, 0);
                }
            } else if (z11) {
                g(view);
            } else {
                h(view, 0);
            }
            o(view, this.f25476P);
            c3(view, iL, false);
            int iE = this.f25494u.e(view);
            if (iE > i16) {
                i16 = iE;
            }
            float f11 = (this.f25494u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f25479f;
            if (f11 > f10) {
                f10 = f11;
            }
        }
        if (z10) {
            b3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.f25472L[i18];
                c3(view2, 1073741824, true);
                int iE2 = this.f25494u.e(view2);
                if (iE2 > i16) {
                    i16 = iE2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.f25472L[i19];
            if (this.f25494u.e(view3) != i16) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f25705b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int iW2 = W2(bVar2.f25478e, bVar2.f25479f);
                if (this.f25492s == 1) {
                    iP2 = RecyclerView.p.P(iW2, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    iP = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iP = RecyclerView.p.P(iW2, 1073741824, i20, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    iP2 = iMakeMeasureSpec;
                }
                d3(view3, iP2, iP, true);
            }
        }
        bVar.f25505a = i16;
        if (this.f25492s == 1) {
            if (cVar.f25514f == -1) {
                iF2 = cVar.f25510b;
                i12 = iF2 - i16;
            } else {
                i12 = cVar.f25510b;
                iF2 = i12 + i16;
            }
            iK0 = i12;
            iF = 0;
            iI0 = 0;
        } else {
            if (cVar.f25514f == -1) {
                i11 = cVar.f25510b;
                i10 = i11 - i16;
            } else {
                i10 = cVar.f25510b;
                i11 = i10 + i16;
            }
            iI0 = i10;
            iK0 = 0;
            iF = i11;
            iF2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.f25472L[i22];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f25492s != 1) {
                iK0 = this.f25471K[bVar3.f25478e] + k0();
                iF2 = this.f25494u.f(view4) + iK0;
            } else if (q2()) {
                iF = i0() + this.f25471K[this.f25470J - bVar3.f25478e];
                iI0 = iF - this.f25494u.f(view4);
            } else {
                iI0 = this.f25471K[bVar3.f25478e] + i0();
                iF = this.f25494u.f(view4) + iI0;
            }
            int i23 = iF2;
            int i24 = iK0;
            int i25 = iF;
            int i26 = iI0;
            D0(view4, i26, i24, i25, i23);
            iF2 = i23;
            iI0 = i26;
            iF = i25;
            iK0 = i24;
            if (bVar3.c() || bVar3.b()) {
                bVar.f25507c = true;
            }
            bVar.f25508d = view4.hasFocusable() | bVar.f25508d;
        }
        Arrays.fill(this.f25472L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void u2(RecyclerView.v vVar, RecyclerView.A a10, LinearLayoutManager.a aVar, int i10) {
        super.u2(vVar, a10, aVar, i10);
        f3();
        if (a10.b() > 0 && !a10.e()) {
            U2(vVar, a10, aVar, i10);
        }
        V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.A a10) {
        return this.f25477Q ? S2(a10) : super.w(a10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.A a10) {
        return this.f25477Q ? T2(a10) : super.x(a10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.A a10) {
        return this.f25477Q ? S2(a10) : super.z(a10);
    }

    public static class b extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25479f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25478e = -1;
            this.f25479f = 0;
        }

        public int e() {
            return this.f25478e;
        }

        public int f() {
            return this.f25479f;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f25478e = -1;
            this.f25479f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25478e = -1;
            this.f25479f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25478e = -1;
            this.f25479f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f25469I = false;
        this.f25470J = -1;
        this.f25473M = new SparseIntArray();
        this.f25474N = new SparseIntArray();
        this.f25475O = new a();
        this.f25476P = new Rect();
        e3(i10);
    }
}
