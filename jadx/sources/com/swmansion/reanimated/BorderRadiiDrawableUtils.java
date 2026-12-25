package com.swmansion.reanimated;

import android.view.View;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.C2088a;

/* JADX INFO: loaded from: classes2.dex */
public class BorderRadiiDrawableUtils {
    public static ReactNativeUtils.BorderRadii getBorderRadii(View view) {
        return new ReactNativeUtils.BorderRadii(getRadiusForCorner(view, p260s6.d.BORDER_RADIUS, 0.0f), getRadiusForCorner(view, p260s6.d.BORDER_TOP_LEFT_RADIUS, Float.NaN), getRadiusForCorner(view, p260s6.d.BORDER_TOP_RIGHT_RADIUS, Float.NaN), getRadiusForCorner(view, p260s6.d.BORDER_BOTTOM_LEFT_RADIUS, Float.NaN), getRadiusForCorner(view, p260s6.d.BORDER_BOTTOM_RIGHT_RADIUS, Float.NaN));
    }

    private static float getRadiusForCorner(View view, p260s6.d dVar, float f10) {
        A aJ = C2088a.j(view, dVar);
        return aJ == null ? f10 : aJ.b(view.getBackground().getBounds().width());
    }
}
