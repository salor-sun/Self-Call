package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AbstractC1735a0;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.V;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f24113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f24114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f24115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24116d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24117e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f24118q;

        a(View view) {
            this.f24118q = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f24118q.removeOnAttachStateChangeListener(this);
            AbstractC1735a0.j0(this.f24118q);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24120a;

        static {
            int[] iArr = new int[AbstractC1803k.b.values().length];
            f24120a = iArr;
            try {
                iArr[AbstractC1803k.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24120a[AbstractC1803k.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24120a[AbstractC1803k.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24120a[AbstractC1803k.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    v(p pVar, w wVar, i iVar) {
        this.f24113a = pVar;
        this.f24114b = wVar;
        this.f24115c = iVar;
    }

    private boolean l(View view) {
        if (view == this.f24115c.f23938Y) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f24115c.f23938Y) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f24115c);
        }
        Bundle bundle = this.f24115c.f23958r;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f24115c.f1(bundle2);
        this.f24113a.a(this.f24115c, bundle2, false);
    }

    void b() {
        i iVarK0 = q.k0(this.f24115c.f23937X);
        i iVarU = this.f24115c.U();
        if (iVarK0 != null && !iVarK0.equals(iVarU)) {
            i iVar = this.f24115c;
            p297v1.c.j(iVar, iVarK0, iVar.f23928O);
        }
        int iJ = this.f24114b.j(this.f24115c);
        i iVar2 = this.f24115c;
        iVar2.f23937X.addView(iVar2.f23938Y, iJ);
    }

    void c() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f24115c);
        }
        i iVar = this.f24115c;
        i iVar2 = iVar.f23965x;
        v vVarN = null;
        if (iVar2 != null) {
            v vVarN2 = this.f24114b.n(iVar2.f23963v);
            if (vVarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f24115c + " declared target fragment " + this.f24115c.f23965x + " that does not belong to this FragmentManager!");
            }
            i iVar3 = this.f24115c;
            iVar3.f23966y = iVar3.f23965x.f23963v;
            iVar3.f23965x = null;
            vVarN = vVarN2;
        } else {
            String str = iVar.f23966y;
            if (str != null && (vVarN = this.f24114b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f24115c + " declared target fragment " + this.f24115c.f23966y + " that does not belong to this FragmentManager!");
            }
        }
        if (vVarN != null) {
            vVarN.m();
        }
        i iVar4 = this.f24115c;
        iVar4.f23924K = iVar4.f23923J.u0();
        i iVar5 = this.f24115c;
        iVar5.f23926M = iVar5.f23923J.x0();
        this.f24113a.g(this.f24115c, false);
        this.f24115c.g1();
        this.f24113a.b(this.f24115c, false);
    }

    int d() {
        i iVar = this.f24115c;
        if (iVar.f23923J == null) {
            return iVar.f23956q;
        }
        int iMin = this.f24117e;
        int i10 = b.f24120a[iVar.f23948i0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        i iVar2 = this.f24115c;
        if (iVar2.f23918E) {
            if (iVar2.f23919F) {
                iMin = Math.max(this.f24117e, 2);
                View view = this.f24115c.f23938Y;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f24117e < 4 ? Math.min(iMin, iVar2.f23956q) : Math.min(iMin, 1);
            }
        }
        if (!this.f24115c.f23915B) {
            iMin = Math.min(iMin, 1);
        }
        i iVar3 = this.f24115c;
        ViewGroup viewGroup = iVar3.f23937X;
        F.c.a aVarP = viewGroup != null ? F.r(viewGroup, iVar3.V()).p(this) : null;
        if (aVarP == F.c.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarP == F.c.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            i iVar4 = this.f24115c;
            if (iVar4.f23916C) {
                iMin = iVar4.r0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        i iVar5 = this.f24115c;
        if (iVar5.f23939Z && iVar5.f23956q < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (q.H0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f24115c);
        }
        return iMin;
    }

    void e() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f24115c);
        }
        Bundle bundle = this.f24115c.f23958r;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        i iVar = this.f24115c;
        if (iVar.f23946g0) {
            iVar.f23956q = 1;
            iVar.J1();
        } else {
            this.f24113a.h(iVar, bundle2, false);
            this.f24115c.j1(bundle2);
            this.f24113a.c(this.f24115c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f24115c.f23918E) {
            return;
        }
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f24115c);
        }
        Bundle bundle = this.f24115c.f23958r;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterP1 = this.f24115c.p1(bundle2);
        i iVar = this.f24115c;
        ViewGroup viewGroup2 = iVar.f23937X;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = iVar.f23928O;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f24115c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) iVar.f23923J.q0().k(this.f24115c.f23928O);
                if (viewGroup == null) {
                    i iVar2 = this.f24115c;
                    if (!iVar2.f23920G) {
                        try {
                            resourceName = iVar2.b0().getResourceName(this.f24115c.f23928O);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f24115c.f23928O) + " (" + resourceName + ") for fragment " + this.f24115c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    p297v1.c.i(this.f24115c, viewGroup);
                }
            }
        }
        i iVar3 = this.f24115c;
        iVar3.f23937X = viewGroup;
        iVar3.l1(layoutInflaterP1, viewGroup, bundle2);
        if (this.f24115c.f23938Y != null) {
            if (q.H0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f24115c);
            }
            this.f24115c.f23938Y.setSaveFromParentEnabled(false);
            i iVar4 = this.f24115c;
            iVar4.f23938Y.setTag(p269t1.b.f43184a, iVar4);
            if (viewGroup != null) {
                b();
            }
            i iVar5 = this.f24115c;
            if (iVar5.f23930Q) {
                iVar5.f23938Y.setVisibility(8);
            }
            if (AbstractC1735a0.Q(this.f24115c.f23938Y)) {
                AbstractC1735a0.j0(this.f24115c.f23938Y);
            } else {
                View view = this.f24115c.f23938Y;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f24115c.C1();
            p pVar = this.f24113a;
            i iVar6 = this.f24115c;
            pVar.m(iVar6, iVar6.f23938Y, bundle2, false);
            int visibility = this.f24115c.f23938Y.getVisibility();
            this.f24115c.S1(this.f24115c.f23938Y.getAlpha());
            i iVar7 = this.f24115c;
            if (iVar7.f23937X != null && visibility == 0) {
                View viewFindFocus = iVar7.f23938Y.findFocus();
                if (viewFindFocus != null) {
                    this.f24115c.O1(viewFindFocus);
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f24115c);
                    }
                }
                this.f24115c.f23938Y.setAlpha(0.0f);
            }
        }
        this.f24115c.f23956q = 2;
    }

    void g() {
        i iVarF;
        if (q.H0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f24115c);
        }
        i iVar = this.f24115c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = iVar.f23916C && !iVar.r0();
        if (z10) {
            i iVar2 = this.f24115c;
            if (!iVar2.f23917D) {
                this.f24114b.B(iVar2.f23963v, null);
            }
        }
        if (!z10 && !this.f24114b.p().q(this.f24115c)) {
            String str = this.f24115c.f23966y;
            if (str != null && (iVarF = this.f24114b.f(str)) != null && iVarF.f23932S) {
                this.f24115c.f23965x = iVarF;
            }
            this.f24115c.f23956q = 0;
            return;
        }
        n nVar = this.f24115c.f23924K;
        if (nVar instanceof V) {
            zIsChangingConfigurations = this.f24114b.p().n();
        } else if (nVar.q() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) nVar.q()).isChangingConfigurations();
        }
        if ((z10 && !this.f24115c.f23917D) || zIsChangingConfigurations) {
            this.f24114b.p().f(this.f24115c);
        }
        this.f24115c.m1();
        this.f24113a.d(this.f24115c, false);
        for (v vVar : this.f24114b.k()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (this.f24115c.f23963v.equals(iVarK.f23966y)) {
                    iVarK.f23965x = this.f24115c;
                    iVarK.f23966y = null;
                }
            }
        }
        i iVar3 = this.f24115c;
        String str2 = iVar3.f23966y;
        if (str2 != null) {
            iVar3.f23965x = this.f24114b.f(str2);
        }
        this.f24114b.s(this);
    }

    void h() {
        View view;
        if (q.H0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f24115c);
        }
        i iVar = this.f24115c;
        ViewGroup viewGroup = iVar.f23937X;
        if (viewGroup != null && (view = iVar.f23938Y) != null) {
            viewGroup.removeView(view);
        }
        this.f24115c.n1();
        this.f24113a.n(this.f24115c, false);
        i iVar2 = this.f24115c;
        iVar2.f23937X = null;
        iVar2.f23938Y = null;
        iVar2.f23950k0 = null;
        iVar2.f23951l0.i(null);
        this.f24115c.f23919F = false;
    }

    void i() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f24115c);
        }
        this.f24115c.o1();
        this.f24113a.e(this.f24115c, false);
        i iVar = this.f24115c;
        iVar.f23956q = -1;
        iVar.f23924K = null;
        iVar.f23926M = null;
        iVar.f23923J = null;
        if ((!iVar.f23916C || iVar.r0()) && !this.f24114b.p().q(this.f24115c)) {
            return;
        }
        if (q.H0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f24115c);
        }
        this.f24115c.m0();
    }

    void j() {
        i iVar = this.f24115c;
        if (iVar.f23918E && iVar.f23919F && !iVar.f23921H) {
            if (q.H0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f24115c);
            }
            Bundle bundle = this.f24115c.f23958r;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            i iVar2 = this.f24115c;
            iVar2.l1(iVar2.p1(bundle2), null, bundle2);
            View view = this.f24115c.f23938Y;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                i iVar3 = this.f24115c;
                iVar3.f23938Y.setTag(p269t1.b.f43184a, iVar3);
                i iVar4 = this.f24115c;
                if (iVar4.f23930Q) {
                    iVar4.f23938Y.setVisibility(8);
                }
                this.f24115c.C1();
                p pVar = this.f24113a;
                i iVar5 = this.f24115c;
                pVar.m(iVar5, iVar5.f23938Y, bundle2, false);
                this.f24115c.f23956q = 2;
            }
        }
    }

    i k() {
        return this.f24115c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f24116d) {
            if (q.H0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f24116d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                i iVar = this.f24115c;
                int i10 = iVar.f23956q;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && iVar.f23916C && !iVar.r0() && !this.f24115c.f23917D) {
                        if (q.H0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f24115c);
                        }
                        this.f24114b.p().f(this.f24115c);
                        this.f24114b.s(this);
                        if (q.H0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f24115c);
                        }
                        this.f24115c.m0();
                    }
                    i iVar2 = this.f24115c;
                    if (iVar2.f23944e0) {
                        if (iVar2.f23938Y != null && (viewGroup = iVar2.f23937X) != null) {
                            F fR = F.r(viewGroup, iVar2.V());
                            if (this.f24115c.f23930Q) {
                                fR.g(this);
                            } else {
                                fR.i(this);
                            }
                        }
                        i iVar3 = this.f24115c;
                        q qVar = iVar3.f23923J;
                        if (qVar != null) {
                            qVar.F0(iVar3);
                        }
                        i iVar4 = this.f24115c;
                        iVar4.f23944e0 = false;
                        iVar4.O0(iVar4.f23930Q);
                        this.f24115c.f23925L.G();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            i();
                            break;
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            if (iVar.f23917D && this.f24114b.q(iVar.f23963v) == null) {
                                this.f24114b.B(this.f24115c.f23963v, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f24115c.f23956q = 1;
                            break;
                        case 2:
                            iVar.f23919F = false;
                            iVar.f23956q = 2;
                            break;
                        case 3:
                            if (q.H0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f24115c);
                            }
                            i iVar5 = this.f24115c;
                            if (iVar5.f23917D) {
                                this.f24114b.B(iVar5.f23963v, q());
                            } else if (iVar5.f23938Y != null && iVar5.f23960s == null) {
                                r();
                            }
                            i iVar6 = this.f24115c;
                            if (iVar6.f23938Y != null && (viewGroup2 = iVar6.f23937X) != null) {
                                F.r(viewGroup2, iVar6.V()).h(this);
                            }
                            this.f24115c.f23956q = 3;
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            u();
                            break;
                        case 5:
                            iVar.f23956q = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                            if (iVar.f23938Y != null && (viewGroup3 = iVar.f23937X) != null) {
                                F.r(viewGroup3, iVar.V()).f(F.c.b.g(this.f24115c.f23938Y.getVisibility()), this);
                            }
                            this.f24115c.f23956q = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            iVar.f23956q = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f24116d = false;
        }
    }

    void n() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f24115c);
        }
        this.f24115c.u1();
        this.f24113a.f(this.f24115c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f24115c.f23958r;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f24115c.f23958r.getBundle("savedInstanceState") == null) {
            this.f24115c.f23958r.putBundle("savedInstanceState", new Bundle());
        }
        i iVar = this.f24115c;
        iVar.f23960s = iVar.f23958r.getSparseParcelableArray("viewState");
        i iVar2 = this.f24115c;
        iVar2.f23961t = iVar2.f23958r.getBundle("viewRegistryState");
        u uVar = (u) this.f24115c.f23958r.getParcelable("state");
        if (uVar != null) {
            i iVar3 = this.f24115c;
            iVar3.f23966y = uVar.f24100B;
            iVar3.f23967z = uVar.f24101C;
            Boolean bool = iVar3.f23962u;
            if (bool != null) {
                iVar3.f23940a0 = bool.booleanValue();
                this.f24115c.f23962u = null;
            } else {
                iVar3.f23940a0 = uVar.f24102D;
            }
        }
        i iVar4 = this.f24115c;
        if (iVar4.f23940a0) {
            return;
        }
        iVar4.f23939Z = true;
    }

    void p() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f24115c);
        }
        View viewO = this.f24115c.O();
        if (viewO != null && l(viewO)) {
            boolean zRequestFocus = viewO.requestFocus();
            if (q.H0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(viewO);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f24115c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f24115c.f23938Y.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f24115c.O1(null);
        this.f24115c.y1();
        this.f24113a.i(this.f24115c, false);
        this.f24114b.B(this.f24115c.f23963v, null);
        i iVar = this.f24115c;
        iVar.f23958r = null;
        iVar.f23960s = null;
        iVar.f23961t = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        i iVar = this.f24115c;
        if (iVar.f23956q == -1 && (bundle = iVar.f23958r) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new u(this.f24115c));
        if (this.f24115c.f23956q > -1) {
            Bundle bundle3 = new Bundle();
            this.f24115c.z1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f24113a.j(this.f24115c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f24115c.f23953n0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleF1 = this.f24115c.f23925L.f1();
            if (!bundleF1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleF1);
            }
            if (this.f24115c.f23938Y != null) {
                r();
            }
            SparseArray<? extends Parcelable> sparseArray = this.f24115c.f23960s;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f24115c.f23961t;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f24115c.f23964w;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f24115c.f23938Y == null) {
            return;
        }
        if (q.H0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f24115c + " with view " + this.f24115c.f23938Y);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f24115c.f23938Y.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f24115c.f23960s = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f24115c.f23950k0.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f24115c.f23961t = bundle;
    }

    void s(int i10) {
        this.f24117e = i10;
    }

    void t() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f24115c);
        }
        this.f24115c.A1();
        this.f24113a.k(this.f24115c, false);
    }

    void u() {
        if (q.H0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f24115c);
        }
        this.f24115c.B1();
        this.f24113a.l(this.f24115c, false);
    }

    v(p pVar, w wVar, ClassLoader classLoader, m mVar, Bundle bundle) {
        this.f24113a = pVar;
        this.f24114b = wVar;
        i iVarA = ((u) bundle.getParcelable("state")).a(mVar, classLoader);
        this.f24115c = iVarA;
        iVarA.f23958r = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        iVarA.N1(bundle2);
        if (q.H0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + iVarA);
        }
    }

    v(p pVar, w wVar, i iVar, Bundle bundle) {
        this.f24113a = pVar;
        this.f24114b = wVar;
        this.f24115c = iVar;
        iVar.f23960s = null;
        iVar.f23961t = null;
        iVar.f23922I = 0;
        iVar.f23919F = false;
        iVar.f23915B = false;
        i iVar2 = iVar.f23965x;
        iVar.f23966y = iVar2 != null ? iVar2.f23963v : null;
        iVar.f23965x = null;
        iVar.f23958r = bundle;
        iVar.f23964w = bundle.getBundle("arguments");
    }
}
