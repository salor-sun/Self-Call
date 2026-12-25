package androidx.fragment.app;

import Na.AbstractC1199u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.AbstractC1745f0;
import androidx.core.view.K;
import androidx.fragment.app.C1790f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p225q.C2856a;

/* JADX INFO: renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1790f extends F {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$a */
    static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f23870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f23871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private k.a f23872e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F.c cVar, p016b1.d dVar, boolean z10) {
            super(cVar, dVar);
            p026bb.n.g(cVar, "operation");
            p026bb.n.g(dVar, "signal");
            this.f23870c = z10;
        }

        public final k.a e(Context context) {
            p026bb.n.g(context, "context");
            if (this.f23871d) {
                return this.f23872e;
            }
            k.a aVarB = k.b(context, b().h(), b().g() == F.c.b.VISIBLE, this.f23870c);
            this.f23872e = aVarB;
            this.f23871d = true;
            return aVarB;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final F.c f23873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p016b1.d f23874b;

        public b(F.c cVar, p016b1.d dVar) {
            p026bb.n.g(cVar, "operation");
            p026bb.n.g(dVar, "signal");
            this.f23873a = cVar;
            this.f23874b = dVar;
        }

        public final void a() {
            this.f23873a.f(this.f23874b);
        }

        public final F.c b() {
            return this.f23873a;
        }

        public final p016b1.d c() {
            return this.f23874b;
        }

        public final boolean d() {
            F.c.b.a aVar = F.c.b.f23830q;
            View view = this.f23873a.h().f23938Y;
            p026bb.n.f(view, "operation.fragment.mView");
            F.c.b bVarA = aVar.a(view);
            F.c.b bVarG = this.f23873a.g();
            if (bVarA == bVarG) {
                return true;
            }
            F.c.b bVar = F.c.b.VISIBLE;
            return (bVarA == bVar || bVarG == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.f$c */
    static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f23875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f23876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f23877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(F.c cVar, p016b1.d dVar, boolean z10, boolean z11) {
            Object objC0;
            super(cVar, dVar);
            p026bb.n.g(cVar, "operation");
            p026bb.n.g(dVar, "signal");
            F.c.b bVarG = cVar.g();
            F.c.b bVar = F.c.b.VISIBLE;
            if (bVarG == bVar) {
                i iVarH = cVar.h();
                objC0 = z10 ? iVarH.a0() : iVarH.J();
            } else {
                i iVarH2 = cVar.h();
                objC0 = z10 ? iVarH2.c0() : iVarH2.M();
            }
            this.f23875c = objC0;
            this.f23876d = cVar.g() == bVar ? z10 ? cVar.h().D() : cVar.h().C() : true;
            this.f23877e = z11 ? z10 ? cVar.h().e0() : cVar.h().d0() : null;
        }

        private final A f(Object obj) {
            if (obj == null) {
                return null;
            }
            A a10 = y.f24154b;
            if (a10 != null && a10.e(obj)) {
                return a10;
            }
            A a11 = y.f24155c;
            if (a11 != null && a11.e(obj)) {
                return a11;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final A e() {
            A aF = f(this.f23875c);
            A aF2 = f(this.f23877e);
            if (aF == null || aF2 == null || aF == aF2) {
                return aF == null ? aF2 : aF;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().h() + " returned Transition " + this.f23875c + " which uses a different Transition  type than its shared element transition " + this.f23877e).toString());
        }

        public final Object g() {
            return this.f23877e;
        }

        public final Object h() {
            return this.f23875c;
        }

        public final boolean i() {
            return this.f23877e != null;
        }

        public final boolean j() {
            return this.f23876d;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$d */
    static final class d extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Collection f23878r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Collection collection) {
            super(1);
            this.f23878r = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(Map.Entry entry) {
            p026bb.n.g(entry, "entry");
            return Boolean.valueOf(AbstractC1199u.b0(this.f23878r, AbstractC1735a0.I((View) entry.getValue())));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$e */
    public static final class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f23880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ F.c f23882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f23883e;

        e(View view, boolean z10, F.c cVar, a aVar) {
            this.f23880b = view;
            this.f23881c = z10;
            this.f23882d = cVar;
            this.f23883e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p026bb.n.g(animator, "anim");
            C1790f.this.q().endViewTransition(this.f23880b);
            if (this.f23881c) {
                F.c.b bVarG = this.f23882d.g();
                View view = this.f23880b;
                p026bb.n.f(view, "viewToAnimate");
                bVarG.f(view);
            }
            this.f23883e.a();
            if (q.H0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f23882d + " has ended.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    public static final class AnimationAnimationListenerC0331f implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ F.c f23884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1790f f23885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f23886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f23887d;

        AnimationAnimationListenerC0331f(F.c cVar, C1790f c1790f, View view, a aVar) {
            this.f23884a = cVar;
            this.f23885b = c1790f;
            this.f23886c = view;
            this.f23887d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(C1790f c1790f, View view, a aVar) {
            p026bb.n.g(c1790f, "this$0");
            p026bb.n.g(aVar, "$animationInfo");
            c1790f.q().endViewTransition(view);
            aVar.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            p026bb.n.g(animation, "animation");
            ViewGroup viewGroupQ = this.f23885b.q();
            final C1790f c1790f = this.f23885b;
            final View view = this.f23886c;
            final a aVar = this.f23887d;
            viewGroupQ.post(new Runnable() { // from class: androidx.fragment.app.g
                @Override // java.lang.Runnable
                public final void run() {
                    C1790f.AnimationAnimationListenerC0331f.b(c1790f, view, aVar);
                }
            });
            if (q.H0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f23884a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            p026bb.n.g(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            p026bb.n.g(animation, "animation");
            if (q.H0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f23884a + " has reached onAnimationStart.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1790f(ViewGroup viewGroup) {
        super(viewGroup);
        p026bb.n.g(viewGroup, "container");
    }

    private final void D(F.c cVar) {
        View view = cVar.h().f23938Y;
        F.c.b bVarG = cVar.g();
        p026bb.n.f(view, "view");
        bVarG.f(view);
    }

    private final void E(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (AbstractC1745f0.c(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                p026bb.n.f(childAt, "child");
                E(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List list, F.c cVar, C1790f c1790f) {
        p026bb.n.g(list, "$awaitingContainerChanges");
        p026bb.n.g(cVar, "$operation");
        p026bb.n.g(c1790f, "this$0");
        if (list.contains(cVar)) {
            list.remove(cVar);
            c1790f.D(cVar);
        }
    }

    private final void G(Map map, View view) {
        String strI = AbstractC1735a0.I(view);
        if (strI != null) {
            map.put(strI, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    p026bb.n.f(childAt, "child");
                    G(map, childAt);
                }
            }
        }
    }

    private final void H(C2856a c2856a, Collection collection) {
        Set setEntrySet = c2856a.entrySet();
        p026bb.n.f(setEntrySet, "entries");
        AbstractC1199u.M(setEntrySet, new d(collection));
    }

    private final void I(List list, List list2, boolean z10, Map map) {
        Context context = q().getContext();
        ArrayList<a> arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.d()) {
                aVar.a();
            } else {
                p026bb.n.f(context, "context");
                k.a aVarE = aVar.e(context);
                if (aVarE == null) {
                    aVar.a();
                } else {
                    final Animator animator = aVarE.f24002b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final F.c cVarB = aVar.b();
                        i iVarH = cVarB.h();
                        if (p026bb.n.c(map.get(cVarB), Boolean.TRUE)) {
                            if (q.H0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + iVarH + " as this Fragment was involved in a Transition.");
                            }
                            aVar.a();
                        } else {
                            boolean z12 = cVarB.g() == F.c.b.GONE;
                            if (z12) {
                                list2.remove(cVarB);
                            }
                            View view = iVarH.f23938Y;
                            q().startViewTransition(view);
                            animator.addListener(new e(view, z12, cVarB, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (q.H0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + cVarB + " has started.");
                            }
                            aVar.c().b(new b1.d.a() { // from class: u1.b
                                @Override // b1.d.a
                                public final void onCancel() {
                                    C1790f.J(animator, cVarB);
                                }
                            });
                            z11 = true;
                        }
                    }
                }
            }
        }
        for (final a aVar2 : arrayList) {
            final F.c cVarB2 = aVar2.b();
            i iVarH2 = cVarB2.h();
            if (z10) {
                if (q.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + iVarH2 + " as Animations cannot run alongside Transitions.");
                }
                aVar2.a();
            } else if (z11) {
                if (q.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + iVarH2 + " as Animations cannot run alongside Animators.");
                }
                aVar2.a();
            } else {
                final View view2 = iVarH2.f23938Y;
                p026bb.n.f(context, "context");
                k.a aVarE2 = aVar2.e(context);
                if (aVarE2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = aVarE2.f24001a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (cVarB2.g() != F.c.b.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    q().startViewTransition(view2);
                    k.b bVar = new k.b(animation, q(), view2);
                    bVar.setAnimationListener(new AnimationAnimationListenerC0331f(cVarB2, this, view2, aVar2));
                    view2.startAnimation(bVar);
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + cVarB2 + " has started.");
                    }
                }
                aVar2.c().b(new b1.d.a() { // from class: androidx.fragment.app.d
                    @Override // b1.d.a
                    public final void onCancel() {
                        C1790f.K(view2, this, aVar2, cVarB2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, F.c cVar) {
        p026bb.n.g(cVar, "$operation");
        animator.end();
        if (q.H0(2)) {
            Log.v("FragmentManager", "Animator from operation " + cVar + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, C1790f c1790f, a aVar, F.c cVar) {
        p026bb.n.g(c1790f, "this$0");
        p026bb.n.g(aVar, "$animationInfo");
        p026bb.n.g(cVar, "$operation");
        view.clearAnimation();
        c1790f.q().endViewTransition(view);
        aVar.a();
        if (q.H0(2)) {
            Log.v("FragmentManager", "Animation from operation " + cVar + " has been cancelled.");
        }
    }

    private final Map L(List list, List list2, final boolean z10, final F.c cVar, F.c cVar2) {
        Object obj;
        View view;
        String str;
        String str2;
        Object obj2;
        String str3;
        Object obj3;
        boolean z11;
        View view2;
        Object obj4;
        ArrayList arrayList;
        Object obj5;
        F.c cVar3;
        Pair pairA;
        int i10;
        final View view3;
        C1790f c1790f = this;
        final F.c cVar4 = cVar2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj6 : list) {
            if (!((c) obj6).d()) {
                arrayList2.add(obj6);
            }
        }
        ArrayList<c> arrayList3 = new ArrayList();
        for (Object obj7 : arrayList2) {
            if (((c) obj7).e() != null) {
                arrayList3.add(obj7);
            }
        }
        final A a10 = null;
        for (c cVar5 : arrayList3) {
            A aE = cVar5.e();
            if (a10 != null && aE != a10) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar5.b().h() + " returned Transition " + cVar5.h() + " which uses a different Transition type than other Fragments.").toString());
            }
            a10 = aE;
        }
        if (a10 == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVar6 = (c) it.next();
                linkedHashMap.put(cVar6.b(), Boolean.FALSE);
                cVar6.a();
            }
            return linkedHashMap;
        }
        View view4 = new View(c1790f.q().getContext());
        final Rect rect = new Rect();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        C2856a c2856a = new C2856a();
        Iterator it2 = list.iterator();
        Object obj8 = null;
        View view5 = null;
        boolean z12 = false;
        while (true) {
            obj = obj8;
            view = view5;
            str = "FragmentManager";
            if (!it2.hasNext()) {
                break;
            }
            c cVar7 = (c) it2.next();
            if (!cVar7.i() || cVar == null || cVar4 == null) {
                view4 = view4;
                arrayList4 = arrayList4;
                linkedHashMap = linkedHashMap;
                arrayList5 = arrayList5;
                obj8 = obj;
                view5 = view;
                c2856a = c2856a;
            } else {
                Object objU = a10.u(a10.f(cVar7.g()));
                ArrayList arrayListF0 = cVar4.h().f0();
                p026bb.n.f(arrayListF0, "lastIn.fragment.sharedElementSourceNames");
                ArrayList arrayListF1 = cVar.h().f0();
                p026bb.n.f(arrayListF1, "firstOut.fragment.sharedElementSourceNames");
                ArrayList arrayListG0 = cVar.h().g0();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                p026bb.n.f(arrayListG0, "firstOut.fragment.sharedElementTargetNames");
                int size = arrayListG0.size();
                View view6 = view4;
                int i11 = 0;
                while (i11 < size) {
                    int i12 = size;
                    int iIndexOf = arrayListF0.indexOf(arrayListG0.get(i11));
                    ArrayList arrayList6 = arrayListG0;
                    if (iIndexOf != -1) {
                        arrayListF0.set(iIndexOf, arrayListF1.get(i11));
                    }
                    i11++;
                    size = i12;
                    arrayListG0 = arrayList6;
                }
                ArrayList arrayListG1 = cVar4.h().g0();
                p026bb.n.f(arrayListG1, "lastIn.fragment.sharedElementTargetNames");
                if (z10) {
                    cVar.h().K();
                    cVar4.h().N();
                    pairA = Ma.v.a(null, null);
                } else {
                    cVar.h().N();
                    cVar4.h().K();
                    pairA = Ma.v.a(null, null);
                }
                android.support.v4.media.session.b.a(pairA.getFirst());
                android.support.v4.media.session.b.a(pairA.getSecond());
                int i13 = 0;
                for (int size2 = arrayListF0.size(); i13 < size2; size2 = size2) {
                    c2856a.put((String) arrayListF0.get(i13), (String) arrayListG1.get(i13));
                    i13++;
                }
                if (q.H0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator it3 = arrayListG1.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v("FragmentManager", "Name: " + ((String) it3.next()));
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator it4 = arrayListF0.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v("FragmentManager", "Name: " + ((String) it4.next()));
                    }
                }
                C2856a c2856a2 = new C2856a();
                View view7 = cVar.h().f23938Y;
                p026bb.n.f(view7, "firstOut.fragment.mView");
                c1790f.G(c2856a2, view7);
                c2856a2.p(arrayListF0);
                c2856a.p(c2856a2.keySet());
                final C2856a c2856a3 = new C2856a();
                View view8 = cVar4.h().f23938Y;
                p026bb.n.f(view8, "lastIn.fragment.mView");
                c1790f.G(c2856a3, view8);
                c2856a3.p(arrayListG1);
                c2856a3.p(c2856a.values());
                y.c(c2856a, c2856a3);
                Set setKeySet = c2856a.keySet();
                p026bb.n.f(setKeySet, "sharedElementNameMapping.keys");
                c1790f.H(c2856a2, setKeySet);
                Collection collectionValues = c2856a.values();
                p026bb.n.f(collectionValues, "sharedElementNameMapping.values");
                c1790f.H(c2856a3, collectionValues);
                if (c2856a.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    view5 = view;
                    linkedHashMap = linkedHashMap2;
                    view4 = view6;
                    obj8 = null;
                } else {
                    C2856a c2856a4 = c2856a;
                    y.a(cVar4.h(), cVar.h(), z10, c2856a2, true);
                    K.a(c1790f.q(), new Runnable() { // from class: u1.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1790f.P(cVar4, cVar, z10, c2856a3);
                        }
                    });
                    arrayList4.addAll(c2856a2.values());
                    if (arrayListF0.isEmpty()) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        View view9 = (View) c2856a2.get((String) arrayListF0.get(0));
                        a10.p(objU, view9);
                        view = view9;
                    }
                    arrayList5.addAll(c2856a3.values());
                    if (!arrayListG1.isEmpty() && (view3 = (View) c2856a3.get((String) arrayListG1.get(i10))) != null) {
                        K.a(c1790f.q(), new Runnable() { // from class: u1.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1790f.M(a10, view3, rect);
                            }
                        });
                        z12 = true;
                    }
                    a10.s(objU, view6, arrayList4);
                    ArrayList arrayList7 = arrayList5;
                    a10.n(objU, null, null, null, null, objU, arrayList7);
                    Boolean bool = Boolean.TRUE;
                    linkedHashMap2.put(cVar, bool);
                    linkedHashMap2.put(cVar4, bool);
                    view4 = view6;
                    obj8 = objU;
                    linkedHashMap = linkedHashMap2;
                    arrayList5 = arrayList7;
                    view5 = view;
                    c2856a = c2856a4;
                    arrayList4 = arrayList4;
                }
            }
        }
        ArrayList arrayList8 = arrayList4;
        C2856a c2856a5 = c2856a;
        ArrayList arrayList9 = arrayList5;
        boolean z13 = true;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        View view10 = view4;
        boolean z14 = false;
        ArrayList arrayList10 = new ArrayList();
        Iterator it5 = list.iterator();
        Object objK = null;
        Object objK2 = null;
        while (it5.hasNext()) {
            c cVar8 = (c) it5.next();
            if (cVar8.d()) {
                linkedHashMap3.put(cVar8.b(), Boolean.FALSE);
                cVar8.a();
            } else {
                Object objF = a10.f(cVar8.h());
                F.c cVarB = cVar8.b();
                boolean z15 = (obj == null || !(cVarB == cVar || cVarB == cVar4)) ? z14 : true;
                if (objF != null) {
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    final ArrayList arrayList11 = new ArrayList();
                    View view11 = cVarB.h().f23938Y;
                    ArrayList arrayList12 = arrayList8;
                    p026bb.n.f(view11, "operation.fragment.mView");
                    c1790f.E(arrayList11, view11);
                    if (z15) {
                        if (cVarB == cVar) {
                            arrayList11.removeAll(AbstractC1199u.Y0(arrayList12));
                        } else {
                            arrayList11.removeAll(AbstractC1199u.Y0(arrayList9));
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        a10.a(objF, view10);
                        obj3 = objK;
                        obj2 = objF;
                        obj5 = objK2;
                        cVar3 = cVarB;
                        str3 = str;
                        view = view;
                        linkedHashMap3 = linkedHashMap4;
                        z11 = true;
                        view2 = view10;
                        obj4 = obj;
                        arrayList = arrayList9;
                    } else {
                        a10.b(objF, arrayList11);
                        Object obj9 = objK;
                        obj2 = objF;
                        str3 = str;
                        view = view;
                        linkedHashMap3 = linkedHashMap4;
                        obj3 = obj9;
                        z11 = true;
                        view2 = view10;
                        obj4 = obj;
                        arrayList = arrayList9;
                        obj5 = objK2;
                        a10.n(obj2, objF, arrayList11, null, null, null, null);
                        if (cVarB.g() == F.c.b.GONE) {
                            cVar3 = cVarB;
                            list2.remove(cVar3);
                            ArrayList arrayList13 = new ArrayList(arrayList11);
                            arrayList13.remove(cVar3.h().f23938Y);
                            a10.m(obj2, cVar3.h().f23938Y, arrayList13);
                            K.a(q(), new Runnable() { // from class: u1.e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1790f.N(arrayList11);
                                }
                            });
                        } else {
                            cVar3 = cVarB;
                        }
                    }
                    if (cVar3.g() == F.c.b.VISIBLE) {
                        arrayList10.addAll(arrayList11);
                        if (z12) {
                            a10.o(obj2, rect);
                        }
                    } else {
                        a10.p(obj2, view);
                    }
                    linkedHashMap3.put(cVar3, Boolean.TRUE);
                    if (cVar8.j()) {
                        objK = a10.k(obj3, obj2, null);
                        objK2 = obj5;
                    } else {
                        objK2 = a10.k(obj5, obj2, null);
                        objK = obj3;
                    }
                    arrayList9 = arrayList;
                    z13 = z11;
                    arrayList8 = arrayList12;
                    str = str3;
                    z14 = false;
                    c1790f = this;
                    cVar4 = cVar2;
                    obj = obj4;
                    view10 = view2;
                } else if (!z15) {
                    linkedHashMap3.put(cVarB, Boolean.FALSE);
                    cVar8.a();
                }
            }
            z13 = true;
        }
        ArrayList arrayList14 = arrayList8;
        boolean z16 = z13;
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        String str4 = str;
        Object obj10 = obj;
        ArrayList arrayList15 = arrayList9;
        Object objJ = a10.j(objK, objK2, obj10);
        if (objJ == null) {
            return linkedHashMap5;
        }
        ArrayList<c> arrayList16 = new ArrayList();
        for (Object obj11 : list) {
            if (!((c) obj11).d()) {
                arrayList16.add(obj11);
            }
        }
        for (final c cVar9 : arrayList16) {
            Object objH = cVar9.h();
            final F.c cVarB2 = cVar9.b();
            boolean z17 = (obj10 == null || !(cVarB2 == cVar || cVarB2 == cVar2)) ? false : z16;
            if (objH == null && !z17) {
                str2 = str4;
            } else if (AbstractC1735a0.R(q())) {
                str2 = str4;
                a10.q(cVar9.b().h(), objJ, cVar9.c(), new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1790f.O(cVar9, cVarB2);
                    }
                });
            } else {
                if (q.H0(2)) {
                    str2 = str4;
                    Log.v(str2, "SpecialEffectsController: Container " + q() + " has not been laid out. Completing operation " + cVarB2);
                } else {
                    str2 = str4;
                }
                cVar9.a();
            }
            str4 = str2;
        }
        String str5 = str4;
        if (!AbstractC1735a0.R(q())) {
            return linkedHashMap5;
        }
        y.d(arrayList10, 4);
        ArrayList arrayListL = a10.l(arrayList15);
        if (q.H0(2)) {
            Log.v(str5, ">>>>> Beginning transition <<<<<");
            Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object obj12 : arrayList14) {
                p026bb.n.f(obj12, "sharedElementFirstOutViews");
                View view12 = (View) obj12;
                Log.v(str5, "View: " + view12 + " Name: " + AbstractC1735a0.I(view12));
            }
            Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
            for (Object obj13 : arrayList15) {
                p026bb.n.f(obj13, "sharedElementLastInViews");
                View view13 = (View) obj13;
                Log.v(str5, "View: " + view13 + " Name: " + AbstractC1735a0.I(view13));
            }
        }
        a10.c(q(), objJ);
        a10.r(q(), arrayList14, arrayList15, arrayListL, c2856a5);
        y.d(arrayList10, 0);
        a10.t(obj10, arrayList14, arrayList15);
        return linkedHashMap5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(A a10, View view, Rect rect) {
        p026bb.n.g(a10, "$impl");
        p026bb.n.g(rect, "$lastInEpicenterRect");
        a10.h(view, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList arrayList) {
        p026bb.n.g(arrayList, "$transitioningViews");
        y.d(arrayList, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c cVar, F.c cVar2) {
        p026bb.n.g(cVar, "$transitionInfo");
        p026bb.n.g(cVar2, "$operation");
        cVar.a();
        if (q.H0(2)) {
            Log.v("FragmentManager", "Transition for operation " + cVar2 + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(F.c cVar, F.c cVar2, boolean z10, C2856a c2856a) {
        p026bb.n.g(c2856a, "$lastInViews");
        y.a(cVar.h(), cVar2.h(), z10, c2856a, false);
    }

    private final void Q(List list) {
        i iVarH = ((F.c) AbstractC1199u.v0(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F.c cVar = (F.c) it.next();
            cVar.h().f23941b0.f23977c = iVarH.f23941b0.f23977c;
            cVar.h().f23941b0.f23978d = iVarH.f23941b0.f23978d;
            cVar.h().f23941b0.f23979e = iVarH.f23941b0.f23979e;
            cVar.h().f23941b0.f23980f = iVarH.f23941b0.f23980f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    @Override // androidx.fragment.app.F
    public void j(List list, boolean z10) {
        Object obj;
        Object next;
        p026bb.n.g(list, "operations");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            F.c cVar = (F.c) next;
            F.c.b.a aVar = F.c.b.f23830q;
            View view = cVar.h().f23938Y;
            p026bb.n.f(view, "operation.fragment.mView");
            F.c.b bVarA = aVar.a(view);
            F.c.b bVar = F.c.b.VISIBLE;
            if (bVarA == bVar && cVar.g() != bVar) {
                break;
            }
        }
        F.c cVar2 = (F.c) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            F.c cVar3 = (F.c) objPrevious;
            F.c.b.a aVar2 = F.c.b.f23830q;
            View view2 = cVar3.h().f23938Y;
            p026bb.n.f(view2, "operation.fragment.mView");
            F.c.b bVarA2 = aVar2.a(view2);
            F.c.b bVar2 = F.c.b.VISIBLE;
            if (bVarA2 != bVar2 && cVar3.g() == bVar2) {
                obj = objPrevious;
                break;
            }
        }
        F.c cVar4 = (F.c) obj;
        if (q.H0(2)) {
            Log.v("FragmentManager", "Executing operations from " + cVar2 + " to " + cVar4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List listW0 = AbstractC1199u.W0(list);
        Q(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final F.c cVar5 = (F.c) it2.next();
            p016b1.d dVar = new p016b1.d();
            cVar5.l(dVar);
            arrayList.add(new a(cVar5, dVar, z10));
            p016b1.d dVar2 = new p016b1.d();
            cVar5.l(dVar2);
            boolean z11 = false;
            if (z10) {
                if (cVar5 == cVar2) {
                    z11 = true;
                }
            } else if (cVar5 == cVar4) {
                z11 = true;
            }
            arrayList2.add(new c(cVar5, dVar2, z10, z11));
            cVar5.c(new Runnable() { // from class: u1.a
                @Override // java.lang.Runnable
                public final void run() {
                    C1790f.F(listW0, cVar5, this);
                }
            });
        }
        Map mapL = L(arrayList2, listW0, z10, cVar2, cVar4);
        I(arrayList, listW0, mapL.containsValue(Boolean.TRUE), mapL);
        Iterator it3 = listW0.iterator();
        while (it3.hasNext()) {
            D((F.c) it3.next());
        }
        listW0.clear();
        if (q.H0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + cVar2 + " to " + cVar4);
        }
    }
}
