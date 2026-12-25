package p157l1;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1747g0;
import androidx.core.view.AbstractC1749h0;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f38715a = d.f38719b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f38716b = d.f38718a;

    public static final void a(View view, b bVar) {
        n.g(view, "<this>");
        n.g(bVar, "listener");
        d(view).a(bVar);
    }

    public static final void b(View view) {
        n.g(view, "<this>");
        Iterator it = AbstractC1749h0.a(view).iterator();
        while (it.hasNext()) {
            d((View) it.next()).b();
        }
    }

    public static final void c(ViewGroup viewGroup) {
        n.g(viewGroup, "<this>");
        Iterator it = AbstractC1747g0.a(viewGroup).iterator();
        while (it.hasNext()) {
            d((View) it.next()).b();
        }
    }

    private static final c d(View view) {
        int i10 = f38715a;
        c cVar = (c) view.getTag(i10);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(i10, cVar2);
        return cVar2;
    }

    public static final boolean e(View view) {
        n.g(view, "<this>");
        Object tag = view.getTag(f38716b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean f(View view) {
        n.g(view, "<this>");
        for (Object obj : AbstractC1749h0.b(view)) {
            if ((obj instanceof View) && e((View) obj)) {
                return true;
            }
        }
        return false;
    }

    public static final void g(View view, b bVar) {
        n.g(view, "<this>");
        n.g(bVar, "listener");
        d(view).c(bVar);
    }

    public static final void h(View view, boolean z10) {
        n.g(view, "<this>");
        view.setTag(f38716b, Boolean.valueOf(z10));
    }
}
