package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.e0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.P;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: loaded from: classes2.dex */
public class m extends D implements P {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f30730J = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f30731A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f30732B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f30733C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private float f30734D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f30735E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f30736F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f30737G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p260s6.q f30738H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Spannable f30739I;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f30740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f30741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextUtils.TruncateAt f30742z;

    public m(Context context) {
        super(context);
        this.f30738H = p260s6.q.VISIBLE;
        v();
    }

    private ReactContext getReactContext() {
        Context context = getContext();
        return context instanceof e0 ? (ReactContext) ((e0) context).getBaseContext() : (ReactContext) context;
    }

    private void u() {
        if (!Float.isNaN(this.f30732B)) {
            setTextSize(0, this.f30732B);
        }
        if (Float.isNaN(this.f30734D)) {
            return;
        }
        super.setLetterSpacing(this.f30734D);
    }

    private void v() {
        this.f30741y = Integer.MAX_VALUE;
        this.f30731A = false;
        this.f30735E = 0;
        this.f30736F = false;
        this.f30737G = false;
        this.f30742z = TextUtils.TruncateAt.END;
        this.f30732B = Float.NaN;
        this.f30733C = Float.NaN;
        this.f30734D = 0.0f;
        this.f30738H = p260s6.q.VISIBLE;
        this.f30739I = null;
    }

