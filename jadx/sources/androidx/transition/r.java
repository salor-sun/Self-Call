package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AbstractC1882k f26198a = new C1872a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal f26199b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList f26200c = new ArrayList();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        AbstractC1882k f26201q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        ViewGroup f26202r;

        /* JADX INFO: renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        class C0352a extends q {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2856a f26203a;

            C0352a(C2856a c2856a) {
                this.f26203a = c2856a;
            }

            @Override // androidx.transition.AbstractC1882k.f
            public void e(AbstractC1882k abstractC1882k) {
                ((ArrayList) this.f26203a.get(a.this.f26202r)).remove(abstractC1882k);
                abstractC1882k.X(this);
            }
        }

        a(AbstractC1882k abstractC1882k, ViewGroup viewGroup) {
            this.f26201q = abstractC1882k;
            this.f26202r = viewGroup;
        }

        private void a() {
            this.f26202r.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f26202r.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!r.f26200c.remove(this.f26202r)) {
                return true;
            }
            C2856a c2856aB = r.b();
            ArrayList arrayList = (ArrayList) c2856aB.get(this.f26202r);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c2856aB.put(this.f26202r, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f26201q);
            this.f26201q.c(new C0352a(c2856aB));
            this.f26201q.l(this.f26202r, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1882k) it.next()).Z(this.f26202r);
                }
            }
            this.f26201q.W(this.f26202r);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            r.f26200c.remove(this.f26202r);
            ArrayList arrayList = (ArrayList) r.b().get(this.f26202r);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC1882k) it.next()).Z(this.f26202r);
                }
            }
            this.f26201q.m(true);
        }
    }

    public static void a(ViewGroup viewGroup, AbstractC1882k abstractC1882k) {
        if (f26200c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f26200c.add(viewGroup);
        if (abstractC1882k == null) {
            abstractC1882k = f26198a;
        }
        AbstractC1882k abstractC1882kClone = abstractC1882k.clone();
        d(viewGroup, abstractC1882kClone);
        AbstractC1881j.b(viewGroup, null);
        c(viewGroup, abstractC1882kClone);
    }

    static C2856a b() {
        C2856a c2856a;
        WeakReference weakReference = (WeakReference) f26199b.get();
        if (weakReference != null && (c2856a = (C2856a) weakReference.get()) != null) {
            return c2856a;
        }
        C2856a c2856a2 = new C2856a();
        f26199b.set(new WeakReference(c2856a2));
        return c2856a2;
    }

    private static void c(ViewGroup viewGroup, AbstractC1882k abstractC1882k) {
        if (abstractC1882k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC1882k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, AbstractC1882k abstractC1882k) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC1882k) it.next()).V(viewGroup);
            }
        }
        if (abstractC1882k != null) {
            abstractC1882k.l(viewGroup, true);
        }
        AbstractC1881j.a(viewGroup);
    }
}
