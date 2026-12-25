package androidx.fragment.app;

import android.view.View;
import androidx.transition.C1876e;
import java.util.Iterator;
import java.util.List;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f24153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f24154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f24155c;

    static {
        y yVar = new y();
        f24153a = yVar;
        f24154b = new z();
        f24155c = yVar.b();
    }

    private y() {
    }

    public static final void a(i iVar, i iVar2, boolean z10, C2856a c2856a, boolean z11) {
        p026bb.n.g(iVar, "inFragment");
        p026bb.n.g(iVar2, "outFragment");
        p026bb.n.g(c2856a, "sharedElements");
        if (z10) {
            iVar2.K();
        } else {
            iVar.K();
        }
    }

    private final A b() {
        try {
            p026bb.n.e(C1876e.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (A) C1876e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(C2856a c2856a, C2856a c2856a2) {
        p026bb.n.g(c2856a, "<this>");
        p026bb.n.g(c2856a2, "namedViews");
        int size = c2856a.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!c2856a2.containsKey((String) c2856a.l(size))) {
                c2856a.i(size);
            }
        }
    }

    public static final void d(List list, int i10) {
        p026bb.n.g(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
