package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.core.view.AbstractC1735a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p225q.C2856a;
import p225q.C2878x;

/* JADX INFO: renamed from: androidx.transition.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1882k implements Cloneable {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final Animator[] f26146Y = new Animator[0];

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final int[] f26147Z = {2, 1, 3, 4};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final AbstractC1878g f26148a0 = new a();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static ThreadLocal f26149b0 = new ThreadLocal();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ArrayList f26159J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private ArrayList f26160K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private f[] f26161L;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private e f26171V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private C2856a f26172W;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f26174q = getClass().getName();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f26175r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f26176s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TimeInterpolator f26177t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ArrayList f26178u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ArrayList f26179v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList f26180w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f26181x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList f26182y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ArrayList f26183z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ArrayList f26150A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ArrayList f26151B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ArrayList f26152C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ArrayList f26153D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ArrayList f26154E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private w f26155F = new w();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private w f26156G = new w();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    t f26157H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int[] f26158I = f26147Z;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    boolean f26162M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    ArrayList f26163N = new ArrayList();

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Animator[] f26164O = f26146Y;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    int f26165P = 0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f26166Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f26167R = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private AbstractC1882k f26168S = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ArrayList f26169T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    ArrayList f26170U = new ArrayList();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private AbstractC1878g f26173X = f26148a0;

    /* JADX INFO: renamed from: androidx.transition.k$a */
    class a extends AbstractC1878g {
        a() {
        }

        @Override // androidx.transition.AbstractC1878g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$b */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2856a f26184a;

        b(C2856a c2856a) {
            this.f26184a = c2856a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f26184a.remove(animator);
            AbstractC1882k.this.f26163N.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC1882k.this.f26163N.add(animator);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$c */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC1882k.this.q();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$d */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f26187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f26188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f26189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WindowId f26190d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AbstractC1882k f26191e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Animator f26192f;

        d(View view, String str, AbstractC1882k abstractC1882k, WindowId windowId, v vVar, Animator animator) {
            this.f26187a = view;
            this.f26188b = str;
            this.f26189c = vVar;
            this.f26190d = windowId;
            this.f26191e = abstractC1882k;
            this.f26192f = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$e */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: androidx.transition.k$f */
    public interface f {
        void a(AbstractC1882k abstractC1882k);

        void b(AbstractC1882k abstractC1882k);

        void c(AbstractC1882k abstractC1882k);

        default void d(AbstractC1882k abstractC1882k, boolean z10) {
            e(abstractC1882k);
        }

        void e(AbstractC1882k abstractC1882k);

        void f(AbstractC1882k abstractC1882k);

        default void g(AbstractC1882k abstractC1882k, boolean z10) {
            b(abstractC1882k);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$g */
    interface g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f26193a = new g() { // from class: androidx.transition.l
            @Override // androidx.transition.AbstractC1882k.g
            public final void b(AbstractC1882k.f fVar, AbstractC1882k abstractC1882k, boolean z10) {
                fVar.g(abstractC1882k, z10);
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f26194b = new g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC1882k.g
            public final void b(AbstractC1882k.f fVar, AbstractC1882k abstractC1882k, boolean z10) {
                fVar.d(abstractC1882k, z10);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f26195c = new g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC1882k.g
            public final void b(AbstractC1882k.f fVar, AbstractC1882k abstractC1882k, boolean z10) {
                fVar.f(abstractC1882k);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final g f26196d = new g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC1882k.g
            public final void b(AbstractC1882k.f fVar, AbstractC1882k abstractC1882k, boolean z10) {
                fVar.c(abstractC1882k);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g f26197e = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC1882k.g
            public final void b(AbstractC1882k.f fVar, AbstractC1882k abstractC1882k, boolean z10) {
                fVar.a(abstractC1882k);
            }
        };

        void b(f fVar, AbstractC1882k abstractC1882k, boolean z10);
    }

    private static C2856a B() {
        C2856a c2856a = (C2856a) f26149b0.get();
        if (c2856a != null) {
            return c2856a;
        }
        C2856a c2856a2 = new C2856a();
        f26149b0.set(c2856a2);
        return c2856a2;
    }

    private static boolean M(v vVar, v vVar2, String str) {
        Object obj = vVar.f26214a.get(str);
        Object obj2 = vVar2.f26214a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void N(C2856a c2856a, C2856a c2856a2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && L(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && L(view)) {
                v vVar = (v) c2856a.get(view2);
                v vVar2 = (v) c2856a2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f26159J.add(vVar);
                    this.f26160K.add(vVar2);
                    c2856a.remove(view2);
                    c2856a2.remove(view);
                }
            }
        }
    }

    private void O(C2856a c2856a, C2856a c2856a2) {
        v vVar;
        for (int size = c2856a.size() - 1; size >= 0; size--) {
            View view = (View) c2856a.g(size);
            if (view != null && L(view) && (vVar = (v) c2856a2.remove(view)) != null && L(vVar.f26215b)) {
                this.f26159J.add((v) c2856a.i(size));
                this.f26160K.add(vVar);
            }
        }
    }

    private void Q(C2856a c2856a, C2856a c2856a2, C2878x c2878x, C2878x c2878x2) {
        View view;
        int iM = c2878x.m();
        for (int i10 = 0; i10 < iM; i10++) {
            View view2 = (View) c2878x.n(i10);
            if (view2 != null && L(view2) && (view = (View) c2878x2.f(c2878x.i(i10))) != null && L(view)) {
                v vVar = (v) c2856a.get(view2);
                v vVar2 = (v) c2856a2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f26159J.add(vVar);
                    this.f26160K.add(vVar2);
                    c2856a.remove(view2);
                    c2856a2.remove(view);
                }
            }
        }
    }

    private void R(C2856a c2856a, C2856a c2856a2, C2856a c2856a3, C2856a c2856a4) {
        View view;
        int size = c2856a3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) c2856a3.l(i10);
            if (view2 != null && L(view2) && (view = (View) c2856a4.get(c2856a3.g(i10))) != null && L(view)) {
                v vVar = (v) c2856a.get(view2);
                v vVar2 = (v) c2856a2.get(view);
                if (vVar != null && vVar2 != null) {
                    this.f26159J.add(vVar);
                    this.f26160K.add(vVar2);
                    c2856a.remove(view2);
                    c2856a2.remove(view);
                }
            }
        }
    }

    private void S(w wVar, w wVar2) {
        C2856a c2856a = new C2856a(wVar.f26217a);
        C2856a c2856a2 = new C2856a(wVar2.f26217a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f26158I;
            if (i10 >= iArr.length) {
                e(c2856a, c2856a2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                O(c2856a, c2856a2);
            } else if (i11 == 2) {
                R(c2856a, c2856a2, wVar.f26220d, wVar2.f26220d);
            } else if (i11 == 3) {
                N(c2856a, c2856a2, wVar.f26218b, wVar2.f26218b);
            } else if (i11 == 4) {
                Q(c2856a, c2856a2, wVar.f26219c, wVar2.f26219c);
            }
            i10++;
        }
    }

    private void T(AbstractC1882k abstractC1882k, g gVar, boolean z10) {
        AbstractC1882k abstractC1882k2 = this.f26168S;
        if (abstractC1882k2 != null) {
            abstractC1882k2.T(abstractC1882k, gVar, z10);
        }
        ArrayList arrayList = this.f26169T;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f26169T.size();
        f[] fVarArr = this.f26161L;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.f26161L = null;
        f[] fVarArr2 = (f[]) this.f26169T.toArray(fVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            gVar.b(fVarArr2[i10], abstractC1882k, z10);
            fVarArr2[i10] = null;
        }
        this.f26161L = fVarArr2;
    }

    private void a0(Animator animator, C2856a c2856a) {
        if (animator != null) {
            animator.addListener(new b(c2856a));
            g(animator);
        }
    }

    private void e(C2856a c2856a, C2856a c2856a2) {
        for (int i10 = 0; i10 < c2856a.size(); i10++) {
            v vVar = (v) c2856a.l(i10);
            if (L(vVar.f26215b)) {
                this.f26159J.add(vVar);
                this.f26160K.add(null);
            }
        }
        for (int i11 = 0; i11 < c2856a2.size(); i11++) {
            v vVar2 = (v) c2856a2.l(i11);
            if (L(vVar2.f26215b)) {
                this.f26160K.add(vVar2);
                this.f26159J.add(null);
            }
        }
    }

    private static void f(w wVar, View view, v vVar) {
        wVar.f26217a.put(view, vVar);
        int id = view.getId();
        if (id >= 0) {
            if (wVar.f26218b.indexOfKey(id) >= 0) {
                wVar.f26218b.put(id, null);
            } else {
                wVar.f26218b.put(id, view);
            }
        }
        String strI = AbstractC1735a0.I(view);
        if (strI != null) {
            if (wVar.f26220d.containsKey(strI)) {
                wVar.f26220d.put(strI, null);
            } else {
                wVar.f26220d.put(strI, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (wVar.f26219c.g(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    wVar.f26219c.j(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) wVar.f26219c.f(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    wVar.f26219c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    private void i(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f26182y;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f26183z;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f26150A;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.f26150A.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    v vVar = new v(view);
                    if (z10) {
                        k(vVar);
                    } else {
                        h(vVar);
                    }
                    vVar.f26216c.add(this);
                    j(vVar);
                    if (z10) {
                        f(this.f26155F, view, vVar);
                    } else {
                        f(this.f26156G, view, vVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f26152C;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f26153D;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f26154E;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.f26154E.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                i(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    public final AbstractC1882k A() {
        t tVar = this.f26157H;
        return tVar != null ? tVar.A() : this;
    }

    public long C() {
        return this.f26175r;
    }

    public List D() {
        return this.f26178u;
    }

    public List E() {
        return this.f26180w;
    }

    public List F() {
        return this.f26181x;
    }

    public List G() {
        return this.f26179v;
    }

    public String[] H() {
        return null;
    }

    public v I(View view, boolean z10) {
        t tVar = this.f26157H;
        if (tVar != null) {
            return tVar.I(view, z10);
        }
        return (v) (z10 ? this.f26155F : this.f26156G).f26217a.get(view);
    }

    public boolean K(v vVar, v vVar2) {
        if (vVar != null && vVar2 != null) {
            String[] strArrH = H();
            if (strArrH != null) {
                for (String str : strArrH) {
                    if (M(vVar, vVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = vVar.f26214a.keySet().iterator();
                while (it.hasNext()) {
                    if (M(vVar, vVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean L(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f26182y;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f26183z;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f26150A;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.f26150A.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f26151B != null && AbstractC1735a0.I(view) != null && this.f26151B.contains(AbstractC1735a0.I(view))) {
            return false;
        }
        if ((this.f26178u.size() == 0 && this.f26179v.size() == 0 && (((arrayList = this.f26181x) == null || arrayList.isEmpty()) && ((arrayList2 = this.f26180w) == null || arrayList2.isEmpty()))) || this.f26178u.contains(Integer.valueOf(id)) || this.f26179v.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f26180w;
        if (arrayList6 != null && arrayList6.contains(AbstractC1735a0.I(view))) {
            return true;
        }
        if (this.f26181x != null) {
            for (int i11 = 0; i11 < this.f26181x.size(); i11++) {
                if (((Class) this.f26181x.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void U(g gVar, boolean z10) {
        T(this, gVar, z10);
    }

    public void V(View view) {
        if (this.f26167R) {
            return;
        }
        int size = this.f26163N.size();
        Animator[] animatorArr = (Animator[]) this.f26163N.toArray(this.f26164O);
        this.f26164O = f26146Y;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f26164O = animatorArr;
        U(g.f26196d, false);
        this.f26166Q = true;
    }

    void W(ViewGroup viewGroup) {
        d dVar;
        this.f26159J = new ArrayList();
        this.f26160K = new ArrayList();
        S(this.f26155F, this.f26156G);
        C2856a c2856aB = B();
        int size = c2856aB.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) c2856aB.g(i10);
            if (animator != null && (dVar = (d) c2856aB.get(animator)) != null && dVar.f26187a != null && windowId.equals(dVar.f26190d)) {
                v vVar = dVar.f26189c;
                View view = dVar.f26187a;
                v vVarI = I(view, true);
                v vVarV = v(view, true);
                if (vVarI == null && vVarV == null) {
                    vVarV = (v) this.f26156G.f26217a.get(view);
                }
                if ((vVarI != null || vVarV != null) && dVar.f26191e.K(vVar, vVarV)) {
                    dVar.f26191e.A().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        c2856aB.remove(animator);
                    }
                }
            }
        }
        p(viewGroup, this.f26155F, this.f26156G, this.f26159J, this.f26160K);
        b0();
    }

    public AbstractC1882k X(f fVar) {
        AbstractC1882k abstractC1882k;
        ArrayList arrayList = this.f26169T;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (abstractC1882k = this.f26168S) != null) {
                abstractC1882k.X(fVar);
            }
            if (this.f26169T.size() == 0) {
                this.f26169T = null;
            }
        }
        return this;
    }

    public AbstractC1882k Y(View view) {
        this.f26179v.remove(view);
        return this;
    }

    public void Z(View view) {
        if (this.f26166Q) {
            if (!this.f26167R) {
                int size = this.f26163N.size();
                Animator[] animatorArr = (Animator[]) this.f26163N.toArray(this.f26164O);
                this.f26164O = f26146Y;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f26164O = animatorArr;
                U(g.f26197e, false);
            }
            this.f26166Q = false;
        }
    }

    protected void b0() {
        i0();
        C2856a c2856aB = B();
        for (Animator animator : this.f26170U) {
            if (c2856aB.containsKey(animator)) {
                i0();
                a0(animator, c2856aB);
            }
        }
        this.f26170U.clear();
        q();
    }

    public AbstractC1882k c(f fVar) {
        if (this.f26169T == null) {
            this.f26169T = new ArrayList();
        }
        this.f26169T.add(fVar);
        return this;
    }

    public AbstractC1882k c0(long j10) {
        this.f26176s = j10;
        return this;
    }

    protected void cancel() {
        int size = this.f26163N.size();
        Animator[] animatorArr = (Animator[]) this.f26163N.toArray(this.f26164O);
        this.f26164O = f26146Y;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f26164O = animatorArr;
        U(g.f26195c, false);
    }

    public AbstractC1882k d(View view) {
        this.f26179v.add(view);
        return this;
    }

    public void d0(e eVar) {
        this.f26171V = eVar;
    }

    public AbstractC1882k e0(TimeInterpolator timeInterpolator) {
        this.f26177t = timeInterpolator;
        return this;
    }

    public void f0(AbstractC1878g abstractC1878g) {
        if (abstractC1878g == null) {
            this.f26173X = f26148a0;
        } else {
            this.f26173X = abstractC1878g;
        }
    }

    protected void g(Animator animator) {
        if (animator == null) {
            q();
            return;
        }
        if (r() >= 0) {
            animator.setDuration(r());
        }
        if (C() >= 0) {
            animator.setStartDelay(C() + animator.getStartDelay());
        }
        if (u() != null) {
            animator.setInterpolator(u());
        }
        animator.addListener(new c());
        animator.start();
    }

    public void g0(s sVar) {
    }

    public abstract void h(v vVar);

    public AbstractC1882k h0(long j10) {
        this.f26175r = j10;
        return this;
    }

    protected void i0() {
        if (this.f26165P == 0) {
            U(g.f26193a, false);
            this.f26167R = false;
        }
        this.f26165P++;
    }

    void j(v vVar) {
    }

    String j0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f26176s != -1) {
            sb2.append("dur(");
            sb2.append(this.f26176s);
            sb2.append(") ");
        }
        if (this.f26175r != -1) {
            sb2.append("dly(");
            sb2.append(this.f26175r);
            sb2.append(") ");
        }
        if (this.f26177t != null) {
            sb2.append("interp(");
            sb2.append(this.f26177t);
            sb2.append(") ");
        }
        if (this.f26178u.size() > 0 || this.f26179v.size() > 0) {
            sb2.append("tgts(");
            if (this.f26178u.size() > 0) {
                for (int i10 = 0; i10 < this.f26178u.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f26178u.get(i10));
                }
            }
            if (this.f26179v.size() > 0) {
                for (int i11 = 0; i11 < this.f26179v.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f26179v.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public abstract void k(v vVar);

    void l(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C2856a c2856a;
        m(z10);
        if ((this.f26178u.size() > 0 || this.f26179v.size() > 0) && (((arrayList = this.f26180w) == null || arrayList.isEmpty()) && ((arrayList2 = this.f26181x) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f26178u.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f26178u.get(i10)).intValue());
                if (viewFindViewById != null) {
                    v vVar = new v(viewFindViewById);
                    if (z10) {
                        k(vVar);
                    } else {
                        h(vVar);
                    }
                    vVar.f26216c.add(this);
                    j(vVar);
                    if (z10) {
                        f(this.f26155F, viewFindViewById, vVar);
                    } else {
                        f(this.f26156G, viewFindViewById, vVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f26179v.size(); i11++) {
                View view = (View) this.f26179v.get(i11);
                v vVar2 = new v(view);
                if (z10) {
                    k(vVar2);
                } else {
                    h(vVar2);
                }
                vVar2.f26216c.add(this);
                j(vVar2);
                if (z10) {
                    f(this.f26155F, view, vVar2);
                } else {
                    f(this.f26156G, view, vVar2);
                }
            }
        } else {
            i(viewGroup, z10);
        }
        if (z10 || (c2856a = this.f26172W) == null) {
            return;
        }
        int size = c2856a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.f26155F.f26220d.remove((String) this.f26172W.g(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f26155F.f26220d.put((String) this.f26172W.l(i13), view2);
            }
        }
    }

    void m(boolean z10) {
        if (z10) {
            this.f26155F.f26217a.clear();
            this.f26155F.f26218b.clear();
            this.f26155F.f26219c.c();
        } else {
            this.f26156G.f26217a.clear();
            this.f26156G.f26218b.clear();
            this.f26156G.f26219c.c();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: n */
    public AbstractC1882k clone() {
        try {
            AbstractC1882k abstractC1882k = (AbstractC1882k) super.clone();
            abstractC1882k.f26170U = new ArrayList();
            abstractC1882k.f26155F = new w();
            abstractC1882k.f26156G = new w();
            abstractC1882k.f26159J = null;
            abstractC1882k.f26160K = null;
            abstractC1882k.f26168S = this;
            abstractC1882k.f26169T = null;
            return abstractC1882k;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator o(ViewGroup viewGroup, v vVar, v vVar2) {
        return null;
    }

    void p(ViewGroup viewGroup, w wVar, w wVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        v vVar;
        View view2;
        Animator animator2;
        C2856a c2856aB = B();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        A().getClass();
        for (int i10 = 0; i10 < size; i10++) {
            v vVar2 = (v) arrayList.get(i10);
            v vVar3 = (v) arrayList2.get(i10);
            if (vVar2 != null && !vVar2.f26216c.contains(this)) {
                vVar2 = null;
            }
            if (vVar3 != null && !vVar3.f26216c.contains(this)) {
                vVar3 = null;
            }
            if ((vVar2 != null || vVar3 != null) && (vVar2 == null || vVar3 == null || K(vVar2, vVar3))) {
                Animator animatorO = o(viewGroup, vVar2, vVar3);
                if (animatorO != null) {
                    if (vVar3 != null) {
                        View view3 = vVar3.f26215b;
                        String[] strArrH = H();
                        if (strArrH != null && strArrH.length > 0) {
                            vVar = new v(view3);
                            v vVar4 = (v) wVar2.f26217a.get(view3);
                            if (vVar4 != null) {
                                int i11 = 0;
                                while (i11 < strArrH.length) {
                                    Map map = vVar.f26214a;
                                    String[] strArr = strArrH;
                                    String str = strArr[i11];
                                    map.put(str, vVar4.f26214a.get(str));
                                    i11++;
                                    strArrH = strArr;
                                }
                            }
                            int size2 = c2856aB.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorO;
                                    break;
                                }
                                d dVar = (d) c2856aB.get((Animator) c2856aB.g(i12));
                                if (dVar.f26189c != null && dVar.f26187a == view3) {
                                    view2 = view3;
                                    if (dVar.f26188b.equals(w()) && dVar.f26189c.equals(vVar)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i12++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorO;
                            vVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = vVar2.f26215b;
                        animator = animatorO;
                        vVar = null;
                    }
                    if (animator != null) {
                        c2856aB.put(animator, new d(view, w(), this, viewGroup.getWindowId(), vVar, animator));
                        this.f26170U.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar2 = (d) c2856aB.get((Animator) this.f26170U.get(sparseIntArray.keyAt(i13)));
                dVar2.f26192f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar2.f26192f.getStartDelay());
            }
        }
    }

    protected void q() {
        int i10 = this.f26165P - 1;
        this.f26165P = i10;
        if (i10 == 0) {
            U(g.f26194b, false);
            for (int i11 = 0; i11 < this.f26155F.f26219c.m(); i11++) {
                View view = (View) this.f26155F.f26219c.n(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f26156G.f26219c.m(); i12++) {
                View view2 = (View) this.f26156G.f26219c.n(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f26167R = true;
        }
    }

    public long r() {
        return this.f26176s;
    }

    public e t() {
        return this.f26171V;
    }

    public String toString() {
        return j0("");
    }

    public TimeInterpolator u() {
        return this.f26177t;
    }

    v v(View view, boolean z10) {
        t tVar = this.f26157H;
        if (tVar != null) {
            return tVar.v(view, z10);
        }
        ArrayList arrayList = z10 ? this.f26159J : this.f26160K;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            v vVar = (v) arrayList.get(i10);
            if (vVar == null) {
                return null;
            }
            if (vVar.f26215b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (v) (z10 ? this.f26160K : this.f26159J).get(i10);
        }
        return null;
    }

    public String w() {
        return this.f26174q;
    }

    public AbstractC1878g x() {
        return this.f26173X;
    }

    public s y() {
        return null;
    }
}
