package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.m0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.L;
import androidx.core.widget.i;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends FrameLayout implements k.a {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final int[] f32617W = {R.attr.state_checked};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final d f32618a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final d f32619b0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f32620A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final FrameLayout f32621B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final View f32622C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ImageView f32623D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ViewGroup f32624E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final TextView f32625F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final TextView f32626G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f32627H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f32628I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private g f32629J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private ColorStateList f32630K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Drawable f32631L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Drawable f32632M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ValueAnimator f32633N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private d f32634O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f32635P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f32636Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f32637R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f32638S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f32639T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f32640U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private D7.a f32641V;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ColorStateList f32643r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Drawable f32644s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32645t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f32646u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f32647v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f32648w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f32649x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f32650y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f32651z;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (b.this.f32623D.getVisibility() == 0) {
                b bVar = b.this;
                bVar.w(bVar.f32623D);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.b$b, reason: collision with other inner class name */
    class RunnableC0426b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f32653q;

        RunnableC0426b(int i10) {
            this.f32653q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.x(this.f32653q);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f32655a;

        c(float f10) {
            this.f32655a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f32655a);
        }
    }

    private static class d {
        private d() {
        }

        protected float a(float f10, float f11) {
            return C7.a.b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10);
        }

        protected float b(float f10, float f11) {
            return C7.a.a(0.4f, 1.0f, f10);
        }

        protected float c(float f10, float f11) {
            return 1.0f;
        }

        public void d(float f10, float f11, View view) {
            view.setScaleX(b(f10, f11));
            view.setScaleY(c(f10, f11));
            view.setAlpha(a(f10, f11));
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static class e extends d {
        private e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.b.d
        protected float c(float f10, float f11) {
            return b(f10, f11);
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f32618a0 = new d(aVar);
        f32619b0 = new e(aVar);
    }

    public b(Context context) {
        super(context);
        this.f32642q = false;
        this.f32627H = -1;
        this.f32628I = 0;
        this.f32634O = f32618a0;
        this.f32635P = 0.0f;
        this.f32636Q = false;
        this.f32637R = 0;
        this.f32638S = 0;
        this.f32639T = false;
        this.f32640U = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f32621B = (FrameLayout) findViewById(B7.e.f1452R);
        this.f32622C = findViewById(B7.e.f1451Q);
        ImageView imageView = (ImageView) findViewById(B7.e.f1453S);
        this.f32623D = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(B7.e.f1454T);
        this.f32624E = viewGroup;
        TextView textView = (TextView) findViewById(B7.e.f1456V);
        this.f32625F = textView;
        TextView textView2 = (TextView) findViewById(B7.e.f1455U);
        this.f32626G = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f32645t = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f32646u = viewGroup.getPaddingBottom();
        this.f32647v = getResources().getDimensionPixelSize(B7.c.f1356A);
        AbstractC1735a0.v0(textView, 2);
        AbstractC1735a0.v0(textView2, 2);
        setFocusable(true);
        g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    private void g(float f10, float f11) {
        this.f32648w = f10 - f11;
        this.f32649x = (f11 * 1.0f) / f10;
        this.f32650y = (f10 * 1.0f) / f11;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f32621B;
        return frameLayout != null ? frameLayout : this.f32623D;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof b) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        D7.a aVar = this.f32641V;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f32641V.n();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f32623D.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static Drawable i(ColorStateList colorStateList) {
        return new RippleDrawable(R7.b.a(colorStateList), null, null);
    }

    private FrameLayout j(View view) {
        ImageView imageView = this.f32623D;
        if (view == imageView && D7.c.f3680a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    private boolean k() {
        return this.f32641V != null;
    }

    private boolean l() {
        return this.f32639T && this.f32651z == 2;
    }

    private void m(float f10) {
        if (!this.f32636Q || !this.f32642q || !AbstractC1735a0.Q(this)) {
            q(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.f32633N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f32633N = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f32635P, f10);
        this.f32633N = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new c(f10));
        this.f32633N.setInterpolator(O7.d.g(getContext(), B7.a.f1305R, C7.a.f2534b));
        this.f32633N.setDuration(O7.d.f(getContext(), B7.a.f1298K, getResources().getInteger(B7.f.f1496b)));
        this.f32633N.start();
    }

    private void n() {
        g gVar = this.f32629J;
        if (gVar != null) {
            setChecked(gVar.isChecked());
        }
    }

    private void o() {
        Drawable drawableI = this.f32644s;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.f32643r != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f32636Q && getActiveIndicatorDrawable() != null && this.f32621B != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(R7.b.d(this.f32643r), null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawableI == null) {
                drawableI = i(this.f32643r);
            }
        }
        FrameLayout frameLayout = this.f32621B;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.f32621B.setForeground(rippleDrawable);
        }
        AbstractC1735a0.q0(this, drawableI);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(float f10, float f11) {
        View view = this.f32622C;
        if (view != null) {
            this.f32634O.d(f10, f11, view);
        }
        this.f32635P = f10;
    }

    private static void r(TextView textView, int i10) {
        i.o(textView, i10);
        int i11 = Q7.c.i(textView.getContext(), i10, 0);
        if (i11 != 0) {
            textView.setTextSize(0, i11);
        }
    }

    private static void s(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    private static void t(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    private void u(View view) {
        if (k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            D7.c.a(this.f32641V, view, j(view));
        }
    }

    private void v(View view) {
        if (k()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                D7.c.d(this.f32641V, view);
            }
            this.f32641V = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(View view) {
        if (k()) {
            D7.c.e(this.f32641V, view, j(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int i10) {
        if (this.f32622C == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.f32637R, i10 - (this.f32640U * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f32622C.getLayoutParams();
        layoutParams.height = l() ? iMin : this.f32638S;
        layoutParams.width = iMin;
        this.f32622C.setLayoutParams(layoutParams);
    }

    private void y() {
        if (l()) {
            this.f32634O = f32619b0;
        } else {
            this.f32634O = f32618a0;
        }
    }

    private static void z(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i10) {
        this.f32629J = gVar;
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setIcon(gVar.getIcon());
        setTitle(gVar.getTitle());
        setId(gVar.getItemId());
        if (!TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(gVar.getContentDescription());
        }
        m0.a(this, !TextUtils.isEmpty(gVar.getTooltipText()) ? gVar.getTooltipText() : gVar.getTitle());
        setVisibility(gVar.isVisible() ? 0 : 8);
        this.f32642q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f32621B;
        if (frameLayout != null && this.f32636Q) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean f() {
        return false;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f32622C;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public D7.a getBadge() {
        return this.f32641V;
    }

    protected int getItemBackgroundResId() {
        return B7.d.f1433j;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f32629J;
    }

    protected int getItemDefaultMarginResId() {
        return B7.c.f1401j0;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f32627H;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f32624E.getLayoutParams();
        return getSuggestedIconHeight() + (this.f32624E.getVisibility() == 0 ? this.f32647v : 0) + layoutParams.topMargin + this.f32624E.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f32624E.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f32624E.getMeasuredWidth() + layoutParams.rightMargin);
    }

    void h() {
        p();
        this.f32629J = null;
        this.f32635P = 0.0f;
        this.f32642q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        g gVar = this.f32629J;
        if (gVar != null && gVar.isCheckable() && this.f32629J.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32617W);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        D7.a aVar = this.f32641V;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.f32629J.getTitle();
            if (!TextUtils.isEmpty(this.f32629J.getContentDescription())) {
                title = this.f32629J.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f32641V.k()));
        }
        B bM1 = B.m1(accessibilityNodeInfo);
        bM1.x0(B.f.b(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            bM1.v0(false);
            bM1.k0(B.a.f35632i);
        }
        bM1.V0(getResources().getString(B7.i.f1550h));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new RunnableC0426b(i10));
    }

    void p() {
        v(this.f32623D);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f32622C;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        o();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.f32636Q = z10;
        o();
        View view = this.f32622C;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.f32638S = i10;
        x(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.f32647v != i10) {
            this.f32647v = i10;
            n();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.f32640U = i10;
        x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.f32639T = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.f32637R = i10;
        x(getWidth());
    }

    void setBadge(D7.a aVar) {
        if (this.f32641V == aVar) {
            return;
        }
        if (k() && this.f32623D != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            v(this.f32623D);
        }
        this.f32641V = aVar;
        ImageView imageView = this.f32623D;
        if (imageView != null) {
            u(imageView);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        TextView textView = this.f32626G;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f32626G;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f32625F;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f32625F;
        textView4.setPivotY(textView4.getBaseline());
        m(z10 ? 1.0f : 0.0f);
        int i10 = this.f32651z;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    t(getIconOrContainer(), this.f32645t, 49);
                    z(this.f32624E, this.f32646u);
                    this.f32626G.setVisibility(0);
                } else {
                    t(getIconOrContainer(), this.f32645t, 17);
                    z(this.f32624E, 0);
                    this.f32626G.setVisibility(4);
                }
                this.f32625F.setVisibility(4);
            } else if (i10 == 1) {
                z(this.f32624E, this.f32646u);
                if (z10) {
                    t(getIconOrContainer(), (int) (this.f32645t + this.f32648w), 49);
                    s(this.f32626G, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f32625F;
                    float f10 = this.f32649x;
                    s(textView5, f10, f10, 4);
                } else {
                    t(getIconOrContainer(), this.f32645t, 49);
                    TextView textView6 = this.f32626G;
                    float f11 = this.f32650y;
                    s(textView6, f11, f11, 4);
                    s(this.f32625F, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                t(getIconOrContainer(), this.f32645t, 17);
                this.f32626G.setVisibility(8);
                this.f32625F.setVisibility(8);
            }
        } else if (this.f32620A) {
            if (z10) {
                t(getIconOrContainer(), this.f32645t, 49);
                z(this.f32624E, this.f32646u);
                this.f32626G.setVisibility(0);
            } else {
                t(getIconOrContainer(), this.f32645t, 17);
                z(this.f32624E, 0);
                this.f32626G.setVisibility(4);
            }
            this.f32625F.setVisibility(4);
        } else {
            z(this.f32624E, this.f32646u);
            if (z10) {
                t(getIconOrContainer(), (int) (this.f32645t + this.f32648w), 49);
                s(this.f32626G, 1.0f, 1.0f, 0);
                TextView textView7 = this.f32625F;
                float f12 = this.f32649x;
                s(textView7, f12, f12, 4);
            } else {
                t(getIconOrContainer(), this.f32645t, 49);
                TextView textView8 = this.f32626G;
                float f13 = this.f32650y;
                s(textView8, f13, f13, 4);
                s(this.f32625F, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f32625F.setEnabled(z10);
        this.f32626G.setEnabled(z10);
        this.f32623D.setEnabled(z10);
        if (z10) {
            AbstractC1735a0.C0(this, L.b(getContext(), 1002));
        } else {
            AbstractC1735a0.C0(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f32631L) {
            return;
        }
        this.f32631L = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = Y0.a.r(drawable).mutate();
            this.f32632M = drawable;
            ColorStateList colorStateList = this.f32630K;
            if (colorStateList != null) {
                Y0.a.o(drawable, colorStateList);
            }
        }
        this.f32623D.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f32623D.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.f32623D.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f32630K = colorStateList;
        if (this.f32629J == null || (drawable = this.f32632M) == null) {
            return;
        }
        Y0.a.o(drawable, colorStateList);
        this.f32632M.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : V0.b.d(getContext(), i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.f32646u != i10) {
            this.f32646u = i10;
            n();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.f32645t != i10) {
            this.f32645t = i10;
            n();
        }
    }

    public void setItemPosition(int i10) {
        this.f32627H = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f32643r = colorStateList;
        o();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f32651z != i10) {
            this.f32651z = i10;
            y();
            x(getWidth());
            n();
        }
    }

    public void setShifting(boolean z10) {
        if (this.f32620A != z10) {
            this.f32620A = z10;
            n();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.f32628I = i10;
        r(this.f32626G, i10);
        g(this.f32625F.getTextSize(), this.f32626G.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.f32628I);
        TextView textView = this.f32626G;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        r(this.f32625F, i10);
        g(this.f32625F.getTextSize(), this.f32626G.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f32625F.setTextColor(colorStateList);
            this.f32626G.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f32625F.setText(charSequence);
        this.f32626G.setText(charSequence);
        g gVar = this.f32629J;
        if (gVar == null || TextUtils.isEmpty(gVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        g gVar2 = this.f32629J;
        if (gVar2 != null && !TextUtils.isEmpty(gVar2.getTooltipText())) {
            charSequence = this.f32629J.getTooltipText();
        }
        m0.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f32644s = drawable;
        o();
    }
}
