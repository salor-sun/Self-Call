package com.swmansion.rnscreens;

import Na.AbstractC1199u;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2113m0;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.swmansion.rnscreens.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2323u extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final ArrayList f33789q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected androidx.fragment.app.q f33790r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f33791s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33792t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f33793u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Choreographer.FrameCallback f33794v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private A f33795w;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.u$a */
    public static final class a implements Choreographer.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            C2323u.this.f33793u = false;
            C2323u c2323u = C2323u.this;
            c2323u.measure(View.MeasureSpec.makeMeasureSpec(c2323u.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(C2323u.this.getHeight(), 1073741824));
            C2323u c2323u2 = C2323u.this;
            c2323u2.layout(c2323u2.getLeft(), C2323u.this.getTop(), C2323u.this.getRight(), C2323u.this.getBottom());
        }
    }

    public C2323u(Context context) {
        super(context);
        this.f33789q = new ArrayList();
        this.f33794v = new a();
    }

    private final void f(androidx.fragment.app.x xVar, androidx.fragment.app.i iVar) {
        xVar.b(getId(), iVar);
    }

    private final void i(androidx.fragment.app.x xVar, androidx.fragment.app.i iVar) {
        xVar.m(iVar);
    }

    private final androidx.fragment.app.q j(com.facebook.react.Z z10) {
        boolean z11;
        Context context = z10.getContext();
        while (true) {
            z11 = context instanceof androidx.fragment.app.j;
            if (z11 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z11) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity");
        }
        androidx.fragment.app.j jVar = (androidx.fragment.app.j) context;
        if (jVar.h0().t0().isEmpty()) {
            androidx.fragment.app.q qVarH0 = jVar.h0();
            p026bb.n.d(qVarH0);
            return qVarH0;
        }
        try {
            androidx.fragment.app.q qVarG = androidx.fragment.app.q.f0(z10).G();
            p026bb.n.d(qVarG);
            return qVarG;
        } catch (IllegalStateException unused) {
            androidx.fragment.app.q qVarH1 = jVar.h0();
            p026bb.n.d(qVarH1);
            return qVarH1;
        }
    }

    private final C2321s.a k(A a10) {
        return a10.f().getActivityState();
    }

    private final void r() {
        this.f33792t = true;
        Context context = getContext();
        p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C2113m0) context).b().runOnUiQueueThread(new Runnable() { // from class: com.swmansion.rnscreens.t
            @Override // java.lang.Runnable
            public final void run() {
                C2323u.s(this.f33788q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(C2323u c2323u) {
        c2323u.u();
    }

    private final void setFragmentManager(androidx.fragment.app.q qVar) {
        this.f33790r = qVar;
        v();
    }

    private final void x(androidx.fragment.app.q qVar) {
        androidx.fragment.app.x xVarM = qVar.m();
        p026bb.n.f(xVarM, "beginTransaction(...)");
        boolean z10 = false;
        for (androidx.fragment.app.i iVar : qVar.t0()) {
            if ((iVar instanceof C2328z) && ((C2328z) iVar).f().getContainer() == this) {
                xVarM.m(iVar);
                z10 = true;
            }
        }
        if (z10) {
            xVarM.j();
        }
    }

    private final void z() {
        boolean z10;
        Ma.D d10;
        ViewParent parent = this;
        while (true) {
            z10 = parent instanceof com.facebook.react.Z;
            if (z10 || (parent instanceof F8.b) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            p026bb.n.f(parent, "getParent(...)");
        }
        if (parent instanceof C2321s) {
            A fragmentWrapper = ((C2321s) parent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.f33795w = fragmentWrapper;
                fragmentWrapper.k(this);
                androidx.fragment.app.q qVarG = fragmentWrapper.c().G();
                p026bb.n.f(qVarG, "getChildFragmentManager(...)");
                setFragmentManager(qVarG);
                d10 = Ma.D.f10906a;
            } else {
                d10 = null;
            }
            if (d10 == null) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached");
            }
            return;
        }
        if (!(parent instanceof F8.b)) {
            if (!z10) {
                throw new IllegalStateException("ScreenContainer is not attached under ReactRootView");
            }
            setFragmentManager(j((com.facebook.react.Z) parent));
            return;
        }
        androidx.fragment.app.i associatedFragment = ((F8.b) parent).getAssociatedFragment();
        if (associatedFragment != null) {
            androidx.fragment.app.q qVarG2 = associatedFragment.G();
            p026bb.n.f(qVarG2, "getChildFragmentManager(...)");
            setFragmentManager(qVarG2);
        } else {
            throw new IllegalStateException(("[RNScreens] Parent " + parent + " returned nullish fragment").toString());
        }
    }

    protected A c(C2321s c2321s) {
        p026bb.n.g(c2321s, "screen");
        return new C2328z(c2321s);
    }

    public final void d(C2321s c2321s, int i10) {
        p026bb.n.g(c2321s, "screen");
        A aC = c(c2321s);
        c2321s.setFragmentWrapper(aC);
        this.f33789q.add(i10, aC);
        c2321s.setContainer(this);
        r();
    }

    public final void e() {
        if (this.f33789q.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.x xVarG = g();
        C2321s topScreen = getTopScreen();
        p026bb.n.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        androidx.fragment.app.i fragment = topScreen.getFragment();
        p026bb.n.e(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        i(xVarG, fragment);
        ArrayList arrayList = this.f33789q;
        f(xVarG, ((A) arrayList.get(arrayList.size() - 2)).c());
        androidx.fragment.app.i fragment2 = topScreen.getFragment();
        p026bb.n.e(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        f(xVarG, fragment2);
        xVarG.j();
    }

    protected final androidx.fragment.app.x g() {
        androidx.fragment.app.q qVar = this.f33790r;
        if (qVar == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction");
        }
        androidx.fragment.app.x xVarS = qVar.m().s(true);
        p026bb.n.f(xVarS, "setReorderingAllowed(...)");
        return xVarS;
    }

    public final int getScreenCount() {
        return this.f33789q.size();
    }

    public C2321s getTopScreen() {
        Object next;
        Iterator it = this.f33789q.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (k((A) next) != C2321s.a.ON_TOP);
        A a10 = (A) next;
        if (a10 != null) {
            return a10.f();
        }
        return null;
    }

    public final void h() {
        if (this.f33789q.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.x xVarG = g();
        ArrayList arrayList = this.f33789q;
        i(xVarG, ((A) arrayList.get(arrayList.size() - 2)).c());
        xVarG.j();
    }

    public final C2321s l(int i10) {
        return ((A) this.f33789q.get(i10)).f();
    }

    public final A m(int i10) {
        Object obj = this.f33789q.get(i10);
        p026bb.n.f(obj, "get(...)");
        return (A) obj;
    }

    public boolean n(A a10) {
        return AbstractC1199u.b0(this.f33789q, a10);
    }

    protected void o() {
        A fragmentWrapper;
        C2321s topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33791s = true;
        z();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.fragment.app.q qVar = this.f33790r;
        if (qVar != null && !qVar.G0()) {
            x(qVar);
            qVar.c0();
        }
        A a10 = this.f33795w;
        if (a10 != null) {
            a10.m(this);
        }
        this.f33795w = null;
        super.onDetachedFromWindow();
        this.f33791s = false;
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(childCount);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).measure(i10, i11);
        }
    }

    public final void p() {
        C2321s topScreen = getTopScreen();
        p026bb.n.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        if (getContext() instanceof ReactContext) {
            int iE = C2121q0.e(getContext());
            Context context = getContext();
            p026bb.n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, topScreen.getId());
            if (eventDispatcherC != null) {
                eventDispatcherC.d(new D8.h(iE, topScreen.getId()));
            }
        }
    }

    public final void q() {
        v();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        p026bb.n.g(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.f33793u || this.f33794v == null) {
            return;
        }
        this.f33793u = true;
        com.facebook.react.modules.core.b.f29661f.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.f33794v);
    }

    public void t() {
        androidx.fragment.app.x xVarG = g();
        androidx.fragment.app.q qVar = this.f33790r;
        if (qVar == null) {
            throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer");
        }
        HashSet hashSet = new HashSet(qVar.t0());
        Iterator it = this.f33789q.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            p026bb.n.f(next, "next(...)");
            A a10 = (A) next;
            if (k(a10) == C2321s.a.INACTIVE && a10.c().o0()) {
                i(xVarG, a10.c());
            }
            hashSet.remove(a10.c());
        }
        boolean z10 = false;
        if (!hashSet.isEmpty()) {
            for (androidx.fragment.app.i iVar : (androidx.fragment.app.i[]) hashSet.toArray(new androidx.fragment.app.i[0])) {
                if ((iVar instanceof C2328z) && ((C2328z) iVar).f().getContainer() == null) {
                    i(xVarG, iVar);
                }
            }
        }
        boolean z11 = getTopScreen() == null;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f33789q.iterator();
        p026bb.n.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            p026bb.n.f(next2, "next(...)");
            A a11 = (A) next2;
            C2321s.a aVarK = k(a11);
            C2321s.a aVar = C2321s.a.INACTIVE;
            if (aVarK != aVar && !a11.c().o0()) {
                f(xVarG, a11.c());
                z10 = true;
            } else if (aVarK != aVar && z10) {
                i(xVarG, a11.c());
                arrayList.add(a11);
            }
            a11.f().setTransitioning(z11);
        }
        Iterator it3 = arrayList.iterator();
        p026bb.n.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next3 = it3.next();
            p026bb.n.f(next3, "next(...)");
            f(xVarG, ((A) next3).c());
        }
        xVarG.j();
    }

    public final void u() {
        androidx.fragment.app.q qVar;
        if (this.f33792t && this.f33791s && (qVar = this.f33790r) != null) {
            if (qVar == null || !qVar.G0()) {
                this.f33792t = false;
                t();
                o();
            }
        }
    }

    protected final void v() {
        this.f33792t = true;
        u();
    }

    public void w() {
        Iterator it = this.f33789q.iterator();
        p026bb.n.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            p026bb.n.f(next, "next(...)");
            ((A) next).f().setContainer(null);
        }
        this.f33789q.clear();
        r();
    }

    public void y(int i10) {
        ((A) this.f33789q.get(i10)).f().setContainer(null);
        this.f33789q.remove(i10);
        r();
    }
}