    @Override // com.facebook.react.uimanager.P
    public int d(float f10, float f11) {
        int i10;
        CharSequence text = getText();
        int id = getId();
        int i11 = (int) f10;
        int i12 = (int) f11;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i12);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i11 >= lineLeft && i11 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i11);
                    A6.k[] kVarArr = (A6.k[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, A6.k.class);
                    if (kVarArr != null) {
                        int length = text.length();
                        for (int i13 = 0; i13 < kVarArr.length; i13++) {
                            int spanStart = spanned.getSpanStart(kVarArr[i13]);
                            int spanEnd = spanned.getSpanEnd(kVarArr[i13]);
                            if (spanEnd >= offsetForHorizontal && (i10 = spanEnd - spanStart) <= length) {
                                id = kVarArr[i13].a();
                                length = i10;
                            }
                        }
                        return id;
                    }
                } catch (ArrayIndexOutOfBoundsException e10) {
                    p146k4.a.m("ReactNative", "Crash in HorizontalMeasurementProvider: " + e10.getMessage());
                }
            }
        }
        return id;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (AbstractC1735a0.M(this)) {
            C1734a c1734aL = AbstractC1735a0.l(this);
            if (c1734aL instanceof p185n1.a) {
                return ((p185n1.a) c1734aL).v(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C1734a c1734aL = AbstractC1735a0.l(this);
        return (c1734aL != null && getMovementMethod() == null && (c1734aL instanceof n) && ((n) c1734aL).w(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public Spannable getSpanned() {
        return this.f30739I;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                if (pVar.a() == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f30736F) {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        } else {
            setTextIsSelectable(false);
        }
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                pVar.c();
            }
        }
    }

    @Override // androidx.appcompat.widget.D, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                pVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        P5.c cVar = new P5.c("ReactTextView.onDraw");
        try {
            Spannable spanned = getSpanned();
            if (this.f30731A && spanned != null && this.f30737G) {
                this.f30737G = false;
                float width = getWidth();
                com.facebook.yoga.p pVar = com.facebook.yoga.p.EXACTLY;
                t.a(spanned, width, pVar, getHeight(), pVar, this.f30733C, this.f30741y, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, Build.VERSION.SDK_INT < 26 ? -1 : getJustificationMode(), getPaint());
                setText(spanned);
            }
            if (this.f30738H != p260s6.q.VISIBLE) {
                C2088a.a(this, canvas);
            }
            super.onDraw(canvas);
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                pVar.e();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        C1734a c1734aL = AbstractC1735a0.l(this);
        if (c1734aL != null && (c1734aL instanceof n) && getMovementMethod() == null) {
            ((n) c1734aL).I(z10, i10, rect);
        }
    }

    @Override // androidx.appcompat.widget.D, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int lineRight;
        int id = getId();
        if ((getText() instanceof Spanned) && p176m6.a.a(id) != 2 && !I5.a.f7557f) {
            UIManagerModule uIManagerModule = (UIManagerModule) A5.a.c((UIManagerModule) getReactContext().getNativeModule(UIManagerModule.class));
            Spanned spanned = (Spanned) getText();
            Layout layout = getLayout();
            if (layout != null) {
                A6.q[] qVarArr = (A6.q[]) spanned.getSpans(0, spanned.length(), A6.q.class);
                int i14 = i12 - i10;
                int i15 = i13 - i11;
                int length = qVarArr.length;
                int i16 = 0;
                while (i16 < length) {
                    A6.q qVar = qVarArr[i16];
                    View viewResolveView = uIManagerModule.resolveView(qVar.b());
                    int spanStart = spanned.getSpanStart(qVar);
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    if ((layout.getEllipsisCount(lineForOffset) <= 0 || spanStart < layout.getLineStart(lineForOffset) + layout.getEllipsisStart(lineForOffset)) && lineForOffset < this.f30741y && spanStart < layout.getLineEnd(lineForOffset)) {
                        int iC = qVar.c();
                        int iA = qVar.a();
                        boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
                        boolean z11 = layout.getParagraphDirection(lineForOffset) == -1;
                        if (spanStart == spanned.length() - 1) {
                            float lineWidth = (spanned.length() <= 0 || spanned.charAt(layout.getLineEnd(lineForOffset) + (-1)) != '\n') ? layout.getLineWidth(lineForOffset) : layout.getLineMax(lineForOffset);
                            if (z11) {
                                lineRight = i14 - ((int) lineWidth);
                            } else {
                                lineRight = (int) layout.getLineRight(lineForOffset);
                                lineRight -= iC;
                            }
                        } else {
                            int primaryHorizontal = (int) (z11 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart));
                            lineRight = z11 ? i14 - (((int) layout.getLineRight(lineForOffset)) - primaryHorizontal) : primaryHorizontal;
                            if (zIsRtlCharAt) {
                                lineRight -= iC;
                            }
                        }
                        int totalPaddingRight = lineRight + (zIsRtlCharAt ? getTotalPaddingRight() : getTotalPaddingLeft());
                        int i17 = i10 + totalPaddingRight;
                        int totalPaddingTop = (getTotalPaddingTop() + layout.getLineBaseline(lineForOffset)) - iA;
                        int i18 = i11 + totalPaddingTop;
                        viewResolveView.setVisibility((i14 <= totalPaddingRight || i15 <= totalPaddingTop) ? 8 : 0);
                        viewResolveView.layout(i17, i18, iC + i17, iA + i18);
                    } else {
                        viewResolveView.setVisibility(8);
                    }
                    i16++;
                    uIManagerModule = uIManagerModule;
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.D, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        P5.c cVar = new P5.c("ReactTextView.onMeasure");
        try {
            super.onMeasure(i10, i11);
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                pVar.f();
            }
        }
    }

    public void setAdjustFontSizeToFit(boolean z10) {
        this.f30731A = z10;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        x(f10, p260s6.d.BORDER_RADIUS.ordinal());
    }

    public void setBorderStyle(String str) {
        C2088a.s(this, str == null ? null : p260s6.f.f(str));
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i10) {
        super.setBreakStrategy(i10);
        this.f30737G = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.f30742z = truncateAt;
    }

    public void setFontSize(float f10) {
        this.f30732B = (float) (this.f30731A ? Math.ceil(J.k(f10)) : Math.ceil(J.i(f10)));
        u();
    }

    void setGravityHorizontal(int i10) {
        if (i10 == 0) {
            i10 = 8388611;
        }
        setGravity(i10 | (getGravity() & (-8388616)));
    }

    void setGravityVertical(int i10) {
        if (i10 == 0) {
            i10 = 48;
        }
        setGravity(i10 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i10) {
        super.setHyphenationFrequency(i10);
        this.f30737G = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z10) {
        super.setIncludeFontPadding(z10);
        this.f30737G = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        this.f30734D = J.i(f10) / this.f30732B;
        u();
    }

    public void setLinkifyMask(int i10) {
        this.f30735E = i10;
    }

    public void setMinimumFontSize(float f10) {
        this.f30733C = f10;
        this.f30737G = true;
    }

    public void setNumberOfLines(int i10) {
        if (i10 == 0) {
            i10 = Integer.MAX_VALUE;
        }
        this.f30741y = i10;
        setMaxLines(i10);
        this.f30737G = true;
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f30738H = p260s6.q.VISIBLE;
        } else {
            p260s6.q qVarF = p260s6.q.f(str);
            if (qVarF == null) {
                qVarF = p260s6.q.VISIBLE;
            }
            this.f30738H = qVarF;
        }
        invalidate();
    }

    public void setSpanned(Spannable spannable) {
        this.f30739I = spannable;
        this.f30737G = true;
    }

    public void setText(i iVar) {
        P5.c cVar = new P5.c("ReactTextView.setText(ReactTextUpdate)");
        try {
            this.f30740x = iVar.a();
            if (getLayoutParams() == null) {
                setLayoutParams(f30730J);
            }
            Spannable spannableH = iVar.h();
            int i10 = this.f30735E;
            if (i10 > 0) {
                Linkify.addLinks(spannableH, i10);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannableH);
            float fE = iVar.e();
            float fG = iVar.g();
            float f10 = iVar.f();
            float fD = iVar.d();
            if (fE != -1.0f && fG != -1.0f && f10 != -1.0f && fD != -1.0f) {
                setPadding((int) Math.floor(fE), (int) Math.floor(fG), (int) Math.floor(f10), (int) Math.floor(fD));
            }
            int i11 = iVar.i();
            if (i11 != getGravityHorizontal()) {
                setGravityHorizontal(i11);
            }
            if (getBreakStrategy() != iVar.j()) {
                setBreakStrategy(iVar.j());
            }
            if (Build.VERSION.SDK_INT >= 26 && getJustificationMode() != iVar.c()) {
                setJustificationMode(iVar.c());
            }
            requestLayout();
            cVar.close();
        } catch (Throwable th) {
            try {
                cVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z10) {
        this.f30736F = z10;
        super.setTextIsSelectable(z10);
    }

    @Override // android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (this.f30740x && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (A6.p pVar : (A6.p[]) spanned.getSpans(0, spanned.length(), A6.p.class)) {
                if (pVar.a() == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }

    void w() {
        v();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        C2088a.n(this);
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            setJustificationMode(0);
        }
        setLayoutParams(f30730J);
        super.setText((CharSequence) null);
        u();
        setGravity(8388659);
        setNumberOfLines(this.f30741y);
        setAdjustFontSizeToFit(this.f30731A);
        setLinkifyMask(this.f30735E);
        setTextIsSelectable(this.f30736F);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.f30742z);
        setEnabled(true);
        if (i10 >= 26) {
            setFocusable(16);
        }
        setHyphenationFrequency(0);
        y();
    }

    public void x(float f10, int i10) {
        C2088a.r(this, p260s6.d.values()[i10], Float.isNaN(f10) ? null : new A(J.g(f10), B.POINT));
    }

    public void y() {
        setEllipsize((this.f30741y == Integer.MAX_VALUE || this.f30731A) ? null : this.f30742z);
    }
}
