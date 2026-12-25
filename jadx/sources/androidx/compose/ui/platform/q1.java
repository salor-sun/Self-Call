package androidx.compose.ui.platform;

import G.AbstractC0802a;
import G.AbstractC0873y;
import G.InterfaceC0870x;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f22549a = new ViewGroup.LayoutParams(-2, -2);

    public static final AbstractC0802a a(p198o0.I i10) {
        return new p198o0.H0(i10);
    }

    private static final InterfaceC0870x b(AndroidComposeView androidComposeView, AbstractC0873y abstractC0873y, Function2 function2) {
        if (I0.b() && androidComposeView.getTag(T.j.f16492J) == null) {
            androidComposeView.setTag(T.j.f16492J, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag = androidComposeView.getView().getTag(T.j.f16493K);
        n1 n1Var = tag instanceof n1 ? (n1) tag : null;
        if (n1Var == null) {
            n1Var = new n1(androidComposeView, G.C.a(new p198o0.H0(androidComposeView.getRoot()), abstractC0873y));
            androidComposeView.getView().setTag(T.j.f16493K, n1Var);
        }
        n1Var.k(function2);
        if (!p026bb.n.c(androidComposeView.getCoroutineContext(), abstractC0873y.j())) {
            androidComposeView.setCoroutineContext(abstractC0873y.j());
        }
        return n1Var;
    }

    public static final InterfaceC0870x c(AbstractC1683a abstractC1683a, AbstractC0873y abstractC0873y, Function2 function2) {
        D0.f22229a.b();
        AndroidComposeView androidComposeView = null;
        if (abstractC1683a.getChildCount() > 0) {
            View childAt = abstractC1683a.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            abstractC1683a.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractC1683a.getContext(), abstractC0873y.j());
            abstractC1683a.addView(androidComposeView.getView(), f22549a);
        }
        return b(androidComposeView, abstractC0873y, function2);
    }
}
