package com.facebook.react.uimanager;

import android.util.SparseBooleanArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.views.view.ReactViewManager;

/* JADX INFO: loaded from: classes2.dex */
public class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f29960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2107j0 f29961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f29962c = new SparseBooleanArray();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X f29963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29964b;

        a(X x10, int i10) {
            this.f29963a = x10;
            this.f29964b = i10;
        }
    }

    static {
        G5.b.a("NativeViewHierarchyOptimizer", G5.a.ERROR);
    }

    public G(v0 v0Var, C2107j0 c2107j0) {
        this.f29960a = v0Var;
        this.f29961b = c2107j0;
    }

    private void a(X x10, X x11, int i10) {
        A5.a.a(x11.U() != E.PARENT);
        for (int i11 = 0; i11 < x11.c(); i11++) {
            X xB = x11.b(i11);
            A5.a.a(xB.c0() == null);
            int iN = x10.n();
            if (xB.U() == E.NONE) {
                d(x10, xB, i10);
            } else {
                b(x10, xB, i10);
            }
            i10 += x10.n() - iN;
        }
    }

    private void b(X x10, X x11, int i10) {
        x10.p(x11, i10);
        this.f29960a.G(x10.N(), null, new y0[]{new y0(x11.N(), i10)}, null);
        if (x11.U() != E.PARENT) {
            a(x10, x11, i10 + 1);
        }
    }

    private void c(X x10, X x11, int i10) {
        int iM = x10.m(x10.b(i10));
        if (x10.U() != E.PARENT) {
            a aVarS = s(x10, iM);
            if (aVarS == null) {
                return;
            }
            X x12 = aVarS.f29963a;
            iM = aVarS.f29964b;
            x10 = x12;
        }
        if (x11.U() != E.NONE) {
            b(x10, x11, iM);
        } else {
            d(x10, x11, iM);
        }
    }

    private void d(X x10, X x11, int i10) {
        a(x10, x11, i10);
    }

    private void e(X x10) {
        int iN = x10.N();
        if (this.f29962c.get(iN)) {
            return;
        }
        this.f29962c.put(iN, true);
        int iA = x10.A();
        int iT = x10.t();
        for (X parent = x10.getParent(); parent != null && parent.U() != E.PARENT; parent = parent.getParent()) {
            if (!parent.Q()) {
                iA += Math.round(parent.C());
                iT += Math.round(parent.z());
            }
        }
        f(x10, iA, iT);
    }

    private void f(X x10, int i10, int i11) {
        if (x10.U() != E.NONE && x10.c0() != null) {
            this.f29960a.P(x10.b0().N(), x10.N(), i10, i11, x10.S(), x10.H(), x10.getLayoutDirection());
            return;
        }
        for (int i12 = 0; i12 < x10.c(); i12++) {
            X xB = x10.b(i12);
            int iN = xB.N();
            if (!this.f29962c.get(iN)) {
                this.f29962c.put(iN, true);
                f(xB, xB.A() + i10, xB.t() + i11);
            }
        }
    }

    public static void j(X x10) {
        x10.O();
    }

    private static boolean n(Z z10) {
        if (z10 == null) {
            return true;
        }
        if (z10.c("collapsable") && !z10.a("collapsable", true)) {
            return false;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = z10.d().keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            if (!P0.a(z10.d(), readableMapKeySetIteratorKeySetIterator.nextKey())) {
                return false;
            }
        }
        return true;
    }

    private void q(X x10, boolean z10) {
        if (x10.U() != E.PARENT) {
            for (int iC = x10.c() - 1; iC >= 0; iC--) {
                q(x10.b(iC), z10);
            }
        }
        X xC0 = x10.c0();
        if (xC0 != null) {
            int iO = xC0.o(x10);
            xC0.B(iO);
            this.f29960a.G(xC0.N(), new int[]{iO}, null, z10 ? new int[]{x10.N()} : null);
        }
    }

    private void r(X x10, Z z10) {
        X parent = x10.getParent();
        if (parent == null) {
            x10.F(false);
            return;
        }
        int iY = parent.Y(x10);
        parent.I(iY);
        q(x10, false);
        x10.F(false);
        this.f29960a.C(x10.T(), x10.N(), x10.w(), z10);
        parent.v(x10, iY);
        c(parent, x10, iY);
        for (int i10 = 0; i10 < x10.c(); i10++) {
            c(x10, x10.b(i10), i10);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Transitioning LayoutOnlyView - tag: ");
        sb2.append(x10.N());
        sb2.append(" - rootTag: ");
        sb2.append(x10.V());
        sb2.append(" - hasProps: ");
        sb2.append(z10 != null);
        sb2.append(" - tagsWithLayout.size: ");
        sb2.append(this.f29962c.size());
        p146k4.a.s("NativeViewHierarchyOptimizer", sb2.toString());
        A5.a.a(this.f29962c.size() == 0);
        e(x10);
        for (int i11 = 0; i11 < x10.c(); i11++) {
            e(x10.b(i11));
        }
        this.f29962c.clear();
    }

    private a s(X x10, int i10) {
        while (x10.U() != E.PARENT) {
            X parent = x10.getParent();
            if (parent == null) {
                return null;
            }
            i10 = i10 + (x10.U() == E.LEAF ? 1 : 0) + parent.m(x10);
            x10 = parent;
        }
        return new a(x10, i10);
    }

    public void g(X x10, C2113m0 c2113m0, Z z10) {
        x10.F(x10.w().equals(ReactViewManager.REACT_CLASS) && n(z10));
        if (x10.U() != E.NONE) {
            this.f29960a.C(c2113m0, x10.N(), x10.w(), z10);
        }
    }

    public void h(X x10) {
        if (x10.d0()) {
            r(x10, null);
        }
    }

    public void i(X x10, int[] iArr, int[] iArr2, y0[] y0VarArr, int[] iArr3) {
        boolean z10;
        for (int i10 : iArr2) {
            int i11 = 0;
            while (true) {
                if (i11 >= iArr3.length) {
                    z10 = false;
                    break;
                } else {
                    if (iArr3[i11] == i10) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
            }
            q(this.f29961b.c(i10), z10);
        }
        for (y0 y0Var : y0VarArr) {
            c(x10, this.f29961b.c(y0Var.f30350a), y0Var.f30351b);
        }
    }

    public void k(X x10, ReadableArray readableArray) {
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            c(x10, this.f29961b.c(readableArray.getInt(i10)), i10);
        }
    }

    public void l(X x10) {
        e(x10);
    }

    public void m(X x10, String str, Z z10) {
        if (x10.d0() && !n(z10)) {
            r(x10, z10);
        } else {
            if (x10.d0()) {
                return;
            }
            this.f29960a.Q(x10.N(), str, z10);
        }
    }

    public void o() {
        this.f29962c.clear();
    }

    void p(X x10) {
        this.f29962c.clear();
    }
}
