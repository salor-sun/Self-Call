package com.google.android.material.chip;

import B7.k;
import C7.c;
import Q7.d;
import R7.b;
import T7.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class a extends g implements Drawable.Callback, j.b {

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private static final int[] f32213Z0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final ShapeDrawable f32214a1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final RectF f32215A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final PointF f32216B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private final Path f32217C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final j f32218D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f32219E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f32220F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int f32221G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f32222H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f32223I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f32224J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private boolean f32225K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f32226L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f32227M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private ColorFilter f32228N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private PorterDuffColorFilter f32229O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ColorStateList f32230P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private ColorStateList f32231P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ColorStateList f32232Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private PorterDuff.Mode f32233Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f32234R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int[] f32235R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private float f32236S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f32237S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ColorStateList f32238T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private ColorStateList f32239T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private float f32240U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private WeakReference f32241U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private ColorStateList f32242V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private TextUtils.TruncateAt f32243V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private CharSequence f32244W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private boolean f32245W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f32246X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f32247X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Drawable f32248Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private boolean f32249Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private ColorStateList f32250Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f32251a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f32252b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f32253c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Drawable f32254d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Drawable f32255e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ColorStateList f32256f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f32257g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private CharSequence f32258h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f32259i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f32260j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Drawable f32261k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ColorStateList f32262l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private c f32263m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private c f32264n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f32265o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f32266p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f32267q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f32268r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f32269s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float f32270t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private float f32271u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private float f32272v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Context f32273w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final Paint f32274x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Paint f32275y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Paint.FontMetrics f32276z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0422a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f32236S = -1.0f;
        this.f32274x0 = new Paint(1);
        this.f32276z0 = new Paint.FontMetrics();
        this.f32215A0 = new RectF();
        this.f32216B0 = new PointF();
        this.f32217C0 = new Path();
        this.f32227M0 = 255;
        this.f32233Q0 = PorterDuff.Mode.SRC_IN;
        this.f32241U0 = new WeakReference(null);
        L(context);
        this.f32273w0 = context;
        j jVar = new j(this);
        this.f32218D0 = jVar;
        this.f32244W = "";
        jVar.g().density = context.getResources().getDisplayMetrics().density;
        this.f32275y0 = null;
        int[] iArr = f32213Z0;
        setState(iArr);
        i2(iArr);
        this.f32245W0 = true;
        if (b.f15464a) {
            f32214a1.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f32275y0;
        if (paint != null) {
            paint.setColor(X0.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f32275y0);
            if (L2() || K2()) {
                i0(rect, this.f32215A0);
                canvas.drawRect(this.f32215A0, this.f32275y0);
            }
            if (this.f32244W != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f32275y0);
            } else {
                canvas2 = canvas;
            }
            if (M2()) {
                l0(rect, this.f32215A0);
                canvas2.drawRect(this.f32215A0, this.f32275y0);
            }
            this.f32275y0.setColor(X0.a.k(-65536, 127));
            k0(rect, this.f32215A0);
            canvas2.drawRect(this.f32215A0, this.f32275y0);
            this.f32275y0.setColor(X0.a.k(-16711936, 127));
            m0(rect, this.f32215A0);
            canvas2.drawRect(this.f32215A0, this.f32275y0);
        }
    }

    private void B0(Canvas canvas, Rect rect) {
        if (this.f32244W != null) {
            Paint.Align alignQ0 = q0(rect, this.f32216B0);
            o0(rect, this.f32215A0);
            if (this.f32218D0.e() != null) {
                this.f32218D0.g().drawableState = getState();
                this.f32218D0.n(this.f32273w0);
            }
            this.f32218D0.g().setTextAlign(alignQ0);
            int iSave = 0;
            boolean z10 = Math.round(this.f32218D0.h(e1().toString())) > Math.round(this.f32215A0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f32215A0);
            }
            CharSequence charSequenceEllipsize = this.f32244W;
            if (z10 && this.f32243V0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f32218D0.g(), this.f32215A0.width(), this.f32243V0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f32216B0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f32218D0.g());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean K2() {
        return this.f32260j0 && this.f32261k0 != null && this.f32225K0;
    }

    private boolean L2() {
        return this.f32246X && this.f32248Y != null;
    }

    private boolean M2() {
        return this.f32253c0 && this.f32254d0 != null;
    }

    private void N2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void O2() {
        this.f32239T0 = this.f32237S0 ? b.d(this.f32242V) : null;
    }

    private void P2() {
        this.f32255e0 = new RippleDrawable(b.d(c1()), this.f32254d0, f32214a1);
    }

    private float W0() {
        Drawable drawable = this.f32225K0 ? this.f32261k0 : this.f32248Y;
        float fCeil = this.f32251a0;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(p.c(this.f32273w0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float X0() {
        Drawable drawable = this.f32225K0 ? this.f32261k0 : this.f32248Y;
        float f10 = this.f32251a0;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void Y1(ColorStateList colorStateList) {
        if (this.f32230P != colorStateList) {
            this.f32230P = colorStateList;
            onStateChange(getState());
        }
    }

    private void h0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        Y0.a.m(drawable, Y0.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f32254d0) {
            if (drawable.isStateful()) {
                drawable.setState(T0());
            }
            Y0.a.o(drawable, this.f32256f0);
            return;
        }
        Drawable drawable2 = this.f32248Y;
        if (drawable == drawable2 && this.f32252b0) {
            Y0.a.o(drawable2, this.f32250Z);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void i0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (L2() || K2()) {
            float f10 = this.f32265o0 + this.f32266p0;
            float fX0 = X0();
            if (Y0.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fX0;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fX0;
            }
            float fW0 = W0();
            float fExactCenterY = rect.exactCenterY() - (fW0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fW0;
        }
    }

    private ColorFilter i1() {
        ColorFilter colorFilter = this.f32228N0;
        return colorFilter != null ? colorFilter : this.f32229O0;
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (M2()) {
            float f10 = this.f32272v0 + this.f32271u0 + this.f32257g0 + this.f32270t0 + this.f32269s0;
            if (Y0.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean k1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (M2()) {
            float f10 = this.f32272v0 + this.f32271u0;
            if (Y0.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f32257g0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f32257g0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f32257g0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void m0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (M2()) {
            float f10 = this.f32272v0 + this.f32271u0 + this.f32257g0 + this.f32270t0 + this.f32269s0;
            if (Y0.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void o0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f32244W != null) {
            float fJ0 = this.f32265o0 + j0() + this.f32268r0;
            float fN0 = this.f32272v0 + n0() + this.f32269s0;
            if (Y0.a.f(this) == 0) {
                rectF.left = rect.left + fJ0;
                rectF.right = rect.right - fN0;
            } else {
                rectF.left = rect.left + fN0;
                rectF.right = rect.right - fJ0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean o1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private float p0() {
        this.f32218D0.g().getFontMetrics(this.f32276z0);
        Paint.FontMetrics fontMetrics = this.f32276z0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean p1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean q1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private boolean r0() {
        return this.f32260j0 && this.f32261k0 != null && this.f32259i0;
    }

    private void r1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = m.i(this.f32273w0, attributeSet, k.f1748R0, i10, i11, new int[0]);
        this.f32249Y0 = typedArrayI.hasValue(k.f1614C1);
        Y1(Q7.c.a(this.f32273w0, typedArrayI, k.f1973p1));
        C1(Q7.c.a(this.f32273w0, typedArrayI, k.f1850c1));
        Q1(typedArrayI.getDimension(k.f1928k1, 0.0f));
        if (typedArrayI.hasValue(k.f1860d1)) {
            E1(typedArrayI.getDimension(k.f1860d1, 0.0f));
        }
        U1(Q7.c.a(this.f32273w0, typedArrayI, k.f1955n1));
        W1(typedArrayI.getDimension(k.f1964o1, 0.0f));
        v2(Q7.c.a(this.f32273w0, typedArrayI, k.f1605B1));
        A2(typedArrayI.getText(k.f1793W0));
        d dVarH = Q7.c.h(this.f32273w0, typedArrayI, k.f1757S0);
        dVarH.l(typedArrayI.getDimension(k.f1766T0, dVarH.j()));
        B2(dVarH);
        int i12 = typedArrayI.getInt(k.f1775U0, 0);
        if (i12 == 1) {
            n2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            n2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            n2(TextUtils.TruncateAt.END);
        }
        P1(typedArrayI.getBoolean(k.f1919j1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            P1(typedArrayI.getBoolean(k.f1890g1, false));
        }
        I1(Q7.c.e(this.f32273w0, typedArrayI, k.f1880f1));
        if (typedArrayI.hasValue(k.f1910i1)) {
            M1(Q7.c.a(this.f32273w0, typedArrayI, k.f1910i1));
        }
        K1(typedArrayI.getDimension(k.f1900h1, -1.0f));
        l2(typedArrayI.getBoolean(k.f2036w1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            l2(typedArrayI.getBoolean(k.f1991r1, false));
        }
        Z1(Q7.c.e(this.f32273w0, typedArrayI, k.f1982q1));
        j2(Q7.c.a(this.f32273w0, typedArrayI, k.f2027v1));
        e2(typedArrayI.getDimension(k.f2009t1, 0.0f));
        u1(typedArrayI.getBoolean(k.f1802X0, false));
        B1(typedArrayI.getBoolean(k.f1840b1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            B1(typedArrayI.getBoolean(k.f1820Z0, false));
        }
        w1(Q7.c.e(this.f32273w0, typedArrayI, k.f1811Y0));
        if (typedArrayI.hasValue(k.f1830a1)) {
            y1(Q7.c.a(this.f32273w0, typedArrayI, k.f1830a1));
        }
        y2(c.b(this.f32273w0, typedArrayI, k.f1623D1));
        o2(c.b(this.f32273w0, typedArrayI, k.f2054y1));
        S1(typedArrayI.getDimension(k.f1946m1, 0.0f));
        s2(typedArrayI.getDimension(k.f1596A1, 0.0f));
        q2(typedArrayI.getDimension(k.f2063z1, 0.0f));
        G2(typedArrayI.getDimension(k.f1641F1, 0.0f));
        D2(typedArrayI.getDimension(k.f1632E1, 0.0f));
        g2(typedArrayI.getDimension(k.f2018u1, 0.0f));
        b2(typedArrayI.getDimension(k.f2000s1, 0.0f));
        G1(typedArrayI.getDimension(k.f1870e1, 0.0f));
        u2(typedArrayI.getDimensionPixelSize(k.f1784V0, Integer.MAX_VALUE));
        typedArrayI.recycle();
    }

    public static a s0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.r1(attributeSet, i10, i11);
        return aVar;
    }

    private void t0(Canvas canvas, Rect rect) {
        if (K2()) {
            i0(rect, this.f32215A0);
            RectF rectF = this.f32215A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f32261k0.setBounds(0, 0, (int) this.f32215A0.width(), (int) this.f32215A0.height());
            this.f32261k0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean t1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f32230P;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f32219E0) : 0);
        boolean state = true;
        if (this.f32219E0 != iL) {
            this.f32219E0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f32232Q;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f32220F0) : 0);
        if (this.f32220F0 != iL2) {
            this.f32220F0 = iL2;
            zOnStateChange = true;
        }
        int i10 = J7.a.i(iL, iL2);
        if ((this.f32221G0 != i10) | (v() == null)) {
            this.f32221G0 = i10;
            W(ColorStateList.valueOf(i10));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f32238T;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f32222H0) : 0;
        if (this.f32222H0 != colorForState) {
            this.f32222H0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f32239T0 == null || !b.e(iArr)) ? 0 : this.f32239T0.getColorForState(iArr, this.f32223I0);
        if (this.f32223I0 != colorForState2) {
            this.f32223I0 = colorForState2;
            if (this.f32237S0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f32218D0.e() == null || this.f32218D0.e().i() == null) ? 0 : this.f32218D0.e().i().getColorForState(iArr, this.f32224J0);
        if (this.f32224J0 != colorForState3) {
            this.f32224J0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = k1(getState(), R.attr.state_checked) && this.f32259i0;
        if (this.f32225K0 == z11 || this.f32261k0 == null) {
            z10 = false;
        } else {
            float fJ0 = j0();
            this.f32225K0 = z11;
            if (fJ0 != j0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f32231P0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f32226L0) : 0;
        if (this.f32226L0 != colorForState4) {
            this.f32226L0 = colorForState4;
            this.f32229O0 = com.google.android.material.drawable.d.k(this, this.f32231P0, this.f32233Q0);
        } else {
            state = zOnStateChange;
        }
        if (q1(this.f32248Y)) {
            state |= this.f32248Y.setState(iArr);
        }
        if (q1(this.f32261k0)) {
            state |= this.f32261k0.setState(iArr);
        }
        if (q1(this.f32254d0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f32254d0.setState(iArr3);
        }
        if (b.f15464a && q1(this.f32255e0)) {
            state |= this.f32255e0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            s1();
        }
        return state;
    }

    private void u0(Canvas canvas, Rect rect) {
        if (this.f32249Y0) {
            return;
        }
        this.f32274x0.setColor(this.f32220F0);
        this.f32274x0.setStyle(Paint.Style.FILL);
        this.f32274x0.setColorFilter(i1());
        this.f32215A0.set(rect);
        canvas.drawRoundRect(this.f32215A0, F0(), F0(), this.f32274x0);
    }

    private void v0(Canvas canvas, Rect rect) {
        if (L2()) {
            i0(rect, this.f32215A0);
            RectF rectF = this.f32215A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f32248Y.setBounds(0, 0, (int) this.f32215A0.width(), (int) this.f32215A0.height());
            this.f32248Y.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void w0(Canvas canvas, Rect rect) {
        if (this.f32240U <= 0.0f || this.f32249Y0) {
            return;
        }
        this.f32274x0.setColor(this.f32222H0);
        this.f32274x0.setStyle(Paint.Style.STROKE);
        if (!this.f32249Y0) {
            this.f32274x0.setColorFilter(i1());
        }
        RectF rectF = this.f32215A0;
        float f10 = rect.left;
        float f11 = this.f32240U;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f32236S - (this.f32240U / 2.0f);
        canvas.drawRoundRect(this.f32215A0, f12, f12, this.f32274x0);
    }

    private void x0(Canvas canvas, Rect rect) {
        if (this.f32249Y0) {
            return;
        }
        this.f32274x0.setColor(this.f32219E0);
        this.f32274x0.setStyle(Paint.Style.FILL);
        this.f32215A0.set(rect);
        canvas.drawRoundRect(this.f32215A0, F0(), F0(), this.f32274x0);
    }

    private void y0(Canvas canvas, Rect rect) {
        if (M2()) {
            l0(rect, this.f32215A0);
            RectF rectF = this.f32215A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f32254d0.setBounds(0, 0, (int) this.f32215A0.width(), (int) this.f32215A0.height());
            if (b.f15464a) {
                this.f32255e0.setBounds(this.f32254d0.getBounds());
                this.f32255e0.jumpToCurrentState();
                this.f32255e0.draw(canvas);
            } else {
                this.f32254d0.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        this.f32274x0.setColor(this.f32223I0);
        this.f32274x0.setStyle(Paint.Style.FILL);
        this.f32215A0.set(rect);
        if (!this.f32249Y0) {
            canvas.drawRoundRect(this.f32215A0, F0(), F0(), this.f32274x0);
        } else {
            h(new RectF(rect), this.f32217C0);
            super.q(canvas, this.f32274x0, this.f32217C0, s());
        }
    }

    public void A1(int i10) {
        B1(this.f32273w0.getResources().getBoolean(i10));
    }

    public void A2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f32244W, charSequence)) {
            return;
        }
        this.f32244W = charSequence;
        this.f32218D0.m(true);
        invalidateSelf();
        s1();
    }

    public void B1(boolean z10) {
        if (this.f32260j0 != z10) {
            boolean zK2 = K2();
            this.f32260j0 = z10;
            boolean zK3 = K2();
            if (zK2 != zK3) {
                if (zK3) {
                    h0(this.f32261k0);
                } else {
                    N2(this.f32261k0);
                }
                invalidateSelf();
                s1();
            }
        }
    }

    public void B2(d dVar) {
        this.f32218D0.k(dVar, this.f32273w0);
    }

    public Drawable C0() {
        return this.f32261k0;
    }

    public void C1(ColorStateList colorStateList) {
        if (this.f32232Q != colorStateList) {
            this.f32232Q = colorStateList;
            onStateChange(getState());
        }
    }

    public void C2(int i10) {
        B2(new d(this.f32273w0, i10));
    }

    public ColorStateList D0() {
        return this.f32262l0;
    }

    public void D1(int i10) {
        C1(p113i.a.a(this.f32273w0, i10));
    }

    public void D2(float f10) {
        if (this.f32269s0 != f10) {
            this.f32269s0 = f10;
            invalidateSelf();
            s1();
        }
    }

    public ColorStateList E0() {
        return this.f32232Q;
    }

    public void E1(float f10) {
        if (this.f32236S != f10) {
            this.f32236S = f10;
            setShapeAppearanceModel(B().w(f10));
        }
    }

    public void E2(int i10) {
        D2(this.f32273w0.getResources().getDimension(i10));
    }

    public float F0() {
        return this.f32249Y0 ? E() : this.f32236S;
    }

    public void F1(int i10) {
        E1(this.f32273w0.getResources().getDimension(i10));
    }

    public void F2(float f10) {
        d dVarF1 = f1();
        if (dVarF1 != null) {
            dVarF1.l(f10);
            this.f32218D0.g().setTextSize(f10);
            a();
        }
    }

    public float G0() {
        return this.f32272v0;
    }

    public void G1(float f10) {
        if (this.f32272v0 != f10) {
            this.f32272v0 = f10;
            invalidateSelf();
            s1();
        }
    }

    public void G2(float f10) {
        if (this.f32268r0 != f10) {
            this.f32268r0 = f10;
            invalidateSelf();
            s1();
        }
    }

    public Drawable H0() {
        Drawable drawable = this.f32248Y;
        if (drawable != null) {
            return Y0.a.q(drawable);
        }
        return null;
    }

    public void H1(int i10) {
        G1(this.f32273w0.getResources().getDimension(i10));
    }

    public void H2(int i10) {
        G2(this.f32273w0.getResources().getDimension(i10));
    }

    public float I0() {
        return this.f32251a0;
    }

    public void I1(Drawable drawable) {
        Drawable drawableH0 = H0();
        if (drawableH0 != drawable) {
            float fJ0 = j0();
            this.f32248Y = drawable != null ? Y0.a.r(drawable).mutate() : null;
            float fJ1 = j0();
            N2(drawableH0);
            if (L2()) {
                h0(this.f32248Y);
            }
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    public void I2(boolean z10) {
        if (this.f32237S0 != z10) {
            this.f32237S0 = z10;
            O2();
            onStateChange(getState());
        }
    }

    public ColorStateList J0() {
        return this.f32250Z;
    }

    public void J1(int i10) {
        I1(p113i.a.b(this.f32273w0, i10));
    }

    boolean J2() {
        return this.f32245W0;
    }

    public float K0() {
        return this.f32234R;
    }

    public void K1(float f10) {
        if (this.f32251a0 != f10) {
            float fJ0 = j0();
            this.f32251a0 = f10;
            float fJ1 = j0();
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    public float L0() {
        return this.f32265o0;
    }

    public void L1(int i10) {
        K1(this.f32273w0.getResources().getDimension(i10));
    }

    public ColorStateList M0() {
        return this.f32238T;
    }

    public void M1(ColorStateList colorStateList) {
        this.f32252b0 = true;
        if (this.f32250Z != colorStateList) {
            this.f32250Z = colorStateList;
            if (L2()) {
                Y0.a.o(this.f32248Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float N0() {
        return this.f32240U;
    }

    public void N1(int i10) {
        M1(p113i.a.a(this.f32273w0, i10));
    }

    public Drawable O0() {
        Drawable drawable = this.f32254d0;
        if (drawable != null) {
            return Y0.a.q(drawable);
        }
        return null;
    }

    public void O1(int i10) {
        P1(this.f32273w0.getResources().getBoolean(i10));
    }

    public CharSequence P0() {
        return this.f32258h0;
    }

    public void P1(boolean z10) {
        if (this.f32246X != z10) {
            boolean zL2 = L2();
            this.f32246X = z10;
            boolean zL3 = L2();
            if (zL2 != zL3) {
                if (zL3) {
                    h0(this.f32248Y);
                } else {
                    N2(this.f32248Y);
                }
                invalidateSelf();
                s1();
            }
        }
    }

    public float Q0() {
        return this.f32271u0;
    }

    public void Q1(float f10) {
        if (this.f32234R != f10) {
            this.f32234R = f10;
            invalidateSelf();
            s1();
        }
    }

    public float R0() {
        return this.f32257g0;
    }

    public void R1(int i10) {
        Q1(this.f32273w0.getResources().getDimension(i10));
    }

    public float S0() {
        return this.f32270t0;
    }

    public void S1(float f10) {
        if (this.f32265o0 != f10) {
            this.f32265o0 = f10;
            invalidateSelf();
            s1();
        }
    }

    public int[] T0() {
        return this.f32235R0;
    }

    public void T1(int i10) {
        S1(this.f32273w0.getResources().getDimension(i10));
    }

    public ColorStateList U0() {
        return this.f32256f0;
    }

    public void U1(ColorStateList colorStateList) {
        if (this.f32238T != colorStateList) {
            this.f32238T = colorStateList;
            if (this.f32249Y0) {
                c0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void V0(RectF rectF) {
        m0(getBounds(), rectF);
    }

    public void V1(int i10) {
        U1(p113i.a.a(this.f32273w0, i10));
    }

    public void W1(float f10) {
        if (this.f32240U != f10) {
            this.f32240U = f10;
            this.f32274x0.setStrokeWidth(f10);
            if (this.f32249Y0) {
                super.d0(f10);
            }
            invalidateSelf();
        }
    }

    public void X1(int i10) {
        W1(this.f32273w0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt Y0() {
        return this.f32243V0;
    }

    public c Z0() {
        return this.f32264n0;
    }

    public void Z1(Drawable drawable) {
        Drawable drawableO0 = O0();
        if (drawableO0 != drawable) {
            float fN0 = n0();
            this.f32254d0 = drawable != null ? Y0.a.r(drawable).mutate() : null;
            if (b.f15464a) {
                P2();
            }
            float fN1 = n0();
            N2(drawableO0);
            if (M2()) {
                h0(this.f32254d0);
            }
            invalidateSelf();
            if (fN0 != fN1) {
                s1();
            }
        }
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        s1();
        invalidateSelf();
    }

    public float a1() {
        return this.f32267q0;
    }

    public void a2(CharSequence charSequence) {
        if (this.f32258h0 != charSequence) {
            this.f32258h0 = p059e1.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float b1() {
        return this.f32266p0;
    }

    public void b2(float f10) {
        if (this.f32271u0 != f10) {
            this.f32271u0 = f10;
            invalidateSelf();
            if (M2()) {
                s1();
            }
        }
    }

    public ColorStateList c1() {
        return this.f32242V;
    }

    public void c2(int i10) {
        b2(this.f32273w0.getResources().getDimension(i10));
    }

    public c d1() {
        return this.f32263m0;
    }

    public void d2(int i10) {
        Z1(p113i.a.b(this.f32273w0, i10));
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f32227M0;
        if (i10 < 255) {
            canvas2 = canvas;
            iA = F7.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        x0(canvas2, bounds);
        u0(canvas2, bounds);
        if (this.f32249Y0) {
            super.draw(canvas2);
        }
        w0(canvas2, bounds);
        z0(canvas2, bounds);
        v0(canvas2, bounds);
        t0(canvas2, bounds);
        if (this.f32245W0) {
            B0(canvas2, bounds);
        }
        y0(canvas2, bounds);
        A0(canvas2, bounds);
        if (this.f32227M0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public CharSequence e1() {
        return this.f32244W;
    }

    public void e2(float f10) {
        if (this.f32257g0 != f10) {
            this.f32257g0 = f10;
            invalidateSelf();
            if (M2()) {
                s1();
            }
        }
    }

    public d f1() {
        return this.f32218D0.e();
    }

    public void f2(int i10) {
        e2(this.f32273w0.getResources().getDimension(i10));
    }

    public float g1() {
        return this.f32269s0;
    }

    public void g2(float f10) {
        if (this.f32270t0 != f10) {
            this.f32270t0 = f10;
            invalidateSelf();
            if (M2()) {
                s1();
            }
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f32227M0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f32228N0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f32234R;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f32265o0 + j0() + this.f32268r0 + this.f32218D0.h(e1().toString()) + this.f32269s0 + n0() + this.f32272v0), this.f32247X0);
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f32249Y0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f32236S);
        } else {
            outline.setRoundRect(bounds, this.f32236S);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public float h1() {
        return this.f32268r0;
    }

    public void h2(int i10) {
        g2(this.f32273w0.getResources().getDimension(i10));
    }

    public boolean i2(int[] iArr) {
        if (Arrays.equals(this.f32235R0, iArr)) {
            return false;
        }
        this.f32235R0 = iArr;
        if (M2()) {
            return t1(getState(), iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (p1(this.f32230P) || p1(this.f32232Q) || p1(this.f32238T)) {
            return true;
        }
        return (this.f32237S0 && p1(this.f32239T0)) || o1(this.f32218D0.e()) || r0() || q1(this.f32248Y) || q1(this.f32261k0) || p1(this.f32231P0);
    }

    float j0() {
        if (L2() || K2()) {
            return this.f32266p0 + X0() + this.f32267q0;
        }
        return 0.0f;
    }

    public boolean j1() {
        return this.f32237S0;
    }

    public void j2(ColorStateList colorStateList) {
        if (this.f32256f0 != colorStateList) {
            this.f32256f0 = colorStateList;
            if (M2()) {
                Y0.a.o(this.f32254d0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void k2(int i10) {
        j2(p113i.a.a(this.f32273w0, i10));
    }

    public boolean l1() {
        return this.f32259i0;
    }

    public void l2(boolean z10) {
        if (this.f32253c0 != z10) {
            boolean zM2 = M2();
            this.f32253c0 = z10;
            boolean zM3 = M2();
            if (zM2 != zM3) {
                if (zM3) {
                    h0(this.f32254d0);
                } else {
                    N2(this.f32254d0);
                }
                invalidateSelf();
                s1();
            }
        }
    }

    public boolean m1() {
        return q1(this.f32254d0);
    }

    public void m2(InterfaceC0422a interfaceC0422a) {
        this.f32241U0 = new WeakReference(interfaceC0422a);
    }

    float n0() {
        if (M2()) {
            return this.f32270t0 + this.f32257g0 + this.f32271u0;
        }
        return 0.0f;
    }

    public boolean n1() {
        return this.f32253c0;
    }

    public void n2(TextUtils.TruncateAt truncateAt) {
        this.f32243V0 = truncateAt;
    }

    public void o2(c cVar) {
        this.f32264n0 = cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (L2()) {
            zOnLayoutDirectionChanged |= Y0.a.m(this.f32248Y, i10);
        }
        if (K2()) {
            zOnLayoutDirectionChanged |= Y0.a.m(this.f32261k0, i10);
        }
        if (M2()) {
            zOnLayoutDirectionChanged |= Y0.a.m(this.f32254d0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (L2()) {
            zOnLevelChange |= this.f32248Y.setLevel(i10);
        }
        if (K2()) {
            zOnLevelChange |= this.f32261k0.setLevel(i10);
        }
        if (M2()) {
            zOnLevelChange |= this.f32254d0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f32249Y0) {
            super.onStateChange(iArr);
        }
        return t1(iArr, T0());
    }

    public void p2(int i10) {
        o2(c.c(this.f32273w0, i10));
    }

    Paint.Align q0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f32244W != null) {
            float fJ0 = this.f32265o0 + j0() + this.f32268r0;
            if (Y0.a.f(this) == 0) {
                pointF.x = rect.left + fJ0;
            } else {
                pointF.x = rect.right - fJ0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - p0();
        }
        return align;
    }

    public void q2(float f10) {
        if (this.f32267q0 != f10) {
            float fJ0 = j0();
            this.f32267q0 = f10;
            float fJ1 = j0();
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    public void r2(int i10) {
        q2(this.f32273w0.getResources().getDimension(i10));
    }

    protected void s1() {
        InterfaceC0422a interfaceC0422a = (InterfaceC0422a) this.f32241U0.get();
        if (interfaceC0422a != null) {
            interfaceC0422a.a();
        }
    }

    public void s2(float f10) {
        if (this.f32266p0 != f10) {
            float fJ0 = j0();
            this.f32266p0 = f10;
            float fJ1 = j0();
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f32227M0 != i10) {
            this.f32227M0 = i10;
            invalidateSelf();
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f32228N0 != colorFilter) {
            this.f32228N0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f32231P0 != colorStateList) {
            this.f32231P0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // T7.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f32233Q0 != mode) {
            this.f32233Q0 = mode;
            this.f32229O0 = com.google.android.material.drawable.d.k(this, this.f32231P0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (L2()) {
            visible |= this.f32248Y.setVisible(z10, z11);
        }
        if (K2()) {
            visible |= this.f32261k0.setVisible(z10, z11);
        }
        if (M2()) {
            visible |= this.f32254d0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(int i10) {
        s2(this.f32273w0.getResources().getDimension(i10));
    }

    public void u1(boolean z10) {
        if (this.f32259i0 != z10) {
            this.f32259i0 = z10;
            float fJ0 = j0();
            if (!z10 && this.f32225K0) {
                this.f32225K0 = false;
            }
            float fJ1 = j0();
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    public void u2(int i10) {
        this.f32247X0 = i10;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(int i10) {
        u1(this.f32273w0.getResources().getBoolean(i10));
    }

    public void v2(ColorStateList colorStateList) {
        if (this.f32242V != colorStateList) {
            this.f32242V = colorStateList;
            O2();
            onStateChange(getState());
        }
    }

    public void w1(Drawable drawable) {
        if (this.f32261k0 != drawable) {
            float fJ0 = j0();
            this.f32261k0 = drawable;
            float fJ1 = j0();
            N2(this.f32261k0);
            h0(this.f32261k0);
            invalidateSelf();
            if (fJ0 != fJ1) {
                s1();
            }
        }
    }

    public void w2(int i10) {
        v2(p113i.a.a(this.f32273w0, i10));
    }

    public void x1(int i10) {
        w1(p113i.a.b(this.f32273w0, i10));
    }

    void x2(boolean z10) {
        this.f32245W0 = z10;
    }

    public void y1(ColorStateList colorStateList) {
        if (this.f32262l0 != colorStateList) {
            this.f32262l0 = colorStateList;
            if (r0()) {
                Y0.a.o(this.f32261k0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void y2(c cVar) {
        this.f32263m0 = cVar;
    }

    public void z1(int i10) {
        y1(p113i.a.a(this.f32273w0, i10));
    }

    public void z2(int i10) {
        y2(c.c(this.f32273w0, i10));
    }
}
