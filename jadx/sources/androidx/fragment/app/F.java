package androidx.fragment.app;

import Na.AbstractC1199u;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AbstractC1735a0;
import androidx.fragment.app.F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f23812f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroup f23813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f23814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23817e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F a(ViewGroup viewGroup, q qVar) {
            p026bb.n.g(viewGroup, "container");
            p026bb.n.g(qVar, "fragmentManager");
            G gZ0 = qVar.z0();
            p026bb.n.f(gZ0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, gZ0);
        }

        public final F b(ViewGroup viewGroup, G g10) {
            p026bb.n.g(viewGroup, "container");
            p026bb.n.g(g10, "factory");
            Object tag = viewGroup.getTag(p269t1.b.f43185b);
            if (tag instanceof F) {
                return (F) tag;
            }
            F fA = g10.a(viewGroup);
            p026bb.n.f(fA, "factory.createController(container)");
            viewGroup.setTag(p269t1.b.f43185b, fA);
            return fA;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final v f23818h;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(c.b bVar, c.a aVar, v vVar, p016b1.d dVar) {
            p026bb.n.g(bVar, "finalState");
            p026bb.n.g(aVar, "lifecycleImpact");
            p026bb.n.g(vVar, "fragmentStateManager");
            p026bb.n.g(dVar, "cancellationSignal");
            i iVarK = vVar.k();
            p026bb.n.f(iVarK, "fragmentStateManager.fragment");
            super(bVar, aVar, iVarK, dVar);
            this.f23818h = vVar;
        }

        @Override // androidx.fragment.app.F.c
        public void e() {
            super.e();
            this.f23818h.m();
        }

        @Override // androidx.fragment.app.F.c
        public void n() {
            if (i() != c.a.ADDING) {
                if (i() == c.a.REMOVING) {
                    i iVarK = this.f23818h.k();
                    p026bb.n.f(iVarK, "fragmentStateManager.fragment");
                    View viewI1 = iVarK.I1();
                    p026bb.n.f(viewI1, "fragment.requireView()");
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewI1.findFocus() + " on view " + viewI1 + " for Fragment " + iVarK);
                    }
                    viewI1.clearFocus();
                    return;
                }
                return;
            }
            i iVarK2 = this.f23818h.k();
            p026bb.n.f(iVarK2, "fragmentStateManager.fragment");
            View viewFindFocus = iVarK2.f23938Y.findFocus();
            if (viewFindFocus != null) {
                iVarK2.O1(viewFindFocus);
                if (q.H0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + iVarK2);
                }
            }
            View viewI2 = h().I1();
            p026bb.n.f(viewI2, "this.fragment.requireView()");
            if (viewI2.getParent() == null) {
                this.f23818h.b();
                viewI2.setAlpha(0.0f);
            }
            if (viewI2.getAlpha() == 0.0f && viewI2.getVisibility() == 0) {
                viewI2.setVisibility(4);
            }
            viewI2.setAlpha(iVarK2.Z());
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f23819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f23820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i f23821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f23822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Set f23823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f23824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f23825g;

        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final a f23830q = new a(null);

            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b a(View view) {
                    p026bb.n.g(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i10) {
                    if (i10 == 0) {
                        return b.VISIBLE;
                    }
                    if (i10 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                private a() {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.F$c$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C0329b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f23836a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f23836a = iArr;
                }
            }

            public static final b g(int i10) {
                return f23830q.b(i10);
            }

            public final void f(View view) {
                p026bb.n.g(view, "view");
                int i10 = C0329b.f23836a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (q.H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (q.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.F$c$c, reason: collision with other inner class name */
        public /* synthetic */ class C0330c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f23837a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f23837a = iArr;
            }
        }

        public c(b bVar, a aVar, i iVar, p016b1.d dVar) {
            p026bb.n.g(bVar, "finalState");
            p026bb.n.g(aVar, "lifecycleImpact");
            p026bb.n.g(iVar, "fragment");
            p026bb.n.g(dVar, "cancellationSignal");
            this.f23819a = bVar;
            this.f23820b = aVar;
            this.f23821c = iVar;
            this.f23822d = new ArrayList();
            this.f23823e = new LinkedHashSet();
            dVar.b(new b1.d.a() { // from class: u1.r
                @Override // b1.d.a
                public final void onCancel() {
                    F.c.b(this.f43424a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c cVar) {
            p026bb.n.g(cVar, "this$0");
            cVar.d();
        }

        public final void c(Runnable runnable) {
            p026bb.n.g(runnable, "listener");
            this.f23822d.add(runnable);
        }

        public final void d() {
            if (this.f23824f) {
                return;
            }
            this.f23824f = true;
            if (this.f23823e.isEmpty()) {
                e();
                return;
            }
            Iterator it = AbstractC1199u.X0(this.f23823e).iterator();
            while (it.hasNext()) {
                ((p016b1.d) it.next()).a();
            }
        }

        public void e() {
            if (this.f23825g) {
                return;
            }
            if (q.H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f23825g = true;
            Iterator it = this.f23822d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(p016b1.d dVar) {
            p026bb.n.g(dVar, "signal");
            if (this.f23823e.remove(dVar) && this.f23823e.isEmpty()) {
                e();
            }
        }

        public final b g() {
            return this.f23819a;
        }

        public final i h() {
            return this.f23821c;
        }

        public final a i() {
            return this.f23820b;
        }

        public final boolean j() {
            return this.f23824f;
        }

        public final boolean k() {
            return this.f23825g;
        }

        public final void l(p016b1.d dVar) {
            p026bb.n.g(dVar, "signal");
            n();
            this.f23823e.add(dVar);
        }

        public final void m(b bVar, a aVar) {
            p026bb.n.g(bVar, "finalState");
            p026bb.n.g(aVar, "lifecycleImpact");
            int i10 = C0330c.f23837a[aVar.ordinal()];
            if (i10 == 1) {
                if (this.f23819a == b.REMOVED) {
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f23821c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f23820b + " to ADDING.");
                    }
                    this.f23819a = b.VISIBLE;
                    this.f23820b = a.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (q.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f23821c + " mFinalState = " + this.f23819a + " -> REMOVED. mLifecycleImpact  = " + this.f23820b + " to REMOVING.");
                }
                this.f23819a = b.REMOVED;
                this.f23820b = a.REMOVING;
                return;
            }
            if (i10 == 3 && this.f23819a != b.REMOVED) {
                if (q.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f23821c + " mFinalState = " + this.f23819a + " -> " + bVar + '.');
                }
                this.f23819a = bVar;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f23819a + " lifecycleImpact = " + this.f23820b + " fragment = " + this.f23821c + '}';
        }
    }

    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23838a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23838a = iArr;
        }
    }

    public F(ViewGroup viewGroup) {
        p026bb.n.g(viewGroup, "container");
        this.f23813a = viewGroup;
        this.f23814b = new ArrayList();
        this.f23815c = new ArrayList();
    }

    private final void c(c.b bVar, c.a aVar, v vVar) {
        synchronized (this.f23814b) {
            p016b1.d dVar = new p016b1.d();
            i iVarK = vVar.k();
            p026bb.n.f(iVarK, "fragmentStateManager.fragment");
            c cVarL = l(iVarK);
            if (cVarL != null) {
                cVarL.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, vVar, dVar);
            this.f23814b.add(bVar2);
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.D
                @Override // java.lang.Runnable
                public final void run() {
                    F.d(this.f23808q, bVar2);
                }
            });
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.E
                @Override // java.lang.Runnable
                public final void run() {
                    F.e(this.f23810q, bVar2);
                }
            });
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(F f10, b bVar) {
        p026bb.n.g(f10, "this$0");
        p026bb.n.g(bVar, "$operation");
        if (f10.f23814b.contains(bVar)) {
            c.b bVarG = bVar.g();
            View view = bVar.h().f23938Y;
            p026bb.n.f(view, "operation.fragment.mView");
            bVarG.f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(F f10, b bVar) {
        p026bb.n.g(f10, "this$0");
        p026bb.n.g(bVar, "$operation");
        f10.f23814b.remove(bVar);
        f10.f23815c.remove(bVar);
    }

    private final c l(i iVar) {
        Object next;
        Iterator it = this.f23814b.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (p026bb.n.c(cVar.h(), iVar) && !cVar.j()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    private final c m(i iVar) {
        Object next;
        Iterator it = this.f23815c.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (p026bb.n.c(cVar.h(), iVar) && !cVar.j()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    public static final F r(ViewGroup viewGroup, q qVar) {
        return f23812f.a(viewGroup, qVar);
    }

    public static final F s(ViewGroup viewGroup, G g10) {
        return f23812f.b(viewGroup, g10);
    }

    private final void u() {
        for (c cVar : this.f23814b) {
            if (cVar.i() == c.a.ADDING) {
                View viewI1 = cVar.h().I1();
                p026bb.n.f(viewI1, "fragment.requireView()");
                cVar.m(c.b.f23830q.b(viewI1.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b bVar, v vVar) {
        p026bb.n.g(bVar, "finalState");
        p026bb.n.g(vVar, "fragmentStateManager");
        if (q.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + vVar.k());
        }
        c(bVar, c.a.ADDING, vVar);
    }

    public final void g(v vVar) {
        p026bb.n.g(vVar, "fragmentStateManager");
        if (q.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + vVar.k());
        }
        c(c.b.GONE, c.a.NONE, vVar);
    }

    public final void h(v vVar) {
        p026bb.n.g(vVar, "fragmentStateManager");
        if (q.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + vVar.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, vVar);
    }

    public final void i(v vVar) {
        p026bb.n.g(vVar, "fragmentStateManager");
        if (q.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + vVar.k());
        }
        c(c.b.VISIBLE, c.a.NONE, vVar);
    }

    public abstract void j(List list, boolean z10);

    public final void k() {
        if (this.f23817e) {
            return;
        }
        if (!AbstractC1735a0.Q(this.f23813a)) {
            n();
            this.f23816d = false;
            return;
        }
        synchronized (this.f23814b) {
            try {
                if (!this.f23814b.isEmpty()) {
                    List<c> listW0 = AbstractC1199u.W0(this.f23815c);
                    this.f23815c.clear();
                    for (c cVar : listW0) {
                        if (q.H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.d();
                        if (!cVar.k()) {
                            this.f23815c.add(cVar);
                        }
                    }
                    u();
                    List listW1 = AbstractC1199u.W0(this.f23814b);
                    this.f23814b.clear();
                    this.f23815c.addAll(listW1);
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = listW1.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).n();
                    }
                    j(listW1, this.f23816d);
                    this.f23816d = false;
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (q.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zQ = AbstractC1735a0.Q(this.f23813a);
        synchronized (this.f23814b) {
            try {
                u();
                Iterator it = this.f23814b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).n();
                }
                for (c cVar : AbstractC1199u.W0(this.f23815c)) {
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zQ ? "" : "Container " + this.f23813a + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.d();
                }
                for (c cVar2 : AbstractC1199u.W0(this.f23814b)) {
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zQ ? "" : "Container " + this.f23813a + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.d();
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f23817e) {
            if (q.H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f23817e = false;
            k();
        }
    }

    public final c.a p(v vVar) {
        p026bb.n.g(vVar, "fragmentStateManager");
        i iVarK = vVar.k();
        p026bb.n.f(iVarK, "fragmentStateManager.fragment");
        c cVarL = l(iVarK);
        c.a aVarI = cVarL != null ? cVarL.i() : null;
        c cVarM = m(iVarK);
        c.a aVarI2 = cVarM != null ? cVarM.i() : null;
        int i10 = aVarI == null ? -1 : d.f23838a[aVarI.ordinal()];
        return (i10 == -1 || i10 == 1) ? aVarI2 : aVarI;
    }

    public final ViewGroup q() {
        return this.f23813a;
    }

    public final void t() {
        Object objPrevious;
        synchronized (this.f23814b) {
            try {
                u();
                List list = this.f23814b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    c cVar = (c) objPrevious;
                    c.b.a aVar = c.b.f23830q;
                    View view = cVar.h().f23938Y;
                    p026bb.n.f(view, "operation.fragment.mView");
                    c.b bVarA = aVar.a(view);
                    c.b bVarG = cVar.g();
                    c.b bVar = c.b.VISIBLE;
                    if (bVarG == bVar && bVarA != bVar) {
                        break;
                    }
                }
                c cVar2 = (c) objPrevious;
                i iVarH = cVar2 != null ? cVar2.h() : null;
                this.f23817e = iVarH != null ? iVarH.t0() : false;
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z10) {
        this.f23816d = z10;
    }
}
