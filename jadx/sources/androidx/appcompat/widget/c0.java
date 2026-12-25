package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.view.AbstractC1735a0;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends CompoundButton {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Property f21160l0 = new a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int[] f21161m0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f21162A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f21163B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f21164C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f21165D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private CharSequence f21166E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private CharSequence f21167F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f21168G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f21169H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f21170I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f21171J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f21172K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private float f21173L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private float f21174M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private VelocityTracker f21175N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f21176O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    float f21177P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f21178Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f21179R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f21180S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f21181T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f21182U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f21183V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f21184W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f21185a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final TextPaint f21186b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f21187c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Layout f21188d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private Layout f21189e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TransformationMethod f21190f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    ObjectAnimator f21191g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final C f21192h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private C1669n f21193i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b f21194j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final Rect f21195k0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f21196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ColorStateList f21197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PorterDuff.Mode f21198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f21199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f21200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f21201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorStateList f21202w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private PorterDuff.Mode f21203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21204y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21205z;

    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(c0 c0Var) {
            return Float.valueOf(c0Var.f21177P);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c0 c0Var, Float f10) {
            c0Var.setThumbPosition(f10.floatValue());
        }
    }

    static class b extends androidx.emoji2.text.f.AbstractC0326f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Reference f21206q;

        b(c0 c0Var) {
            this.f21206q = new WeakReference(c0Var);
        }

        @Override // androidx.emoji2.text.f.AbstractC0326f
        public void a(Throwable th) {
            c0 c0Var = (c0) this.f21206q.get();
            if (c0Var != null) {
                c0Var.j();
            }
        }

        @Override // androidx.emoji2.text.f.AbstractC0326f
        public void b() {
            c0 c0Var = (c0) this.f21206q.get();
            if (c0Var != null) {
                c0Var.j();
            }
        }
    }

    public c0(Context context) {
        this(context, null);
    }

    private void a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<c0, Float>) f21160l0, z10 ? 1.0f : 0.0f);
        this.f21191g0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f21191g0.setAutoCancel(true);
        this.f21191g0.start();
    }

    private void b() {
        Drawable drawable = this.f21196q;
        if (drawable != null) {
            if (this.f21199t || this.f21200u) {
                Drawable drawableMutate = Y0.a.r(drawable).mutate();
                this.f21196q = drawableMutate;
                if (this.f21199t) {
                    Y0.a.o(drawableMutate, this.f21197r);
                }
                if (this.f21200u) {
                    Y0.a.p(this.f21196q, this.f21198s);
                }
                if (this.f21196q.isStateful()) {
                    this.f21196q.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f21201v;
        if (drawable != null) {
            if (this.f21204y || this.f21205z) {
                Drawable drawableMutate = Y0.a.r(drawable).mutate();
                this.f21201v = drawableMutate;
                if (this.f21204y) {
                    Y0.a.o(drawableMutate, this.f21202w);
                }
                if (this.f21205z) {
                    Y0.a.p(this.f21201v, this.f21203x);
                }
                if (this.f21201v.isStateful()) {
                    this.f21201v.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f21191g0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static float f(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod transformationMethodF = getEmojiTextViewHelper().f(this.f21190f0);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    private C1669n getEmojiTextViewHelper() {
        if (this.f21193i0 == null) {
            this.f21193i0 = new C1669n(this);
        }
        return this.f21193i0;
    }

    private boolean getTargetCheckedState() {
        return this.f21177P > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((s0.b(this) ? 1.0f - this.f21177P : this.f21177P) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f21201v;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f21195k0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f21196q;
        Rect rectD = drawable2 != null ? O.d(drawable2) : O.f20845c;
        return ((((this.f21178Q - this.f21180S) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    private boolean h(float f10, float f11) {
        if (this.f21196q == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f21196q.getPadding(this.f21195k0);
        int i10 = this.f21182U;
        int i11 = this.f21172K;
        int i12 = i10 - i11;
        int i13 = (this.f21181T + thumbOffset) - i11;
        int i14 = this.f21180S + i13;
        Rect rect = this.f21195k0;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.f21184W + i11));
    }

    private Layout i(CharSequence charSequence) {
        TextPaint textPaint = this.f21186b0;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f21168G;
            if (string == null) {
                string = getResources().getString(p099h.h.f36263b);
            }
            AbstractC1735a0.F0(this, string);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f21166E;
            if (string == null) {
                string = getResources().getString(p099h.h.f36264c);
            }
            AbstractC1735a0.F0(this, string);
        }
    }

    private void o(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        n(typeface, i11);
    }

    private void p() {
        if (this.f21194j0 == null && this.f21193i0.b() && androidx.emoji2.text.f.i()) {
            androidx.emoji2.text.f fVarC = androidx.emoji2.text.f.c();
            int iE = fVarC.e();
            if (iE == 3 || iE == 0) {
                b bVar = new b(this);
                this.f21194j0 = bVar;
                fVarC.t(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f21171J = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f21175N.computeCurrentVelocity(1000);
            float xVelocity = this.f21175N.getXVelocity();
            if (Math.abs(xVelocity) <= this.f21176O) {
                targetCheckedState = getTargetCheckedState();
            } else if (!s0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f21168G = charSequence;
        this.f21169H = g(charSequence);
        this.f21189e0 = null;
        if (this.f21170I) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f21166E = charSequence;
        this.f21167F = g(charSequence);
        this.f21188d0 = null;
        if (this.f21170I) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f21195k0;
        int i12 = this.f21181T;
        int i13 = this.f21182U;
        int i14 = this.f21183V;
        int i15 = this.f21184W;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f21196q;
        Rect rectD = drawable != null ? O.d(drawable) : O.f20845c;
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectD != null) {
                int i17 = rectD.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectD.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectD.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectD.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f21201v.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f21201v.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f21196q;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f21180S + rect.right;
            this.f21196q.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                Y0.a.l(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f21196q;
        if (drawable != null) {
            Y0.a.k(drawable, f10, f11);
        }
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null) {
            Y0.a.k(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f21196q;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!s0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f21178Q;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f21164C : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (s0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f21178Q;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f21164C : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f21170I;
    }

    public boolean getSplitTrack() {
        return this.f21165D;
    }

    public int getSwitchMinWidth() {
        return this.f21163B;
    }

    public int getSwitchPadding() {
        return this.f21164C;
    }

    public CharSequence getTextOff() {
        return this.f21168G;
    }

    public CharSequence getTextOn() {
        return this.f21166E;
    }

    public Drawable getThumbDrawable() {
        return this.f21196q;
    }

    protected final float getThumbPosition() {
        return this.f21177P;
    }

    public int getThumbTextPadding() {
        return this.f21162A;
    }

    public ColorStateList getThumbTintList() {
        return this.f21197r;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f21198s;
    }

    public Drawable getTrackDrawable() {
        return this.f21201v;
    }

    public ColorStateList getTrackTintList() {
        return this.f21202w;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f21203x;
    }

    void j() {
        setTextOnInternal(this.f21166E);
        setTextOffInternal(this.f21168G);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f21196q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f21191g0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f21191g0.end();
        this.f21191g0 = null;
    }

    public void m(Context context, int i10) {
        h0 h0VarT = h0.t(context, i10, p099h.j.f36373S2);
        ColorStateList colorStateListC = h0VarT.c(p099h.j.f36389W2);
        if (colorStateListC != null) {
            this.f21187c0 = colorStateListC;
        } else {
            this.f21187c0 = getTextColors();
        }
        int iF = h0VarT.f(p099h.j.f36377T2, 0);
        if (iF != 0) {
            float f10 = iF;
            if (f10 != this.f21186b0.getTextSize()) {
                this.f21186b0.setTextSize(f10);
                requestLayout();
            }
        }
        o(h0VarT.k(p099h.j.f36381U2, -1), h0VarT.k(p099h.j.f36385V2, -1));
        if (h0VarT.a(p099h.j.f36411b3, false)) {
            this.f21190f0 = new p155l.a(getContext());
        } else {
            this.f21190f0 = null;
        }
        setTextOnInternal(this.f21166E);
        setTextOffInternal(this.f21168G);
        h0VarT.x();
    }

    public void n(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.f21186b0.setFakeBoldText(false);
            this.f21186b0.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.f21186b0.setFakeBoldText((i11 & 1) != 0);
            this.f21186b0.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21161m0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f21195k0;
        Drawable drawable = this.f21201v;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f21182U;
        int i11 = this.f21184W;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f21196q;
        if (drawable != null) {
            if (!this.f21165D || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = O.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectD.left;
                rect.right -= rectD.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f21188d0 : this.f21189e0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f21187c0;
            if (colorStateList != null) {
                this.f21186b0.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f21186b0.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f21166E : this.f21168G;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f21196q != null) {
            Rect rect = this.f21195k0;
            Drawable drawable = this.f21201v;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = O.d(this.f21196q);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (s0.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f21178Q + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f21178Q) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.f21179R;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f21179R;
            }
            this.f21181T = paddingLeft;
            this.f21182U = paddingTop;
            this.f21184W = height;
            this.f21183V = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.f21179R;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.f21181T = paddingLeft;
        this.f21182U = paddingTop;
        this.f21184W = height;
        this.f21183V = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f21170I) {
            if (this.f21188d0 == null) {
                this.f21188d0 = i(this.f21167F);
            }
            if (this.f21189e0 == null) {
                this.f21189e0 = i(this.f21169H);
            }
        }
        Rect rect = this.f21195k0;
        Drawable drawable = this.f21196q;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f21196q.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f21196q.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f21180S = Math.max(this.f21170I ? Math.max(this.f21188d0.getWidth(), this.f21189e0.getWidth()) + (this.f21162A * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f21201v.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f21196q;
        if (drawable3 != null) {
            Rect rectD = O.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.f21185a0 ? Math.max(this.f21163B, (this.f21180S * 2) + iMax + iMax2) : this.f21163B;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f21178Q = iMax3;
        this.f21179R = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f21166E : this.f21168G;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.f21175N.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && h(x10, y10)) {
                this.f21171J = 1;
                this.f21173L = x10;
                this.f21174M = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f21171J == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f21171J = 0;
            this.f21175N.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f21171J;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.f21173L) > this.f21172K || Math.abs(y11 - this.f21174M) > this.f21172K) {
                    this.f21171J = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f21173L = x11;
                    this.f21174M = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x12 - this.f21173L;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (s0.b(this)) {
                    f10 = -f10;
                }
                float f12 = f(this.f21177P + f10, 0.0f, 1.0f);
                if (f12 != this.f21177P) {
                    this.f21173L = x12;
                    setThumbPosition(f12);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f21171J == 2) {
                q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f21171J = 0;
            this.f21175N.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(zIsChecked);
        } else {
            d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
        setTextOnInternal(this.f21166E);
        setTextOffInternal(this.f21168G);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z10) {
        this.f21185a0 = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f21170I != z10) {
            this.f21170I = z10;
            requestLayout();
            if (z10) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f21165D = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f21163B = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f21164C = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f21186b0.getTypeface() == null || this.f21186b0.getTypeface().equals(typeface)) && (this.f21186b0.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f21186b0.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f21196q;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f21196q = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f10) {
        this.f21177P = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(p113i.a.b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f21162A = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f21197r = colorStateList;
        this.f21199t = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f21198s = mode;
        this.f21200u = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f21201v;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f21201v = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(p113i.a.b(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f21202w = colorStateList;
        this.f21204y = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f21203x = mode;
        this.f21205z = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21196q || drawable == this.f21201v;
    }

    public c0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36102J);
    }

    public c0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21197r = null;
        this.f21198s = null;
        this.f21199t = false;
        this.f21200u = false;
        this.f21202w = null;
        this.f21203x = null;
        this.f21204y = false;
        this.f21205z = false;
        this.f21175N = VelocityTracker.obtain();
        this.f21185a0 = true;
        this.f21195k0 = new Rect();
        d0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f21186b0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        h0 h0VarV = h0.v(context, attributeSet, p099h.j.f36298D2, i10, 0);
        AbstractC1735a0.k0(this, context, p099h.j.f36298D2, attributeSet, h0VarV.r(), i10, 0);
        Drawable drawableG = h0VarV.g(p099h.j.f36313G2);
        this.f21196q = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this);
        }
        Drawable drawableG2 = h0VarV.g(p099h.j.f36358P2);
        this.f21201v = drawableG2;
        if (drawableG2 != null) {
            drawableG2.setCallback(this);
        }
        setTextOnInternal(h0VarV.p(p099h.j.f36303E2));
        setTextOffInternal(h0VarV.p(p099h.j.f36308F2));
        this.f21170I = h0VarV.a(p099h.j.f36318H2, true);
        this.f21162A = h0VarV.f(p099h.j.f36343M2, 0);
        this.f21163B = h0VarV.f(p099h.j.f36328J2, 0);
        this.f21164C = h0VarV.f(p099h.j.f36333K2, 0);
        this.f21165D = h0VarV.a(p099h.j.f36323I2, false);
        ColorStateList colorStateListC = h0VarV.c(p099h.j.f36348N2);
        if (colorStateListC != null) {
            this.f21197r = colorStateListC;
            this.f21199t = true;
        }
        PorterDuff.Mode modeE = O.e(h0VarV.k(p099h.j.f36353O2, -1), null);
        if (this.f21198s != modeE) {
            this.f21198s = modeE;
            this.f21200u = true;
        }
        if (this.f21199t || this.f21200u) {
            b();
        }
        ColorStateList colorStateListC2 = h0VarV.c(p099h.j.f36363Q2);
        if (colorStateListC2 != null) {
            this.f21202w = colorStateListC2;
            this.f21204y = true;
        }
        PorterDuff.Mode modeE2 = O.e(h0VarV.k(p099h.j.f36368R2, -1), null);
        if (this.f21203x != modeE2) {
            this.f21203x = modeE2;
            this.f21205z = true;
        }
        if (this.f21204y || this.f21205z) {
            c();
        }
        int iN = h0VarV.n(p099h.j.f36338L2, 0);
        if (iN != 0) {
            m(context, iN);
        }
        C c10 = new C(this);
        this.f21192h0 = c10;
        c10.m(attributeSet, i10);
        h0VarV.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f21172K = viewConfiguration.getScaledTouchSlop();
        this.f21176O = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
