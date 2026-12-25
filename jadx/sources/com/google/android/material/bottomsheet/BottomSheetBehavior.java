package com.google.android.material.bottomsheet;

import B7.i;
import B7.j;
import T7.k;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.D0;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p087g1.B;
import p087g1.E;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f31976i0 = j.f1578j;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f31977A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final h f31978B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ValueAnimator f31979C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f31980D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    int f31981E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f31982F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    float f31983G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    int f31984H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    float f31985I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f31986J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f31987K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f31988L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f31989M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f31990N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    p185n1.c f31991O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f31992P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f31993Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f31994R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f31995S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f31996T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    int f31997U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    int f31998V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    WeakReference f31999W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    WeakReference f32000X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    WeakReference f32001Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final ArrayList f32002Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32003a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private VelocityTracker f32004a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32005b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    O7.b f32006b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32007c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    int f32008c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32009d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f32010d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32011e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f32012e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32013f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map f32014f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32015g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    final SparseIntArray f32016g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32017h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final p185n1.c.AbstractC0525c f32018h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private T7.g f32020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f32021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f32022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f32023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f32024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f32028r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f32029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f32030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f32031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f32032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32034x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f32035y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private k f32036z;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f32037q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f32038r;

        a(View view, int i10) {
            this.f32037q = view;
            this.f32038r = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.a1(this.f32037q, this.f32038r, false);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f32020j != null) {
                BottomSheetBehavior.this.f32020j.X(fFloatValue);
            }
        }
    }

    class c implements p.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f32041a;

        c(boolean z10) {
            this.f32041a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.p.c
        public D0 a(View view, D0 d10, p.d dVar) {
            boolean z10;
            X0.b bVarF = d10.f(D0.n.h());
            X0.b bVarF2 = d10.f(D0.n.e());
            BottomSheetBehavior.this.f32034x = bVarF.f18410b;
            boolean zH = p.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f32026p) {
                BottomSheetBehavior.this.f32033w = d10.j();
                paddingBottom = dVar.f32616d + BottomSheetBehavior.this.f32033w;
            }
            if (BottomSheetBehavior.this.f32027q) {
                paddingLeft = (zH ? dVar.f32615c : dVar.f32613a) + bVarF.f18409a;
            }
            if (BottomSheetBehavior.this.f32028r) {
                paddingRight = (zH ? dVar.f32613a : dVar.f32615c) + bVarF.f18411c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f32030t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = bVarF.f18409a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f32031u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = bVarF.f18411c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f32032v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = bVarF.f18410b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f32041a) {
                BottomSheetBehavior.this.f32024n = bVarF2.f18412d;
            }
            if (!BottomSheetBehavior.this.f32026p && !this.f32041a) {
                return d10;
            }
            BottomSheetBehavior.this.f1(false);
            return d10;
        }
    }

    class d extends p185n1.c.AbstractC0525c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f32043a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f31998V + bottomSheetBehavior.n0()) / 2;
        }

        @Override // p185n1.c.AbstractC0525c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // p185n1.c.AbstractC0525c
        public int b(View view, int i10, int i11) {
            return p002a1.a.b(i10, BottomSheetBehavior.this.n0(), e(view));
        }

        @Override // p185n1.c.AbstractC0525c
        public int e(View view) {
            return BottomSheetBehavior.this.f0() ? BottomSheetBehavior.this.f31998V : BottomSheetBehavior.this.f31984H;
        }

        @Override // p185n1.c.AbstractC0525c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f31988L) {
                BottomSheetBehavior.this.T0(1);
            }
        }

        @Override // p185n1.c.AbstractC0525c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.k0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p185n1.c.AbstractC0525c
        public void l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f31986J && bottomSheetBehavior.X0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f32011e) || n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f32005b || Math.abs(view.getTop() - BottomSheetBehavior.this.n0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f31982F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f32005b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f31982F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f31984H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.Y0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f31984H) || BottomSheetBehavior.this.Y0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f31981E) < Math.abs(top - BottomSheetBehavior.this.f31984H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f32005b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f31982F) >= Math.abs(top2 - BottomSheetBehavior.this.f31984H) || BottomSheetBehavior.this.Y0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f32005b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f32043a;
                if (BottomSheetBehavior.this.Y0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.V0(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f31998V)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f31982F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.a1(view, i10, bottomSheetBehavior4.Z0());
        }

        @Override // p185n1.c.AbstractC0525c
        public boolean m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f31989M;
            if (i11 == 1 || bottomSheetBehavior.f32012e0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f32008c0 == i10) {
                WeakReference weakReference = bottomSheetBehavior.f32001Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f32043a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f31999W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class e implements E {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f32045a;

        e(int i10) {
            this.f32045a = i10;
        }

        @Override // p087g1.E
        public boolean a(View view, E.a aVar) {
            BottomSheetBehavior.this.S0(this.f32045a);
            return true;
        }
    }

    public static abstract class f {
        void a(View view) {
        }

        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);
    }

    public BottomSheetBehavior() {
        this.f32003a = 0;
        this.f32005b = true;
        this.f32007c = false;
        this.f32022l = -1;
        this.f32023m = -1;
        this.f31978B = new h(this, null);
        this.f31983G = 0.5f;
        this.f31985I = -1.0f;
        this.f31988L = true;
        this.f31989M = 4;
        this.f31990N = 4;
        this.f31995S = 0.1f;
        this.f32002Z = new ArrayList();
        this.f32010d0 = -1;
        this.f32016g0 = new SparseIntArray();
        this.f32018h0 = new d();
    }

    private void B0(View view, B.a aVar, int i10) {
        AbstractC1735a0.i0(view, aVar, null, h0(i10));
    }

    private void C0() {
        this.f32008c0 = -1;
        this.f32010d0 = -1;
        VelocityTracker velocityTracker = this.f32004a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f32004a0 = null;
        }
    }

    private void D0(g gVar) {
        int i10 = this.f32003a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f32013f = gVar.f32048t;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f32005b = gVar.f32049u;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f31986J = gVar.f32050v;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f31987K = gVar.f32051w;
        }
    }

    private void E0(View view, Runnable runnable) {
        if (y0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void U0(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || v0() || this.f32015g) ? false : true;
        if (this.f32026p || this.f32027q || this.f32028r || this.f32030t || this.f32031u || this.f32032v || z10) {
            p.b(view, new c(z10));
        }
    }

    private boolean W0() {
        if (this.f31991O != null) {
            return this.f31988L || this.f31989M == 1;
        }
        return false;
    }

    private int X(View view, int i10, int i11) {
        return AbstractC1735a0.c(view, view.getResources().getString(i10), h0(i11));
    }

    private void Z() {
        int iD0 = d0();
        if (this.f32005b) {
            this.f31984H = Math.max(this.f31998V - iD0, this.f31981E);
        } else {
            this.f31984H = this.f31998V - iD0;
        }
    }

    private float a0(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(View view, int i10, boolean z10) {
        int iR0 = r0(i10);
        p185n1.c cVar = this.f31991O;
        if (cVar == null || (!z10 ? cVar.Q(view, view.getLeft(), iR0) : cVar.O(view.getLeft(), iR0))) {
            T0(i10);
            return;
        }
        T0(2);
        d1(i10, true);
        this.f31978B.c(i10);
    }

    private void b0() {
        this.f31982F = (int) (this.f31998V * (1.0f - this.f31983G));
    }

    private void b1() {
        WeakReference weakReference = this.f31999W;
        if (weakReference != null) {
            c1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f32000X;
        if (weakReference2 != null) {
            c1((View) weakReference2.get(), 1);
        }
    }

    private float c0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f32020j == null || (weakReference = this.f31999W) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f31999W.get();
        if (!t0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(a0(this.f32020j.E(), rootWindowInsets.getRoundedCorner(0)), a0(this.f32020j.F(), rootWindowInsets.getRoundedCorner(1)));
    }

    private void c1(View view, int i10) {
        if (view == null) {
            return;
        }
        g0(view, i10);
        if (!this.f32005b && this.f31989M != 6) {
            this.f32016g0.put(i10, X(view, i.f1543a, 6));
        }
        if (this.f31986J && x0() && this.f31989M != 5) {
            B0(view, B.a.f35648y, 5);
        }
        int i11 = this.f31989M;
        if (i11 == 3) {
            B0(view, B.a.f35647x, this.f32005b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            B0(view, B.a.f35646w, this.f32005b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            B0(view, B.a.f35647x, 4);
            B0(view, B.a.f35646w, 3);
        }
    }

    private int d0() {
        int i10;
        if (this.f32015g) {
            return Math.min(Math.max(this.f32017h, this.f31998V - ((this.f31997U * 9) / 16)), this.f31996T) + this.f32033w;
        }
        return (this.f32025o || this.f32026p || (i10 = this.f32024n) <= 0) ? this.f32013f + this.f32033w : Math.max(this.f32013f, i10 + this.f32019i);
    }

    private void d1(int i10, boolean z10) {
        boolean zU0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f31977A == (zU0 = u0()) || this.f32020j == null) {
            return;
        }
        this.f31977A = zU0;
        if (!z10 || (valueAnimator = this.f31979C) == null) {
            ValueAnimator valueAnimator2 = this.f31979C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f31979C.cancel();
            }
            this.f32020j.X(this.f31977A ? c0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f31979C.reverse();
        } else {
            this.f31979C.setFloatValues(this.f32020j.w(), zU0 ? c0() : 1.0f);
            this.f31979C.start();
        }
    }

    private float e0(int i10) {
        float f10;
        float fN0;
        int i11 = this.f31984H;
        if (i10 > i11 || i11 == n0()) {
            int i12 = this.f31984H;
            f10 = i12 - i10;
            fN0 = this.f31998V - i12;
        } else {
            int i13 = this.f31984H;
            f10 = i13 - i10;
            fN0 = i13 - n0();
        }
        return f10 / fN0;
    }

    private void e1(boolean z10) {
        Map map;
        WeakReference weakReference = this.f31999W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f32014f0 != null) {
                    return;
                } else {
                    this.f32014f0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f31999W.get()) {
                    if (z10) {
                        this.f32014f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f32007c) {
                            AbstractC1735a0.v0(childAt, 4);
                        }
                    } else if (this.f32007c && (map = this.f32014f0) != null && map.containsKey(childAt)) {
                        AbstractC1735a0.v0(childAt, ((Integer) this.f32014f0.get(childAt)).intValue());
                    }
                }
            }
            if (!z10) {
                this.f32014f0 = null;
            } else if (this.f32007c) {
                ((View) this.f31999W.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0() {
        return w0() && x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(boolean z10) {
        View view;
        if (this.f31999W != null) {
            Z();
            if (this.f31989M != 4 || (view = (View) this.f31999W.get()) == null) {
                return;
            }
            if (z10) {
                S0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    private void g0(View view, int i10) {
        if (view == null) {
            return;
        }
        AbstractC1735a0.g0(view, 524288);
        AbstractC1735a0.g0(view, 262144);
        AbstractC1735a0.g0(view, 1048576);
        int i11 = this.f32016g0.get(i10, -1);
        if (i11 != -1) {
            AbstractC1735a0.g0(view, i11);
            this.f32016g0.delete(i10);
        }
    }

    private E h0(int i10) {
        return new e(i10);
    }

    private void i0(Context context) {
        if (this.f32036z == null) {
            return;
        }
        T7.g gVar = new T7.g(this.f32036z);
        this.f32020j = gVar;
        gVar.L(context);
        ColorStateList colorStateList = this.f32021k;
        if (colorStateList != null) {
            this.f32020j.W(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f32020j.setTint(typedValue.data);
    }

    private void j0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c0(), 1.0f);
        this.f31979C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f31979C.addUpdateListener(new b());
    }

    private int m0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    private int r0(int i10) {
        if (i10 == 3) {
            return n0();
        }
        if (i10 == 4) {
            return this.f31984H;
        }
        if (i10 == 5) {
            return this.f31998V;
        }
        if (i10 == 6) {
            return this.f31982F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    private float s0() {
        VelocityTracker velocityTracker = this.f32004a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f32009d);
        return this.f32004a0.getYVelocity(this.f32008c0);
    }

    private boolean t0() {
        WeakReference weakReference = this.f31999W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f31999W.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    private boolean u0() {
        if (this.f31989M == 3) {
            return this.f32035y || t0();
        }
        return false;
    }

    private boolean y0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && AbstractC1735a0.Q(view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.f31993Q = 0;
        this.f31994R = false;
        return (i10 & 2) != 0;
    }

    public void A0(f fVar) {
        this.f32002Z.remove(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference weakReference;
        int i11 = 3;
        if (view.getTop() == n0()) {
            T0(3);
            return;
        }
        if (!z0() || ((weakReference = this.f32001Y) != null && view2 == weakReference.get() && this.f31994R)) {
            if (this.f31993Q > 0) {
                if (!this.f32005b && view.getTop() > this.f31982F) {
                    i11 = 6;
                }
            } else if (this.f31986J && X0(view, s0())) {
                i11 = 5;
            } else if (this.f31993Q == 0) {
                int top = view.getTop();
                if (!this.f32005b) {
                    int i12 = this.f31982F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f31984H)) {
                            if (Y0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f31984H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f31981E) >= Math.abs(top - this.f31984H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f32005b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f31982F) < Math.abs(top2 - this.f31984H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            a1(view, i11, false);
            this.f31994R = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f31989M == 1 && actionMasked == 0) {
            return true;
        }
        if (W0()) {
            this.f31991O.F(motionEvent);
        }
        if (actionMasked == 0) {
            C0();
        }
        if (this.f32004a0 == null) {
            this.f32004a0 = VelocityTracker.obtain();
        }
        this.f32004a0.addMovement(motionEvent);
        if (W0() && actionMasked == 2 && !this.f31992P && Math.abs(this.f32010d0 - motionEvent.getY()) > this.f31991O.z()) {
            this.f31991O.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f31992P;
    }

    public void F0(boolean z10) {
        this.f31988L = z10;
    }

    public void G0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f31980D = i10;
        d1(this.f31989M, true);
    }

    public void H0(boolean z10) {
        if (this.f32005b == z10) {
            return;
        }
        this.f32005b = z10;
        if (this.f31999W != null) {
            Z();
        }
        T0((this.f32005b && this.f31989M == 6) ? 3 : this.f31989M);
        d1(this.f31989M, true);
        b1();
    }

    public void I0(boolean z10) {
        this.f32025o = z10;
    }

    public void J0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f31983G = f10;
        if (this.f31999W != null) {
            b0();
        }
    }

    public void K0(boolean z10) {
        if (this.f31986J != z10) {
            this.f31986J = z10;
            if (!z10 && this.f31989M == 5) {
                S0(4);
            }
            b1();
        }
    }

    public void L0(int i10) {
        this.f32023m = i10;
    }

    public void M0(int i10) {
        this.f32022l = i10;
    }

    public void N0(int i10) {
        O0(i10, false);
    }

    public final void O0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f32015g) {
                return;
            } else {
                this.f32015g = true;
            }
        } else {
            if (!this.f32015g && this.f32013f == i10) {
                return;
            }
            this.f32015g = false;
            this.f32013f = Math.max(0, i10);
        }
        f1(z10);
    }

    public void P0(int i10) {
        this.f32003a = i10;
    }

    public void Q0(int i10) {
        this.f32011e = i10;
    }

    public void R0(boolean z10) {
        this.f31987K = z10;
    }

    public void S0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f31986J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f32005b && r0(i10) <= this.f31981E) ? 3 : i10;
        WeakReference weakReference = this.f31999W;
        if (weakReference == null || weakReference.get() == null) {
            T0(i10);
        } else {
            View view = (View) this.f31999W.get();
            E0(view, new a(view, i11));
        }
    }

    void T0(int i10) {
        View view;
        if (this.f31989M == i10) {
            return;
        }
        this.f31989M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f31986J && i10 == 5)) {
            this.f31990N = i10;
        }
        WeakReference weakReference = this.f31999W;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            e1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            e1(false);
        }
        d1(i10, true);
        for (int i11 = 0; i11 < this.f32002Z.size(); i11++) {
            ((f) this.f32002Z.get(i11)).c(view, i10);
        }
        b1();
    }

    public boolean V0(long j10, float f10) {
        return false;
    }

    boolean X0(View view, float f10) {
        if (this.f31987K) {
            return true;
        }
        if (x0() && view.getTop() >= this.f31984H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f31995S)) - ((float) this.f31984H)) / ((float) d0()) > 0.5f;
        }
        return false;
    }

    public void Y(f fVar) {
        if (this.f32002Z.contains(fVar)) {
            return;
        }
        this.f32002Z.add(fVar);
    }

    public boolean Y0() {
        return false;
    }

    public boolean Z0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f31999W = null;
        this.f31991O = null;
        this.f32006b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f31999W = null;
        this.f31991O = null;
        this.f32006b0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        p185n1.c cVar;
        if (!view.isShown() || !this.f31988L) {
            this.f31992P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            C0();
        }
        if (this.f32004a0 == null) {
            this.f32004a0 = VelocityTracker.obtain();
        }
        this.f32004a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f32010d0 = (int) motionEvent.getY();
            if (this.f31989M != 2) {
                WeakReference weakReference = this.f32001Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.C(view2, x10, this.f32010d0)) {
                    this.f32008c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f32012e0 = true;
                }
            }
            this.f31992P = this.f32008c0 == -1 && !coordinatorLayout.C(view, x10, this.f32010d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f32012e0 = false;
            this.f32008c0 = -1;
            if (this.f31992P) {
                this.f31992P = false;
                return false;
            }
        }
        if (!this.f31992P && (cVar = this.f31991O) != null && cVar.P(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f32001Y;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f31992P || this.f31989M == 1 || coordinatorLayout.C(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f31991O == null || (i10 = this.f32010d0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f31991O.z())) ? false : true;
    }

    void k0(int i10) {
        View view = (View) this.f31999W.get();
        if (view == null || this.f32002Z.isEmpty()) {
            return;
        }
        float fE0 = e0(i10);
        for (int i11 = 0; i11 < this.f32002Z.size(); i11++) {
            ((f) this.f32002Z.get(i11)).b(view, fE0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (AbstractC1735a0.w(coordinatorLayout) && !AbstractC1735a0.w(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f31999W == null) {
            this.f32017h = coordinatorLayout.getResources().getDimensionPixelSize(B7.c.f1398i);
            U0(view);
            AbstractC1735a0.H0(view, new com.google.android.material.bottomsheet.a(view));
            this.f31999W = new WeakReference(view);
            this.f32006b0 = new O7.b(view);
            T7.g gVar = this.f32020j;
            if (gVar != null) {
                AbstractC1735a0.q0(view, gVar);
                T7.g gVar2 = this.f32020j;
                float fU = this.f31985I;
                if (fU == -1.0f) {
                    fU = AbstractC1735a0.u(view);
                }
                gVar2.V(fU);
            } else {
                ColorStateList colorStateList = this.f32021k;
                if (colorStateList != null) {
                    AbstractC1735a0.r0(view, colorStateList);
                }
            }
            b1();
            if (AbstractC1735a0.x(view) == 0) {
                AbstractC1735a0.v0(view, 1);
            }
        }
        if (this.f31991O == null) {
            this.f31991O = p185n1.c.o(coordinatorLayout, this.f32018h0);
        }
        int top = view.getTop();
        coordinatorLayout.K(view, i10);
        this.f31997U = coordinatorLayout.getWidth();
        this.f31998V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f31996T = height;
        int iMin = this.f31998V;
        int i11 = iMin - height;
        int i12 = this.f32034x;
        if (i11 < i12) {
            if (this.f32029s) {
                int i13 = this.f32023m;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f31996T = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f32023m;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.f31996T = iMin2;
            }
        }
        this.f31981E = Math.max(0, this.f31998V - this.f31996T);
        b0();
        Z();
        int i15 = this.f31989M;
        if (i15 == 3) {
            AbstractC1735a0.X(view, n0());
        } else if (i15 == 6) {
            AbstractC1735a0.X(view, this.f31982F);
        } else if (this.f31986J && i15 == 5) {
            AbstractC1735a0.X(view, this.f31998V);
        } else if (i15 == 4) {
            AbstractC1735a0.X(view, this.f31984H);
        } else if (i15 == 1 || i15 == 2) {
            AbstractC1735a0.X(view, top - view.getTop());
        }
        d1(this.f31989M, false);
        this.f32001Y = new WeakReference(l0(view));
        for (int i16 = 0; i16 < this.f32002Z.size(); i16++) {
            ((f) this.f32002Z.get(i16)).a(view);
        }
        return true;
    }

    View l0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (AbstractC1735a0.S(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewL0 = l0(viewGroup.getChildAt(i10));
                if (viewL0 != null) {
                    return viewL0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f32022l, marginLayoutParams.width), m0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f32023m, marginLayoutParams.height));
        return true;
    }

    public int n0() {
        if (this.f32005b) {
            return this.f31981E;
        }
        return Math.max(this.f31980D, this.f32029s ? 0 : this.f32034x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference weakReference;
        return z0() && (weakReference = this.f32001Y) != null && view2 == weakReference.get() && (this.f31989M != 3 || super.o(coordinatorLayout, view, view2, f10, f11));
    }

    public float o0() {
        return this.f31983G;
    }

    public int p0() {
        if (this.f32015g) {
            return -1;
        }
        return this.f32013f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f32001Y;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!z0() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < n0()) {
                    int iN0 = top - n0();
                    iArr[1] = iN0;
                    AbstractC1735a0.X(view, -iN0);
                    T0(3);
                } else {
                    if (!this.f31988L) {
                        return;
                    }
                    iArr[1] = i11;
                    AbstractC1735a0.X(view, -i11);
                    T0(1);
                }
            } else if (i11 < 0 && !view2.canScrollVertically(-1)) {
                if (i13 > this.f31984H && !f0()) {
                    int i14 = top - this.f31984H;
                    iArr[1] = i14;
                    AbstractC1735a0.X(view, -i14);
                    T0(4);
                } else {
                    if (!this.f31988L) {
                        return;
                    }
                    iArr[1] = i11;
                    AbstractC1735a0.X(view, -i11);
                    T0(1);
                }
            }
            k0(view.getTop());
            this.f31993Q = i11;
            this.f31994R = true;
        }
    }

    public int q0() {
        return this.f31989M;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    public boolean v0() {
        return this.f32025o;
    }

    public boolean w0() {
        return this.f31986J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, view, gVar.a());
        D0(gVar);
        int i10 = gVar.f32047s;
        if (i10 == 1 || i10 == 2) {
            this.f31989M = 4;
            this.f31990N = 4;
        } else {
            this.f31989M = i10;
            this.f31990N = i10;
        }
    }

    public boolean x0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new g(super.y(coordinatorLayout, view), this);
    }

    public boolean z0() {
        return true;
    }

    private class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f32052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f32053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f32054c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f32053b = false;
                p185n1.c cVar = BottomSheetBehavior.this.f31991O;
                if (cVar != null && cVar.m(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f32052a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f31989M == 2) {
                    bottomSheetBehavior.T0(hVar2.f32052a);
                }
            }
        }

        private h() {
            this.f32054c = new a();
        }

        void c(int i10) {
            WeakReference weakReference = BottomSheetBehavior.this.f31999W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f32052a = i10;
            if (this.f32053b) {
                return;
            }
            AbstractC1735a0.e0((View) BottomSheetBehavior.this.f31999W.get(), this.f32054c);
            this.f32053b = true;
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    protected static class g extends p171m1.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final int f32047s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f32048t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f32049u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f32050v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f32051w;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f32047s = parcel.readInt();
            this.f32048t = parcel.readInt();
            this.f32049u = parcel.readInt() == 1;
            this.f32050v = parcel.readInt() == 1;
            this.f32051w = parcel.readInt() == 1;
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32047s);
            parcel.writeInt(this.f32048t);
            parcel.writeInt(this.f32049u ? 1 : 0);
            parcel.writeInt(this.f32050v ? 1 : 0);
            parcel.writeInt(this.f32051w ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f32047s = bottomSheetBehavior.f31989M;
            this.f32048t = bottomSheetBehavior.f32013f;
            this.f32049u = bottomSheetBehavior.f32005b;
            this.f32050v = bottomSheetBehavior.f31986J;
            this.f32051w = bottomSheetBehavior.f31987K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f32003a = 0;
        this.f32005b = true;
        this.f32007c = false;
        this.f32022l = -1;
        this.f32023m = -1;
        this.f31978B = new h(this, null);
        this.f31983G = 0.5f;
        this.f31985I = -1.0f;
        this.f31988L = true;
        this.f31989M = 4;
        this.f31990N = 4;
        this.f31995S = 0.1f;
        this.f32002Z = new ArrayList();
        this.f32010d0 = -1;
        this.f32016g0 = new SparseIntArray();
        this.f32018h0 = new d();
        this.f32019i = context.getResources().getDimensionPixelSize(B7.c.f1397h0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B7.k.f1954n0);
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1990r0)) {
            this.f32021k = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1990r0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1676J0)) {
            this.f32036z = k.e(context, attributeSet, B7.a.f1322e, f31976i0).m();
        }
        i0(context);
        j0();
        this.f31985I = typedArrayObtainStyledAttributes.getDimension(B7.k.f1981q0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1963o0)) {
            M0(typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1963o0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1972p0)) {
            L0(typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1972p0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(B7.k.f2044x0);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            N0(i10);
        } else {
            N0(typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f2044x0, -1));
        }
        K0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f2035w0, false));
        I0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f1604B0, false));
        H0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f2017u0, true));
        R0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f1595A0, false));
        F0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f1999s0, true));
        P0(typedArrayObtainStyledAttributes.getInt(B7.k.f2053y0, 0));
        J0(typedArrayObtainStyledAttributes.getFloat(B7.k.f2026v0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(B7.k.f2008t0);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            G0(typedValuePeekValue2.data);
        } else {
            G0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(B7.k.f2008t0, 0));
        }
        Q0(typedArrayObtainStyledAttributes.getInt(B7.k.f2062z0, 500));
        this.f32026p = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1640F0, false);
        this.f32027q = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1649G0, false);
        this.f32028r = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1658H0, false);
        this.f32029s = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1667I0, true);
        this.f32030t = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1613C0, false);
        this.f32031u = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1622D0, false);
        this.f32032v = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1631E0, false);
        this.f32035y = typedArrayObtainStyledAttributes.getBoolean(B7.k.f1685K0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f32009d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
