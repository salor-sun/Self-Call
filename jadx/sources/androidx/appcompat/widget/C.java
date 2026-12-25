package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f20786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f20787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f20788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f20789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f20790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f20791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f20792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f0 f20793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E f20794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20795j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20796k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f20797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20798m;

    class a extends W0.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f20801c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f20799a = i10;
            this.f20800b = i11;
            this.f20801c = weakReference;
        }

        @Override // W0.h.e
        public void f(int i10) {
        }

        @Override // W0.h.e
        public void g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f20799a) != -1) {
                typeface = e.a(typeface, i10, (this.f20800b & 2) != 0);
            }
            C.this.n(this.f20801c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ TextView f20803q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Typeface f20804r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f20805s;

        b(TextView textView, Typeface typeface, int i10) {
            this.f20803q = textView;
            this.f20804r = typeface;
            this.f20805s = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20803q.setTypeface(this.f20804r, this.f20805s);
        }
    }

    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class e {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    C(TextView textView) {
        this.f20786a = textView;
        this.f20794i = new E(textView);
    }

    private void B(int i10, float f10) {
        this.f20794i.t(i10, f10);
    }

    private void C(Context context, h0 h0Var) {
        String strO;
        this.f20795j = h0Var.k(p099h.j.f36385V2, this.f20795j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = h0Var.k(p099h.j.f36397Y2, -1);
            this.f20796k = iK;
            if (iK != -1) {
                this.f20795j &= 2;
            }
        }
        if (!h0Var.s(p099h.j.f36393X2) && !h0Var.s(p099h.j.f36401Z2)) {
            if (h0Var.s(p099h.j.f36381U2)) {
                this.f20798m = false;
                int iK2 = h0Var.k(p099h.j.f36381U2, 1);
                if (iK2 == 1) {
                    this.f20797l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f20797l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f20797l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f20797l = null;
        int i11 = h0Var.s(p099h.j.f36401Z2) ? p099h.j.f36401Z2 : p099h.j.f36393X2;
        int i12 = this.f20796k;
        int i13 = this.f20795j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = h0Var.j(i11, this.f20795j, new a(i12, i13, new WeakReference(this.f20786a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f20796k == -1) {
                        this.f20797l = typefaceJ;
                    } else {
                        this.f20797l = e.a(Typeface.create(typefaceJ, 0), this.f20796k, (this.f20795j & 2) != 0);
                    }
                }
                this.f20798m = this.f20797l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f20797l != null || (strO = h0Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f20796k == -1) {
            this.f20797l = Typeface.create(strO, this.f20795j);
        } else {
            this.f20797l = e.a(Typeface.create(strO, 0), this.f20796k, (this.f20795j & 2) != 0);
        }
    }

    private void a(Drawable drawable, f0 f0Var) {
        if (drawable == null || f0Var == null) {
            return;
        }
        C1666k.i(drawable, f0Var, this.f20786a.getDrawableState());
    }

    private static f0 d(Context context, C1666k c1666k, int i10) {
        ColorStateList colorStateListF = c1666k.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        f0 f0Var = new f0();
        f0Var.f21237d = true;
        f0Var.f21234a = colorStateListF;
        return f0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f20786a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f20786a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f20786a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f20786a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f20786a.getCompoundDrawables();
        TextView textView2 = this.f20786a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        f0 f0Var = this.f20793h;
        this.f20787b = f0Var;
        this.f20788c = f0Var;
        this.f20789d = f0Var;
        this.f20790e = f0Var;
        this.f20791f = f0Var;
        this.f20792g = f0Var;
    }

    void A(int i10, float f10) {
        if (s0.f21347c || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f20787b != null || this.f20788c != null || this.f20789d != null || this.f20790e != null) {
            Drawable[] compoundDrawables = this.f20786a.getCompoundDrawables();
            a(compoundDrawables[0], this.f20787b);
            a(compoundDrawables[1], this.f20788c);
            a(compoundDrawables[2], this.f20789d);
            a(compoundDrawables[3], this.f20790e);
        }
        if (this.f20791f == null && this.f20792g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f20786a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f20791f);
        a(compoundDrawablesRelative[2], this.f20792g);
    }

    void c() {
        this.f20794i.a();
    }

    int e() {
        return this.f20794i.f();
    }

    int f() {
        return this.f20794i.g();
    }

    int g() {
        return this.f20794i.h();
    }

    int[] h() {
        return this.f20794i.i();
    }

    int i() {
        return this.f20794i.j();
    }

    ColorStateList j() {
        f0 f0Var = this.f20793h;
        if (f0Var != null) {
            return f0Var.f21234a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        f0 f0Var = this.f20793h;
        if (f0Var != null) {
            return f0Var.f21235b;
        }
        return null;
    }

    boolean l() {
        return this.f20794i.n();
    }

    void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        boolean z11;
        int iA;
        float f10;
        Context context = this.f20786a.getContext();
        C1666k c1666kB = C1666k.b();
        h0 h0VarV = h0.v(context, attributeSet, p099h.j.f36394Y, i10, 0);
        TextView textView = this.f20786a;
        AbstractC1735a0.k0(textView, textView.getContext(), p099h.j.f36394Y, attributeSet, h0VarV.r(), i10, 0);
        int iN = h0VarV.n(p099h.j.f36398Z, -1);
        if (h0VarV.s(p099h.j.f36413c0)) {
            this.f20787b = d(context, c1666kB, h0VarV.n(p099h.j.f36413c0, 0));
        }
        if (h0VarV.s(p099h.j.f36403a0)) {
            this.f20788c = d(context, c1666kB, h0VarV.n(p099h.j.f36403a0, 0));
        }
        if (h0VarV.s(p099h.j.f36418d0)) {
            this.f20789d = d(context, c1666kB, h0VarV.n(p099h.j.f36418d0, 0));
        }
        if (h0VarV.s(p099h.j.f36408b0)) {
            this.f20790e = d(context, c1666kB, h0VarV.n(p099h.j.f36408b0, 0));
        }
        if (h0VarV.s(p099h.j.f36423e0)) {
            this.f20791f = d(context, c1666kB, h0VarV.n(p099h.j.f36423e0, 0));
        }
        if (h0VarV.s(p099h.j.f36428f0)) {
            this.f20792g = d(context, c1666kB, h0VarV.n(p099h.j.f36428f0, 0));
        }
        h0VarV.x();
        boolean z12 = this.f20786a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            h0 h0VarT = h0.t(context, iN, p099h.j.f36373S2);
            if (z12 || !h0VarT.s(p099h.j.f36411b3)) {
                zA = false;
                z10 = false;
            } else {
                zA = h0VarT.a(p099h.j.f36411b3, false);
                z10 = true;
            }
            C(context, h0VarT);
            int i11 = Build.VERSION.SDK_INT;
            strO2 = h0VarT.s(p099h.j.f36416c3) ? h0VarT.o(p099h.j.f36416c3) : null;
            strO = (i11 < 26 || !h0VarT.s(p099h.j.f36406a3)) ? null : h0VarT.o(p099h.j.f36406a3);
            h0VarT.x();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        h0 h0VarV2 = h0.v(context, attributeSet, p099h.j.f36373S2, i10, 0);
        if (z12 || !h0VarV2.s(p099h.j.f36411b3)) {
            z11 = z10;
        } else {
            zA = h0VarV2.a(p099h.j.f36411b3, false);
            z11 = true;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (h0VarV2.s(p099h.j.f36416c3)) {
            strO2 = h0VarV2.o(p099h.j.f36416c3);
        }
        if (i12 >= 26 && h0VarV2.s(p099h.j.f36406a3)) {
            strO = h0VarV2.o(p099h.j.f36406a3);
        }
        if (i12 >= 28 && h0VarV2.s(p099h.j.f36377T2) && h0VarV2.f(p099h.j.f36377T2, -1) == 0) {
            this.f20786a.setTextSize(0, 0.0f);
        }
        C(context, h0VarV2);
        h0VarV2.x();
        if (!z12 && z11) {
            s(zA);
        }
        Typeface typeface = this.f20797l;
        if (typeface != null) {
            if (this.f20796k == -1) {
                this.f20786a.setTypeface(typeface, this.f20795j);
            } else {
                this.f20786a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            d.d(this.f20786a, strO);
        }
        if (strO2 != null) {
            c.b(this.f20786a, c.a(strO2));
        }
        this.f20794i.o(attributeSet, i10);
        if (s0.f21347c && this.f20794i.j() != 0) {
            int[] iArrI = this.f20794i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f20786a) != -1.0f) {
                    d.b(this.f20786a, this.f20794i.g(), this.f20794i.f(), this.f20794i.h(), 0);
                } else {
                    d.c(this.f20786a, iArrI, 0);
                }
            }
        }
        h0 h0VarU = h0.u(context, attributeSet, p099h.j.f36433g0);
        int iN2 = h0VarU.n(p099h.j.f36473o0, -1);
        Drawable drawableC = iN2 != -1 ? c1666kB.c(context, iN2) : null;
        int iN3 = h0VarU.n(p099h.j.f36498t0, -1);
        Drawable drawableC2 = iN3 != -1 ? c1666kB.c(context, iN3) : null;
        int iN4 = h0VarU.n(p099h.j.f36478p0, -1);
        Drawable drawableC3 = iN4 != -1 ? c1666kB.c(context, iN4) : null;
        int iN5 = h0VarU.n(p099h.j.f36463m0, -1);
        Drawable drawableC4 = iN5 != -1 ? c1666kB.c(context, iN5) : null;
        int iN6 = h0VarU.n(p099h.j.f36483q0, -1);
        Drawable drawableC5 = iN6 != -1 ? c1666kB.c(context, iN6) : null;
        int iN7 = h0VarU.n(p099h.j.f36468n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? c1666kB.c(context, iN7) : null);
        if (h0VarU.s(p099h.j.f36488r0)) {
            androidx.core.widget.i.g(this.f20786a, h0VarU.c(p099h.j.f36488r0));
        }
        if (h0VarU.s(p099h.j.f36493s0)) {
            androidx.core.widget.i.h(this.f20786a, O.e(h0VarU.k(p099h.j.f36493s0, -1), null));
        }
        int iF = h0VarU.f(p099h.j.f36508v0, -1);
        int iF2 = h0VarU.f(p099h.j.f36513w0, -1);
        if (h0VarU.s(p099h.j.f36518x0)) {
            TypedValue typedValueW = h0VarU.w(p099h.j.f36518x0);
            if (typedValueW == null || typedValueW.type != 5) {
                f10 = h0VarU.f(p099h.j.f36518x0, -1);
                iA = -1;
            } else {
                iA = p073f1.j.a(typedValueW.data);
                f10 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iA = -1;
            f10 = -1.0f;
        }
        h0VarU.x();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f20786a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f20786a, iF2);
        }
        if (f10 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.l(this.f20786a, (int) f10);
            } else {
                androidx.core.widget.i.m(this.f20786a, iA, f10);
            }
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f20798m) {
            this.f20797l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f20795j));
                } else {
                    textView.setTypeface(typeface, this.f20795j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (s0.f21347c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        h0 h0VarT = h0.t(context, i10, p099h.j.f36373S2);
        if (h0VarT.s(p099h.j.f36411b3)) {
            s(h0VarT.a(p099h.j.f36411b3, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (h0VarT.s(p099h.j.f36377T2) && h0VarT.f(p099h.j.f36377T2, -1) == 0) {
            this.f20786a.setTextSize(0, 0.0f);
        }
        C(context, h0VarT);
        if (i11 >= 26 && h0VarT.s(p099h.j.f36406a3) && (strO = h0VarT.o(p099h.j.f36406a3)) != null) {
            d.d(this.f20786a, strO);
        }
        h0VarT.x();
        Typeface typeface = this.f20797l;
        if (typeface != null) {
            this.f20786a.setTypeface(typeface, this.f20795j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        p115i1.c.f(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f20786a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f20794i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f20794i.q(iArr, i10);
    }

    void v(int i10) {
        this.f20794i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f20793h == null) {
            this.f20793h = new f0();
        }
        f0 f0Var = this.f20793h;
        f0Var.f21234a = colorStateList;
        f0Var.f21237d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f20793h == null) {
            this.f20793h = new f0();
        }
        f0 f0Var = this.f20793h;
        f0Var.f21235b = mode;
        f0Var.f21236c = mode != null;
        z();
    }
}
