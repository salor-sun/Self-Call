package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2294c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2293b f32309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C2293b f32310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C2293b f32311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final C2293b f32312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C2293b f32313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C2293b f32314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C2293b f32315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f32316h;

    C2294c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Q7.b.d(context, B7.a.f1292E, p.class.getCanonicalName()), B7.k.f1984q3);
        this.f32309a = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2020u3, 0));
        this.f32315g = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2002s3, 0));
        this.f32310b = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2011t3, 0));
        this.f32311c = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2029v3, 0));
        ColorStateList colorStateListA = Q7.c.a(context, typedArrayObtainStyledAttributes, B7.k.f2038w3);
        this.f32312d = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2056y3, 0));
        this.f32313e = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2047x3, 0));
        this.f32314f = C2293b.a(context, typedArrayObtainStyledAttributes.getResourceId(B7.k.f2065z3, 0));
        Paint paint = new Paint();
        this.f32316h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
