package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.transition.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1876e extends androidx.fragment.app.A {

    /* JADX INFO: renamed from: androidx.transition.e$a */
    class a extends AbstractC1882k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f26125a;

        a(Rect rect) {
            this.f26125a = rect;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$b */
    class b implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f26127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f26128b;

        b(View view, ArrayList arrayList) {
            this.f26127a = view;
            this.f26128b = arrayList;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
            abstractC1882k.X(this);
            abstractC1882k.c(this);
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            abstractC1882k.X(this);
            this.f26127a.setVisibility(8);
            int size = this.f26128b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f26128b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$c */
    class c extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f26130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f26131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f26132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f26133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f26134e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f26135f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f26130a = obj;
            this.f26131b = arrayList;
            this.f26132c = obj2;
            this.f26133d = arrayList2;
            this.f26134e = obj3;
            this.f26135f = arrayList3;
        }

        @Override // androidx.transition.q, androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
            Object obj = this.f26130a;
            if (obj != null) {
                C1876e.this.x(obj, this.f26131b, null);
            }
            Object obj2 = this.f26132c;
            if (obj2 != null) {
                C1876e.this.x(obj2, this.f26133d, null);
            }
            Object obj3 = this.f26134e;
            if (obj3 != null) {
                C1876e.this.x(obj3, this.f26135f, null);
            }
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            abstractC1882k.X(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$d */
    class d implements AbstractC1882k.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f26137a;

        d(Runnable runnable) {
            this.f26137a = runnable;
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void a(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void b(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void c(AbstractC1882k abstractC1882k) {
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void e(AbstractC1882k abstractC1882k) {
            this.f26137a.run();
        }

        @Override // androidx.transition.AbstractC1882k.f
        public void f(AbstractC1882k abstractC1882k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    class C0351e extends AbstractC1882k.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f26139a;

        C0351e(Rect rect) {
            this.f26139a = rect;
        }
    }

    public static /* synthetic */ void v(Runnable runnable, AbstractC1882k abstractC1882k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC1882k.cancel();
            runnable2.run();
        }
    }

    private static boolean w(AbstractC1882k abstractC1882k) {
        return (androidx.fragment.app.A.i(abstractC1882k.D()) && androidx.fragment.app.A.i(abstractC1882k.E()) && androidx.fragment.app.A.i(abstractC1882k.F())) ? false : true;
    }

    @Override // androidx.fragment.app.A
    public void a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1882k) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.A
    public void b(Object obj, ArrayList arrayList) {
        AbstractC1882k abstractC1882k = (AbstractC1882k) obj;
        if (abstractC1882k == null) {
            return;
        }
        int i10 = 0;
        if (abstractC1882k instanceof t) {
            t tVar = (t) abstractC1882k;
            int iP0 = tVar.p0();
            while (i10 < iP0) {
                b(tVar.o0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (w(abstractC1882k) || !androidx.fragment.app.A.i(abstractC1882k.G())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC1882k.d((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.A
    public void c(ViewGroup viewGroup, Object obj) {
        r.a(viewGroup, (AbstractC1882k) obj);
    }

    @Override // androidx.fragment.app.A
    public boolean e(Object obj) {
        return obj instanceof AbstractC1882k;
    }

    @Override // androidx.fragment.app.A
    public Object f(Object obj) {
        if (obj != null) {
            return ((AbstractC1882k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.A
    public Object j(Object obj, Object obj2, Object obj3) {
        AbstractC1882k abstractC1882kU0 = (AbstractC1882k) obj;
        AbstractC1882k abstractC1882k = (AbstractC1882k) obj2;
        AbstractC1882k abstractC1882k2 = (AbstractC1882k) obj3;
        if (abstractC1882kU0 != null && abstractC1882k != null) {
            abstractC1882kU0 = new t().m0(abstractC1882kU0).m0(abstractC1882k).u0(1);
        } else if (abstractC1882kU0 == null) {
            abstractC1882kU0 = abstractC1882k != null ? abstractC1882k : null;
        }
        if (abstractC1882k2 == null) {
            return abstractC1882kU0;
        }
        t tVar = new t();
        if (abstractC1882kU0 != null) {
            tVar.m0(abstractC1882kU0);
        }
        tVar.m0(abstractC1882k2);
        return tVar;
    }

    @Override // androidx.fragment.app.A
    public Object k(Object obj, Object obj2, Object obj3) {
        t tVar = new t();
        if (obj != null) {
            tVar.m0((AbstractC1882k) obj);
        }
        if (obj2 != null) {
            tVar.m0((AbstractC1882k) obj2);
        }
        if (obj3 != null) {
            tVar.m0((AbstractC1882k) obj3);
        }
        return tVar;
    }

    @Override // androidx.fragment.app.A
    public void m(Object obj, View view, ArrayList arrayList) {
        ((AbstractC1882k) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.A
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((AbstractC1882k) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.A
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1882k) obj).d0(new C0351e(rect));
        }
    }

    @Override // androidx.fragment.app.A
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((AbstractC1882k) obj).d0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.A
    public void q(androidx.fragment.app.i iVar, Object obj, p016b1.d dVar, Runnable runnable) {
        y(iVar, obj, dVar, null, runnable);
    }

    @Override // androidx.fragment.app.A
    public void s(Object obj, View view, ArrayList arrayList) {
        t tVar = (t) obj;
        List listG = tVar.G();
        listG.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.A.d(listG, (View) arrayList.get(i10));
        }
        listG.add(view);
        arrayList.add(view);
        b(tVar, arrayList);
    }

    @Override // androidx.fragment.app.A
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        t tVar = (t) obj;
        if (tVar != null) {
            tVar.G().clear();
            tVar.G().addAll(arrayList2);
            x(tVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.A
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        t tVar = new t();
        tVar.m0((AbstractC1882k) obj);
        return tVar;
    }

    public void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC1882k abstractC1882k = (AbstractC1882k) obj;
        int i10 = 0;
        if (abstractC1882k instanceof t) {
            t tVar = (t) abstractC1882k;
            int iP0 = tVar.p0();
            while (i10 < iP0) {
                x(tVar.o0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (w(abstractC1882k)) {
            return;
        }
        List listG = abstractC1882k.G();
        if (listG.size() == arrayList.size() && listG.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC1882k.d((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1882k.Y((View) arrayList.get(size2));
            }
        }
    }

    public void y(androidx.fragment.app.i iVar, Object obj, p016b1.d dVar, final Runnable runnable, final Runnable runnable2) {
        final AbstractC1882k abstractC1882k = (AbstractC1882k) obj;
        dVar.b(new b1.d.a() { // from class: androidx.transition.d
            @Override // b1.d.a
            public final void onCancel() {
                C1876e.v(runnable, abstractC1882k, runnable2);
            }
        });
        abstractC1882k.c(new d(runnable2));
    }
}
