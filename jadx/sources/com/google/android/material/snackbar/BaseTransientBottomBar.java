package com.google.android.material.snackbar;

import T7.g;
import T7.k;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeInterpolator f32743a = C7.a.f2534b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TimeInterpolator f32744b = C7.a.f2533a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f32745c = C7.a.f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f32747e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f32748f = {B7.a.f1312Y};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f32749g = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Handler f32746d = new Handler(Looper.getMainLooper(), new a());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final b f32750k = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f32750k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f32750k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            }
            if (i10 != 1) {
                return false;
            }
            android.support.v4.media.session.b.a(message.obj);
            throw null;
        }
    }

    public static class b {
        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.C(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    protected static class c extends FrameLayout {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final View.OnTouchListener f32751A = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        k f32752q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f32753r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final float f32754s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final float f32755t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f32756u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f32757v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private ColorStateList f32758w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private PorterDuff.Mode f32759x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private Rect f32760y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f32761z;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(W7.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, B7.k.f1744Q5);
            if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1807X5)) {
                AbstractC1735a0.u0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1807X5, 0));
            }
            this.f32753r = typedArrayObtainStyledAttributes.getInt(B7.k.f1771T5, 0);
            if (typedArrayObtainStyledAttributes.hasValue(B7.k.f1825Z5) || typedArrayObtainStyledAttributes.hasValue(B7.k.f1835a6)) {
                this.f32752q = k.e(context2, attributeSet, 0, 0).m();
            }
            this.f32754s = typedArrayObtainStyledAttributes.getFloat(B7.k.f1780U5, 1.0f);
            setBackgroundTintList(Q7.c.a(context2, typedArrayObtainStyledAttributes, B7.k.f1789V5));
            setBackgroundTintMode(p.i(typedArrayObtainStyledAttributes.getInt(B7.k.f1798W5, -1), PorterDuff.Mode.SRC_IN));
            this.f32755t = typedArrayObtainStyledAttributes.getFloat(B7.k.f1762S5, 1.0f);
            this.f32756u = typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1753R5, -1);
            this.f32757v = typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1816Y5, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f32751A);
            setFocusable(true);
            if (getBackground() == null) {
                AbstractC1735a0.q0(this, a());
            }
        }

        private Drawable a() {
            int iK = J7.a.k(this, B7.a.f1341s, B7.a.f1335m, getBackgroundOverlayColorAlpha());
            k kVar = this.f32752q;
            Drawable drawableD = kVar != null ? BaseTransientBottomBar.d(iK, kVar) : BaseTransientBottomBar.c(iK, getResources());
            if (this.f32758w == null) {
                return Y0.a.r(drawableD);
            }
            Drawable drawableR = Y0.a.r(drawableD);
            Y0.a.o(drawableR, this.f32758w);
            return drawableR;
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f32760y = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }

        float getActionTextColorAlpha() {
            return this.f32755t;
        }

        int getAnimationMode() {
            return this.f32753r;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f32754s;
        }

        int getMaxInlineActionWidth() {
            return this.f32757v;
        }

        int getMaxWidth() {
            return this.f32756u;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            AbstractC1735a0.j0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f32756u > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f32756u;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f32753r = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f32758w != null) {
                drawable = Y0.a.r(drawable.mutate());
                Y0.a.o(drawable, this.f32758w);
                Y0.a.p(drawable, this.f32759x);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f32758w = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = Y0.a.r(getBackground().mutate());
                Y0.a.o(drawableR, colorStateList);
                Y0.a.p(drawableR, this.f32759x);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f32759x = mode;
            if (getBackground() != null) {
                Drawable drawableR = Y0.a.r(getBackground().mutate());
                Y0.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f32761z || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f32751A);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i10, Resources resources) {
        float dimension = resources.getDimension(B7.c.f1405l0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g d(int i10, k kVar) {
        g gVar = new g(kVar);
        gVar.W(ColorStateList.valueOf(i10));
        return gVar;
    }
}
