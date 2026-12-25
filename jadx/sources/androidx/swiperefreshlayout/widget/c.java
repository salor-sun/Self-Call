package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C;
import androidx.core.view.D;
import androidx.core.view.E;
import androidx.core.view.F;
import androidx.core.view.G;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ViewGroup implements F, E, C {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f26007i0 = "c";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int[] f26008j0 = {R.attr.enabled};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int[] f26009A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f26010B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f26011C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f26012D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f26013E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f26014F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f26015G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f26016H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f26017I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f26018J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final DecelerateInterpolator f26019K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f26020L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f26021M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected int f26022N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    float f26023O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    protected int f26024P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    int f26025Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    int f26026R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.b f26027S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Animation f26028T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Animation f26029U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Animation f26030V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Animation f26031W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Animation f26032a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    boolean f26033b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f26034c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f26035d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f26036e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Animation.AnimationListener f26037f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Animation f26038g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Animation f26039h0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f26040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    j f26041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f26042s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f26043t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f26044u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f26045v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final G f26046w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final D f26047x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f26048y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int[] f26049z;

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            c cVar = c.this;
            if (!cVar.f26042s) {
                cVar.r();
                return;
            }
            cVar.f26027S.setAlpha(255);
            c.this.f26027S.start();
            c cVar2 = c.this;
            if (cVar2.f26033b0 && (jVar = cVar2.f26041r) != null) {
                jVar.a();
            }
            c cVar3 = c.this;
            cVar3.f26012D = cVar3.f26020L.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$c, reason: collision with other inner class name */
    class C0349c extends Animation {
        C0349c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(1.0f - f10);
        }
    }

    class d extends Animation {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f26053q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f26054r;

        d(int i10, int i11) {
            this.f26053q = i10;
            this.f26054r = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = c.this.f26027S;
            int i10 = this.f26053q;
            bVar.setAlpha((int) (i10 + ((this.f26054r - i10) * f10)));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c cVar = c.this;
            if (cVar.f26017I) {
                return;
            }
            cVar.y(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            int iAbs = !cVar.f26035d0 ? cVar.f26025Q - Math.abs(cVar.f26024P) : cVar.f26025Q;
            c cVar2 = c.this;
            int i10 = cVar2.f26022N;
            c.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - cVar2.f26020L.getTop());
            c.this.f26027S.e(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.p(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            float f11 = cVar.f26023O;
            cVar.setAnimationProgress(f11 + ((-f11) * f10));
            c.this.p(f10);
        }
    }

    public interface i {
    }

    public interface j {
        void a();
    }

    public c(Context context) {
        this(context, null);
    }

    private void A(Animation.AnimationListener animationListener) {
        this.f26020L.setVisibility(0);
        this.f26027S.setAlpha(255);
        b bVar = new b();
        this.f26028T = bVar;
        bVar.setDuration(this.f26011C);
        if (animationListener != null) {
            this.f26020L.b(animationListener);
        }
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(this.f26028T);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        this.f26022N = i10;
        this.f26038g0.reset();
        this.f26038g0.setDuration(200L);
        this.f26038g0.setInterpolator(this.f26019K);
        if (animationListener != null) {
            this.f26020L.b(animationListener);
        }
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(this.f26038g0);
    }

    private void c(int i10, Animation.AnimationListener animationListener) {
        if (this.f26017I) {
            z(i10, animationListener);
            return;
        }
        this.f26022N = i10;
        this.f26039h0.reset();
        this.f26039h0.setDuration(200L);
        this.f26039h0.setInterpolator(this.f26019K);
        if (animationListener != null) {
            this.f26020L.b(animationListener);
        }
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(this.f26039h0);
    }

    private void e() {
        this.f26020L = new androidx.swiperefreshlayout.widget.a(getContext());
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.f26027S = bVar;
        bVar.l(1);
        this.f26020L.setImageDrawable(this.f26027S);
        this.f26020L.setVisibility(8);
        addView(this.f26020L);
    }

    private void g() {
        if (this.f26040q == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f26020L)) {
                    this.f26040q = childAt;
                    return;
                }
            }
        }
    }

    private void h(float f10) {
        if (f10 > this.f26044u) {
            t(true, true);
            return;
        }
        this.f26042s = false;
        this.f26027S.j(0.0f, 0.0f);
        c(this.f26012D, !this.f26017I ? new e() : null);
        this.f26027S.d(false);
    }

    private boolean i(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void l(float f10) {
        this.f26027S.d(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f26044u));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f26044u;
        int i10 = this.f26026R;
        if (i10 <= 0) {
            i10 = this.f26035d0 ? this.f26025Q - this.f26024P : this.f26025Q;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f26024P + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f26020L.getVisibility() != 0) {
            this.f26020L.setVisibility(0);
        }
        if (!this.f26017I) {
            this.f26020L.setScaleX(1.0f);
            this.f26020L.setScaleY(1.0f);
        }
        if (this.f26017I) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f26044u));
        }
        if (f10 < this.f26044u) {
            if (this.f26027S.getAlpha() > 76 && !i(this.f26030V)) {
                x();
            }
        } else if (this.f26027S.getAlpha() < 255 && !i(this.f26031W)) {
            w();
        }
        this.f26027S.j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f26027S.e(Math.min(1.0f, fMax));
        this.f26027S.g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f26012D);
    }

    private void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f26016H) {
            this.f26016H = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f26020L.getBackground().setAlpha(i10);
        this.f26027S.setAlpha(i10);
    }

    private void t(boolean z10, boolean z11) {
        if (this.f26042s != z10) {
            this.f26033b0 = z11;
            g();
            this.f26042s = z10;
            if (z10) {
                b(this.f26012D, this.f26037f0);
            } else {
                y(this.f26037f0);
            }
        }
    }

    private Animation u(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f26020L.b(null);
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(dVar);
        return dVar;
    }

    private void v(float f10) {
        float f11 = this.f26014F;
        float f12 = f10 - f11;
        int i10 = this.f26043t;
        if (f12 <= i10 || this.f26015G) {
            return;
        }
        this.f26013E = f11 + i10;
        this.f26015G = true;
        this.f26027S.setAlpha(76);
    }

    private void w() {
        this.f26031W = u(this.f26027S.getAlpha(), 255);
    }

    private void x() {
        this.f26030V = u(this.f26027S.getAlpha(), 76);
    }

    private void z(int i10, Animation.AnimationListener animationListener) {
        this.f26022N = i10;
        this.f26023O = this.f26020L.getScaleX();
        h hVar = new h();
        this.f26032a0 = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f26020L.b(animationListener);
        }
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(this.f26032a0);
    }

    @Override // androidx.core.view.E
    public void a(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    public boolean d() {
        View view = this.f26040q;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f26047x.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f26047x.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f26047x.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f26047x.f(i10, i11, i12, i13, iArr);
    }

    public void f(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f26047x.e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f26021M;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f26046w.a();
    }

    public int getProgressCircleDiameter() {
        return this.f26034c0;
    }

    public int getProgressViewEndOffset() {
        return this.f26025Q;
    }

    public int getProgressViewStartOffset() {
        return this.f26024P;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f26047x.j();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f26047x.l();
    }

    @Override // androidx.core.view.E
    public void j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.E
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.F
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        f(i10, i11, i12, i13, this.f26049z, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f26049z[1] : i16;
        if (i17 >= 0 || d()) {
            return;
        }
        float fAbs = this.f26045v + Math.abs(i17);
        this.f26045v = fAbs;
        l(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // androidx.core.view.E
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
        m(view, i10, i11, i12, i13, i14, this.f26009A);
    }

    @Override // androidx.core.view.E
    public boolean o(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f26018J && actionMasked == 0) {
            this.f26018J = false;
        }
        if (!isEnabled() || this.f26018J || d() || this.f26042s || this.f26010B) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f26024P - this.f26020L.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f26016H = pointerId;
            this.f26015G = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f26014F = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f26015G = false;
            this.f26016H = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f26016H;
            if (i10 == -1) {
                Log.e(f26007i0, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            v(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f26015G = false;
            this.f26016H = -1;
        } else if (actionMasked == 6) {
            q(motionEvent);
        }
        return this.f26015G;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f26040q == null) {
            g();
        }
        View view = this.f26040q;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f26020L.getMeasuredWidth();
        int measuredHeight2 = this.f26020L.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f26012D;
        this.f26020L.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f26040q == null) {
            g();
        }
        View view = this.f26040q;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f26020L.measure(View.MeasureSpec.makeMeasureSpec(this.f26034c0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f26034c0, 1073741824));
        this.f26021M = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f26020L) {
                this.f26021M = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f26045v;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f26045v = 0.0f;
                } else {
                    this.f26045v = f10 - f11;
                    iArr[1] = i11;
                }
                l(this.f26045v);
            }
        }
        if (this.f26035d0 && i11 > 0 && this.f26045v == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f26020L.setVisibility(8);
        }
        int[] iArr2 = this.f26048y;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        m(view, i10, i11, i12, i13, 0, this.f26009A);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f26046w.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f26045v = 0.0f;
        this.f26010B = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f26060q);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f26042s);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f26018J || this.f26042s || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f26046w.d(view);
        this.f26010B = false;
        float f10 = this.f26045v;
        if (f10 > 0.0f) {
            h(f10);
            this.f26045v = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f26018J && actionMasked == 0) {
            this.f26018J = false;
        }
        if (!isEnabled() || this.f26018J || d() || this.f26042s || this.f26010B) {
            return false;
        }
        if (actionMasked == 0) {
            this.f26016H = motionEvent.getPointerId(0);
            this.f26015G = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f26016H);
                if (iFindPointerIndex < 0) {
                    Log.e(f26007i0, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f26015G) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f26013E) * 0.5f;
                    this.f26015G = false;
                    h(y10);
                }
                this.f26016H = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f26016H);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f26007i0, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                v(y11);
                if (this.f26015G) {
                    float f10 = (y11 - this.f26013E) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    l(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f26007i0, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f26016H = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    q(motionEvent);
                }
            }
        }
        return true;
    }

    void p(float f10) {
        int i10 = this.f26022N;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f26024P - i10) * f10))) - this.f26020L.getTop());
    }

    void r() {
        this.f26020L.clearAnimation();
        this.f26027S.stop();
        this.f26020L.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f26017I) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f26024P - this.f26012D);
        }
        this.f26012D = this.f26020L.getTop();
    }

    public void s(boolean z10, int i10, int i11) {
        this.f26017I = z10;
        this.f26024P = i10;
        this.f26025Q = i11;
        this.f26035d0 = true;
        r();
        this.f26042s = false;
    }

    void setAnimationProgress(float f10) {
        this.f26020L.setScaleX(f10);
        this.f26020L.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        g();
        this.f26027S.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = V0.b.b(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f26044u = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        r();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f26036e0 = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f26047x.m(z10);
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }

    public void setOnRefreshListener(j jVar) {
        this.f26041r = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f26020L.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(V0.b.b(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f26042s == z10) {
            t(z10, false);
            return;
        }
        this.f26042s = z10;
        setTargetOffsetTopAndBottom((!this.f26035d0 ? this.f26025Q + this.f26024P : this.f26025Q) - this.f26012D);
        this.f26033b0 = false;
        A(this.f26037f0);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f26034c0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f26034c0 = (int) (displayMetrics.density * 40.0f);
            }
            this.f26020L.setImageDrawable(null);
            this.f26027S.l(i10);
            this.f26020L.setImageDrawable(this.f26027S);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f26026R = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f26020L.bringToFront();
        AbstractC1735a0.X(this.f26020L, i10);
        this.f26012D = this.f26020L.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f26047x.o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f26047x.q();
    }

    void y(Animation.AnimationListener animationListener) {
        C0349c c0349c = new C0349c();
        this.f26029U = c0349c;
        c0349c.setDuration(150L);
        this.f26020L.b(animationListener);
        this.f26020L.clearAnimation();
        this.f26020L.startAnimation(this.f26029U);
    }

    static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final boolean f26060q;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f26060q = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f26060q ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f26060q = parcel.readByte() != 0;
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26042s = false;
        this.f26044u = -1.0f;
        this.f26048y = new int[2];
        this.f26049z = new int[2];
        this.f26009A = new int[2];
        this.f26016H = -1;
        this.f26021M = -1;
        this.f26037f0 = new a();
        this.f26038g0 = new f();
        this.f26039h0 = new g();
        this.f26043t = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f26011C = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f26019K = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f26034c0 = (int) (displayMetrics.density * 40.0f);
        e();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f26025Q = i10;
        this.f26044u = i10;
        this.f26046w = new G(this);
        this.f26047x = new D(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f26034c0;
        this.f26012D = i11;
        this.f26024P = i11;
        p(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f26008j0);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }
}
