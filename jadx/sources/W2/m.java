package W2;

import android.view.View;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final i a(View view) {
        n.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(a.f18196a);
            i iVar = tag instanceof i ? (i) tag : null;
            if (iVar != null) {
                return iVar;
            }
            Object objA = p129j1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, i iVar) {
        n.g(view, "<this>");
        view.setTag(a.f18196a, iVar);
    }
}
