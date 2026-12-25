package com.google.android.material.button;

import Q7.c;
import R7.b;
import T7.g;
import T7.k;
import T7.n;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.AbstractC1735a0;
import com.google.android.material.internal.p;

/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f32098u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f32099v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f32100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f32101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f32108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f32109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f32110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f32111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f32112m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32116q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LayerDrawable f32118s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32119t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32113n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32114o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32115p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f32117r = true;

    a(MaterialButton materialButton, k kVar) {
        this.f32100a = materialButton;
        this.f32101b = kVar;
    }

    private void G(int i10, int i11) {
        int iE = AbstractC1735a0.E(this.f32100a);
        int paddingTop = this.f32100a.getPaddingTop();
        int iD = AbstractC1735a0.D(this.f32100a);
        int paddingBottom = this.f32100a.getPaddingBottom();
        int i12 = this.f32104e;
        int i13 = this.f32105f;
        this.f32105f = i11;
        this.f32104e = i10;
        if (!this.f32114o) {
            H();
        }
        AbstractC1735a0.B0(this.f32100a, iE, (paddingTop + i10) - i12, iD, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f32100a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.V(this.f32119t);
            gVarF.setState(this.f32100a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f32099v && !this.f32114o) {
            int iE = AbstractC1735a0.E(this.f32100a);
            int paddingTop = this.f32100a.getPaddingTop();
            int iD = AbstractC1735a0.D(this.f32100a);
            int paddingBottom = this.f32100a.getPaddingBottom();
            H();
            AbstractC1735a0.B0(this.f32100a, iE, paddingTop, iD, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void J() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.b0(this.f32107h, this.f32110k);
            if (gVarN != null) {
                gVarN.a0(this.f32107h, this.f32113n ? J7.a.d(this.f32100a, B7.a.f1341s) : 0);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f32102c, this.f32104e, this.f32103d, this.f32105f);
    }

    private Drawable a() {
        g gVar = new g(this.f32101b);
        gVar.L(this.f32100a.getContext());
        Y0.a.o(gVar, this.f32109j);
        PorterDuff.Mode mode = this.f32108i;
        if (mode != null) {
            Y0.a.p(gVar, mode);
        }
        gVar.b0(this.f32107h, this.f32110k);
        g gVar2 = new g(this.f32101b);
        gVar2.setTint(0);
        gVar2.a0(this.f32107h, this.f32113n ? J7.a.d(this.f32100a, B7.a.f1341s) : 0);
        if (f32098u) {
            g gVar3 = new g(this.f32101b);
            this.f32112m = gVar3;
            Y0.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.d(this.f32111l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f32112m);
            this.f32118s = rippleDrawable;
            return rippleDrawable;
        }
        R7.a aVar = new R7.a(this.f32101b);
        this.f32112m = aVar;
        Y0.a.o(aVar, b.d(this.f32111l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f32112m});
        this.f32118s = layerDrawable;
        return K(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f32118s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f32098u ? (g) ((LayerDrawable) ((InsetDrawable) this.f32118s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f32118s.getDrawable(!z10 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(boolean z10) {
        this.f32113n = z10;
        J();
    }

    void B(ColorStateList colorStateList) {
        if (this.f32110k != colorStateList) {
            this.f32110k = colorStateList;
            J();
        }
    }

    void C(int i10) {
        if (this.f32107h != i10) {
            this.f32107h = i10;
            J();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.f32109j != colorStateList) {
            this.f32109j = colorStateList;
            if (f() != null) {
                Y0.a.o(f(), this.f32109j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.f32108i != mode) {
            this.f32108i = mode;
            if (f() == null || this.f32108i == null) {
                return;
            }
            Y0.a.p(f(), this.f32108i);
        }
    }

    void F(boolean z10) {
        this.f32117r = z10;
    }

    int b() {
        return this.f32106g;
    }

    public int c() {
        return this.f32105f;
    }

    public int d() {
        return this.f32104e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f32118s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f32118s.getNumberOfLayers() > 2 ? (n) this.f32118s.getDrawable(2) : (n) this.f32118s.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f32111l;
    }

    k i() {
        return this.f32101b;
    }

    ColorStateList j() {
        return this.f32110k;
    }

    int k() {
        return this.f32107h;
    }

    ColorStateList l() {
        return this.f32109j;
    }

    PorterDuff.Mode m() {
        return this.f32108i;
    }

    boolean o() {
        return this.f32114o;
    }

    boolean p() {
        return this.f32116q;
    }

    boolean q() {
        return this.f32117r;
    }

    void r(TypedArray typedArray) {
        this.f32102c = typedArray.getDimensionPixelOffset(B7.k.f1759S2, 0);
        this.f32103d = typedArray.getDimensionPixelOffset(B7.k.f1768T2, 0);
        this.f32104e = typedArray.getDimensionPixelOffset(B7.k.f1777U2, 0);
        this.f32105f = typedArray.getDimensionPixelOffset(B7.k.f1786V2, 0);
        if (typedArray.hasValue(B7.k.f1822Z2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(B7.k.f1822Z2, -1);
            this.f32106g = dimensionPixelSize;
            z(this.f32101b.w(dimensionPixelSize));
            this.f32115p = true;
        }
        this.f32107h = typedArray.getDimensionPixelSize(B7.k.f1921j3, 0);
        this.f32108i = p.i(typedArray.getInt(B7.k.f1813Y2, -1), PorterDuff.Mode.SRC_IN);
        this.f32109j = c.a(this.f32100a.getContext(), typedArray, B7.k.f1804X2);
        this.f32110k = c.a(this.f32100a.getContext(), typedArray, B7.k.f1912i3);
        this.f32111l = c.a(this.f32100a.getContext(), typedArray, B7.k.f1902h3);
        this.f32116q = typedArray.getBoolean(B7.k.f1795W2, false);
        this.f32119t = typedArray.getDimensionPixelSize(B7.k.f1832a3, 0);
        this.f32117r = typedArray.getBoolean(B7.k.f1930k3, true);
        int iE = AbstractC1735a0.E(this.f32100a);
        int paddingTop = this.f32100a.getPaddingTop();
        int iD = AbstractC1735a0.D(this.f32100a);
        int paddingBottom = this.f32100a.getPaddingBottom();
        if (typedArray.hasValue(B7.k.f1750R2)) {
            t();
        } else {
            H();
        }
        AbstractC1735a0.B0(this.f32100a, iE + this.f32102c, paddingTop + this.f32104e, iD + this.f32103d, paddingBottom + this.f32105f);
    }

    void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    void t() {
        this.f32114o = true;
        this.f32100a.setSupportBackgroundTintList(this.f32109j);
        this.f32100a.setSupportBackgroundTintMode(this.f32108i);
    }

    void u(boolean z10) {
        this.f32116q = z10;
    }

    void v(int i10) {
        if (this.f32115p && this.f32106g == i10) {
            return;
        }
        this.f32106g = i10;
        this.f32115p = true;
        z(this.f32101b.w(i10));
    }

    public void w(int i10) {
        G(this.f32104e, i10);
    }

    public void x(int i10) {
        G(i10, this.f32105f);
    }

    void y(ColorStateList colorStateList) {
        if (this.f32111l != colorStateList) {
            this.f32111l = colorStateList;
            boolean z10 = f32098u;
            if (z10 && (this.f32100a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f32100a.getBackground()).setColor(b.d(colorStateList));
            } else {
                if (z10 || !(this.f32100a.getBackground() instanceof R7.a)) {
                    return;
                }
                ((R7.a) this.f32100a.getBackground()).setTintList(b.d(colorStateList));
            }
        }
    }

    void z(k kVar) {
        this.f32101b = kVar;
        I(kVar);
    }
}
