package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1731y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f22635f = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22636g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f22637h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f22638a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f22639b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f22640c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f22641d = new c(new c.a() { // from class: androidx.compose.ui.platform.x0
        @Override // androidx.compose.ui.platform.C1731y0.c.a
        public final View a(View view, View view2) {
            return C1731y0.p(this.f22630a, view, view2);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f22642e = new ArrayList();

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y0$a */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1731y0 initialValue() {
            return new C1731y0();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.y0$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1731y0 a() {
            Object obj = C1731y0.f22637h.get();
            p026bb.n.d(obj);
            return (C1731y0) obj;
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.compose.ui.platform.y0$c */
    static final class c implements Comparator {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final a f22643q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p225q.O f22644r = p225q.a0.b();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final p225q.P f22645s = p225q.c0.b();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final p225q.O f22646t = p225q.a0.b();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final p225q.K f22647u = p225q.T.b();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private View f22648v;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.y0$c$a */
        public interface a {
            View a(View view, View view2);
        }

        public c(a aVar) {
            this.f22643q = aVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            if (view == view2) {
                return 0;
            }
            if (view == null) {
                return -1;
            }
            if (view2 == null) {
                return 1;
            }
            View view3 = (View) this.f22646t.e(view);
            View view4 = (View) this.f22646t.e(view2);
            if (view3 == view4 && view3 != null) {
                if (view == view3) {
                    return -1;
                }
                return (view2 == view3 || this.f22644r.e(view) == null) ? 1 : -1;
            }
            if (view3 != null) {
                view = view3;
            }
            if (view4 != null) {
                view2 = view4;
            }
            if (view3 == null && view4 == null) {
                return 0;
            }
            return this.f22647u.c(view) < this.f22647u.c(view2) ? -1 : 1;
        }

        public final void b() {
            this.f22648v = null;
            this.f22646t.k();
            this.f22645s.m();
            this.f22647u.j();
            this.f22644r.k();
        }

        public final void c(ArrayList arrayList, View view) {
            this.f22648v = view;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f22647u.u((View) arrayList.get(i10), i10);
            }
            int size2 = arrayList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i11 = size2 - 1;
                    View view2 = (View) arrayList.get(size2);
                    View viewA = this.f22643q.a(view, view2);
                    if (viewA != null && this.f22647u.a(viewA)) {
                        this.f22644r.x(view2, viewA);
                        this.f22645s.h(viewA);
                    }
                    if (i11 < 0) {
                        break;
                    } else {
                        size2 = i11;
                    }
                }
            }
            int size3 = arrayList.size() - 1;
            if (size3 < 0) {
                return;
            }
            while (true) {
                int i12 = size3 - 1;
                View view3 = (View) arrayList.get(size3);
                if (((View) this.f22644r.e(view3)) != null && !this.f22645s.a(view3)) {
                    d(view3);
                }
                if (i12 < 0) {
                    return;
                } else {
                    size3 = i12;
                }
            }
        }

        public final void d(View view) {
            View view2 = view;
            while (view != null) {
                View view3 = (View) this.f22646t.e(view);
                if (view3 != null) {
                    if (view3 == view2) {
                        return;
                    }
                    view = view2;
                    view2 = view3;
                }
                this.f22646t.x(view, view2);
                view = (View) this.f22644r.e(view);
            }
        }
    }

    private final View c(ViewGroup viewGroup, Rect rect, int i10) {
        ViewGroup viewGroupJ = j(viewGroup, null);
        ArrayList arrayList = this.f22642e;
        try {
            arrayList.clear();
            AbstractC1733z0.d(viewGroupJ, arrayList, i10);
            if (arrayList.isEmpty()) {
                return null;
            }
            return e(viewGroupJ, null, rect, i10, arrayList);
        } finally {
            arrayList.clear();
        }
    }

    private final View e(ViewGroup viewGroup, View view, Rect rect, int i10, ArrayList arrayList) {
        Rect rect2 = this.f22638a;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 17 || i10 == 33) {
                    n(viewGroup, rect2);
                } else if (i10 == 66 || i10 == 130) {
                    o(viewGroup, rect2);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                n(viewGroup, rect2);
            } else {
                o(viewGroup, rect2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            o(viewGroup, rect2);
        } else {
            n(viewGroup, rect2);
        }
        if (i10 == 1 || i10 == 2) {
            return h(arrayList, viewGroup, view, i10);
        }
        if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
            return g(viewGroup, view, rect2, arrayList, i10);
        }
        throw new IllegalArgumentException("Unknown direction: " + i10);
    }

    private final View g(ViewGroup viewGroup, View view, Rect rect, ArrayList arrayList, int i10) {
        this.f22639b.set(rect);
        if (i10 == 17) {
            this.f22639b.offset(rect.width() + 1, 0);
        } else if (i10 == 33) {
            this.f22639b.offset(0, rect.height() + 1);
        } else if (i10 == 66) {
            this.f22639b.offset((-rect.width()) - 1, 0);
        } else if (i10 == 130) {
            this.f22639b.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i11 = 0; i11 < size; i11++) {
            View view3 = (View) arrayList.get(i11);
            if (!p026bb.n.c(view3, view) && !p026bb.n.c(view3, viewGroup)) {
                view3.getFocusedRect(this.f22640c);
                viewGroup.offsetDescendantRectToMyCoords(view3, this.f22640c);
                Z.g gVarE = p001a0.s0.e(this.f22640c);
                Z.g gVarE2 = p001a0.s0.e(this.f22639b);
                Z.g gVarE3 = p001a0.s0.e(rect);
                androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i10);
                if (androidx.compose.ui.focus.q.m(gVarE, gVarE2, gVarE3, bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f21752b.e())) {
                    this.f22639b.set(this.f22640c);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    private final View h(ArrayList arrayList, ViewGroup viewGroup, View view, int i10) {
        ArrayList arrayList2;
        try {
            this.f22641d.c(arrayList, viewGroup);
            Collections.sort(arrayList, this.f22641d);
            this.f22641d.b();
            int size = arrayList.size();
            View viewL = null;
            if (size < 2) {
                return null;
            }
            if (i10 == 1) {
                arrayList2 = arrayList;
                viewL = l(view, arrayList2, size);
            } else if (i10 == 2) {
                arrayList2 = arrayList;
                viewL = k(view, arrayList2, size);
            } else if (i10 == 17 || i10 == 33 || i10 == 66 || i10 == 130) {
                arrayList2 = arrayList;
                viewL = g(viewGroup, view, this.f22638a, arrayList2, i10);
            } else {
                arrayList2 = arrayList;
            }
            return viewL == null ? (View) arrayList2.get(size - 1) : viewL;
        } catch (Throwable th) {
            this.f22641d.b();
            throw th;
        }
    }

    private final View i(ViewGroup viewGroup, View view, int i10) {
        View viewF = AbstractC1733z0.f(view, viewGroup, i10);
        boolean z10 = true;
        View viewF2 = viewF;
        while (viewF != null) {
            if (viewF.isFocusable() && viewF.getVisibility() == 0 && (!viewF.isInTouchMode() || viewF.isFocusableInTouchMode())) {
                return viewF;
            }
            viewF = AbstractC1733z0.f(viewF, viewGroup, i10);
            boolean z11 = !z10;
            if (!z10) {
                viewF2 = viewF2 != null ? AbstractC1733z0.f(viewF2, viewGroup, i10) : null;
                if (viewF2 == viewF) {
                    break;
                }
            }
            z10 = z11;
        }
        return null;
    }

    private final ViewGroup j(ViewGroup viewGroup, View view) {
        if (view != null && view != viewGroup) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = null;
            while (parent instanceof ViewGroup) {
                if (parent == viewGroup) {
                    if (viewGroup2 == null) {
                        break;
                    }
                    return viewGroup2;
                }
                ViewGroup viewGroup3 = (ViewGroup) parent;
                if (viewGroup3.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                    viewGroup2 = viewGroup3;
                }
                parent = viewGroup3.getParent();
            }
        }
        return viewGroup;
    }

    private final View k(View view, ArrayList arrayList, int i10) {
        int iLastIndexOf;
        int i11;
        if (i10 < 2) {
            return null;
        }
        return (view == null || (iLastIndexOf = arrayList.lastIndexOf(view)) < 0 || (i11 = iLastIndexOf + 1) >= i10) ? (View) arrayList.get(0) : (View) arrayList.get(i11);
    }

    private final View l(View view, ArrayList arrayList, int i10) {
        int iIndexOf;
        if (i10 < 2) {
            return null;
        }
        return (view == null || (iIndexOf = arrayList.indexOf(view)) <= 0) ? (View) arrayList.get(i10 - 1) : (View) arrayList.get(iIndexOf - 1);
    }

    private final boolean m(int i10) {
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    private final void n(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY() + viewGroup.getHeight();
        int scrollX = viewGroup.getScrollX() + viewGroup.getWidth();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    private final void o(ViewGroup viewGroup, Rect rect) {
        int scrollY = viewGroup.getScrollY();
        int scrollX = viewGroup.getScrollX();
        rect.set(scrollX, scrollY, scrollX, scrollY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View p(C1731y0 c1731y0, View view, View view2) {
        if (c1731y0.m(view2.getNextFocusForwardId())) {
            return AbstractC1733z0.f(view2, view, 2);
        }
        return null;
    }

    public final View d(ViewGroup viewGroup, View view, int i10) {
        ViewGroup viewGroupJ = j(viewGroup, view);
        View viewI = i(viewGroupJ, view, i10);
        if (viewI != null) {
            return viewI;
        }
        ArrayList arrayList = this.f22642e;
        try {
            arrayList.clear();
            AbstractC1733z0.d(viewGroupJ, arrayList, i10);
            if (!arrayList.isEmpty()) {
                viewI = e(viewGroupJ, view, null, i10, arrayList);
            }
            return viewI;
        } finally {
            arrayList.clear();
        }
    }

    public final View f(ViewGroup viewGroup, Rect rect, int i10) {
        this.f22638a.set(rect);
        return c(viewGroup, this.f22638a, i10);
    }
}
