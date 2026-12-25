package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f30122a = new O();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rect f30123b = new Rect();

    private O() {
    }

    public static final void a(View view, Rect rect) {
        p026bb.n.g(view, "view");
        p026bb.n.g(rect, "outputRect");
        ViewParent parent = view.getParent();
        if (parent == null) {
            rect.setEmpty();
            return;
        }
        if (parent instanceof N) {
            N n10 = (N) parent;
            if (n10.getRemoveClippedSubviews()) {
                Rect rect2 = f30123b;
                n10.j(rect2);
                if (!rect2.intersect(view.getLeft(), view.getTop() + ((int) view.getTranslationY()), view.getRight(), view.getBottom() + ((int) view.getTranslationY()))) {
                    rect.setEmpty();
                    return;
                }
                rect2.offset(-view.getLeft(), -view.getTop());
                rect2.offset(-((int) view.getTranslationX()), -((int) view.getTranslationY()));
                rect2.offset(view.getScrollX(), view.getScrollY());
                rect.set(rect2);
                return;
            }
        }
        view.getDrawingRect(rect);
    }
}
