package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2293b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f32303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f32304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f32305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f32306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T7.k f32308f;

    private C2293b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, T7.k kVar, Rect rect) {
        p073f1.g.d(rect.left);
        p073f1.g.d(rect.top);
        p073f1.g.d(rect.right);
        p073f1.g.d(rect.bottom);
        this.f32303a = rect;
        this.f32304b = colorStateList2;
        this.f32305c = colorStateList;
        this.f32306d = colorStateList3;
        this.f32307e = i10;
        this.f32308f = kVar;
    }

    static C2293b a(Context context, int i10) {
        p073f1.g.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, B7.k.f1598A3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(B7.k.f1607B3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(B7.k.f1625D3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(B7.k.f1616C3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(B7.k.f1634E3, 0));
        ColorStateList colorStateListA = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1643F3);
        ColorStateList colorStateListA2 = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1688K3);
        ColorStateList colorStateListA3 = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f1670I3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(B7.k.f1679J3, 0);
        T7.k kVarM = T7.k.b(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f1652G3, 0), typedArrayObtainStyledAttributes.getResourceId(B7.k.f1661H3, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new C2293b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    int b() {
        return this.f32303a.bottom;
    }

    int c() {
        return this.f32303a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        T7.g gVar = new T7.g();
        T7.g gVar2 = new T7.g();
        gVar.setShapeAppearanceModel(this.f32308f);
        gVar2.setShapeAppearanceModel(this.f32308f);
        if (colorStateList == null) {
            colorStateList = this.f32305c;
        }
        gVar.W(colorStateList);
        gVar.b0(this.f32307e, this.f32306d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f32304b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f32304b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f32303a;
        AbstractC1735a0.q0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
