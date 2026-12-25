package com.facebook.react.uimanager;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.react.uimanager.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2105i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2105i0 f30177a = new C2105i0();

    private C2105i0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC2103h0 a(View view) {
        p026bb.n.g(view, "reactView");
        View view2 = view;
        while (!(view2 instanceof InterfaceC2103h0)) {
            Object parent = view2.getParent();
            if (parent == null) {
                return null;
            }
            A5.a.a(parent instanceof View);
            view2 = (View) parent;
        }
        return (InterfaceC2103h0) view2;
    }

    public static final Point b(View view) {
        p026bb.n.g(view, "v");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }
}
