package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import java.util.Map;
import java.util.WeakHashMap;
import p087g1.B;
import p087g1.C;

/* JADX INFO: loaded from: classes.dex */
public class k extends C1734a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f25939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f25940e;

    public static class a extends C1734a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k f25941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f25942e = new WeakHashMap();

        public a(k kVar) {
            this.f25941d = kVar;
        }

        @Override // androidx.core.view.C1734a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            return c1734a != null ? c1734a.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1734a
        public C b(View view) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            return c1734a != null ? c1734a.b(view) : super.b(view);
        }

        @Override // androidx.core.view.C1734a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                c1734a.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            if (this.f25941d.o() || this.f25941d.f25939d.getLayoutManager() == null) {
                super.g(view, b10);
                return;
            }
            this.f25941d.f25939d.getLayoutManager().S0(view, b10);
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                c1734a.g(view, b10);
            } else {
                super.g(view, b10);
            }
        }

        @Override // androidx.core.view.C1734a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                c1734a.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1734a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1734a c1734a = (C1734a) this.f25942e.get(viewGroup);
            return c1734a != null ? c1734a.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1734a
        public boolean j(View view, int i10, Bundle bundle) {
            if (this.f25941d.o() || this.f25941d.f25939d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                if (c1734a.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f25941d.f25939d.getLayoutManager().m1(view, i10, bundle);
        }

        @Override // androidx.core.view.C1734a
        public void l(View view, int i10) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                c1734a.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // androidx.core.view.C1734a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            C1734a c1734a = (C1734a) this.f25942e.get(view);
            if (c1734a != null) {
                c1734a.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        C1734a n(View view) {
            return (C1734a) this.f25942e.remove(view);
        }

        void o(View view) {
            C1734a c1734aL = AbstractC1735a0.l(view);
            if (c1734aL == null || c1734aL == this) {
                return;
            }
            this.f25942e.put(view, c1734aL);
        }
    }

    public k(RecyclerView recyclerView) {
        this.f25939d = recyclerView;
        C1734a c1734aN = n();
        if (c1734aN == null || !(c1734aN instanceof a)) {
            this.f25940e = new a(this);
        } else {
            this.f25940e = (a) c1734aN;
        }
    }

    @Override // androidx.core.view.C1734a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().O0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C1734a
    public void g(View view, B b10) {
        super.g(view, b10);
        if (o() || this.f25939d.getLayoutManager() == null) {
            return;
        }
        this.f25939d.getLayoutManager().R0(b10);
    }

    @Override // androidx.core.view.C1734a
    public boolean j(View view, int i10, Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f25939d.getLayoutManager() == null) {
            return false;
        }
        return this.f25939d.getLayoutManager().k1(i10, bundle);
    }

    public C1734a n() {
        return this.f25940e;
    }

    boolean o() {
        return this.f25939d.p0();
    }
}
