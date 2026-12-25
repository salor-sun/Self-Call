package com.facebook.react.uimanager;

import Na.AbstractC1199u;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.AbstractC2079l;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f30105a = new M();

    private M() {
    }

    public static final void b(ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "host");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            p026bb.n.f(childAt, "getChildAt(...)");
            c(childAt);
        }
    }

    private static final void c(View view) {
        Boolean bool = (Boolean) view.getTag(AbstractC2079l.f29610t);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(AbstractC2079l.f29597g)) != null) {
            view.setTag(AbstractC2079l.f29597g, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p026bb.n.f(childAt, "getChildAt(...)");
                c(childAt);
            }
        }
    }

    private static final void e(List list, View view) {
        if (!AbstractC1199u.b0(list, view.getTag(AbstractC2079l.f29590H))) {
            if (view.getTag(AbstractC2079l.f29610t) == null) {
                view.setTag(AbstractC2079l.f29610t, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p026bb.n.f(childAt, "getChildAt(...)");
                e(list, childAt);
            }
        }
    }

    public static final void f(ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "host");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            p026bb.n.f(childAt, "getChildAt(...)");
            g(childAt);
        }
    }

    private static final void g(View view) {
        Boolean bool = (Boolean) view.getTag(AbstractC2079l.f29610t);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p026bb.n.f(childAt, "getChildAt(...)");
                g(childAt);
            }
        }
    }

    public final void a(View view, List list, View[] viewArr) {
        int iO0;
        p026bb.n.g(view, "view");
        p026bb.n.g(list, "axOrderList");
        p026bb.n.g(viewArr, "result");
        Object tag = view.getTag(AbstractC2079l.f29590H);
        view.setTag(AbstractC2079l.f29597g, this);
        if (AbstractC1199u.b0(list, tag) && (iO0 = AbstractC1199u.o0(list, tag)) != -1) {
            viewArr[iO0] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                p026bb.n.f(childAt, "getChildAt(...)");
                a(childAt, list, viewArr);
            }
        }
    }

    public final void d(ViewGroup viewGroup, List list) {
        p026bb.n.g(viewGroup, "view");
        p026bb.n.g(list, "axOrderList");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            p026bb.n.f(childAt, "getChildAt(...)");
            e(list, childAt);
        }
    }
}
