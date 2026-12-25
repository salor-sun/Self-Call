package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1769s;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f32500t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Paint f32501u0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Typeface f32502A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f32503B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Typeface f32504C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Q7.a f32505D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Q7.a f32506E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f32508G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f32509H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f32510I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f32512K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Bitmap f32513L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Paint f32514M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f32515N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f32516O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f32517P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f32518Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f32519R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f32520S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int[] f32521T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f32522U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final TextPaint f32523V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final TextPaint f32524W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private TimeInterpolator f32525X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private TimeInterpolator f32526Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f32527Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f32528a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f32529a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f32530b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f32531b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32532c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f32533c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32534d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f32535d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32536e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f32537e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32538f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f32539f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f32540g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ColorStateList f32541g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f32542h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f32543h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f32544i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f32545i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f32547j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StaticLayout f32549k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f32551l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f32553m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f32554n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f32555n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f32556o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f32557o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f32558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f32560q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f32562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f32564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f32566t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f32567u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f32568v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f32569w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f32570x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f32571y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f32572z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32546j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32548k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f32550l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f32552m = 15.0f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextUtils.TruncateAt f32507F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f32511J = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f32559p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f32561q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f32563r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f32565s0 = h.f32582n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class C0425a implements Q7.a.InterfaceC0198a {
        C0425a() {
        }

        @Override // Q7.a.InterfaceC0198a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f32528a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f32523V = textPaint;
        this.f32524W = new TextPaint(textPaint);
        this.f32542h = new Rect();
        this.f32540g = new Rect();
        this.f32544i = new RectF();
        this.f32536e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f32550l);
        textPaint.setTypeface(this.f32572z);
        textPaint.setLetterSpacing(this.f32545i0);
    }

    private void B(float f10) {
        if (this.f32532c) {
            this.f32544i.set(f10 < this.f32536e ? this.f32540g : this.f32542h);
            return;
        }
        this.f32544i.left = G(this.f32540g.left, this.f32542h.left, f10, this.f32525X);
        this.f32544i.top = G(this.f32560q, this.f32562r, f10, this.f32525X);
        this.f32544i.right = G(this.f32540g.right, this.f32542h.right, f10, this.f32525X);
        this.f32544i.bottom = G(this.f32540g.bottom, this.f32542h.bottom, f10, this.f32525X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return AbstractC1735a0.z(this.f32528a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        return (z10 ? p059e1.n.f34388d : p059e1.n.f34387c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return C7.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f32553m0 = f10;
        AbstractC1735a0.d0(this.f32528a);
    }

    private boolean U(Typeface typeface) {
        Q7.a aVar = this.f32506E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f32571y == typeface) {
            return false;
        }
        this.f32571y = typeface;
        Typeface typefaceB = Q7.h.b(this.f32528a.getContext().getResources().getConfiguration(), typeface);
        this.f32570x = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f32571y;
        }
        this.f32569w = typefaceB;
        return true;
    }

    private void Y(float f10) {
        this.f32555n0 = f10;
        AbstractC1735a0.d0(this.f32528a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.f32509H;
        if (charSequence != null && (staticLayout = this.f32549k0) != null) {
            this.f32557o0 = TextUtils.ellipsize(charSequence, this.f32523V, staticLayout.getWidth(), this.f32507F);
        }
        CharSequence charSequence2 = this.f32557o0;
        float fI = 0.0f;
        if (charSequence2 != null) {
            this.f32551l0 = I(this.f32523V, charSequence2);
        } else {
            this.f32551l0 = 0.0f;
        }
        int iB = AbstractC1769s.b(this.f32548k, this.f32510I ? 1 : 0);
        int i10 = iB & 112;
        if (i10 == 48) {
            this.f32562r = this.f32542h.top;
        } else if (i10 != 80) {
            this.f32562r = this.f32542h.centerY() - ((this.f32523V.descent() - this.f32523V.ascent()) / 2.0f);
        } else {
            this.f32562r = this.f32542h.bottom + this.f32523V.ascent();
        }
        int i11 = iB & 8388615;
        if (i11 == 1) {
            this.f32566t = this.f32542h.centerX() - (this.f32551l0 / 2.0f);
        } else if (i11 != 5) {
            this.f32566t = this.f32542h.left;
        } else {
            this.f32566t = this.f32542h.right - this.f32551l0;
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f32549k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f32549k0;
        if (staticLayout3 == null || this.f32559p0 <= 1) {
            CharSequence charSequence3 = this.f32509H;
            if (charSequence3 != null) {
                fI = I(this.f32523V, charSequence3);
            }
        } else {
            fI = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f32549k0;
        this.f32558p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iB2 = AbstractC1769s.b(this.f32546j, this.f32510I ? 1 : 0);
        int i12 = iB2 & 112;
        if (i12 == 48) {
            this.f32560q = this.f32540g.top;
        } else if (i12 != 80) {
            this.f32560q = this.f32540g.centerY() - (height / 2.0f);
        } else {
            this.f32560q = (this.f32540g.bottom - height) + this.f32523V.descent();
        }
        int i13 = iB2 & 8388615;
        if (i13 == 1) {
            this.f32564s = this.f32540g.centerX() - (fI / 2.0f);
        } else if (i13 != 5) {
            this.f32564s = this.f32540g.left;
        } else {
            this.f32564s = this.f32540g.right - fI;
        }
        j();
        d0(this.f32530b);
    }

    private boolean b0(Typeface typeface) {
        Q7.a aVar = this.f32505D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f32503B == typeface) {
            return false;
        }
        this.f32503B = typeface;
        Typeface typefaceB = Q7.h.b(this.f32528a.getContext().getResources().getConfiguration(), typeface);
        this.f32502A = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f32503B;
        }
        this.f32572z = typefaceB;
        return true;
    }

    private void c() {
        g(this.f32530b);
    }

    private float d(float f10) {
        float f11 = this.f32536e;
        return f10 <= f11 ? C7.a.b(1.0f, 0.0f, this.f32534d, f11, f10) : C7.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        h(f10);
        boolean z10 = f32500t0 && this.f32515N != 1.0f;
        this.f32512K = z10;
        if (z10) {
            n();
        }
        AbstractC1735a0.d0(this.f32528a);
    }

    private float e() {
        float f10 = this.f32534d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean zD = D();
        return this.f32511J ? F(charSequence, zD) : zD;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f32532c) {
            this.f32567u = G(this.f32564s, this.f32566t, f10, this.f32525X);
            this.f32568v = G(this.f32560q, this.f32562r, f10, this.f32525X);
            d0(f10);
            f11 = f10;
        } else if (f10 < this.f32536e) {
            this.f32567u = this.f32564s;
            this.f32568v = this.f32560q;
            d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f32567u = this.f32566t;
            this.f32568v = this.f32562r - Math.max(0, this.f32538f);
            d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C7.a.f2534b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f32556o != this.f32554n) {
            this.f32523V.setColor(a(v(), t(), f11));
        } else {
            this.f32523V.setColor(t());
        }
        int i10 = Build.VERSION.SDK_INT;
        float f12 = this.f32543h0;
        float f13 = this.f32545i0;
        if (f12 != f13) {
            this.f32523V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.f32523V.setLetterSpacing(f12);
        }
        this.f32517P = G(this.f32535d0, this.f32527Z, f10, null);
        this.f32518Q = G(this.f32537e0, this.f32529a0, f10, null);
        this.f32519R = G(this.f32539f0, this.f32531b0, f10, null);
        int iA = a(u(this.f32541g0), u(this.f32533c0), f10);
        this.f32520S = iA;
        this.f32523V.setShadowLayer(this.f32517P, this.f32518Q, this.f32519R, iA);
        if (this.f32532c) {
            this.f32523V.setAlpha((int) (d(f10) * this.f32523V.getAlpha()));
            if (i10 >= 31) {
                TextPaint textPaint = this.f32523V;
                textPaint.setShadowLayer(this.f32517P, this.f32518Q, this.f32519R, J7.a.a(this.f32520S, textPaint.getAlpha()));
            }
        }
        AbstractC1735a0.d0(this.f32528a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.f32508G == null) {
            return;
        }
        float fWidth = this.f32542h.width();
        float fWidth2 = this.f32540g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f32552m;
            f12 = this.f32543h0;
            this.f32515N = 1.0f;
            typeface = this.f32569w;
        } else {
            float f13 = this.f32550l;
            float f14 = this.f32545i0;
            Typeface typeface2 = this.f32572z;
            if (C(f10, 0.0f)) {
                this.f32515N = 1.0f;
            } else {
                this.f32515N = G(this.f32550l, this.f32552m, f10, this.f32526Y) / this.f32550l;
            }
            float f15 = this.f32552m / this.f32550l;
            fWidth = (z10 || this.f32532c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.f32516O != f11;
            boolean z13 = this.f32547j0 != f12;
            boolean z14 = this.f32504C != typeface;
            StaticLayout staticLayout = this.f32549k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f32522U;
            this.f32516O = f11;
            this.f32547j0 = f12;
            this.f32504C = typeface;
            this.f32522U = false;
            this.f32523V.setLinearText(this.f32515N != 1.0f);
            z11 = z15;
        }
        if (this.f32509H == null || z11) {
            this.f32523V.setTextSize(this.f32516O);
            this.f32523V.setTypeface(this.f32504C);
            this.f32523V.setLetterSpacing(this.f32547j0);
            this.f32510I = f(this.f32508G);
            StaticLayout staticLayoutK = k(j0() ? this.f32559p0 : 1, fWidth, this.f32510I);
            this.f32549k0 = staticLayoutK;
            this.f32509H = staticLayoutK.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.f32513L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f32513L = null;
        }
    }

    private boolean j0() {
        if (this.f32559p0 > 1) {
            return (!this.f32510I || this.f32532c) && !this.f32512K;
        }
        return false;
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        return (StaticLayout) p073f1.g.g(h.b(this.f32508G, this.f32523V, (int) f10).d(this.f32507F).g(z10).c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).f(false).i(i10).h(this.f32561q0, this.f32563r0).e(this.f32565s0).j(null).a());
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.f32523V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f32532c) {
            this.f32523V.setAlpha((int) (this.f32555n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f32523V;
                textPaint.setShadowLayer(this.f32517P, this.f32518Q, this.f32519R, J7.a.a(this.f32520S, textPaint.getAlpha()));
            }
            this.f32549k0.draw(canvas);
        }
        if (!this.f32532c) {
            this.f32523V.setAlpha((int) (this.f32553m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f32523V;
            textPaint2.setShadowLayer(this.f32517P, this.f32518Q, this.f32519R, J7.a.a(this.f32520S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f32549k0.getLineBaseline(0);
        CharSequence charSequence = this.f32557o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.f32523V);
        if (i10 >= 31) {
            this.f32523V.setShadowLayer(this.f32517P, this.f32518Q, this.f32519R, this.f32520S);
        }
        if (this.f32532c) {
            return;
        }
        String strTrim = this.f32557o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f32523V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f32549k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.f32523V);
    }

    private void n() {
        if (this.f32513L != null || this.f32540g.isEmpty() || TextUtils.isEmpty(this.f32509H)) {
            return;
        }
        g(0.0f);
        int width = this.f32549k0.getWidth();
        int height = this.f32549k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f32513L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f32549k0.draw(new Canvas(this.f32513L));
        if (this.f32514M == null) {
            this.f32514M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f32551l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f32510I ? this.f32542h.left : this.f32542h.right - this.f32551l0;
        }
        return this.f32510I ? this.f32542h.right - this.f32551l0 : this.f32542h.left;
    }

    private float s(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f32551l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f32510I ? rectF.left + this.f32551l0 : this.f32542h.right;
        }
        return this.f32510I ? this.f32542h.right : rectF.left + this.f32551l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f32521T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f32554n);
    }

    private Layout.Alignment y() {
        int iB = AbstractC1769s.b(this.f32546j, this.f32510I ? 1 : 0) & 7;
        if (iB == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iB != 5) {
            return this.f32510I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f32510I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f32552m);
        textPaint.setTypeface(this.f32569w);
        textPaint.setLetterSpacing(this.f32543h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f32556o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f32554n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f32571y;
            if (typeface != null) {
                this.f32570x = Q7.h.b(configuration, typeface);
            }
            Typeface typeface2 = this.f32503B;
            if (typeface2 != null) {
                this.f32502A = Q7.h.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f32570x;
            if (typeface3 == null) {
                typeface3 = this.f32571y;
            }
            this.f32569w = typeface3;
            Typeface typeface4 = this.f32502A;
            if (typeface4 == null) {
                typeface4 = this.f32503B;
            }
            this.f32572z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z10) {
        if ((this.f32528a.getHeight() <= 0 || this.f32528a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f32556o == colorStateList && this.f32554n == colorStateList) {
            return;
        }
        this.f32556o = colorStateList;
        this.f32554n = colorStateList;
        J();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (L(this.f32542h, i10, i11, i12, i13)) {
            return;
        }
        this.f32542h.set(i10, i11, i12, i13);
        this.f32522U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        Q7.d dVar = new Q7.d(this.f32528a.getContext(), i10);
        if (dVar.i() != null) {
            this.f32556o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f32552m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f13761c;
        if (colorStateList != null) {
            this.f32533c0 = colorStateList;
        }
        this.f32529a0 = dVar.f13766h;
        this.f32531b0 = dVar.f13767i;
        this.f32527Z = dVar.f13768j;
        this.f32543h0 = dVar.f13770l;
        Q7.a aVar = this.f32506E;
        if (aVar != null) {
            aVar.c();
        }
        this.f32506E = new Q7.a(new C0425a(), dVar.e());
        dVar.g(this.f32528a.getContext(), this.f32506E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f32556o != colorStateList) {
            this.f32556o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f32548k != i10) {
            this.f32548k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (L(this.f32540g, i10, i11, i12, i13)) {
            return;
        }
        this.f32540g.set(i10, i11, i12, i13);
        this.f32522U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f32545i0 != f10) {
            this.f32545i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f32546j != i10) {
            this.f32546j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f32550l != f10) {
            this.f32550l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float fA = p002a1.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f32530b) {
            this.f32530b = fA;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.f32525X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.f32521T = iArr;
        if (!E()) {
            return false;
        }
        J();
        return true;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f32508G, charSequence)) {
            this.f32508G = charSequence;
            this.f32509H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.f32526Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean zU = U(typeface);
        boolean zB0 = b0(typeface);
        if (zU || zB0) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f32509H == null || this.f32544i.width() <= 0.0f || this.f32544i.height() <= 0.0f) {
            return;
        }
        this.f32523V.setTextSize(this.f32516O);
        float f10 = this.f32567u;
        float f11 = this.f32568v;
        boolean z10 = this.f32512K && this.f32513L != null;
        float f12 = this.f32515N;
        if (f12 != 1.0f && !this.f32532c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f32513L, f10, f11, this.f32514M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!j0() || (this.f32532c && this.f32530b <= this.f32536e)) {
            canvas.translate(f10, f11);
            this.f32549k0.draw(canvas);
        } else {
            m(canvas, this.f32567u - this.f32549k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.f32510I = f(this.f32508G);
        rectF.left = Math.max(r(i10, i11), this.f32542h.left);
        rectF.top = this.f32542h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f32542h.right);
        rectF.bottom = this.f32542h.top + q();
    }

    public ColorStateList p() {
        return this.f32556o;
    }

    public float q() {
        z(this.f32524W);
        return -this.f32524W.ascent();
    }

    public int t() {
        return u(this.f32556o);
    }

    public float w() {
        A(this.f32524W);
        return -this.f32524W.ascent();
    }

    public float x() {
        return this.f32530b;
    }
}
