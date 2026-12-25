package androidx.lifecycle;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {
    public static final r a(View view) {
        p026bb.n.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(A1.a.f47a);
            r rVar = tag instanceof r ? (r) tag : null;
            if (rVar != null) {
                return rVar;
            }
            Object objA = p129j1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, r rVar) {
        p026bb.n.g(view, "<this>");
        view.setTag(A1.a.f47a, rVar);
    }
}
