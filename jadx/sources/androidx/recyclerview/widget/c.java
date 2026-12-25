package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.AbstractC1735a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f25813s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f25814h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f25815i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f25816j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f25817k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f25818l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList f25819m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList f25820n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f25821o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f25822p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f25823q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f25824r = new ArrayList();

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f25825q;

        a(ArrayList arrayList) {
            this.f25825q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f25825q) {
                c.this.S(jVar.f25859a, jVar.f25860b, jVar.f25861c, jVar.f25862d, jVar.f25863e);
            }
            this.f25825q.clear();
            c.this.f25819m.remove(this.f25825q);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f25827q;

        b(ArrayList arrayList) {
            this.f25827q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25827q.iterator();
            while (it.hasNext()) {
                c.this.R((i) it.next());
            }
            this.f25827q.clear();
            c.this.f25820n.remove(this.f25827q);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    class RunnableC0345c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ArrayList f25829q;

        RunnableC0345c(ArrayList arrayList) {
            this.f25829q = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f25829q.iterator();
            while (it.hasNext()) {
                c.this.Q((RecyclerView.E) it.next());
            }
            this.f25829q.clear();
            c.this.f25818l.remove(this.f25829q);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.E f25831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f25832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f25833c;

        d(RecyclerView.E e10, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25831a = e10;
            this.f25832b = viewPropertyAnimator;
            this.f25833c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25832b.setListener(null);
            this.f25833c.setAlpha(1.0f);
            c.this.G(this.f25831a);
            c.this.f25823q.remove(this.f25831a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f25831a);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.E f25835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f25836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f25837c;

        e(RecyclerView.E e10, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f25835a = e10;
            this.f25836b = view;
            this.f25837c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f25836b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25837c.setListener(null);
            c.this.A(this.f25835a);
            c.this.f25821o.remove(this.f25835a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f25835a);
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.E f25839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f25841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f25843e;

        f(RecyclerView.E e10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f25839a = e10;
            this.f25840b = i10;
            this.f25841c = view;
            this.f25842d = i11;
            this.f25843e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f25840b != 0) {
                this.f25841c.setTranslationX(0.0f);
            }
            if (this.f25842d != 0) {
                this.f25841c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25843e.setListener(null);
            c.this.E(this.f25839a);
            c.this.f25822p.remove(this.f25839a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f25839a);
        }
    }

    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f25845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f25846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f25847c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25845a = iVar;
            this.f25846b = viewPropertyAnimator;
            this.f25847c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25846b.setListener(null);
            this.f25847c.setAlpha(1.0f);
            this.f25847c.setTranslationX(0.0f);
            this.f25847c.setTranslationY(0.0f);
            c.this.C(this.f25845a.f25853a, true);
            c.this.f25824r.remove(this.f25845a.f25853a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f25845a.f25853a, true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f25849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f25850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f25851c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f25849a = iVar;
            this.f25850b = viewPropertyAnimator;
            this.f25851c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25850b.setListener(null);
            this.f25851c.setAlpha(1.0f);
            this.f25851c.setTranslationX(0.0f);
            this.f25851c.setTranslationY(0.0f);
            c.this.C(this.f25849a.f25854b, false);
            c.this.f25824r.remove(this.f25849a.f25854b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f25849a.f25854b, false);
        }
    }

    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.E f25859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25862d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25863e;

        j(RecyclerView.E e10, int i10, int i11, int i12, int i13) {
            this.f25859a = e10;
            this.f25860b = i10;
            this.f25861c = i11;
            this.f25862d = i12;
            this.f25863e = i13;
        }
    }

    private void T(RecyclerView.E e10) {
        View view = e10.f25637a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f25823q.add(e10);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(e10, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List list, RecyclerView.E e10) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, e10) && iVar.f25853a == null && iVar.f25854b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.E e10 = iVar.f25853a;
        if (e10 != null) {
            Y(iVar, e10);
        }
        RecyclerView.E e11 = iVar.f25854b;
        if (e11 != null) {
            Y(iVar, e11);
        }
    }

    private boolean Y(i iVar, RecyclerView.E e10) {
        boolean z10 = false;
        if (iVar.f25854b == e10) {
            iVar.f25854b = null;
        } else {
            if (iVar.f25853a != e10) {
                return false;
            }
            iVar.f25853a = null;
            z10 = true;
        }
        e10.f25637a.setAlpha(1.0f);
        e10.f25637a.setTranslationX(0.0f);
        e10.f25637a.setTranslationY(0.0f);
        C(e10, z10);
        return true;
    }

    private void Z(RecyclerView.E e10) {
        if (f25813s == null) {
            f25813s = new ValueAnimator().getInterpolator();
        }
        e10.f25637a.animate().setInterpolator(f25813s);
        j(e10);
    }

    void Q(RecyclerView.E e10) {
        View view = e10.f25637a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f25821o.add(e10);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(e10, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.E e10 = iVar.f25853a;
        View view = e10 == null ? null : e10.f25637a;
        RecyclerView.E e11 = iVar.f25854b;
        View view2 = e11 != null ? e11.f25637a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f25824r.add(iVar.f25853a);
            duration.translationX(iVar.f25857e - iVar.f25855c);
            duration.translationY(iVar.f25858f - iVar.f25856d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f25824r.add(iVar.f25854b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.E e10, int i10, int i11, int i12, int i13) {
        View view = e10.f25637a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f25822p.add(e10);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(e10, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.E) list.get(size)).f25637a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.E e10, List list) {
        return !list.isEmpty() || super.g(e10, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void j(RecyclerView.E e10) {
        View view = e10.f25637a;
        view.animate().cancel();
        int size = this.f25816j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f25816j.get(size)).f25859a == e10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(e10);
                this.f25816j.remove(size);
            }
        }
        W(this.f25817k, e10);
        if (this.f25814h.remove(e10)) {
            view.setAlpha(1.0f);
            G(e10);
        }
        if (this.f25815i.remove(e10)) {
            view.setAlpha(1.0f);
            A(e10);
        }
        for (int size2 = this.f25820n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f25820n.get(size2);
            W(arrayList, e10);
            if (arrayList.isEmpty()) {
                this.f25820n.remove(size2);
            }
        }
        for (int size3 = this.f25819m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f25819m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f25859a == e10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(e10);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f25819m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f25818l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f25818l.get(size5);
            if (arrayList3.remove(e10)) {
                view.setAlpha(1.0f);
                A(e10);
                if (arrayList3.isEmpty()) {
                    this.f25818l.remove(size5);
                }
            }
        }
        this.f25823q.remove(e10);
        this.f25821o.remove(e10);
        this.f25824r.remove(e10);
        this.f25822p.remove(e10);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f25816j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f25816j.get(size);
            View view = jVar.f25859a.f25637a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f25859a);
            this.f25816j.remove(size);
        }
        for (int size2 = this.f25814h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.E) this.f25814h.get(size2));
            this.f25814h.remove(size2);
        }
        int size3 = this.f25815i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.E e10 = (RecyclerView.E) this.f25815i.get(size3);
            e10.f25637a.setAlpha(1.0f);
            A(e10);
            this.f25815i.remove(size3);
        }
        for (int size4 = this.f25817k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f25817k.get(size4));
        }
        this.f25817k.clear();
        if (p()) {
            for (int size5 = this.f25819m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f25819m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f25859a.f25637a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f25859a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f25819m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f25818l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f25818l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.E e11 = (RecyclerView.E) arrayList2.get(size8);
                    e11.f25637a.setAlpha(1.0f);
                    A(e11);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f25818l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f25820n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f25820n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f25820n.remove(arrayList3);
                    }
                }
            }
            U(this.f25823q);
            U(this.f25822p);
            U(this.f25821o);
            U(this.f25824r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.f25815i.isEmpty() && this.f25817k.isEmpty() && this.f25816j.isEmpty() && this.f25814h.isEmpty() && this.f25822p.isEmpty() && this.f25823q.isEmpty() && this.f25821o.isEmpty() && this.f25824r.isEmpty() && this.f25819m.isEmpty() && this.f25818l.isEmpty() && this.f25820n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void u() {
        boolean zIsEmpty = this.f25814h.isEmpty();
        boolean zIsEmpty2 = this.f25816j.isEmpty();
        boolean zIsEmpty3 = this.f25817k.isEmpty();
        boolean zIsEmpty4 = this.f25815i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f25814h.iterator();
        while (it.hasNext()) {
            T((RecyclerView.E) it.next());
        }
        this.f25814h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f25816j);
            this.f25819m.add(arrayList);
            this.f25816j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                AbstractC1735a0.f0(((j) arrayList.get(0)).f25859a.f25637a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f25817k);
            this.f25820n.add(arrayList2);
            this.f25817k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                AbstractC1735a0.f0(((i) arrayList2.get(0)).f25853a.f25637a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f25815i);
        this.f25818l.add(arrayList3);
        this.f25815i.clear();
        RunnableC0345c runnableC0345c = new RunnableC0345c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0345c.run();
        } else {
            AbstractC1735a0.f0(((RecyclerView.E) arrayList3.get(0)).f25637a, runnableC0345c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.m
    public boolean w(RecyclerView.E e10) {
        Z(e10);
        e10.f25637a.setAlpha(0.0f);
        this.f25815i.add(e10);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean x(RecyclerView.E e10, RecyclerView.E e11, int i10, int i11, int i12, int i13) {
        if (e10 == e11) {
            return y(e10, i10, i11, i12, i13);
        }
        float translationX = e10.f25637a.getTranslationX();
        float translationY = e10.f25637a.getTranslationY();
        float alpha = e10.f25637a.getAlpha();
        Z(e10);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        e10.f25637a.setTranslationX(translationX);
        e10.f25637a.setTranslationY(translationY);
        e10.f25637a.setAlpha(alpha);
        if (e11 != null) {
            Z(e11);
            e11.f25637a.setTranslationX(-i14);
            e11.f25637a.setTranslationY(-i15);
            e11.f25637a.setAlpha(0.0f);
        }
        this.f25817k.add(new i(e10, e11, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean y(RecyclerView.E e10, int i10, int i11, int i12, int i13) {
        View view = e10.f25637a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) e10.f25637a.getTranslationY());
        Z(e10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(e10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f25816j.add(new j(e10, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public boolean z(RecyclerView.E e10) {
        Z(e10);
        this.f25814h.add(e10);
        return true;
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.E f25853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.E f25854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f25856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25858f;

        private i(RecyclerView.E e10, RecyclerView.E e11) {
            this.f25853a = e10;
            this.f25854b = e11;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f25853a + ", newHolder=" + this.f25854b + ", fromX=" + this.f25855c + ", fromY=" + this.f25856d + ", toX=" + this.f25857e + ", toY=" + this.f25858f + '}';
        }

        i(RecyclerView.E e10, RecyclerView.E e11, int i10, int i11, int i12, int i13) {
            this(e10, e11);
            this.f25855c = i10;
            this.f25856d = i11;
            this.f25857e = i12;
            this.f25858f = i13;
        }
    }
}
