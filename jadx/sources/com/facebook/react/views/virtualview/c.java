package com.facebook.react.views.virtualview;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.uimanager.V;
import com.facebook.react.views.scroll.o;
import com.facebook.react.views.scroll.q;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.facebook.react.views.view.g implements o.i, o.f, View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private f f30963L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private i f30964M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private com.facebook.react.views.virtualview.a f30965N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private double f30966O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final boolean f30967P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final boolean f30968Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final ViewTreeObserver.OnWindowFocusChangeListener f30969R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private View f30970S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Rect f30971T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Rect f30972U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Rect f30973V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f30974W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f30975a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f30976b0;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30977a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.Prerender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.Hidden.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30977a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        n.g(context, "context");
        this.f30964M = i.Unknown;
        this.f30966O = Q5.b.B();
        this.f30967P = Q5.b.q();
        this.f30968Q = Q5.b.s();
        this.f30969R = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.facebook.react.views.virtualview.b
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z10) {
                c.S(this.f30962a, z10);
            }
        };
        this.f30971T = new Rect();
        this.f30972U = new Rect();
        this.f30973V = new Rect();
    }

    private final void M() {
        U(false);
    }

    private final void N(boolean z10) {
        View view;
        boolean zT;
        f fVar;
        if (this.f30965N == null || (view = this.f30970S) == null) {
            return;
        }
        if (this.f30976b0) {
            V();
        }
        this.f30972U.set(getLeft() + this.f30974W, getTop() + this.f30975a0, getRight() + this.f30974W, getBottom() + this.f30975a0);
        view.getDrawingRect(this.f30973V);
        if ((this.f30972U.width() == 0 && this.f30972U.height() == 0) || this.f30973V.isEmpty()) {
            if (getDebugLogEnabled$ReactAndroid_release()) {
                if (d.f30978a) {
                    String str = "empty rects target=" + this.f30972U.toShortString() + " threshold=" + this.f30973V.toShortString();
                    p146k4.a.b("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                    return;
                }
                String str2 = "empty rects target=" + this.f30972U.toShortString() + " threshold=" + this.f30973V.toShortString();
                p146k4.a.I("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str2) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                return;
            }
            return;
        }
        if (z10) {
            if (!this.f30971T.isEmpty() && n.c(this.f30971T, this.f30972U)) {
                if (getDebugLogEnabled$ReactAndroid_release()) {
                    if (d.f30978a) {
                        p146k4.a.b("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) "no rect change") + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                        return;
                    }
                    p146k4.a.I("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) "no rect change") + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
                    return;
                }
                return;
            }
            this.f30971T.set(this.f30972U);
        }
        if (T(this.f30972U, this.f30973V)) {
            fVar = (!this.f30968Q || hasWindowFocus()) ? f.Visible : f.Prerender;
        } else {
            if (this.f30966O > 0.0d) {
                Rect rect = this.f30973V;
                rect.inset((int) (((double) (-rect.width())) * this.f30966O), (int) (((double) (-this.f30973V.height())) * this.f30966O));
                zT = T(this.f30972U, this.f30973V);
            } else {
                zT = false;
            }
            if (zT) {
                fVar = f.Prerender;
            } else {
                fVar = f.Hidden;
                this.f30973V.setEmpty();
            }
        }
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (d.f30978a) {
                String str3 = "mode=" + this.f30963L + " target=" + this.f30972U.toShortString() + " threshold=" + this.f30973V.toShortString();
                p146k4.a.b("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str3) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            } else {
                String str4 = "mode=" + this.f30963L + " target=" + this.f30972U.toShortString() + " threshold=" + this.f30973V.toShortString();
                p146k4.a.I("ReactVirtualView:dispatchOnModeChangeIfNeeded", ((Object) str4) + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            }
        }
        f fVar2 = this.f30963L;
        if (fVar == fVar2) {
            return;
        }
        this.f30963L = fVar;
        R(fVar2, fVar);
    }

    private final void P(f fVar) {
        com.facebook.react.views.virtualview.a aVar = this.f30965N;
        if (aVar != null) {
            aVar.a(fVar, this.f30972U, this.f30973V, false);
        }
    }

    private final void Q(f fVar) {
        com.facebook.react.views.virtualview.a aVar = this.f30965N;
        if (aVar != null) {
            aVar.a(fVar, this.f30972U, this.f30973V, true);
        }
    }

    private final void R(f fVar, f fVar2) {
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (d.f30978a) {
                int id = getId();
                String nativeId$ReactAndroid_release = getNativeId$ReactAndroid_release();
                p146k4.a.b("ReactVirtualView:Mode change", ((Object) (fVar + "->" + fVar2)) + " [" + id + "][" + nativeId$ReactAndroid_release + "]");
            } else {
                int id2 = getId();
                String nativeId$ReactAndroid_release2 = getNativeId$ReactAndroid_release();
                p146k4.a.I("ReactVirtualView:Mode change", ((Object) (fVar + "->" + fVar2)) + " [" + id2 + "][" + nativeId$ReactAndroid_release2 + "]");
            }
        }
        E6.a.c(0L, "VirtualView::mode change " + fVar + " -> " + fVar2 + ", nativeID=" + getNativeId$ReactAndroid_release());
        int i10 = a.f30977a[fVar2.ordinal()];
        if (i10 == 1) {
            i iVar = this.f30964M;
            if (iVar == i.Unknown || fVar != f.Prerender || iVar != i.Rendered) {
                Q(f.Visible);
            }
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new Ma.n();
            }
            P(f.Hidden);
        } else if (fVar != f.Visible) {
            P(f.Prerender);
        }
        E6.a.i(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(c cVar, boolean z10) {
        cVar.N(false);
    }

    private final boolean T(Rect rect, Rect rect2) {
        return rect.top < rect2.bottom && rect2.top < rect.bottom && rect.left < rect2.right && rect2.left < rect.right;
    }

    private final ViewGroup U(boolean z10) {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof com.facebook.react.views.scroll.h) {
                return (ViewGroup) parent;
            }
            if (parent instanceof com.facebook.react.views.scroll.g) {
                return (ViewGroup) parent;
            }
            if (parent instanceof V) {
                return null;
            }
            if (parent instanceof View) {
                View view = (View) parent;
                view.removeOnLayoutChangeListener(this);
                if (z10) {
                    view.addOnLayoutChangeListener(this);
                }
            }
        }
        return null;
    }

    private final void V() {
        View view = this.f30970S;
        if (view == null) {
            return;
        }
        this.f30974W = 0;
        this.f30975a0 = 0;
        this.f30976b0 = false;
        for (ViewParent parent = getParent(); parent != null && !n.c(parent, view); parent = parent.getParent()) {
            if (parent instanceof View) {
                View view2 = (View) parent;
                this.f30974W += view2.getLeft();
                this.f30975a0 += view2.getTop();
            }
        }
    }

    private final ViewGroup getParentScrollView() {
        return U(true);
    }

    public final void O() {
        ViewGroup parentScrollView = getParentScrollView();
        if (parentScrollView != null) {
            this.f30976b0 = true;
            o.f(this);
            o.e(this);
        } else {
            parentScrollView = null;
        }
        this.f30970S = parentScrollView;
        if (getDebugLogEnabled$ReactAndroid_release()) {
            if (d.f30978a) {
                p146k4.a.b("ReactVirtualView:onAttachedToWindow", ((Object) "") + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            } else {
                p146k4.a.I("ReactVirtualView:onAttachedToWindow", ((Object) "") + " [" + getId() + "][" + getNativeId$ReactAndroid_release() + "]");
            }
        }
        if (this.f30968Q) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.f30969R);
        }
        N(false);
    }

    @Override // com.facebook.react.views.scroll.o.i
    public void d(ViewGroup viewGroup) {
        if (n.c(viewGroup, this.f30970S)) {
            N(false);
        }
    }

    @Override // com.facebook.react.views.scroll.o.i
    public void f(ViewGroup viewGroup, q qVar, float f10, float f11) {
        if (n.c(viewGroup, this.f30970S)) {
            N(false);
        }
    }

    public final boolean getDebugLogEnabled$ReactAndroid_release() {
        return this.f30967P;
    }

    public final boolean getDetectWindowFocus$ReactAndroid_release() {
        return this.f30968Q;
    }

    public final f getMode$ReactAndroid_release() {
        return this.f30963L;
    }

    public final com.facebook.react.views.virtualview.a getModeChangeEmitter$ReactAndroid_release() {
        return this.f30965N;
    }

    public final String getNativeId$ReactAndroid_release() {
        Object tag = getTag(AbstractC2079l.f29590H);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final double getPrerenderRatio$ReactAndroid_release() {
        return this.f30966O;
    }

    public final i getRenderState$ReactAndroid_release() {
        return this.f30964M;
    }

    @Override // com.facebook.react.views.scroll.o.f
    public void h(ViewGroup viewGroup) {
        n.g(viewGroup, "scrollView");
        if (n.c(viewGroup, this.f30970S)) {
            this.f30976b0 = true;
            N(false);
        }
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        O();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o.B(this);
        o.y(this);
        if (this.f30968Q) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.f30969R);
        }
        M();
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.f30976b0 = true;
            N(false);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f30976b0 = (!this.f30976b0 && i14 == i10 && i15 == i11) ? false : true;
        N(true);
    }

    public final void setMode$ReactAndroid_release(f fVar) {
        this.f30963L = fVar;
    }

    public final void setModeChangeEmitter$ReactAndroid_release(com.facebook.react.views.virtualview.a aVar) {
        this.f30965N = aVar;
    }

    public final void setPrerenderRatio$ReactAndroid_release(double d10) {
        this.f30966O = d10;
    }

    public final void setRenderState$ReactAndroid_release(i iVar) {
        n.g(iVar, "<set-?>");
        this.f30964M = iVar;
    }

    @Override // com.facebook.react.views.view.g
    public void x() {
        o.B(this);
        o.y(this);
        M();
        this.f30963L = null;
        this.f30965N = null;
        this.f30971T.setEmpty();
        this.f30970S = null;
        this.f30974W = 0;
        this.f30975a0 = 0;
        this.f30976b0 = false;
    }
}
