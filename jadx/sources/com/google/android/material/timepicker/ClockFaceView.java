package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import java.util.Arrays;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends g implements ClockHandView.c {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final ClockHandView f33001Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Rect f33002R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final RectF f33003S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Rect f33004T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final SparseArray f33005U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final C1734a f33006V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final int[] f33007W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final float[] f33008a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final int f33009b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final int f33010c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final int f33011d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final int f33012e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String[] f33013f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f33014g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ColorStateList f33015h0;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.x(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f33001Q.j()) - ClockFaceView.this.f33009b0);
            return true;
        }
    }

    class b extends C1734a {
        b() {
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            int iIntValue = ((Integer) view.getTag(B7.e.f1494z)).intValue();
            if (iIntValue > 0) {
                b10.g1((View) ClockFaceView.this.f33005U.get(iIntValue - 1));
            }
            b10.x0(B.f.b(0, 1, iIntValue, 1, false, view.isSelected()));
            b10.v0(true);
            b10.b(B.a.f35632i);
        }

        @Override // androidx.core.view.C1734a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f33002R);
            float fCenterX = ClockFaceView.this.f33002R.centerX();
            float fCenterY = ClockFaceView.this.f33002R.centerY();
            ClockFaceView.this.f33001Q.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f33001Q.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1294G);
    }

    private void F() {
        RectF rectFF = this.f33001Q.f();
        TextView textViewI = I(rectFF);
        for (int i10 = 0; i10 < this.f33005U.size(); i10++) {
            TextView textView = (TextView) this.f33005U.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewI);
                textView.getPaint().setShader(H(rectFF, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient H(RectF rectF, TextView textView) {
        textView.getHitRect(this.f33002R);
        this.f33003S.set(this.f33002R);
        textView.getLineBounds(0, this.f33004T);
        RectF rectF2 = this.f33003S;
        Rect rect = this.f33004T;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f33003S)) {
            return new RadialGradient(rectF.centerX() - this.f33003S.left, rectF.centerY() - this.f33003S.top, rectF.width() * 0.5f, this.f33007W, this.f33008a0, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView I(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f33005U.size(); i10++) {
            TextView textView2 = (TextView) this.f33005U.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f33002R);
                this.f33003S.set(this.f33002R);
                this.f33003S.union(rectF);
                float fWidth = this.f33003S.width() * this.f33003S.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float J(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void M(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f33005U.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f33013f0.length, size); i11++) {
            TextView textView = (TextView) this.f33005U.get(i11);
            if (i11 >= this.f33013f0.length) {
                removeView(textView);
                this.f33005U.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(B7.g.f1502e, (ViewGroup) this, false);
                    this.f33005U.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f33013f0[i11]);
                textView.setTag(B7.e.f1494z, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(B7.e.f1480l, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                AbstractC1735a0.m0(textView, this.f33006V);
                textView.setTextColor(this.f33015h0);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f33013f0[i11]));
                }
            }
        }
        this.f33001Q.s(z10);
    }

    int G() {
        return this.f33001Q.e();
    }

    void K(int i10) {
        this.f33001Q.o(i10);
    }

    public void L(String[] strArr, int i10) {
        this.f33013f0 = strArr;
        M(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void f(float f10, boolean z10) {
        if (Math.abs(this.f33014g0 - f10) > 0.001f) {
            this.f33014g0 = f10;
            F();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        B.m1(accessibilityNodeInfo).w0(B.e.b(1, this.f33013f0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iJ = (int) (this.f33012e0 / J(this.f33010c0 / displayMetrics.heightPixels, this.f33011d0 / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iJ, 1073741824);
        setMeasuredDimension(iJ, iJ);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.g
    public void x(int i10) {
        if (i10 != w()) {
            super.x(i10);
            this.f33001Q.n(w());
        }
    }

    @Override // com.google.android.material.timepicker.g
    protected void z() {
        super.z();
        for (int i10 = 0; i10 < this.f33005U.size(); i10++) {
            ((TextView) this.f33005U.get(i10)).setVisibility(0);
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33002R = new Rect();
        this.f33003S = new RectF();
        this.f33004T = new Rect();
        this.f33005U = new SparseArray();
        this.f33008a0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B7.k.f1668I1, i10, B7.j.f1592x);
        Resources resources = getResources();
        ColorStateList colorStateListA = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1686K1);
        this.f33015h0 = colorStateListA;
        LayoutInflater.from(context).inflate(B7.g.f1503f, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(B7.e.f1479k);
        this.f33001Q = clockHandView;
        this.f33009b0 = resources.getDimensionPixelSize(B7.c.f1358C);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f33007W = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = p113i.a.a(context, B7.b.f1351c).getDefaultColor();
        ColorStateList colorStateListA2 = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1677J1);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f33006V = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        L(strArr, 0);
        this.f33010c0 = resources.getDimensionPixelSize(B7.c.f1371P);
        this.f33011d0 = resources.getDimensionPixelSize(B7.c.f1372Q);
        this.f33012e0 = resources.getDimensionPixelSize(B7.c.f1360E);
    }
}
