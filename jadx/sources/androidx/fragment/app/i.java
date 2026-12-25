package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.AbstractC1773u;
import androidx.fragment.app.i;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.AbstractC1815x;
import androidx.lifecycle.C1811t;
import androidx.lifecycle.InterfaceC1801i;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;
import androidx.lifecycle.X;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, V, InterfaceC1801i, W2.i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    static final Object f23913s0 = new Object();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    boolean f23915B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    boolean f23916C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    boolean f23917D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f23918E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f23919F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f23920G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f23921H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f23922I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    q f23923J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    n f23924K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    i f23926M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    int f23927N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    int f23928O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    String f23929P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    boolean f23930Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f23931R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    boolean f23932S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    boolean f23933T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    boolean f23934U;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f23936W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    ViewGroup f23937X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    View f23938Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    boolean f23939Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    g f23941b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    Handler f23942c0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    boolean f23944e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    LayoutInflater f23945f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    boolean f23946g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f23947h0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    C1811t f23949j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    B f23950k0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    T.c f23952m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    W2.h f23953n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f23954o0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Bundle f23958r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    SparseArray f23960s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Bundle f23961t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Boolean f23962u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Bundle f23964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    i f23965x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f23967z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f23956q = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f23963v = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    String f23966y = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Boolean f23914A = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    q f23925L = new r();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f23935V = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f23940a0 = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    Runnable f23943d0 = new a();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    AbstractC1803k.b f23948i0 = AbstractC1803k.b.RESUMED;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    androidx.lifecycle.z f23951l0 = new androidx.lifecycle.z();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final AtomicInteger f23955p0 = new AtomicInteger();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final ArrayList f23957q0 = new ArrayList();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final j f23959r0 = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.V1();
        }
    }

    class b extends j {
        b() {
            super(null);
        }

        @Override // androidx.fragment.app.i.j
        void a() {
            i.this.f23953n0.c();
            K.c(i.this);
            Bundle bundle = i.this.f23958r;
            i.this.f23953n0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.v(false);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ F f23971q;

        d(F f10) {
            this.f23971q = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23971q.k();
        }
    }

    class e extends p283u1.k {
        e() {
        }

        @Override // p283u1.k
        public View k(int i10) {
            View view = i.this.f23938Y;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + i.this + " does not have a view");
        }

        @Override // p283u1.k
        public boolean m() {
            return i.this.f23938Y != null;
        }
    }

    class f implements InterfaceC1807o {
        f() {
        }

        @Override // androidx.lifecycle.InterfaceC1807o
        public void j(androidx.lifecycle.r rVar, AbstractC1803k.a aVar) {
            View view;
            if (aVar != AbstractC1803k.a.ON_STOP || (view = i.this.f23938Y) == null) {
                return;
            }
            h.a(view);
        }
    }

    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f23975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f23976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23978d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23979e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f23980f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f23981g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ArrayList f23982h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ArrayList f23983i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f23984j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f23985k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f23986l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f23987m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f23988n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f23989o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f23990p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f23991q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        float f23992r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        View f23993s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f23994t;

        g() {
            Object obj = i.f23913s0;
            this.f23985k = obj;
            this.f23986l = null;
            this.f23987m = obj;
            this.f23988n = null;
            this.f23989o = obj;
            this.f23992r = 1.0f;
            this.f23993s = null;
        }
    }

    static class h {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$i, reason: collision with other inner class name */
    public static class C0332i extends RuntimeException {
        public C0332i(String str, Exception exc) {
            super(str, exc);
        }
    }

    private static abstract class j {
        private j() {
        }

        abstract void a();

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    public i() {
        l0();
    }

    private void E1(j jVar) {
        if (this.f23956q >= 0) {
            jVar.a();
        } else {
            this.f23957q0.add(jVar);
        }
    }

    private void K1() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f23938Y != null) {
            Bundle bundle = this.f23958r;
            L1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f23958r = null;
    }

    private int S() {
        AbstractC1803k.b bVar = this.f23948i0;
        return (bVar == AbstractC1803k.b.INITIALIZED || this.f23926M == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f23926M.S());
    }

    private i i0(boolean z10) {
        String str;
        if (z10) {
            p297v1.c.h(this);
        }
        i iVar = this.f23965x;
        if (iVar != null) {
            return iVar;
        }
        q qVar = this.f23923J;
        if (qVar == null || (str = this.f23966y) == null) {
            return null;
        }
        return qVar.d0(str);
    }

    private void l0() {
        this.f23949j0 = new C1811t(this);
        this.f23953n0 = W2.h.a(this);
        this.f23952m0 = null;
        if (this.f23957q0.contains(this.f23959r0)) {
            return;
        }
        E1(this.f23959r0);
    }

    public static i n0(Context context, String str, Bundle bundle) {
        try {
            i iVar = (i) m.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return iVar;
            }
            bundle.setClassLoader(iVar.getClass().getClassLoader());
            iVar.N1(bundle);
            return iVar;
        } catch (IllegalAccessException e10) {
            throw new C0332i("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new C0332i("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new C0332i("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new C0332i("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    public static /* synthetic */ void u(i iVar) {
        iVar.f23950k0.d(iVar.f23961t);
        iVar.f23961t = null;
    }

    private g z() {
        if (this.f23941b0 == null) {
            this.f23941b0 = new g();
        }
        return this.f23941b0;
    }

    i A(String str) {
        return str.equals(this.f23963v) ? this : this.f23925L.i0(str);
    }

    public void A0(Activity activity) {
        this.f23936W = true;
    }

    void A1() {
        this.f23925L.R0();
        this.f23925L.Y(true);
        this.f23956q = 5;
        this.f23936W = false;
        b1();
        if (!this.f23936W) {
            throw new H("Fragment " + this + " did not call through to super.onStart()");
        }
        C1811t c1811t = this.f23949j0;
        AbstractC1803k.a aVar = AbstractC1803k.a.ON_START;
        c1811t.i(aVar);
        if (this.f23938Y != null) {
            this.f23950k0.a(aVar);
        }
        this.f23925L.P();
    }

    public final androidx.fragment.app.j B() {
        n nVar = this.f23924K;
        if (nVar == null) {
            return null;
        }
        return (androidx.fragment.app.j) nVar.p();
    }

    public void B0(Context context) {
        this.f23936W = true;
        n nVar = this.f23924K;
        Activity activityP = nVar == null ? null : nVar.p();
        if (activityP != null) {
            this.f23936W = false;
            A0(activityP);
        }
    }

    void B1() {
        this.f23925L.R();
        if (this.f23938Y != null) {
            this.f23950k0.a(AbstractC1803k.a.ON_STOP);
        }
        this.f23949j0.i(AbstractC1803k.a.ON_STOP);
        this.f23956q = 4;
        this.f23936W = false;
        c1();
        if (this.f23936W) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onStop()");
    }

    public boolean C() {
        Boolean bool;
        g gVar = this.f23941b0;
        if (gVar == null || (bool = gVar.f23991q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void C0(i iVar) {
    }

    void C1() {
        Bundle bundle = this.f23958r;
        d1(this.f23938Y, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f23925L.S();
    }

    public boolean D() {
        Boolean bool;
        g gVar = this.f23941b0;
        if (gVar == null || (bool = gVar.f23990p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean D0(MenuItem menuItem) {
        return false;
    }

    public void D1() {
        z().f23994t = true;
    }

    View E() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        return gVar.f23975a;
    }

    public void E0(Bundle bundle) {
        this.f23936W = true;
        J1();
        if (this.f23925L.N0(1)) {
            return;
        }
        this.f23925L.z();
    }

    public final Bundle F() {
        return this.f23964w;
    }

    public Animation F0(int i10, boolean z10, int i11) {
        return null;
    }

    public final androidx.fragment.app.j F1() {
        androidx.fragment.app.j jVarB = B();
        if (jVarB != null) {
            return jVarB;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final q G() {
        if (this.f23924K != null) {
            return this.f23925L;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Animator G0(int i10, boolean z10, int i11) {
        return null;
    }

    public final Bundle G1() {
        Bundle bundleF = F();
        if (bundleF != null) {
            return bundleF;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public Context H() {
        n nVar = this.f23924K;
        if (nVar == null) {
            return null;
        }
        return nVar.q();
    }

    public void H0(Menu menu, MenuInflater menuInflater) {
    }

    public final Context H1() {
        Context contextH = H();
        if (contextH != null) {
            return contextH;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    int I() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f23977c;
    }

    public View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.f23954o0;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public final View I1() {
        View viewJ0 = j0();
        if (viewJ0 != null) {
            return viewJ0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public Object J() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        return gVar.f23984j;
    }

    public void J0() {
        this.f23936W = true;
    }

    void J1() {
        Bundle bundle;
        Bundle bundle2 = this.f23958r;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f23925L.d1(bundle);
        this.f23925L.z();
    }

    U0.x K() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        gVar.getClass();
        return null;
    }

    public void K0() {
    }

    int L() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f23978d;
    }

    public void L0() {
        this.f23936W = true;
    }

    final void L1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f23960s;
        if (sparseArray != null) {
            this.f23938Y.restoreHierarchyState(sparseArray);
            this.f23960s = null;
        }
        this.f23936W = false;
        e1(bundle);
        if (this.f23936W) {
            if (this.f23938Y != null) {
                this.f23950k0.a(AbstractC1803k.a.ON_CREATE);
            }
        } else {
            throw new H("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public Object M() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        return gVar.f23986l;
    }

    public void M0() {
        this.f23936W = true;
    }

    void M1(int i10, int i11, int i12, int i13) {
        if (this.f23941b0 == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        z().f23977c = i10;
        z().f23978d = i11;
        z().f23979e = i12;
        z().f23980f = i13;
    }

    U0.x N() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        gVar.getClass();
        return null;
    }

    public LayoutInflater N0(Bundle bundle) {
        return R(bundle);
    }

    public void N1(Bundle bundle) {
        if (this.f23923J != null && w0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f23964w = bundle;
    }

    View O() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        return gVar.f23993s;
    }

    public void O0(boolean z10) {
    }

    void O1(View view) {
        z().f23993s = view;
    }

    public final Object P() {
        n nVar = this.f23924K;
        if (nVar == null) {
            return null;
        }
        return nVar.v();
    }

    public void P0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f23936W = true;
    }

    public void P1(boolean z10) {
        if (this.f23934U != z10) {
            this.f23934U = z10;
            if (!o0() || q0()) {
                return;
            }
            this.f23924K.A();
        }
    }

    public final int Q() {
        return this.f23927N;
    }

    public void Q0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f23936W = true;
        n nVar = this.f23924K;
        Activity activityP = nVar == null ? null : nVar.p();
        if (activityP != null) {
            this.f23936W = false;
            P0(activityP, attributeSet, bundle);
        }
    }

    void Q1(int i10) {
        if (this.f23941b0 == null && i10 == 0) {
            return;
        }
        z();
        this.f23941b0.f23981g = i10;
    }

    public LayoutInflater R(Bundle bundle) {
        n nVar = this.f23924K;
        if (nVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterW = nVar.w();
        AbstractC1773u.a(layoutInflaterW, this.f23925L.v0());
        return layoutInflaterW;
    }

    public void R0(boolean z10) {
    }

    void R1(boolean z10) {
        if (this.f23941b0 == null) {
            return;
        }
        z().f23976b = z10;
    }

    public boolean S0(MenuItem menuItem) {
        return false;
    }

    void S1(float f10) {
        z().f23992r = f10;
    }

    int T() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f23981g;
    }

    public void T0(Menu menu) {
    }

    void T1(ArrayList arrayList, ArrayList arrayList2) {
        z();
        g gVar = this.f23941b0;
        gVar.f23982h = arrayList;
        gVar.f23983i = arrayList2;
    }

    public final i U() {
        return this.f23926M;
    }

    public void U0() {
        this.f23936W = true;
    }

    public void U1(Intent intent, int i10, Bundle bundle) {
        if (this.f23924K != null) {
            V().P0(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final q V() {
        q qVar = this.f23923J;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void V0(boolean z10) {
    }

    public void V1() {
        if (this.f23941b0 == null || !z().f23994t) {
            return;
        }
        if (this.f23924K == null) {
            z().f23994t = false;
        } else if (Looper.myLooper() != this.f23924K.r().getLooper()) {
            this.f23924K.r().postAtFrontOfQueue(new c());
        } else {
            v(true);
        }
    }

    boolean W() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return false;
        }
        return gVar.f23976b;
    }

    public void W0(Menu menu) {
    }

    int X() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f23979e;
    }

    public void X0(boolean z10) {
    }

    int Y() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f23980f;
    }

    public void Y0(int i10, String[] strArr, int[] iArr) {
    }

    float Z() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return 1.0f;
        }
        return gVar.f23992r;
    }

    public void Z0() {
        this.f23936W = true;
    }

    public Object a0() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f23987m;
        return obj == f23913s0 ? M() : obj;
    }

    public void a1(Bundle bundle) {
    }

    public final Resources b0() {
        return H1().getResources();
    }

    public void b1() {
        this.f23936W = true;
    }

    public Object c0() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f23985k;
        return obj == f23913s0 ? J() : obj;
    }

    public void c1() {
        this.f23936W = true;
    }

    public Object d0() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        return gVar.f23988n;
    }

    public void d1(View view, Bundle bundle) {
    }

    public Object e0() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f23989o;
        return obj == f23913s0 ? d0() : obj;
    }

    public void e1(Bundle bundle) {
        this.f23936W = true;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    ArrayList f0() {
        ArrayList arrayList;
        g gVar = this.f23941b0;
        return (gVar == null || (arrayList = gVar.f23982h) == null) ? new ArrayList() : arrayList;
    }

    void f1(Bundle bundle) {
        this.f23925L.R0();
        this.f23956q = 3;
        this.f23936W = false;
        y0(bundle);
        if (this.f23936W) {
            K1();
            this.f23925L.v();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    @Override // androidx.lifecycle.V
    public U g() {
        if (this.f23923J == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (S() != AbstractC1803k.b.INITIALIZED.ordinal()) {
            return this.f23923J.C0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    ArrayList g0() {
        ArrayList arrayList;
        g gVar = this.f23941b0;
        return (gVar == null || (arrayList = gVar.f23983i) == null) ? new ArrayList() : arrayList;
    }

    void g1() {
        Iterator it = this.f23957q0.iterator();
        while (it.hasNext()) {
            ((j) it.next()).a();
        }
        this.f23957q0.clear();
        this.f23925L.k(this.f23924K, w(), this);
        this.f23956q = 0;
        this.f23936W = false;
        B0(this.f23924K.q());
        if (this.f23936W) {
            this.f23923J.F(this);
            this.f23925L.w();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public final String h0(int i10) {
        return b0().getString(i10);
    }

    void h1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    boolean i1(MenuItem menuItem) {
        if (this.f23930Q) {
            return false;
        }
        if (D0(menuItem)) {
            return true;
        }
        return this.f23925L.y(menuItem);
    }

    @Override // W2.i
    public final W2.f j() {
        return this.f23953n0.b();
    }

    public View j0() {
        return this.f23938Y;
    }

    void j1(Bundle bundle) {
        this.f23925L.R0();
        this.f23956q = 1;
        this.f23936W = false;
        this.f23949j0.a(new f());
        E0(bundle);
        this.f23946g0 = true;
        if (this.f23936W) {
            this.f23949j0.i(AbstractC1803k.a.ON_CREATE);
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onCreate()");
    }

    public AbstractC1815x k0() {
        return this.f23951l0;
    }

    boolean k1(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.f23930Q) {
            return false;
        }
        if (this.f23934U && this.f23935V) {
            H0(menu, menuInflater);
            z10 = true;
        }
        return this.f23925L.A(menu, menuInflater) | z10;
    }

    void l1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23925L.R0();
        this.f23921H = true;
        this.f23950k0 = new B(this, g(), new Runnable() { // from class: u1.f
            @Override // java.lang.Runnable
            public final void run() {
                i.u(this.f43414q);
            }
        });
        View viewI0 = I0(layoutInflater, viewGroup, bundle);
        this.f23938Y = viewI0;
        if (viewI0 == null) {
            if (this.f23950k0.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f23950k0 = null;
            return;
        }
        this.f23950k0.b();
        if (q.H0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f23938Y + " for Fragment " + this);
        }
        W.b(this.f23938Y, this.f23950k0);
        X.b(this.f23938Y, this.f23950k0);
        W2.m.b(this.f23938Y, this.f23950k0);
        this.f23951l0.i(this.f23950k0);
    }

    void m0() {
        l0();
        this.f23947h0 = this.f23963v;
        this.f23963v = UUID.randomUUID().toString();
        this.f23915B = false;
        this.f23916C = false;
        this.f23918E = false;
        this.f23919F = false;
        this.f23920G = false;
        this.f23922I = 0;
        this.f23923J = null;
        this.f23925L = new r();
        this.f23924K = null;
        this.f23927N = 0;
        this.f23928O = 0;
        this.f23929P = null;
        this.f23930Q = false;
        this.f23931R = false;
    }

    void m1() {
        this.f23925L.B();
        this.f23949j0.i(AbstractC1803k.a.ON_DESTROY);
        this.f23956q = 0;
        this.f23936W = false;
        this.f23946g0 = false;
        J0();
        if (this.f23936W) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void n1() {
        this.f23925L.C();
        if (this.f23938Y != null && this.f23950k0.y().b().f(AbstractC1803k.b.CREATED)) {
            this.f23950k0.a(AbstractC1803k.a.ON_DESTROY);
        }
        this.f23956q = 1;
        this.f23936W = false;
        L0();
        if (this.f23936W) {
            androidx.loader.app.a.b(this).c();
            this.f23921H = false;
        } else {
            throw new H("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public final boolean o0() {
        return this.f23924K != null && this.f23915B;
    }

    void o1() {
        this.f23956q = -1;
        this.f23936W = false;
        M0();
        this.f23945f0 = null;
        if (this.f23936W) {
            if (this.f23925L.G0()) {
                return;
            }
            this.f23925L.B();
            this.f23925L = new r();
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDetach()");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f23936W = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        F1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f23936W = true;
    }

    public final boolean p0() {
        return this.f23931R;
    }

    LayoutInflater p1(Bundle bundle) {
        LayoutInflater layoutInflaterN0 = N0(bundle);
        this.f23945f0 = layoutInflaterN0;
        return layoutInflaterN0;
    }

    public final boolean q0() {
        if (this.f23930Q) {
            return true;
        }
        q qVar = this.f23923J;
        return qVar != null && qVar.K0(this.f23926M);
    }

    void q1() {
        onLowMemory();
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public T.c r() {
        Application application;
        if (this.f23923J == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f23952m0 == null) {
            Context applicationContext = H1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && q.H0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + H1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f23952m0 = new O(application, this, F());
        }
        return this.f23952m0;
    }

    final boolean r0() {
        return this.f23922I > 0;
    }

    void r1(boolean z10) {
        R0(z10);
    }

    @Override // androidx.lifecycle.InterfaceC1801i
    public B1.a s() {
        Application application;
        Context applicationContext = H1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && q.H0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + H1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        B1.b bVar = new B1.b();
        if (application != null) {
            bVar.c(T.a.f24219h, application);
        }
        bVar.c(K.f24197a, this);
        bVar.c(K.f24198b, this);
        if (F() != null) {
            bVar.c(K.f24199c, F());
        }
        return bVar;
    }

    public final boolean s0() {
        if (!this.f23935V) {
            return false;
        }
        q qVar = this.f23923J;
        return qVar == null || qVar.L0(this.f23926M);
    }

    boolean s1(MenuItem menuItem) {
        if (this.f23930Q) {
            return false;
        }
        if (this.f23934U && this.f23935V && S0(menuItem)) {
            return true;
        }
        return this.f23925L.H(menuItem);
    }

    public void startActivityForResult(Intent intent, int i10) {
        U1(intent, i10, null);
    }

    boolean t0() {
        g gVar = this.f23941b0;
        if (gVar == null) {
            return false;
        }
        return gVar.f23994t;
    }

    void t1(Menu menu) {
        if (this.f23930Q) {
            return;
        }
        if (this.f23934U && this.f23935V) {
            T0(menu);
        }
        this.f23925L.I(menu);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.f23963v);
        if (this.f23927N != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f23927N));
        }
        if (this.f23929P != null) {
            sb2.append(" tag=");
            sb2.append(this.f23929P);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public final boolean u0() {
        return this.f23916C;
    }

    void u1() {
        this.f23925L.K();
        if (this.f23938Y != null) {
            this.f23950k0.a(AbstractC1803k.a.ON_PAUSE);
        }
        this.f23949j0.i(AbstractC1803k.a.ON_PAUSE);
        this.f23956q = 6;
        this.f23936W = false;
        U0();
        if (this.f23936W) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onPause()");
    }

    void v(boolean z10) {
        ViewGroup viewGroup;
        q qVar;
        g gVar = this.f23941b0;
        if (gVar != null) {
            gVar.f23994t = false;
        }
        if (this.f23938Y == null || (viewGroup = this.f23937X) == null || (qVar = this.f23923J) == null) {
            return;
        }
        F fR = F.r(viewGroup, qVar);
        fR.t();
        if (z10) {
            this.f23924K.r().post(new d(fR));
        } else {
            fR.k();
        }
        Handler handler = this.f23942c0;
        if (handler != null) {
            handler.removeCallbacks(this.f23943d0);
            this.f23942c0 = null;
        }
    }

    public final boolean v0() {
        return this.f23956q >= 7;
    }

    void v1(boolean z10) {
        V0(z10);
    }

    p283u1.k w() {
        return new e();
    }

    public final boolean w0() {
        q qVar = this.f23923J;
        if (qVar == null) {
            return false;
        }
        return qVar.O0();
    }

    boolean w1(Menu menu) {
        boolean z10 = false;
        if (this.f23930Q) {
            return false;
        }
        if (this.f23934U && this.f23935V) {
            W0(menu);
            z10 = true;
        }
        return this.f23925L.M(menu) | z10;
    }

    public void x(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f23927N));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f23928O));
        printWriter.print(" mTag=");
        printWriter.println(this.f23929P);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f23956q);
        printWriter.print(" mWho=");
        printWriter.print(this.f23963v);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f23922I);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f23915B);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f23916C);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f23918E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f23919F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f23930Q);
        printWriter.print(" mDetached=");
        printWriter.print(this.f23931R);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f23935V);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f23934U);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f23932S);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f23940a0);
        if (this.f23923J != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f23923J);
        }
        if (this.f23924K != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f23924K);
        }
        if (this.f23926M != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f23926M);
        }
        if (this.f23964w != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f23964w);
        }
        if (this.f23958r != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f23958r);
        }
        if (this.f23960s != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f23960s);
        }
        if (this.f23961t != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f23961t);
        }
        i iVarI0 = i0(false);
        if (iVarI0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(iVarI0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f23967z);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(W());
        if (I() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(I());
        }
        if (L() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(L());
        }
        if (X() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(X());
        }
        if (Y() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(Y());
        }
        if (this.f23937X != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f23937X);
        }
        if (this.f23938Y != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f23938Y);
        }
        if (E() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(E());
        }
        if (H() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f23925L + ":");
        this.f23925L.U(str + "  ", fileDescriptor, printWriter, strArr);
    }

    void x0() {
        this.f23925L.R0();
    }

    void x1() {
        boolean zM0 = this.f23923J.M0(this);
        Boolean bool = this.f23914A;
        if (bool == null || bool.booleanValue() != zM0) {
            this.f23914A = Boolean.valueOf(zM0);
            X0(zM0);
            this.f23925L.N();
        }
    }

    @Override // androidx.lifecycle.r
    public AbstractC1803k y() {
        return this.f23949j0;
    }

    public void y0(Bundle bundle) {
        this.f23936W = true;
    }

    void y1() {
        this.f23925L.R0();
        this.f23925L.Y(true);
        this.f23956q = 7;
        this.f23936W = false;
        Z0();
        if (!this.f23936W) {
            throw new H("Fragment " + this + " did not call through to super.onResume()");
        }
        C1811t c1811t = this.f23949j0;
        AbstractC1803k.a aVar = AbstractC1803k.a.ON_RESUME;
        c1811t.i(aVar);
        if (this.f23938Y != null) {
            this.f23950k0.a(aVar);
        }
        this.f23925L.O();
    }

    public void z0(int i10, int i11, Intent intent) {
        if (q.H0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    void z1(Bundle bundle) {
        a1(bundle);
    }
}
