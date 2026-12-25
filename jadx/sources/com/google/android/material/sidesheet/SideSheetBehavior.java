package com.google.android.material.sidesheet;

import B7.i;
import B7.j;
import T7.g;
import T7.k;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1769s;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p087g1.B;
import p087g1.E;

/* JADX INFO: loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.c f32709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f32710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f32711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f32712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f32713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f32714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f32715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f32716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p185n1.c f32719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32720l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f32721m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f32722n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f32723o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f32724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32725q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WeakReference f32726r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WeakReference f32727s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32728t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private VelocityTracker f32729u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private O7.c f32730v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32731w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Set f32732x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p185n1.c.AbstractC0525c f32733y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f32708z = i.f1542W;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f32707A = j.f1581m;

    class a extends p185n1.c.AbstractC0525c {
        a() {
        }

        @Override // p185n1.c.AbstractC0525c
        public int a(View view, int i10, int i11) {
            return p002a1.a.b(i10, SideSheetBehavior.this.f32709a.f(), SideSheetBehavior.this.f32709a.e());
        }

        @Override // p185n1.c.AbstractC0525c
        public int b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p185n1.c.AbstractC0525c
        public int d(View view) {
            return SideSheetBehavior.this.f32722n + SideSheetBehavior.this.d0();
        }

        @Override // p185n1.c.AbstractC0525c
        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f32716h) {
                SideSheetBehavior.this.z0(1);
            }
        }

        @Override // p185n1.c.AbstractC0525c
        public void k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewZ = SideSheetBehavior.this.Z();
            if (viewZ != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewZ.getLayoutParams()) != null) {
                SideSheetBehavior.this.f32709a.n(marginLayoutParams, view.getLeft(), view.getRight());
                viewZ.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.V(view, i10);
        }

        @Override // p185n1.c.AbstractC0525c
        public void l(View view, float f10, float f11) {
            int iR = SideSheetBehavior.this.R(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.E0(view, iR, sideSheetBehavior.D0());
        }

        @Override // p185n1.c.AbstractC0525c
        public boolean m(View view, int i10) {
            return (SideSheetBehavior.this.f32717i == 1 || SideSheetBehavior.this.f32726r == null || SideSheetBehavior.this.f32726r.get() != view) ? false : true;
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f32736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f32737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Runnable f32738c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.c.a(this.f32742q);
            }
        };

        c() {
        }

        public static /* synthetic */ void a(c cVar) {
            cVar.f32737b = false;
            if (SideSheetBehavior.this.f32719k != null && SideSheetBehavior.this.f32719k.m(true)) {
                cVar.b(cVar.f32736a);
            } else if (SideSheetBehavior.this.f32717i == 2) {
                SideSheetBehavior.this.z0(cVar.f32736a);
            }
        }

        void b(int i10) {
            if (SideSheetBehavior.this.f32726r == null || SideSheetBehavior.this.f32726r.get() == null) {
                return;
            }
            this.f32736a = i10;
            if (this.f32737b) {
                return;
            }
            AbstractC1735a0.e0((View) SideSheetBehavior.this.f32726r.get(), this.f32738c);
            this.f32737b = true;
        }
    }

    public SideSheetBehavior() {
        this.f32714f = new c();
        this.f32716h = true;
        this.f32717i = 5;
        this.f32718j = 5;
        this.f32721m = 0.1f;
        this.f32728t = -1;
        this.f32732x = new LinkedHashSet();
        this.f32733y = new a();
    }

    private boolean A0() {
        if (this.f32719k != null) {
            return this.f32716h || this.f32717i == 1;
        }
        return false;
    }

    private boolean C0(View view) {
        return (view.isShown() || AbstractC1735a0.o(view) != null) && this.f32716h;
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i10, View view, E.a aVar) {
        sideSheetBehavior.y0(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(View view, int i10, boolean z10) {
        if (!p0(view, i10, z10)) {
            z0(i10);
        } else {
            z0(2);
            this.f32714f.b(i10);
        }
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.f32726r.get();
        if (view != null) {
            sideSheetBehavior.E0(view, i10, false);
        }
    }

    private void F0() {
        View view;
        WeakReference weakReference = this.f32726r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC1735a0.g0(view, 262144);
        AbstractC1735a0.g0(view, 1048576);
        if (this.f32717i != 5) {
            r0(view, B.a.f35648y, 5);
        }
        if (this.f32717i != 3) {
            r0(view, B.a.f35646w, 3);
        }
    }

    private void G0(k kVar) {
        g gVar = this.f32711c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
    }

    private void H0(View view) {
        int i10 = this.f32717i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int P(int i10, View view) {
        int i11 = this.f32717i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f32709a.g(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f32709a.d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f32717i);
    }

    private float Q(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int R(View view, float f10, float f11) {
        if (n0(f10)) {
            return 3;
        }
        if (B0(view, f10)) {
            return (this.f32709a.l(f10, f11) || this.f32709a.k(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && d.a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - a0()) < Math.abs(left - this.f32709a.d()) ? 3 : 5;
    }

    private void S() {
        WeakReference weakReference = this.f32727s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f32727s = null;
    }

    private E T(final int i10) {
        return new E() { // from class: U7.a
            @Override // p087g1.E
            public final boolean a(View view, E.a aVar) {
                return SideSheetBehavior.E(this.f17410a, i10, view, aVar);
            }
        };
    }

    private void U(Context context) {
        if (this.f32713e == null) {
            return;
        }
        g gVar = new g(this.f32713e);
        this.f32711c = gVar;
        gVar.L(context);
        ColorStateList colorStateList = this.f32712d;
        if (colorStateList != null) {
            this.f32711c.W(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f32711c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(View view, int i10) {
        if (this.f32732x.isEmpty()) {
            return;
        }
        this.f32709a.b(i10);
        Iterator it = this.f32732x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void W(View view) {
        if (AbstractC1735a0.o(view) == null) {
            AbstractC1735a0.p0(view, view.getResources().getString(f32708z));
        }
    }

    private int X(int i10, int i11, int i12, int i13) {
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

    private CoordinatorLayout.f j0() {
        View view;
        WeakReference weakReference = this.f32726r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return null;
        }
        return (CoordinatorLayout.f) view.getLayoutParams();
    }

    private boolean k0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).leftMargin > 0;
    }

    private boolean l0() {
        CoordinatorLayout.f fVarJ0 = j0();
        return fVarJ0 != null && ((ViewGroup.MarginLayoutParams) fVarJ0).rightMargin > 0;
    }

    private boolean m0(MotionEvent motionEvent) {
        return A0() && Q((float) this.f32731w, motionEvent.getX()) > ((float) this.f32719k.z());
    }

    private boolean n0(float f10) {
        return this.f32709a.j(f10);
    }

    private boolean o0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && AbstractC1735a0.Q(view);
    }

    private boolean p0(View view, int i10, boolean z10) {
        int iE0 = e0(i10);
        p185n1.c cVarI0 = i0();
        if (cVarI0 == null) {
            return false;
        }
        if (z10) {
            return cVarI0.O(iE0, view.getTop());
        }
        return cVarI0.Q(view, iE0, view.getTop());
    }

    private void q0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f32727s != null || (i10 = this.f32728t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f32727s = new WeakReference(viewFindViewById);
    }

    private void r0(View view, B.a aVar, int i10) {
        AbstractC1735a0.i0(view, aVar, null, T(i10));
    }

    private void s0() {
        VelocityTracker velocityTracker = this.f32729u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f32729u = null;
        }
    }

    private void t0(View view, Runnable runnable) {
        if (o0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void w0(int i10) {
        com.google.android.material.sidesheet.c cVar = this.f32709a;
        if (cVar == null || cVar.i() != i10) {
            if (i10 == 0) {
                this.f32709a = new com.google.android.material.sidesheet.b(this);
                if (this.f32713e == null || l0()) {
                    return;
                }
                k.b bVarV = this.f32713e.v();
                bVarV.G(0.0f).w(0.0f);
                G0(bVarV.m());
                return;
            }
            if (i10 == 1) {
                this.f32709a = new com.google.android.material.sidesheet.a(this);
                if (this.f32713e == null || k0()) {
                    return;
                }
                k.b bVarV2 = this.f32713e.v();
                bVarV2.B(0.0f).s(0.0f);
                G0(bVarV2.m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    private void x0(View view, int i10) {
        w0(AbstractC1769s.b(((CoordinatorLayout.f) view.getLayoutParams()).f23305c, i10) == 3 ? 1 : 0);
    }

    boolean B0(View view, float f10) {
        return this.f32709a.m(view, f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f32717i == 1 && actionMasked == 0) {
            return true;
        }
        if (A0()) {
            this.f32719k.F(motionEvent);
        }
        if (actionMasked == 0) {
            s0();
        }
        if (this.f32729u == null) {
            this.f32729u = VelocityTracker.obtain();
        }
        this.f32729u.addMovement(motionEvent);
        if (A0() && actionMasked == 2 && !this.f32720l && m0(motionEvent)) {
            this.f32719k.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f32720l;
    }

    public boolean D0() {
        return true;
    }

    int Y() {
        return this.f32722n;
    }

    public View Z() {
        WeakReference weakReference = this.f32727s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int a0() {
        return this.f32709a.c();
    }

    public float b0() {
        return this.f32721m;
    }

    float c0() {
        return 0.5f;
    }

    int d0() {
        return this.f32725q;
    }

    int e0(int i10) {
        if (i10 == 3) {
            return a0();
        }
        if (i10 == 5) {
            return this.f32709a.d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    int f0() {
        return this.f32724p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.f32726r = null;
        this.f32719k = null;
        this.f32730v = null;
    }

    int g0() {
        return this.f32723o;
    }

    int h0() {
        return 500;
    }

    p185n1.c i0() {
        return this.f32719k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.f32726r = null;
        this.f32719k = null;
        this.f32730v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        p185n1.c cVar;
        if (!C0(view)) {
            this.f32720l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s0();
        }
        if (this.f32729u == null) {
            this.f32729u = VelocityTracker.obtain();
        }
        this.f32729u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f32731w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f32720l) {
            this.f32720l = false;
            return false;
        }
        return (this.f32720l || (cVar = this.f32719k) == null || !cVar.P(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (AbstractC1735a0.w(coordinatorLayout) && !AbstractC1735a0.w(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f32726r == null) {
            this.f32726r = new WeakReference(view);
            this.f32730v = new O7.c(view);
            g gVar = this.f32711c;
            if (gVar != null) {
                AbstractC1735a0.q0(view, gVar);
                g gVar2 = this.f32711c;
                float fU = this.f32715g;
                if (fU == -1.0f) {
                    fU = AbstractC1735a0.u(view);
                }
                gVar2.V(fU);
            } else {
                ColorStateList colorStateList = this.f32712d;
                if (colorStateList != null) {
                    AbstractC1735a0.r0(view, colorStateList);
                }
            }
            H0(view);
            F0();
            if (AbstractC1735a0.x(view) == 0) {
                AbstractC1735a0.v0(view, 1);
            }
            W(view);
        }
        x0(view, i10);
        if (this.f32719k == null) {
            this.f32719k = p185n1.c.o(coordinatorLayout, this.f32733y);
        }
        int iG = this.f32709a.g(view);
        coordinatorLayout.K(view, i10);
        this.f32723o = coordinatorLayout.getWidth();
        this.f32724p = this.f32709a.h(coordinatorLayout);
        this.f32722n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f32725q = marginLayoutParams != null ? this.f32709a.a(marginLayoutParams) : 0;
        AbstractC1735a0.W(view, P(iG, view));
        q0(coordinatorLayout);
        Iterator it = this.f32732x.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(X(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), X(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    public void u0(int i10) {
        this.f32728t = i10;
        S();
        WeakReference weakReference = this.f32726r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !AbstractC1735a0.R(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void v0(boolean z10) {
        this.f32716h = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        b bVar = (b) parcelable;
        if (bVar.a() != null) {
            super.x(coordinatorLayout, view, bVar.a());
        }
        int i10 = bVar.f32735s;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f32717i = i10;
        this.f32718j = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new b(super.y(coordinatorLayout, view), this);
    }

    public void y0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.f32726r;
        if (weakReference == null || weakReference.get() == null) {
            z0(i10);
        } else {
            t0((View) this.f32726r.get(), new Runnable() { // from class: U7.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.F(this.f17412q, i10);
                }
            });
        }
    }

    void z0(int i10) {
        View view;
        if (this.f32717i == i10) {
            return;
        }
        this.f32717i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f32718j = i10;
        }
        WeakReference weakReference = this.f32726r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        H0(view);
        Iterator it = this.f32732x.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        F0();
    }

    protected static class b extends p171m1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final int f32735s;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f32735s = parcel.readInt();
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32735s);
        }

        public b(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f32735s = sideSheetBehavior.f32717i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32714f = new c();
        this.f32716h = true;
        this.f32717i = 5;
        this.f32718j = 5;
        this.f32721m = 0.1f;
        this.f32728t = -1;
        this.f32732x = new LinkedHashSet();
        this.f32733y = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B7.k.f1672I5);
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1690K5)) {
            this.f32712d = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1690K5);
        }
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1717N5)) {
            this.f32713e = k.e(context, attributeSet, 0, f32707A).m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1708M5)) {
            u0(typedArrayObtainStyledAttributes.getResourceId(B7.k.f1708M5, -1));
        }
        U(context);
        this.f32715g = typedArrayObtainStyledAttributes.getDimension(B7.k.f1681J5, -1.0f);
        v0(typedArrayObtainStyledAttributes.getBoolean(B7.k.f1699L5, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f32710b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
