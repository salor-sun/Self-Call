package p274t6;

import android.support.v4.media.session.b;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.AbstractC2079l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f43244a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f43245b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f43246c = new HashMap();

    private a() {
    }

    public static final View a(View view, String str) {
        n.g(view, "root");
        n.g(str, "nativeId");
        if (n.c(f43244a.b(view), str)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            n.f(childAt, "getChildAt(...)");
            View viewA = a(childAt, str);
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    private final String b(View view) {
        Object tag = view.getTag(AbstractC2079l.f29590H);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public static final void c(View view) {
        n.g(view, "view");
        String strB = f43244a.b(view);
        if (strB == null) {
            return;
        }
        Iterator it = f43245b.iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
        for (Map.Entry entry : f43246c.entrySet()) {
            b.a(entry.getKey());
            if (((Set) entry.getValue()).contains(strB)) {
                throw null;
            }
        }
    }
}
