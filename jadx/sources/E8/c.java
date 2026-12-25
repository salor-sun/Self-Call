package E8;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final ViewGroup a(View view) {
        n.g(view, "<this>");
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public static final View b(View view) {
        n.g(view, "<this>");
        ViewGroup viewGroupA = a(view);
        if (viewGroupA != null) {
            viewGroupA.endViewTransition(view);
            viewGroupA.removeView(view);
        }
        view.setVisibility(0);
        view.setTranslationY(0.0f);
        return view;
    }
}
