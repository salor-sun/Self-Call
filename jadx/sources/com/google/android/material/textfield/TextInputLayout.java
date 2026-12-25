package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C1666k;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.h0;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1775v;
import androidx.core.view.C1734a;
import androidx.transition.C1874c;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private static final int f32773S0 = B7.j.f1580l;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private static final int[][] f32774T0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f32775A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f32776A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f32777B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f32778B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f32779C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f32780C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private e f32781D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private ColorStateList f32782D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f32783E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f32784E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f32785F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private int f32786F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f32787G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private int f32788G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f32789H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f32790H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f32791I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f32792I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private TextView f32793J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    int f32794J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private ColorStateList f32795K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private boolean f32796K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f32797L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    final com.google.android.material.internal.a f32798L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private C1874c f32799M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f32800M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private C1874c f32801N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f32802N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ColorStateList f32803O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private ValueAnimator f32804O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ColorStateList f32805P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private boolean f32806P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ColorStateList f32807Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f32808Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private ColorStateList f32809R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private boolean f32810R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f32811S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private CharSequence f32812T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f32813U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private T7.g f32814V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private T7.g f32815W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private StateListDrawable f32816a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f32817b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private T7.g f32818c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private T7.g f32819d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private T7.k f32820e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f32821f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f32822g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f32823h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f32824i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f32825j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f32826k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f32827l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f32828m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f32829n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Rect f32830o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Rect f32831p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FrameLayout f32832q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final RectF f32833q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final z f32834r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private Typeface f32835r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r f32836s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Drawable f32837s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    EditText f32838t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f32839t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CharSequence f32840u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final LinkedHashSet f32841u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f32842v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Drawable f32843v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32844w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f32845w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32846x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Drawable f32847x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f32848y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private ColorStateList f32849y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final u f32850z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ColorStateList f32851z0;

    class a implements TextWatcher {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f32852q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ EditText f32853r;

        a(EditText editText) {
            this.f32853r = editText;
            this.f32852q = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.s0(!textInputLayout.f32808Q0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f32775A) {
                textInputLayout2.i0(editable);
            }
            if (TextInputLayout.this.f32791I) {
                TextInputLayout.this.w0(editable);
            }
            int lineCount = this.f32853r.getLineCount();
            int i10 = this.f32852q;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iA = AbstractC1735a0.A(this.f32853r);
                    int i11 = TextInputLayout.this.f32794J0;
                    if (iA != i11) {
                        this.f32853r.setMinimumHeight(i11);
                    }
                }
                this.f32852q = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f32836s.h();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f32798L0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class d extends C1734a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f32857d;

        public d(TextInputLayout textInputLayout) {
            this.f32857d = textInputLayout;
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, p087g1.B b10) {
            super.g(view, b10);
            EditText editText = this.f32857d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f32857d.getHint();
            CharSequence error = this.f32857d.getError();
            CharSequence placeholderText = this.f32857d.getPlaceholderText();
            int counterMaxLength = this.f32857d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f32857d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zP = this.f32857d.P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f32857d.f32834r.A(b10);
            if (!zIsEmpty) {
                b10.d1(text);
            } else if (!TextUtils.isEmpty(string)) {
                b10.d1(string);
                if (!zP && placeholderText != null) {
                    b10.d1(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                b10.d1(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    b10.H0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    b10.d1(string);
                }
                b10.Z0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            b10.N0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                b10.D0(error);
            }
            View viewT = this.f32857d.f32850z.t();
            if (viewT != null) {
                b10.J0(viewT);
            }
            this.f32857d.f32836s.m().o(view, b10);
        }

        @Override // androidx.core.view.C1734a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f32857d.f32836s.m().p(view, accessibilityEvent);
        }
    }

    public interface e {
        int a(Editable editable);
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    static class g extends p171m1.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f32858s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f32859t;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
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

        g(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f32858s) + "}";
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f32858s, parcel, i10);
            parcel.writeInt(this.f32859t ? 1 : 0);
        }

        g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f32858s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f32859t = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1327g0);
    }

    private C1874c A() {
        C1874c c1874c = new C1874c();
        c1874c.c0(O7.d.f(getContext(), B7.a.f1301N, 87));
        c1874c.e0(O7.d.g(getContext(), B7.a.f1306S, C7.a.f2533a));
        return c1874c;
    }

    private boolean B() {
        return this.f32811S && !TextUtils.isEmpty(this.f32812T) && (this.f32814V instanceof AbstractC2303h);
    }

    private void C() {
        Iterator it = this.f32841u0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void D(Canvas canvas) {
        T7.g gVar;
        if (this.f32819d0 == null || (gVar = this.f32818c0) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f32838t.isFocused()) {
            Rect bounds = this.f32819d0.getBounds();
            Rect bounds2 = this.f32818c0.getBounds();
            float fX = this.f32798L0.x();
            int iCenterX = bounds2.centerX();
            bounds.left = C7.a.c(iCenterX, bounds2.left, fX);
            bounds.right = C7.a.c(iCenterX, bounds2.right, fX);
            this.f32819d0.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.f32811S) {
            this.f32798L0.l(canvas);
        }
    }

    private void F(boolean z10) {
        ValueAnimator valueAnimator = this.f32804O0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f32804O0.cancel();
        }
        if (z10 && this.f32802N0) {
            l(0.0f);
        } else {
            this.f32798L0.c0(0.0f);
        }
        if (B() && ((AbstractC2303h) this.f32814V).k0()) {
            y();
        }
        this.f32796K0 = true;
        L();
        this.f32834r.l(true);
        this.f32836s.H(true);
    }

    private T7.g G(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(B7.c.f1403k0);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f32838t;
        float popupElevation = editText instanceof v ? ((v) editText).getPopupElevation() : getResources().getDimensionPixelOffset(B7.c.f1423z);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(B7.c.f1395g0);
        T7.k kVarM = T7.k.a().B(f10).G(f10).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        EditText editText2 = this.f32838t;
        T7.g gVarM = T7.g.m(getContext(), popupElevation, editText2 instanceof v ? ((v) editText2).getDropDownBackgroundTintList() : null);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.Y(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return gVarM;
    }

    private static Drawable H(T7.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{J7.a.j(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int I(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f32838t.getCompoundPaddingLeft() : this.f32836s.y();
        } else {
            compoundPaddingLeft = this.f32834r.c();
        }
        return i10 + compoundPaddingLeft;
    }

    private int J(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f32838t.getCompoundPaddingRight() : this.f32834r.c();
        } else {
            compoundPaddingRight = this.f32836s.y();
        }
        return i10 - compoundPaddingRight;
    }

    private static Drawable K(Context context, T7.g gVar, int i10, int[][] iArr) {
        int iC = J7.a.c(context, B7.a.f1341s, "TextInputLayout");
        T7.g gVar2 = new T7.g(gVar.B());
        int iJ = J7.a.j(i10, iC, 0.1f);
        gVar2.W(new ColorStateList(iArr, new int[]{iJ, 0}));
        gVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iJ, iC});
        T7.g gVar3 = new T7.g(gVar.B());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void L() {
        TextView textView = this.f32793J;
        if (textView == null || !this.f32791I) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.r.a(this.f32832q, this.f32801N);
        this.f32793J.setVisibility(4);
    }

    private boolean Q() {
        if (b0()) {
            return true;
        }
        return this.f32783E != null && this.f32779C;
    }

    private boolean S() {
        return this.f32823h0 == 1 && this.f32838t.getMinLines() <= 1;
    }

    private void T() {
        p();
        p0();
        y0();
        f0();
        k();
        if (this.f32823h0 != 0) {
            r0();
        }
        Z();
    }

    private void U() {
        if (B()) {
            RectF rectF = this.f32833q0;
            this.f32798L0.o(rectF, this.f32838t.getWidth(), this.f32838t.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f32825j0);
            ((AbstractC2303h) this.f32814V).n0(rectF);
        }
    }

    private void V() {
        if (!B() || this.f32796K0) {
            return;
        }
        y();
        U();
    }

    private static void W(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                W((ViewGroup) childAt, z10);
            }
        }
    }

    private void Y() {
        TextView textView = this.f32793J;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        EditText editText = this.f32838t;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f32823h0;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean c0() {
        return (this.f32836s.G() || ((this.f32836s.A() && M()) || this.f32836s.w() != null)) && this.f32836s.getMeasuredWidth() > 0;
    }

    private boolean d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f32834r.getMeasuredWidth() > 0;
    }

    private void e0() {
        if (this.f32793J == null || !this.f32791I || TextUtils.isEmpty(this.f32789H)) {
            return;
        }
        this.f32793J.setText(this.f32789H);
        androidx.transition.r.a(this.f32832q, this.f32799M);
        this.f32793J.setVisibility(0);
        this.f32793J.bringToFront();
        announceForAccessibility(this.f32789H);
    }

    private void f0() {
        if (this.f32823h0 == 1) {
            if (Q7.c.k(getContext())) {
                this.f32824i0 = getResources().getDimensionPixelSize(B7.c.f1366K);
            } else if (Q7.c.j(getContext())) {
                this.f32824i0 = getResources().getDimensionPixelSize(B7.c.f1365J);
            }
        }
    }

    private void g0(Rect rect) {
        T7.g gVar = this.f32818c0;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.f32826k0, rect.right, i10);
        }
        T7.g gVar2 = this.f32819d0;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.f32827l0, rect.right, i11);
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f32838t;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.f32814V;
        }
        int iD = J7.a.d(this.f32838t, B7.a.f1330i);
        int i10 = this.f32823h0;
        if (i10 == 2) {
            return K(getContext(), this.f32814V, iD, f32774T0);
        }
        if (i10 == 1) {
            return H(this.f32814V, this.f32829n0, iD, f32774T0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f32816a0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f32816a0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f32816a0.addState(new int[0], G(false));
        }
        return this.f32816a0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f32815W == null) {
            this.f32815W = G(true);
        }
        return this.f32815W;
    }

    private void h0() {
        if (this.f32783E != null) {
            EditText editText = this.f32838t;
            i0(editText == null ? null : editText.getText());
        }
    }

    private void j() {
        TextView textView = this.f32793J;
        if (textView != null) {
            this.f32832q.addView(textView);
            this.f32793J.setVisibility(0);
        }
    }

    private static void j0(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? B7.i.f1545c : B7.i.f1544b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void k() {
        if (this.f32838t == null || this.f32823h0 != 1) {
            return;
        }
        if (Q7.c.k(getContext())) {
            EditText editText = this.f32838t;
            AbstractC1735a0.B0(editText, AbstractC1735a0.E(editText), getResources().getDimensionPixelSize(B7.c.f1364I), AbstractC1735a0.D(this.f32838t), getResources().getDimensionPixelSize(B7.c.f1363H));
        } else if (Q7.c.j(getContext())) {
            EditText editText2 = this.f32838t;
            AbstractC1735a0.B0(editText2, AbstractC1735a0.E(editText2), getResources().getDimensionPixelSize(B7.c.f1362G), AbstractC1735a0.D(this.f32838t), getResources().getDimensionPixelSize(B7.c.f1361F));
        }
    }

    private void k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f32783E;
        if (textView != null) {
            a0(textView, this.f32779C ? this.f32785F : this.f32787G);
            if (!this.f32779C && (colorStateList2 = this.f32803O) != null) {
                this.f32783E.setTextColor(colorStateList2);
            }
            if (!this.f32779C || (colorStateList = this.f32805P) == null) {
                return;
            }
            this.f32783E.setTextColor(colorStateList);
        }
    }

    private void l0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListG = this.f32807Q;
        if (colorStateListG == null) {
            colorStateListG = J7.a.g(getContext(), B7.a.f1328h);
        }
        EditText editText = this.f32838t;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = Y0.a.r(this.f32838t.getTextCursorDrawable()).mutate();
        if (Q() && (colorStateList = this.f32809R) != null) {
            colorStateListG = colorStateList;
        }
        Y0.a.o(drawableMutate, colorStateListG);
    }

    private void m() {
        T7.g gVar = this.f32814V;
        if (gVar == null) {
            return;
        }
        T7.k kVarB = gVar.B();
        T7.k kVar = this.f32820e0;
        if (kVarB != kVar) {
            this.f32814V.setShapeAppearanceModel(kVar);
        }
        if (w()) {
            this.f32814V.a0(this.f32825j0, this.f32828m0);
        }
        int iQ = q();
        this.f32829n0 = iQ;
        this.f32814V.W(ColorStateList.valueOf(iQ));
        n();
        p0();
    }

    private void n() {
        if (this.f32818c0 == null || this.f32819d0 == null) {
            return;
        }
        if (x()) {
            this.f32818c0.W(this.f32838t.isFocused() ? ColorStateList.valueOf(this.f32776A0) : ColorStateList.valueOf(this.f32828m0));
            this.f32819d0.W(ColorStateList.valueOf(this.f32828m0));
        }
        invalidate();
    }

    private void o(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f32822g0;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private void o0() {
        AbstractC1735a0.q0(this.f32838t, getEditTextBoxBackground());
    }

    private void p() {
        int i10 = this.f32823h0;
        if (i10 == 0) {
            this.f32814V = null;
            this.f32818c0 = null;
            this.f32819d0 = null;
            return;
        }
        if (i10 == 1) {
            this.f32814V = new T7.g(this.f32820e0);
            this.f32818c0 = new T7.g();
            this.f32819d0 = new T7.g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f32823h0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f32811S || (this.f32814V instanceof AbstractC2303h)) {
                this.f32814V = new T7.g(this.f32820e0);
            } else {
                this.f32814V = AbstractC2303h.i0(this.f32820e0);
            }
            this.f32818c0 = null;
            this.f32819d0 = null;
        }
    }

    private int q() {
        return this.f32823h0 == 1 ? J7.a.i(J7.a.e(this, B7.a.f1341s, 0), this.f32829n0) : this.f32829n0;
    }

    private boolean q0() {
        int iMax;
        if (this.f32838t == null || this.f32838t.getMeasuredHeight() >= (iMax = Math.max(this.f32836s.getMeasuredHeight(), this.f32834r.getMeasuredHeight()))) {
            return false;
        }
        this.f32838t.setMinimumHeight(iMax);
        return true;
    }

    private Rect r(Rect rect) {
        if (this.f32838t == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f32831p0;
        boolean zH = com.google.android.material.internal.p.h(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f32823h0;
        if (i10 == 1) {
            rect2.left = I(rect.left, zH);
            rect2.top = rect.top + this.f32824i0;
            rect2.right = J(rect.right, zH);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = I(rect.left, zH);
            rect2.top = getPaddingTop();
            rect2.right = J(rect.right, zH);
            return rect2;
        }
        rect2.left = rect.left + this.f32838t.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.f32838t.getPaddingRight();
        return rect2;
    }

    private void r0() {
        if (this.f32823h0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f32832q.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f32832q.requestLayout();
            }
        }
    }

    private int s(Rect rect, Rect rect2, float f10) {
        return S() ? (int) (rect2.top + f10) : rect.bottom - this.f32838t.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.f32838t != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f32838t = editText;
        int i10 = this.f32842v;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f32846x);
        }
        int i11 = this.f32844w;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f32848y);
        }
        this.f32817b0 = false;
        T();
        setTextInputAccessibilityDelegate(new d(this));
        this.f32798L0.i0(this.f32838t.getTypeface());
        this.f32798L0.a0(this.f32838t.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.f32798L0.X(this.f32838t.getLetterSpacing());
        int gravity = this.f32838t.getGravity();
        this.f32798L0.S((gravity & (-113)) | 48);
        this.f32798L0.Z(gravity);
        this.f32794J0 = AbstractC1735a0.A(editText);
        this.f32838t.addTextChangedListener(new a(editText));
        if (this.f32849y0 == null) {
            this.f32849y0 = this.f32838t.getHintTextColors();
        }
        if (this.f32811S) {
            if (TextUtils.isEmpty(this.f32812T)) {
                CharSequence hint = this.f32838t.getHint();
                this.f32840u = hint;
                setHint(hint);
                this.f32838t.setHint((CharSequence) null);
            }
            this.f32813U = true;
        }
        if (i12 >= 29) {
            l0();
        }
        if (this.f32783E != null) {
            i0(this.f32838t.getText());
        }
        n0();
        this.f32850z.f();
        this.f32834r.bringToFront();
        this.f32836s.bringToFront();
        C();
        this.f32836s.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f32812T)) {
            return;
        }
        this.f32812T = charSequence;
        this.f32798L0.g0(charSequence);
        if (this.f32796K0) {
            return;
        }
        U();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f32791I == z10) {
            return;
        }
        if (z10) {
            j();
        } else {
            Y();
            this.f32793J = null;
        }
        this.f32791I = z10;
    }

    private int t(Rect rect, float f10) {
        return S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f32838t.getCompoundPaddingTop();
    }

    private void t0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f32838t;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f32838t;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f32849y0;
        if (colorStateList2 != null) {
            this.f32798L0.M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f32849y0;
            this.f32798L0.M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f32792I0) : this.f32792I0));
        } else if (b0()) {
            this.f32798L0.M(this.f32850z.r());
        } else if (this.f32779C && (textView = this.f32783E) != null) {
            this.f32798L0.M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f32851z0) != null) {
            this.f32798L0.R(colorStateList);
        }
        if (z13 || !this.f32800M0 || (isEnabled() && z12)) {
            if (z11 || this.f32796K0) {
                z(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f32796K0) {
            F(z10);
        }
    }

    private Rect u(Rect rect) {
        if (this.f32838t == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f32831p0;
        float fW = this.f32798L0.w();
        rect2.left = rect.left + this.f32838t.getCompoundPaddingLeft();
        rect2.top = t(rect, fW);
        rect2.right = rect.right - this.f32838t.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fW);
        return rect2;
    }

    private void u0() {
        EditText editText;
        if (this.f32793J == null || (editText = this.f32838t) == null) {
            return;
        }
        this.f32793J.setGravity(editText.getGravity());
        this.f32793J.setPadding(this.f32838t.getCompoundPaddingLeft(), this.f32838t.getCompoundPaddingTop(), this.f32838t.getCompoundPaddingRight(), this.f32838t.getCompoundPaddingBottom());
    }

    private int v() {
        float fQ;
        if (!this.f32811S) {
            return 0;
        }
        int i10 = this.f32823h0;
        if (i10 == 0) {
            fQ = this.f32798L0.q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fQ = this.f32798L0.q() / 2.0f;
        }
        return (int) fQ;
    }

    private void v0() {
        EditText editText = this.f32838t;
        w0(editText == null ? null : editText.getText());
    }

    private boolean w() {
        return this.f32823h0 == 2 && x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(Editable editable) {
        if (this.f32781D.a(editable) != 0 || this.f32796K0) {
            L();
        } else {
            e0();
        }
    }

    private boolean x() {
        return this.f32825j0 > -1 && this.f32828m0 != 0;
    }

    private void x0(boolean z10, boolean z11) {
        int defaultColor = this.f32782D0.getDefaultColor();
        int colorForState = this.f32782D0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f32782D0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f32828m0 = colorForState2;
        } else if (z11) {
            this.f32828m0 = colorForState;
        } else {
            this.f32828m0 = defaultColor;
        }
    }

    private void y() {
        if (B()) {
            ((AbstractC2303h) this.f32814V).l0();
        }
    }

    private void z(boolean z10) {
        ValueAnimator valueAnimator = this.f32804O0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f32804O0.cancel();
        }
        if (z10 && this.f32802N0) {
            l(1.0f);
        } else {
            this.f32798L0.c0(1.0f);
        }
        this.f32796K0 = false;
        if (B()) {
            U();
        }
        v0();
        this.f32834r.l(false);
        this.f32836s.H(false);
    }

    public boolean M() {
        return this.f32836s.F();
    }

    public boolean N() {
        return this.f32850z.A();
    }

    public boolean O() {
        return this.f32850z.B();
    }

    final boolean P() {
        return this.f32796K0;
    }

    public boolean R() {
        return this.f32813U;
    }

    public void X() {
        this.f32834r.m();
    }

    void a0(TextView textView, int i10) {
        try {
            androidx.core.widget.i.o(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.i.o(textView, B7.j.f1570b);
        textView.setTextColor(V0.b.b(getContext(), B7.b.f1350b));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f32832q.addView(view, layoutParams2);
        this.f32832q.setLayoutParams(layoutParams);
        r0();
        setEditText((EditText) view);
    }

    boolean b0() {
        return this.f32850z.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f32838t;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f32840u != null) {
            boolean z10 = this.f32813U;
            this.f32813U = false;
            CharSequence hint = editText.getHint();
            this.f32838t.setHint(this.f32840u);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f32838t.setHint(hint);
                this.f32813U = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f32832q.getChildCount());
        for (int i11 = 0; i11 < this.f32832q.getChildCount(); i11++) {
            View childAt = this.f32832q.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f32838t) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f32808Q0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f32808Q0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f32806P0) {
            return;
        }
        this.f32806P0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f32798L0;
        boolean zF0 = aVar != null ? aVar.f0(drawableState) : false;
        if (this.f32838t != null) {
            s0(AbstractC1735a0.R(this) && isEnabled());
        }
        n0();
        y0();
        if (zF0) {
            invalidate();
        }
        this.f32806P0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f32838t;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    T7.g getBoxBackground() {
        int i10 = this.f32823h0;
        if (i10 == 1 || i10 == 2) {
            return this.f32814V;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f32829n0;
    }

    public int getBoxBackgroundMode() {
        return this.f32823h0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f32824i0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.p.h(this) ? this.f32820e0.j().a(this.f32833q0) : this.f32820e0.l().a(this.f32833q0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.p.h(this) ? this.f32820e0.l().a(this.f32833q0) : this.f32820e0.j().a(this.f32833q0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.p.h(this) ? this.f32820e0.r().a(this.f32833q0) : this.f32820e0.t().a(this.f32833q0);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.p.h(this) ? this.f32820e0.t().a(this.f32833q0) : this.f32820e0.r().a(this.f32833q0);
    }

    public int getBoxStrokeColor() {
        return this.f32780C0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f32782D0;
    }

    public int getBoxStrokeWidth() {
        return this.f32826k0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f32827l0;
    }

    public int getCounterMaxLength() {
        return this.f32777B;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f32775A && this.f32779C && (textView = this.f32783E) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f32805P;
    }

    public ColorStateList getCounterTextColor() {
        return this.f32803O;
    }

    public ColorStateList getCursorColor() {
        return this.f32807Q;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f32809R;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f32849y0;
    }

    public EditText getEditText() {
        return this.f32838t;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f32836s.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f32836s.n();
    }

    public int getEndIconMinSize() {
        return this.f32836s.o();
    }

    public int getEndIconMode() {
        return this.f32836s.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f32836s.q();
    }

    CheckableImageButton getEndIconView() {
        return this.f32836s.r();
    }

    public CharSequence getError() {
        if (this.f32850z.A()) {
            return this.f32850z.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f32850z.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f32850z.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f32850z.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f32836s.s();
    }

    public CharSequence getHelperText() {
        if (this.f32850z.B()) {
            return this.f32850z.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f32850z.u();
    }

    public CharSequence getHint() {
        if (this.f32811S) {
            return this.f32812T;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f32798L0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f32798L0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f32851z0;
    }

    public e getLengthCounter() {
        return this.f32781D;
    }

    public int getMaxEms() {
        return this.f32844w;
    }

    public int getMaxWidth() {
        return this.f32848y;
    }

    public int getMinEms() {
        return this.f32842v;
    }

    public int getMinWidth() {
        return this.f32846x;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f32836s.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f32836s.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f32791I) {
            return this.f32789H;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f32797L;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f32795K;
    }

    public CharSequence getPrefixText() {
        return this.f32834r.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f32834r.b();
    }

    public TextView getPrefixTextView() {
        return this.f32834r.d();
    }

    public T7.k getShapeAppearanceModel() {
        return this.f32820e0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f32834r.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f32834r.f();
    }

    public int getStartIconMinSize() {
        return this.f32834r.g();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f32834r.h();
    }

    public CharSequence getSuffixText() {
        return this.f32836s.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f32836s.x();
    }

    public TextView getSuffixTextView() {
        return this.f32836s.z();
    }

    public Typeface getTypeface() {
        return this.f32835r0;
    }

    public void i(f fVar) {
        this.f32841u0.add(fVar);
        if (this.f32838t != null) {
            fVar.a(this);
        }
    }

    void i0(Editable editable) {
        int iA = this.f32781D.a(editable);
        boolean z10 = this.f32779C;
        int i10 = this.f32777B;
        if (i10 == -1) {
            this.f32783E.setText(String.valueOf(iA));
            this.f32783E.setContentDescription(null);
            this.f32779C = false;
        } else {
            this.f32779C = iA > i10;
            j0(getContext(), this.f32783E, iA, this.f32777B, this.f32779C);
            if (z10 != this.f32779C) {
                k0();
            }
            this.f32783E.setText(p059e1.a.c().j(getContext().getString(B7.i.f1546d, Integer.valueOf(iA), Integer.valueOf(this.f32777B))));
        }
        if (this.f32838t == null || z10 == this.f32779C) {
            return;
        }
        s0(false);
        y0();
        n0();
    }

    void l(float f10) {
        if (this.f32798L0.x() == f10) {
            return;
        }
        if (this.f32804O0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f32804O0 = valueAnimator;
            valueAnimator.setInterpolator(O7.d.g(getContext(), B7.a.f1305R, C7.a.f2534b));
            this.f32804O0.setDuration(O7.d.f(getContext(), B7.a.f1300M, 167));
            this.f32804O0.addUpdateListener(new c());
        }
        this.f32804O0.setFloatValues(this.f32798L0.x(), f10);
        this.f32804O0.start();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    boolean m0() {
        boolean z10;
        if (this.f32838t == null) {
            return false;
        }
        boolean z11 = true;
        if (d0()) {
            int measuredWidth = this.f32834r.getMeasuredWidth() - this.f32838t.getPaddingLeft();
            if (this.f32837s0 == null || this.f32839t0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f32837s0 = colorDrawable;
                this.f32839t0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.f32838t);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.f32837s0;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f32838t, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f32837s0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.f32838t);
            androidx.core.widget.i.i(this.f32838t, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.f32837s0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (c0()) {
            int measuredWidth2 = this.f32836s.z().getMeasuredWidth() - this.f32838t.getPaddingRight();
            CheckableImageButton checkableImageButtonK = this.f32836s.k();
            if (checkableImageButtonK != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonK.getMeasuredWidth() + AbstractC1775v.b((ViewGroup.MarginLayoutParams) checkableImageButtonK.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.f32838t);
            Drawable drawable3 = this.f32843v0;
            if (drawable3 != null && this.f32845w0 != measuredWidth2) {
                this.f32845w0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f32838t, drawableArrA3[0], drawableArrA3[1], this.f32843v0, drawableArrA3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f32843v0 = colorDrawable2;
                this.f32845w0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrA3[2];
            Drawable drawable5 = this.f32843v0;
            if (drawable4 != drawable5) {
                this.f32847x0 = drawable4;
                androidx.core.widget.i.i(this.f32838t, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                return true;
            }
        } else if (this.f32843v0 != null) {
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.f32838t);
            if (drawableArrA4[2] == this.f32843v0) {
                androidx.core.widget.i.i(this.f32838t, drawableArrA4[0], drawableArrA4[1], this.f32847x0, drawableArrA4[3]);
            } else {
                z11 = z10;
            }
            this.f32843v0 = null;
            return z11;
        }
        return z10;
    }

    void n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f32838t;
        if (editText == null || this.f32823h0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (O.a(background)) {
            background = background.mutate();
        }
        if (b0()) {
            background.setColorFilter(C1666k.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f32779C && (textView = this.f32783E) != null) {
            background.setColorFilter(C1666k.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            Y0.a.c(background);
            this.f32838t.refreshDrawableState();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f32798L0.H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f32836s.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f32810R0 = false;
        boolean zQ0 = q0();
        boolean zM0 = m0();
        if (zQ0 || zM0) {
            this.f32838t.post(new Runnable() { // from class: com.google.android.material.textfield.G
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32770q.f32838t.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f32838t;
        if (editText != null) {
            Rect rect = this.f32830o0;
            com.google.android.material.internal.b.a(this, editText, rect);
            g0(rect);
            if (this.f32811S) {
                this.f32798L0.a0(this.f32838t.getTextSize());
                int gravity = this.f32838t.getGravity();
                this.f32798L0.S((gravity & (-113)) | 48);
                this.f32798L0.Z(gravity);
                this.f32798L0.O(r(rect));
                this.f32798L0.W(u(rect));
                this.f32798L0.J();
                if (!B() || this.f32796K0) {
                    return;
                }
                U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f32810R0) {
            this.f32836s.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f32810R0 = true;
        }
        u0();
        this.f32836s.x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.a());
        setError(gVar.f32858s);
        if (gVar.f32859t) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f32821f0) {
            float fA = this.f32820e0.r().a(this.f32833q0);
            float fA2 = this.f32820e0.t().a(this.f32833q0);
            T7.k kVarM = T7.k.a().A(this.f32820e0.s()).F(this.f32820e0.q()).r(this.f32820e0.k()).v(this.f32820e0.i()).B(fA2).G(fA).s(this.f32820e0.l().a(this.f32833q0)).w(this.f32820e0.j().a(this.f32833q0)).m();
            this.f32821f0 = z10;
            setShapeAppearanceModel(kVarM);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        if (b0()) {
            gVar.f32858s = getError();
        }
        gVar.f32859t = this.f32836s.E();
        return gVar;
    }

    void p0() {
        EditText editText = this.f32838t;
        if (editText == null || this.f32814V == null) {
            return;
        }
        if ((this.f32817b0 || editText.getBackground() == null) && this.f32823h0 != 0) {
            o0();
            this.f32817b0 = true;
        }
    }

    void s0(boolean z10) {
        t0(z10, false);
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f32829n0 != i10) {
            this.f32829n0 = i10;
            this.f32784E0 = i10;
            this.f32788G0 = i10;
            this.f32790H0 = i10;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(V0.b.b(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f32784E0 = defaultColor;
        this.f32829n0 = defaultColor;
        this.f32786F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f32788G0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f32790H0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f32823h0) {
            return;
        }
        this.f32823h0 = i10;
        if (this.f32838t != null) {
            T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f32824i0 = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f32820e0 = this.f32820e0.v().z(i10, this.f32820e0.r()).E(i10, this.f32820e0.t()).q(i10, this.f32820e0.j()).u(i10, this.f32820e0.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f32780C0 != i10) {
            this.f32780C0 = i10;
            y0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f32776A0 = colorStateList.getDefaultColor();
            this.f32792I0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f32778B0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f32780C0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f32780C0 != colorStateList.getDefaultColor()) {
            this.f32780C0 = colorStateList.getDefaultColor();
        }
        y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f32782D0 != colorStateList) {
            this.f32782D0 = colorStateList;
            y0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f32826k0 = i10;
        y0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f32827l0 = i10;
        y0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f32775A != z10) {
            if (z10) {
                androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(getContext());
                this.f32783E = d10;
                d10.setId(B7.e.f1464b0);
                Typeface typeface = this.f32835r0;
                if (typeface != null) {
                    this.f32783E.setTypeface(typeface);
                }
                this.f32783E.setMaxLines(1);
                this.f32850z.e(this.f32783E, 2);
                AbstractC1775v.d((ViewGroup.MarginLayoutParams) this.f32783E.getLayoutParams(), getResources().getDimensionPixelOffset(B7.c.f1413p0));
                k0();
                h0();
            } else {
                this.f32850z.C(this.f32783E, 2);
                this.f32783E = null;
            }
            this.f32775A = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f32777B != i10) {
            if (i10 > 0) {
                this.f32777B = i10;
            } else {
                this.f32777B = -1;
            }
            if (this.f32775A) {
                h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f32785F != i10) {
            this.f32785F = i10;
            k0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f32805P != colorStateList) {
            this.f32805P = colorStateList;
            k0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f32787G != i10) {
            this.f32787G = i10;
            k0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f32803O != colorStateList) {
            this.f32803O = colorStateList;
            k0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f32807Q != colorStateList) {
            this.f32807Q = colorStateList;
            l0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f32809R != colorStateList) {
            this.f32809R = colorStateList;
            if (Q()) {
                l0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f32849y0 = colorStateList;
        this.f32851z0 = colorStateList;
        if (this.f32838t != null) {
            s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        W(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f32836s.N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f32836s.O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f32836s.P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f32836s.R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f32836s.T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f32836s.U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f32836s.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f32836s.W(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f32836s.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f32836s.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f32836s.Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f32836s.a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f32850z.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f32850z.w();
        } else {
            this.f32850z.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f32850z.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f32850z.F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f32850z.G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f32836s.b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f32836s.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f32836s.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f32836s.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f32836s.g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f32850z.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f32850z.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f32800M0 != z10) {
            this.f32800M0 = z10;
            s0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!O()) {
                setHelperTextEnabled(true);
            }
            this.f32850z.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f32850z.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f32850z.K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f32850z.J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f32811S) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f32802N0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f32811S) {
            this.f32811S = z10;
            if (z10) {
                CharSequence hint = this.f32838t.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f32812T)) {
                        setHint(hint);
                    }
                    this.f32838t.setHint((CharSequence) null);
                }
                this.f32813U = true;
            } else {
                this.f32813U = false;
                if (!TextUtils.isEmpty(this.f32812T) && TextUtils.isEmpty(this.f32838t.getHint())) {
                    this.f32838t.setHint(this.f32812T);
                }
                setHintInternal(null);
            }
            if (this.f32838t != null) {
                r0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f32798L0.P(i10);
        this.f32851z0 = this.f32798L0.p();
        if (this.f32838t != null) {
            s0(false);
            r0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f32851z0 != colorStateList) {
            if (this.f32849y0 == null) {
                this.f32798L0.R(colorStateList);
            }
            this.f32851z0 = colorStateList;
            if (this.f32838t != null) {
                s0(false);
            }
        }
    }

    public void setLengthCounter(e eVar) {
        this.f32781D = eVar;
    }

    public void setMaxEms(int i10) {
        this.f32844w = i10;
        EditText editText = this.f32838t;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f32848y = i10;
        EditText editText = this.f32838t;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f32842v = i10;
        EditText editText = this.f32838t;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f32846x = i10;
        EditText editText = this.f32838t;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f32836s.i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f32836s.k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f32836s.m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f32836s.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f32836s.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f32793J == null) {
            androidx.appcompat.widget.D d10 = new androidx.appcompat.widget.D(getContext());
            this.f32793J = d10;
            d10.setId(B7.e.f1470e0);
            AbstractC1735a0.v0(this.f32793J, 2);
            C1874c c1874cA = A();
            this.f32799M = c1874cA;
            c1874cA.h0(67L);
            this.f32801N = A();
            setPlaceholderTextAppearance(this.f32797L);
            setPlaceholderTextColor(this.f32795K);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f32791I) {
                setPlaceholderTextEnabled(true);
            }
            this.f32789H = charSequence;
        }
        v0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f32797L = i10;
        TextView textView = this.f32793J;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f32795K != colorStateList) {
            this.f32795K = colorStateList;
            TextView textView = this.f32793J;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f32834r.n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f32834r.o(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f32834r.p(colorStateList);
    }

    public void setShapeAppearanceModel(T7.k kVar) {
        T7.g gVar = this.f32814V;
        if (gVar == null || gVar.B() == kVar) {
            return;
        }
        this.f32820e0 = kVar;
        m();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f32834r.q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? p113i.a.b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f32834r.t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f32834r.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f32834r.v(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f32834r.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f32834r.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f32834r.y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f32834r.z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f32836s.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f32836s.q0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f32836s.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f32838t;
        if (editText != null) {
            AbstractC1735a0.m0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f32835r0) {
            this.f32835r0 = typeface;
            this.f32798L0.i0(typeface);
            this.f32850z.N(typeface);
            TextView textView = this.f32783E;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f32814V == null || this.f32823h0 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f32838t) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f32838t) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f32828m0 = this.f32792I0;
        } else if (b0()) {
            if (this.f32782D0 != null) {
                x0(z11, z10);
            } else {
                this.f32828m0 = getErrorCurrentTextColors();
            }
        } else if (!this.f32779C || (textView = this.f32783E) == null) {
            if (z11) {
                this.f32828m0 = this.f32780C0;
            } else if (z10) {
                this.f32828m0 = this.f32778B0;
            } else {
                this.f32828m0 = this.f32776A0;
            }
        } else if (this.f32782D0 != null) {
            x0(z11, z10);
        } else {
            this.f32828m0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            l0();
        }
        this.f32836s.I();
        X();
        if (this.f32823h0 == 2) {
            int i10 = this.f32825j0;
            if (z11 && isEnabled()) {
                this.f32825j0 = this.f32827l0;
            } else {
                this.f32825j0 = this.f32826k0;
            }
            if (this.f32825j0 != i10) {
                V();
            }
        }
        if (this.f32823h0 == 1) {
            if (!isEnabled()) {
                this.f32829n0 = this.f32786F0;
            } else if (z10 && !z11) {
                this.f32829n0 = this.f32790H0;
            } else if (z11) {
                this.f32829n0 = this.f32788G0;
            } else {
                this.f32829n0 = this.f32784E0;
            }
        }
        m();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f32773S0;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f32842v = -1;
        this.f32844w = -1;
        this.f32846x = -1;
        this.f32848y = -1;
        this.f32850z = new u(this);
        this.f32781D = new e() { // from class: com.google.android.material.textfield.H
            @Override // com.google.android.material.textfield.TextInputLayout.e
            public final int a(Editable editable) {
                return TextInputLayout.b(editable);
            }
        };
        this.f32830o0 = new Rect();
        this.f32831p0 = new Rect();
        this.f32833q0 = new RectF();
        this.f32841u0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f32798L0 = aVar;
        this.f32810R0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f32832q = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = C7.a.f2533a;
        aVar.h0(timeInterpolator);
        aVar.e0(timeInterpolator);
        aVar.S(8388659);
        h0 h0VarJ = com.google.android.material.internal.m.j(context2, attributeSet, B7.k.f1601A6, i10, i11, B7.k.f1808X6, B7.k.f1790V6, B7.k.f1979p7, B7.k.f2024u7, B7.k.f2060y7);
        z zVar = new z(this, h0VarJ);
        this.f32834r = zVar;
        this.f32811S = h0VarJ.a(B7.k.f2051x7, true);
        setHint(h0VarJ.p(B7.k.f1646F6));
        this.f32802N0 = h0VarJ.a(B7.k.f2042w7, true);
        this.f32800M0 = h0VarJ.a(B7.k.f1997r7, true);
        if (h0VarJ.s(B7.k.f1664H6)) {
            setMinEms(h0VarJ.k(B7.k.f1664H6, -1));
        } else if (h0VarJ.s(B7.k.f1637E6)) {
            setMinWidth(h0VarJ.f(B7.k.f1637E6, -1));
        }
        if (h0VarJ.s(B7.k.f1655G6)) {
            setMaxEms(h0VarJ.k(B7.k.f1655G6, -1));
        } else if (h0VarJ.s(B7.k.f1628D6)) {
            setMaxWidth(h0VarJ.f(B7.k.f1628D6, -1));
        }
        this.f32820e0 = T7.k.e(context2, attributeSet, i10, i11).m();
        this.f32822g0 = context2.getResources().getDimensionPixelOffset(B7.c.f1407m0);
        this.f32824i0 = h0VarJ.e(B7.k.f1691K6, 0);
        this.f32826k0 = h0VarJ.f(B7.k.f1754R6, context2.getResources().getDimensionPixelSize(B7.c.f1409n0));
        this.f32827l0 = h0VarJ.f(B7.k.f1763S6, context2.getResources().getDimensionPixelSize(B7.c.f1411o0));
        this.f32825j0 = this.f32826k0;
        float fD = h0VarJ.d(B7.k.f1727O6, -1.0f);
        float fD2 = h0VarJ.d(B7.k.f1718N6, -1.0f);
        float fD3 = h0VarJ.d(B7.k.f1700L6, -1.0f);
        float fD4 = h0VarJ.d(B7.k.f1709M6, -1.0f);
        T7.k.b bVarV = this.f32820e0.v();
        if (fD >= 0.0f) {
            bVarV.B(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.G(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.f32820e0 = bVarV.m();
        ColorStateList colorStateListB = Q7.c.b(context2, h0VarJ, B7.k.f1673I6);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.f32784E0 = defaultColor;
            this.f32829n0 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.f32786F0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.f32788G0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f32790H0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f32788G0 = this.f32784E0;
                ColorStateList colorStateListA = p113i.a.a(context2, B7.b.f1352d);
                this.f32786F0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.f32790H0 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f32829n0 = 0;
            this.f32784E0 = 0;
            this.f32786F0 = 0;
            this.f32788G0 = 0;
            this.f32790H0 = 0;
        }
        if (h0VarJ.s(B7.k.f1619C6)) {
            ColorStateList colorStateListC = h0VarJ.c(B7.k.f1619C6);
            this.f32851z0 = colorStateListC;
            this.f32849y0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = Q7.c.b(context2, h0VarJ, B7.k.f1736P6);
        this.f32780C0 = h0VarJ.b(B7.k.f1736P6, 0);
        this.f32776A0 = V0.b.b(context2, B7.b.f1353e);
        this.f32792I0 = V0.b.b(context2, B7.b.f1354f);
        this.f32778B0 = V0.b.b(context2, B7.b.f1355g);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (h0VarJ.s(B7.k.f1745Q6)) {
            setBoxStrokeErrorColor(Q7.c.b(context2, h0VarJ, B7.k.f1745Q6));
        }
        if (h0VarJ.n(B7.k.f2060y7, -1) != -1) {
            setHintTextAppearance(h0VarJ.n(B7.k.f2060y7, 0));
        }
        this.f32807Q = h0VarJ.c(B7.k.f1826Z6);
        this.f32809R = h0VarJ.c(B7.k.f1836a7);
        int iN = h0VarJ.n(B7.k.f1979p7, 0);
        CharSequence charSequenceP = h0VarJ.p(B7.k.f1934k7);
        int iK = h0VarJ.k(B7.k.f1925j7, 1);
        boolean zA = h0VarJ.a(B7.k.f1943l7, false);
        int iN2 = h0VarJ.n(B7.k.f2024u7, 0);
        boolean zA2 = h0VarJ.a(B7.k.f2015t7, false);
        CharSequence charSequenceP2 = h0VarJ.p(B7.k.f2006s7);
        int iN3 = h0VarJ.n(B7.k.f1656G7, 0);
        CharSequence charSequenceP3 = h0VarJ.p(B7.k.f1647F7);
        boolean zA3 = h0VarJ.a(B7.k.f1772T6, false);
        setCounterMaxLength(h0VarJ.k(B7.k.f1781U6, -1));
        this.f32787G = h0VarJ.n(B7.k.f1808X6, 0);
        this.f32785F = h0VarJ.n(B7.k.f1790V6, 0);
        setBoxBackgroundMode(h0VarJ.k(B7.k.f1682J6, 0));
        setErrorContentDescription(charSequenceP);
        setErrorAccessibilityLiveRegion(iK);
        setCounterOverflowTextAppearance(this.f32785F);
        setHelperTextTextAppearance(iN2);
        setErrorTextAppearance(iN);
        setCounterTextAppearance(this.f32787G);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        if (h0VarJ.s(B7.k.f1988q7)) {
            setErrorTextColor(h0VarJ.c(B7.k.f1988q7));
        }
        if (h0VarJ.s(B7.k.f2033v7)) {
            setHelperTextColor(h0VarJ.c(B7.k.f2033v7));
        }
        if (h0VarJ.s(B7.k.f2069z7)) {
            setHintTextColor(h0VarJ.c(B7.k.f2069z7));
        }
        if (h0VarJ.s(B7.k.f1817Y6)) {
            setCounterTextColor(h0VarJ.c(B7.k.f1817Y6));
        }
        if (h0VarJ.s(B7.k.f1799W6)) {
            setCounterOverflowTextColor(h0VarJ.c(B7.k.f1799W6));
        }
        if (h0VarJ.s(B7.k.f1665H7)) {
            setPlaceholderTextColor(h0VarJ.c(B7.k.f1665H7));
        }
        r rVar = new r(this, h0VarJ);
        this.f32836s = rVar;
        boolean zA4 = h0VarJ.a(B7.k.f1610B6, true);
        h0VarJ.x();
        AbstractC1735a0.v0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC1735a0.x0(this, 1);
        }
        frameLayout.addView(zVar);
        frameLayout.addView(rVar);
        addView(frameLayout);
        setEnabled(zA4);
        setHelperTextEnabled(zA2);
        setErrorEnabled(zA);
        setCounterEnabled(zA3);
        setHelperText(charSequenceP2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f32836s.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f32836s.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f32836s.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f32836s.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f32836s.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f32834r.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f32834r.s(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }
}
