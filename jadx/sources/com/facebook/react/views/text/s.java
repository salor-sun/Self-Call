package com.facebook.react.views.text;

import com.facebook.react.uimanager.J;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f30785h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30786a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f30787b = Float.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f30788c = Float.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30789d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f30790e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f30791f = u.UNSET;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f30792g = Float.NaN;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final s a(s sVar) {
        p026bb.n.g(sVar, "child");
        s sVar2 = new s();
        sVar2.f30786a = this.f30786a;
        sVar2.f30787b = !Float.isNaN(sVar.f30787b) ? sVar.f30787b : this.f30787b;
        sVar2.f30788c = !Float.isNaN(sVar.f30788c) ? sVar.f30788c : this.f30788c;
        sVar2.f30789d = !Float.isNaN(sVar.f30789d) ? sVar.f30789d : this.f30789d;
        sVar2.m(!Float.isNaN(sVar.f30792g) ? sVar.f30792g : this.f30792g);
        sVar2.f30790e = !Float.isNaN(sVar.f30790e) ? sVar.f30790e : this.f30790e;
        u uVar = sVar.f30791f;
        if (uVar == u.UNSET) {
            uVar = this.f30791f;
        }
        sVar2.f30791f = uVar;
        return sVar2;
    }

    public final boolean b() {
        return this.f30786a;
    }

    public final int c() {
        float f10 = !Float.isNaN(this.f30787b) ? this.f30787b : 14.0f;
        return (int) (this.f30786a ? Math.ceil(J.l(f10, f())) : Math.ceil(J.i(f10)));
    }

    public final float d() {
        if (Float.isNaN(this.f30789d)) {
            return Float.NaN;
        }
        return (this.f30786a ? J.l(this.f30789d, f()) : J.i(this.f30789d)) / c();
    }

    public final float e() {
        if (Float.isNaN(this.f30788c)) {
            return Float.NaN;
        }
        float fL = this.f30786a ? J.l(this.f30788c, f()) : J.i(this.f30788c);
        if (!Float.isNaN(this.f30790e)) {
            float f10 = this.f30790e;
            if (f10 > fL) {
                return f10;
            }
        }
        return fL;
    }

    public final float f() {
        if (Float.isNaN(this.f30792g)) {
            return 0.0f;
        }
        return this.f30792g;
    }

    public final float g() {
        return this.f30792g;
    }

    public final void h(boolean z10) {
        this.f30786a = z10;
    }

    public final void i(float f10) {
        this.f30787b = f10;
    }

    public final void j(float f10) {
        this.f30790e = f10;
    }

    public final void k(float f10) {
        this.f30789d = f10;
    }

    public final void l(float f10) {
        this.f30788c = f10;
    }

    public final void m(float f10) {
        if (f10 == 0.0f || f10 >= 1.0f || Float.isNaN(f10)) {
            this.f30792g = f10;
        } else {
            p146k4.a.I("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.f30792g = Float.NaN;
        }
    }

    public String toString() {
        return p308vc.q.j("\n    TextAttributes {\n      getAllowFontScaling(): " + this.f30786a + "\n      getFontSize(): " + this.f30787b + "\n      getEffectiveFontSize(): " + c() + "\n      getHeightOfTallestInlineViewOrImage(): " + this.f30790e + "\n      getLetterSpacing(): " + this.f30789d + "\n      getEffectiveLetterSpacing(): " + d() + "\n      getLineHeight(): " + this.f30788c + "\n      getEffectiveLineHeight(): " + e() + "\n      getTextTransform(): " + this.f30791f + "\n      getMaxFontSizeMultiplier(): " + this.f30792g + "\n      getEffectiveMaxFontSizeMultiplier(): " + f() + "\n    }\n  ");
    }
}
