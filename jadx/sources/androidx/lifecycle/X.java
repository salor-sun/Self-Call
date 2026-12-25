package androidx.lifecycle;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class X {
    public static final V a(View view) {
        p026bb.n.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(B1.c.f1021a);
            V v10 = tag instanceof V ? (V) tag : null;
            if (v10 != null) {
                return v10;
            }
            Object objA = p129j1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, V v10) {
        p026bb.n.g(view, "<this>");
        view.setTag(B1.c.f1021a, v10);
    }
}
