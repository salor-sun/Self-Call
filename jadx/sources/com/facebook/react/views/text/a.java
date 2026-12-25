package com.facebook.react.views.text;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30660a = new a();

    private a() {
    }

    private final ColorStateList a(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i10});
        p026bb.n.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        return typedArrayObtainStyledAttributes.getColorStateList(0);
    }

    public static final ColorStateList b(Context context) {
        p026bb.n.g(context, "context");
        return f30660a.a(context, R.attr.textColor);
    }

    public static final int c(Context context) {
        p026bb.n.g(context, "context");
        ColorStateList colorStateListA = f30660a.a(context, R.attr.textColorHighlight);
        if (colorStateListA != null) {
            return colorStateListA.getDefaultColor();
        }
        return 0;
    }

    public static final ColorStateList d(Context context) {
        p026bb.n.g(context, "context");
        return f30660a.a(context, R.attr.textColorHint);
    }
}
