package p043d;

import G.AbstractC0873y;
import W2.m;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.C1714p0;
import androidx.lifecycle.W;
import androidx.lifecycle.X;
import kotlin.jvm.functions.Function2;
import p028c.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f33895a = new ViewGroup.LayoutParams(-2, -2);

    public static final void a(j jVar, AbstractC0873y abstractC0873y, Function2 function2) {
        View childAt = ((ViewGroup) jVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C1714p0 c1714p0 = childAt instanceof C1714p0 ? (C1714p0) childAt : null;
        if (c1714p0 != null) {
            c1714p0.setParentCompositionContext(abstractC0873y);
            c1714p0.setContent(function2);
            return;
        }
        C1714p0 c1714p1 = new C1714p0(jVar, null, 0, 6, null);
        c1714p1.setParentCompositionContext(abstractC0873y);
        c1714p1.setContent(function2);
        c(jVar);
        jVar.setContentView(c1714p1, f33895a);
    }

    public static /* synthetic */ void b(j jVar, AbstractC0873y abstractC0873y, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            abstractC0873y = null;
        }
        a(jVar, abstractC0873y, function2);
    }

    private static final void c(j jVar) {
        View decorView = jVar.getWindow().getDecorView();
        if (W.a(decorView) == null) {
            W.b(decorView, jVar);
        }
        if (X.a(decorView) == null) {
            X.b(decorView, jVar);
        }
        if (m.a(decorView) == null) {
            m.b(decorView, jVar);
        }
    }
}
