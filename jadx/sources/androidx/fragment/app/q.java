package androidx.fragment.app;

import U0.k;
import U0.u;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.InterfaceC1777w;
import androidx.fragment.app.q;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static boolean f24022S = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p071f.c f24026D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p071f.c f24027E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p071f.c f24028F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f24030H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f24031I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f24032J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f24033K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f24034L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private ArrayList f24035M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ArrayList f24036N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ArrayList f24037O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private t f24038P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p297v1.c.C0604c f24039Q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24042b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f24044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f24045e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p028c.w f24047g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f24053m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.fragment.app.n f24062v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private p283u1.k f24063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.fragment.app.i f24064x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.fragment.app.i f24065y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f24041a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f24043c = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f24046f = new o(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p028c.v f24048h = new b(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f24049i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f24050j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f24051k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f24052l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p f24054n = new p(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f24055o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p073f1.a f24056p = new p073f1.a() { // from class: u1.l
        @Override // p073f1.a
        public final void accept(Object obj) {
            q.e(this.f43419a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p073f1.a f24057q = new p073f1.a() { // from class: u1.m
        @Override // p073f1.a
        public final void accept(Object obj) {
            q.a(this.f43420a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p073f1.a f24058r = new p073f1.a() { // from class: u1.n
        @Override // p073f1.a
        public final void accept(Object obj) {
            q.d(this.f43421a, (k) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p073f1.a f24059s = new p073f1.a() { // from class: u1.o
        @Override // p073f1.a
        public final void accept(Object obj) {
            q.c(this.f43422a, (u) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.core.view.A f24060t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f24061u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.fragment.app.m f24066z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private androidx.fragment.app.m f24023A = new d();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private G f24024B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private G f24025C = new e();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    ArrayDeque f24029G = new ArrayDeque();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Runnable f24040R = new f();

    class a implements p071f.b {
        a() {
        }

        @Override // p071f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            l lVar = (l) q.this.f24029G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVar.f24077q;
            int i11 = lVar.f24078r;
            androidx.fragment.app.i iVarI = q.this.f24043c.i(str);
            if (iVarI != null) {
                iVarI.Y0(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    class b extends p028c.v {
        b(boolean z10) {
            super(z10);
        }

        @Override // p028c.v
        public void d() {
            q.this.D0();
        }
    }

    class c implements androidx.core.view.A {
        c() {
        }

        @Override // androidx.core.view.A
        public void a(Menu menu) {
            q.this.I(menu);
        }

        @Override // androidx.core.view.A
        public void b(Menu menu) {
            q.this.M(menu);
        }

        @Override // androidx.core.view.A
        public boolean c(MenuItem menuItem) {
            return q.this.H(menuItem);
        }

        @Override // androidx.core.view.A
        public void d(Menu menu, MenuInflater menuInflater) {
            q.this.A(menu, menuInflater);
        }
    }

    class d extends androidx.fragment.app.m {
        d() {
        }

        @Override // androidx.fragment.app.m
        public androidx.fragment.app.i a(ClassLoader classLoader, String str) {
            return q.this.u0().f(q.this.u0().q(), str, null);
        }
    }

    class e implements G {
        e() {
        }

        @Override // androidx.fragment.app.G
        public F a(ViewGroup viewGroup) {
            return new C1790f(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.Y(true);
        }
    }

    class g implements p283u1.q {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.i f24073q;

        g(androidx.fragment.app.i iVar) {
            this.f24073q = iVar;
        }

        @Override // p283u1.q
        public void b(q qVar, androidx.fragment.app.i iVar) {
            this.f24073q.C0(iVar);
        }
    }

    class h implements p071f.b {
        h() {
        }

        @Override // p071f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p071f.a aVar) {
            l lVar = (l) q.this.f24029G.pollLast();
            if (lVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVar.f24077q;
            int i10 = lVar.f24078r;
            androidx.fragment.app.i iVarI = q.this.f24043c.i(str);
            if (iVarI != null) {
                iVarI.z0(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    class i implements p071f.b {
        i() {
        }

        @Override // p071f.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p071f.a aVar) {
            l lVar = (l) q.this.f24029G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVar.f24077q;
            int i10 = lVar.f24078r;
            androidx.fragment.app.i iVarI = q.this.f24043c.i(str);
            if (iVarI != null) {
                iVarI.z0(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    static class j extends p085g.a {
        j() {
        }

        @Override // p085g.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, p071f.g gVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = gVar.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar = new f.g.a(gVar.d()).b(null).c(gVar.c(), gVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
            if (q.H0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p085g.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p071f.a c(int i10, Intent intent) {
            return new p071f.a(i10, intent);
        }
    }

    public static abstract class k {
        @Deprecated
        public void onFragmentActivityCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public abstract void onFragmentAttached(q qVar, androidx.fragment.app.i iVar, Context context);

        public void onFragmentCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentDestroyed(q qVar, androidx.fragment.app.i iVar) {
        }

        public abstract void onFragmentDetached(q qVar, androidx.fragment.app.i iVar);

        public void onFragmentPaused(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentPreAttached(q qVar, androidx.fragment.app.i iVar, Context context) {
        }

        public void onFragmentPreCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentResumed(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentSaveInstanceState(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentStarted(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentStopped(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentViewCreated(q qVar, androidx.fragment.app.i iVar, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(q qVar, androidx.fragment.app.i iVar) {
        }
    }

    interface m {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    private class n implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f24079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f24080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f24081c;

        n(String str, int i10, int i11) {
            this.f24079a = str;
            this.f24080b = i10;
            this.f24081c = i11;
        }

        @Override // androidx.fragment.app.q.m
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            androidx.fragment.app.i iVar = q.this.f24065y;
            if (iVar == null || this.f24080b >= 0 || this.f24079a != null || !iVar.G().V0()) {
                return q.this.Y0(arrayList, arrayList2, this.f24079a, this.f24080b, this.f24081c);
            }
            return false;
        }
    }

    static androidx.fragment.app.i B0(View view) {
        Object tag = view.getTag(p269t1.b.f43184a);
        if (tag instanceof androidx.fragment.app.i) {
            return (androidx.fragment.app.i) tag;
        }
        return null;
    }

    public static boolean H0(int i10) {
        return f24022S || Log.isLoggable("FragmentManager", i10);
    }

    private boolean I0(androidx.fragment.app.i iVar) {
        return (iVar.f23934U && iVar.f23935V) || iVar.f23925L.n();
    }

    private void J(androidx.fragment.app.i iVar) {
        if (iVar == null || !iVar.equals(d0(iVar.f23963v))) {
            return;
        }
        iVar.x1();
    }

    private boolean J0() {
        androidx.fragment.app.i iVar = this.f24064x;
        if (iVar == null) {
            return true;
        }
        return iVar.o0() && this.f24064x.V().J0();
    }

    private void Q(int i10) {
        try {
            this.f24042b = true;
            this.f24043c.d(i10);
            Q0(i10, false);
            Iterator it = r().iterator();
            while (it.hasNext()) {
                ((F) it.next()).n();
            }
            this.f24042b = false;
            Y(true);
        } catch (Throwable th) {
            this.f24042b = false;
            throw th;
        }
    }

    private void T() {
        if (this.f24034L) {
            this.f24034L = false;
            m1();
        }
    }

    private void V() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((F) it.next()).n();
        }
    }

    private void X(boolean z10) {
        if (this.f24042b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f24062v == null) {
            if (!this.f24033K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f24062v.r().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            o();
        }
        if (this.f24035M == null) {
            this.f24035M = new ArrayList();
            this.f24036N = new ArrayList();
        }
    }

    private boolean X0(String str, int i10, int i11) {
        Y(false);
        X(true);
        androidx.fragment.app.i iVar = this.f24065y;
        if (iVar != null && i10 < 0 && str == null && iVar.G().V0()) {
            return true;
        }
        boolean zY0 = Y0(this.f24035M, this.f24036N, str, i10, i11);
        if (zY0) {
            this.f24042b = true;
            try {
                b1(this.f24035M, this.f24036N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        o1();
        T();
        this.f24043c.b();
        return zY0;
    }

    public static /* synthetic */ void a(q qVar, Integer num) {
        if (qVar.J0() && num.intValue() == 80) {
            qVar.D(false);
        }
    }

    private static void a0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C1785a c1785a = (C1785a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                c1785a.t(-1);
                c1785a.y();
            } else {
                c1785a.t(1);
                c1785a.x();
            }
            i10++;
        }
    }

    private void b0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        ArrayList arrayList3;
        boolean z10 = ((C1785a) arrayList.get(i10)).f24142r;
        ArrayList arrayList4 = this.f24037O;
        if (arrayList4 == null) {
            this.f24037O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.f24037O.addAll(this.f24043c.o());
        androidx.fragment.app.i iVarY0 = y0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C1785a c1785a = (C1785a) arrayList.get(i12);
            iVarY0 = !((Boolean) arrayList2.get(i12)).booleanValue() ? c1785a.z(this.f24037O, iVarY0) : c1785a.C(this.f24037O, iVarY0);
            z11 = z11 || c1785a.f24133i;
        }
        this.f24037O.clear();
        if (!z10 && this.f24061u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator it = ((C1785a) arrayList.get(i13)).f24127c.iterator();
                while (it.hasNext()) {
                    androidx.fragment.app.i iVar = ((x.a) it.next()).f24145b;
                    if (iVar != null && iVar.f23923J != null) {
                        this.f24043c.r(t(iVar));
                    }
                }
            }
        }
        a0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        if (z11 && (arrayList3 = this.f24053m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(m0((C1785a) it2.next()));
            }
            Iterator it3 = this.f24053m.iterator();
            while (it3.hasNext()) {
                android.support.v4.media.session.b.a(it3.next());
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
            Iterator it5 = this.f24053m.iterator();
            while (it5.hasNext()) {
                android.support.v4.media.session.b.a(it5.next());
                Iterator it6 = linkedHashSet.iterator();
                if (it6.hasNext()) {
                    throw null;
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            C1785a c1785a2 = (C1785a) arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = c1785a2.f24127c.size() - 1; size >= 0; size--) {
                    androidx.fragment.app.i iVar2 = ((x.a) c1785a2.f24127c.get(size)).f24145b;
                    if (iVar2 != null) {
                        t(iVar2).m();
                    }
                }
            } else {
                Iterator it7 = c1785a2.f24127c.iterator();
                while (it7.hasNext()) {
                    androidx.fragment.app.i iVar3 = ((x.a) it7.next()).f24145b;
                    if (iVar3 != null) {
                        t(iVar3).m();
                    }
                }
            }
        }
        Q0(this.f24061u, true);
        for (F f10 : s(arrayList, i10, i11)) {
            f10.v(zBooleanValue);
            f10.t();
            f10.k();
        }
        while (i10 < i11) {
            C1785a c1785a3 = (C1785a) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && c1785a3.f23846v >= 0) {
                c1785a3.f23846v = -1;
            }
            c1785a3.B();
            i10++;
        }
        if (z11) {
            c1();
        }
    }

    private void b1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((C1785a) arrayList.get(i10)).f24142r) {
                if (i11 != i10) {
                    b0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((C1785a) arrayList.get(i11)).f24142r) {
                        i11++;
                    }
                }
                b0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            b0(arrayList, arrayList2, i11, size);
        }
    }

    public static /* synthetic */ void c(q qVar, U0.u uVar) {
        if (qVar.J0()) {
            qVar.L(uVar.a(), false);
        }
    }

    private void c1() {
        ArrayList arrayList = this.f24053m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f24053m.get(0));
        throw null;
    }

    public static /* synthetic */ void d(q qVar, U0.k kVar) {
        if (qVar.J0()) {
            qVar.E(kVar.a(), false);
        }
    }

    public static /* synthetic */ void e(q qVar, Configuration configuration) {
        if (qVar.J0()) {
            qVar.x(configuration, false);
        }
    }

    private int e0(String str, int i10, boolean z10) {
        ArrayList arrayList = this.f24044d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f24044d.size() - 1;
        }
        int size = this.f24044d.size() - 1;
        while (size >= 0) {
            C1785a c1785a = (C1785a) this.f24044d.get(size);
            if ((str != null && str.equals(c1785a.A())) || (i10 >= 0 && i10 == c1785a.f23846v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f24044d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C1785a c1785a2 = (C1785a) this.f24044d.get(size - 1);
            if ((str == null || !str.equals(c1785a2.A())) && (i10 < 0 || i10 != c1785a2.f23846v)) {
                break;
            }
            size--;
        }
        return size;
    }

    static int e1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public static androidx.fragment.app.i f0(View view) {
        androidx.fragment.app.i iVarK0 = k0(view);
        if (iVarK0 != null) {
            return iVarK0;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    static q j0(View view) {
        androidx.fragment.app.j jVar;
        androidx.fragment.app.i iVarK0 = k0(view);
        if (iVarK0 != null) {
            if (iVarK0.o0()) {
                return iVarK0.G();
            }
            throw new IllegalStateException("The Fragment " + iVarK0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                jVar = null;
                break;
            }
            if (context instanceof androidx.fragment.app.j) {
                jVar = (androidx.fragment.app.j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (jVar != null) {
            return jVar.h0();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static androidx.fragment.app.i k0(View view) {
        while (view != null) {
            androidx.fragment.app.i iVarB0 = B0(view);
            if (iVarB0 != null) {
                return iVarB0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void k1(androidx.fragment.app.i iVar) {
        ViewGroup viewGroupR0 = r0(iVar);
        if (viewGroupR0 == null || iVar.I() + iVar.L() + iVar.X() + iVar.Y() <= 0) {
            return;
        }
        if (viewGroupR0.getTag(p269t1.b.f43186c) == null) {
            viewGroupR0.setTag(p269t1.b.f43186c, iVar);
        }
        ((androidx.fragment.app.i) viewGroupR0.getTag(p269t1.b.f43186c)).R1(iVar.W());
    }

    private void l0() {
        Iterator it = r().iterator();
        while (it.hasNext()) {
            ((F) it.next()).o();
        }
    }

    private Set m0(C1785a c1785a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c1785a.f24127c.size(); i10++) {
            androidx.fragment.app.i iVar = ((x.a) c1785a.f24127c.get(i10)).f24145b;
            if (iVar != null && c1785a.f24133i) {
                hashSet.add(iVar);
            }
        }
        return hashSet;
    }

    private void m1() {
        Iterator it = this.f24043c.k().iterator();
        while (it.hasNext()) {
            T0((v) it.next());
        }
    }

    private boolean n0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f24041a) {
            if (this.f24041a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f24041a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= ((m) this.f24041a.get(i10)).a(arrayList, arrayList2);
                }
                this.f24041a.clear();
                this.f24062v.r().removeCallbacks(this.f24040R);
                return zA;
            } catch (Throwable th) {
                this.f24041a.clear();
                this.f24062v.r().removeCallbacks(this.f24040R);
                throw th;
            }
        }
    }

    private void n1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
        androidx.fragment.app.n nVar = this.f24062v;
        if (nVar != null) {
            try {
                nVar.s("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            U("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    private void o() {
        if (O0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void o1() {
        synchronized (this.f24041a) {
            try {
                if (this.f24041a.isEmpty()) {
                    this.f24048h.j(o0() > 0 && M0(this.f24064x));
                } else {
                    this.f24048h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        this.f24042b = false;
        this.f24036N.clear();
        this.f24035M.clear();
    }

    private t p0(androidx.fragment.app.i iVar) {
        return this.f24038P.j(iVar);
    }

    private void q() {
        boolean zN;
        androidx.fragment.app.n nVar = this.f24062v;
        if (nVar instanceof V) {
            zN = this.f24043c.p().n();
        } else {
            zN = nVar.q() instanceof Activity ? !((Activity) this.f24062v.q()).isChangingConfigurations() : true;
        }
        if (zN) {
            Iterator it = this.f24050j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C1787c) it.next()).f23862q.iterator();
                while (it2.hasNext()) {
                    this.f24043c.p().g((String) it2.next());
                }
            }
        }
    }

    private Set r() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f24043c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((v) it.next()).k().f23937X;
            if (viewGroup != null) {
                hashSet.add(F.s(viewGroup, z0()));
            }
        }
        return hashSet;
    }

    private ViewGroup r0(androidx.fragment.app.i iVar) {
        ViewGroup viewGroup = iVar.f23937X;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (iVar.f23928O > 0 && this.f24063w.m()) {
            View viewK = this.f24063w.k(iVar.f23928O);
            if (viewK instanceof ViewGroup) {
                return (ViewGroup) viewK;
            }
        }
        return null;
    }

    private Set s(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it = ((C1785a) arrayList.get(i10)).f24127c.iterator();
            while (it.hasNext()) {
                androidx.fragment.app.i iVar = ((x.a) it.next()).f24145b;
                if (iVar != null && (viewGroup = iVar.f23937X) != null) {
                    hashSet.add(F.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    boolean A(Menu menu, MenuInflater menuInflater) {
        if (this.f24061u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null && L0(iVar) && iVar.k1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(iVar);
                z10 = true;
            }
        }
        if (this.f24045e != null) {
            for (int i10 = 0; i10 < this.f24045e.size(); i10++) {
                androidx.fragment.app.i iVar2 = (androidx.fragment.app.i) this.f24045e.get(i10);
                if (arrayList == null || !arrayList.contains(iVar2)) {
                    iVar2.K0();
                }
            }
        }
        this.f24045e = arrayList;
        return z10;
    }

    public p297v1.c.C0604c A0() {
        return this.f24039Q;
    }

    void B() {
        this.f24033K = true;
        Y(true);
        V();
        q();
        Q(-1);
        Object obj = this.f24062v;
        if (obj instanceof V0.e) {
            ((V0.e) obj).i(this.f24057q);
        }
        Object obj2 = this.f24062v;
        if (obj2 instanceof V0.d) {
            ((V0.d) obj2).d(this.f24056p);
        }
        Object obj3 = this.f24062v;
        if (obj3 instanceof U0.r) {
            ((U0.r) obj3).a(this.f24058r);
        }
        Object obj4 = this.f24062v;
        if (obj4 instanceof U0.s) {
            ((U0.s) obj4).l(this.f24059s);
        }
        Object obj5 = this.f24062v;
        if ((obj5 instanceof InterfaceC1777w) && this.f24064x == null) {
            ((InterfaceC1777w) obj5).o(this.f24060t);
        }
        this.f24062v = null;
        this.f24063w = null;
        this.f24064x = null;
        if (this.f24047g != null) {
            this.f24048h.h();
            this.f24047g = null;
        }
        p071f.c cVar = this.f24026D;
        if (cVar != null) {
            cVar.c();
            this.f24027E.c();
            this.f24028F.c();
        }
    }

    void C() {
        Q(1);
    }

    U C0(androidx.fragment.app.i iVar) {
        return this.f24038P.m(iVar);
    }

    void D(boolean z10) {
        if (z10 && (this.f24062v instanceof V0.e)) {
            n1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.q1();
                if (z10) {
                    iVar.f23925L.D(true);
                }
            }
        }
    }

    void D0() {
        Y(true);
        if (this.f24048h.g()) {
            V0();
        } else {
            this.f24047g.k();
        }
    }

    void E(boolean z10, boolean z11) {
        if (z11 && (this.f24062v instanceof U0.r)) {
            n1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.r1(z10);
                if (z11) {
                    iVar.f23925L.E(z10, true);
                }
            }
        }
    }

    void E0(androidx.fragment.app.i iVar) {
        if (H0(2)) {
            Log.v("FragmentManager", "hide: " + iVar);
        }
        if (iVar.f23930Q) {
            return;
        }
        iVar.f23930Q = true;
        iVar.f23944e0 = true ^ iVar.f23944e0;
        k1(iVar);
    }

    void F(androidx.fragment.app.i iVar) {
        Iterator it = this.f24055o.iterator();
        while (it.hasNext()) {
            ((p283u1.q) it.next()).b(this, iVar);
        }
    }

    void F0(androidx.fragment.app.i iVar) {
        if (iVar.f23915B && I0(iVar)) {
            this.f24030H = true;
        }
    }

    void G() {
        for (androidx.fragment.app.i iVar : this.f24043c.l()) {
            if (iVar != null) {
                iVar.O0(iVar.q0());
                iVar.f23925L.G();
            }
        }
    }

    public boolean G0() {
        return this.f24033K;
    }

    boolean H(MenuItem menuItem) {
        if (this.f24061u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null && iVar.s1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void I(Menu menu) {
        if (this.f24061u < 1) {
            return;
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.t1(menu);
            }
        }
    }

    void K() {
        Q(5);
    }

    boolean K0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return false;
        }
        return iVar.q0();
    }

    void L(boolean z10, boolean z11) {
        if (z11 && (this.f24062v instanceof U0.s)) {
            n1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.v1(z10);
                if (z11) {
                    iVar.f23925L.L(z10, true);
                }
            }
        }
    }

    boolean L0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        return iVar.s0();
    }

    boolean M(Menu menu) {
        boolean z10 = false;
        if (this.f24061u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null && L0(iVar) && iVar.w1(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    boolean M0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        q qVar = iVar.f23923J;
        return iVar.equals(qVar.y0()) && M0(qVar.f24064x);
    }

    void N() {
        o1();
        J(this.f24065y);
    }

    boolean N0(int i10) {
        return this.f24061u >= i10;
    }

    void O() {
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        Q(7);
    }

    public boolean O0() {
        return this.f24031I || this.f24032J;
    }

    void P() {
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        Q(5);
    }

    void P0(androidx.fragment.app.i iVar, Intent intent, int i10, Bundle bundle) {
        if (this.f24026D == null) {
            this.f24062v.z(iVar, intent, i10, bundle);
            return;
        }
        this.f24029G.addLast(new l(iVar.f23963v, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f24026D.a(intent);
    }

    void Q0(int i10, boolean z10) {
        androidx.fragment.app.n nVar;
        if (this.f24062v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f24061u) {
            this.f24061u = i10;
            this.f24043c.t();
            m1();
            if (this.f24030H && (nVar = this.f24062v) != null && this.f24061u == 7) {
                nVar.A();
                this.f24030H = false;
            }
        }
    }

    void R() {
        this.f24032J = true;
        this.f24038P.p(true);
        Q(4);
    }

    void R0() {
        if (this.f24062v == null) {
            return;
        }
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.x0();
            }
        }
    }

    void S() {
        Q(2);
    }

    void S0(FragmentContainerView fragmentContainerView) {
        View view;
        for (v vVar : this.f24043c.k()) {
            androidx.fragment.app.i iVarK = vVar.k();
            if (iVarK.f23928O == fragmentContainerView.getId() && (view = iVarK.f23938Y) != null && view.getParent() == null) {
                iVarK.f23937X = fragmentContainerView;
                vVar.b();
            }
        }
    }

    void T0(v vVar) {
        androidx.fragment.app.i iVarK = vVar.k();
        if (iVarK.f23939Z) {
            if (this.f24042b) {
                this.f24034L = true;
            } else {
                iVarK.f23939Z = false;
                vVar.m();
            }
        }
    }

    public void U(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f24043c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f24045e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                androidx.fragment.app.i iVar = (androidx.fragment.app.i) this.f24045e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
        ArrayList arrayList2 = this.f24044d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                C1785a c1785a = (C1785a) this.f24044d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c1785a.toString());
                c1785a.v(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f24049i.get());
        synchronized (this.f24041a) {
            try {
                int size3 = this.f24041a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        m mVar = (m) this.f24041a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(mVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f24062v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f24063w);
        if (this.f24064x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f24064x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f24061u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f24031I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f24032J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f24033K);
        if (this.f24030H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f24030H);
        }
    }

    void U0(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            W(new n(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean V0() {
        return X0(null, -1, 0);
    }

    void W(m mVar, boolean z10) {
        if (!z10) {
            if (this.f24062v == null) {
                if (!this.f24033K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            o();
        }
        synchronized (this.f24041a) {
            try {
                if (this.f24062v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f24041a.add(mVar);
                    g1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean W0(int i10, int i11) {
        if (i10 >= 0) {
            return X0(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    boolean Y(boolean z10) {
        X(z10);
        boolean z11 = false;
        while (n0(this.f24035M, this.f24036N)) {
            z11 = true;
            this.f24042b = true;
            try {
                b1(this.f24035M, this.f24036N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        o1();
        T();
        this.f24043c.b();
        return z11;
    }

    boolean Y0(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iE0 = e0(str, i10, (i11 & 1) != 0);
        if (iE0 < 0) {
            return false;
        }
        for (int size = this.f24044d.size() - 1; size >= iE0; size--) {
            arrayList.add((C1785a) this.f24044d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    void Z(m mVar, boolean z10) {
        if (z10 && (this.f24062v == null || this.f24033K)) {
            return;
        }
        X(z10);
        if (mVar.a(this.f24035M, this.f24036N)) {
            this.f24042b = true;
            try {
                b1(this.f24035M, this.f24036N);
                p();
            } catch (Throwable th) {
                p();
                throw th;
            }
        }
        o1();
        T();
        this.f24043c.b();
    }

    public void Z0(k kVar, boolean z10) {
        this.f24054n.o(kVar, z10);
    }

    void a1(androidx.fragment.app.i iVar) {
        if (H0(2)) {
            Log.v("FragmentManager", "remove: " + iVar + " nesting=" + iVar.f23922I);
        }
        boolean zR0 = iVar.r0();
        if (iVar.f23931R && zR0) {
            return;
        }
        this.f24043c.u(iVar);
        if (I0(iVar)) {
            this.f24030H = true;
        }
        iVar.f23916C = true;
        k1(iVar);
    }

    public boolean c0() {
        boolean zY = Y(true);
        l0();
        return zY;
    }

    androidx.fragment.app.i d0(String str) {
        return this.f24043c.f(str);
    }

    void d1(Parcelable parcelable) {
        v vVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f24062v.q().getClassLoader());
                this.f24051k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f24062v.q().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f24043c.x(map);
        s sVar = (s) bundle3.getParcelable("state");
        if (sVar == null) {
            return;
        }
        this.f24043c.v();
        Iterator it = sVar.f24083q.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f24043c.B((String) it.next(), null);
            if (bundleB != null) {
                androidx.fragment.app.i iVarI = this.f24038P.i(((u) bundleB.getParcelable("state")).f24104r);
                if (iVarI != null) {
                    if (H0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + iVarI);
                    }
                    vVar = new v(this.f24054n, this.f24043c, iVarI, bundleB);
                } else {
                    vVar = new v(this.f24054n, this.f24043c, this.f24062v.q().getClassLoader(), s0(), bundleB);
                }
                androidx.fragment.app.i iVarK = vVar.k();
                iVarK.f23958r = bundleB;
                iVarK.f23923J = this;
                if (H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + iVarK.f23963v + "): " + iVarK);
                }
                vVar.o(this.f24062v.q().getClassLoader());
                this.f24043c.r(vVar);
                vVar.s(this.f24061u);
            }
        }
        for (androidx.fragment.app.i iVar : this.f24038P.l()) {
            if (!this.f24043c.c(iVar.f23963v)) {
                if (H0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + iVar + " that was not found in the set of active Fragments " + sVar.f24083q);
                }
                this.f24038P.o(iVar);
                iVar.f23923J = this;
                v vVar2 = new v(this.f24054n, this.f24043c, iVar);
                vVar2.s(1);
                vVar2.m();
                iVar.f23916C = true;
                vVar2.m();
            }
        }
        this.f24043c.w(sVar.f24084r);
        if (sVar.f24085s != null) {
            this.f24044d = new ArrayList(sVar.f24085s.length);
            int i10 = 0;
            while (true) {
                C1786b[] c1786bArr = sVar.f24085s;
                if (i10 >= c1786bArr.length) {
                    break;
                }
                C1785a c1785aB = c1786bArr[i10].b(this);
                if (H0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c1785aB.f23846v + "): " + c1785aB);
                    PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
                    c1785aB.w("  ", printWriter, false);
                    printWriter.close();
                }
                this.f24044d.add(c1785aB);
                i10++;
            }
        } else {
            this.f24044d = null;
        }
        this.f24049i.set(sVar.f24086t);
        String str3 = sVar.f24087u;
        if (str3 != null) {
            androidx.fragment.app.i iVarD0 = d0(str3);
            this.f24065y = iVarD0;
            J(iVarD0);
        }
        ArrayList arrayList = sVar.f24088v;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f24050j.put((String) arrayList.get(i11), (C1787c) sVar.f24089w.get(i11));
            }
        }
        this.f24029G = new ArrayDeque(sVar.f24090x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle f1() {
        C1786b[] c1786bArr;
        int size;
        Bundle bundle = new Bundle();
        l0();
        V();
        Y(true);
        this.f24031I = true;
        this.f24038P.p(true);
        ArrayList arrayListY = this.f24043c.y();
        HashMap mapM = this.f24043c.m();
        if (!mapM.isEmpty()) {
            ArrayList arrayListZ = this.f24043c.z();
            ArrayList arrayList = this.f24044d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                c1786bArr = null;
            } else {
                c1786bArr = new C1786b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c1786bArr[i10] = new C1786b((C1785a) this.f24044d.get(i10));
                    if (H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f24044d.get(i10));
                    }
                }
            }
            s sVar = new s();
            sVar.f24083q = arrayListY;
            sVar.f24084r = arrayListZ;
            sVar.f24085s = c1786bArr;
            sVar.f24086t = this.f24049i.get();
            androidx.fragment.app.i iVar = this.f24065y;
            if (iVar != null) {
                sVar.f24087u = iVar.f23963v;
            }
            sVar.f24088v.addAll(this.f24050j.keySet());
            sVar.f24089w.addAll(this.f24050j.values());
            sVar.f24090x = new ArrayList(this.f24029G);
            bundle.putParcelable("state", sVar);
            for (String str : this.f24051k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f24051k.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM.get(str2));
            }
        } else if (H0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    void g(C1785a c1785a) {
        if (this.f24044d == null) {
            this.f24044d = new ArrayList();
        }
        this.f24044d.add(c1785a);
    }

    public androidx.fragment.app.i g0(int i10) {
        return this.f24043c.g(i10);
    }

    void g1() {
        synchronized (this.f24041a) {
            try {
                if (this.f24041a.size() == 1) {
                    this.f24062v.r().removeCallbacks(this.f24040R);
                    this.f24062v.r().post(this.f24040R);
                    o1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    v h(androidx.fragment.app.i iVar) {
        String str = iVar.f23947h0;
        if (str != null) {
            p297v1.c.f(iVar, str);
        }
        if (H0(2)) {
            Log.v("FragmentManager", "add: " + iVar);
        }
        v vVarT = t(iVar);
        iVar.f23923J = this;
        this.f24043c.r(vVarT);
        if (!iVar.f23931R) {
            this.f24043c.a(iVar);
            iVar.f23916C = false;
            if (iVar.f23938Y == null) {
                iVar.f23944e0 = false;
            }
            if (I0(iVar)) {
                this.f24030H = true;
            }
        }
        return vVarT;
    }

    public androidx.fragment.app.i h0(String str) {
        return this.f24043c.h(str);
    }

    void h1(androidx.fragment.app.i iVar, boolean z10) {
        ViewGroup viewGroupR0 = r0(iVar);
        if (viewGroupR0 == null || !(viewGroupR0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupR0).setDrawDisappearingViewsLast(!z10);
    }

    public void i(p283u1.q qVar) {
        this.f24055o.add(qVar);
    }

    androidx.fragment.app.i i0(String str) {
        return this.f24043c.i(str);
    }

    void i1(androidx.fragment.app.i iVar, AbstractC1803k.b bVar) {
        if (iVar.equals(d0(iVar.f23963v)) && (iVar.f23924K == null || iVar.f23923J == this)) {
            iVar.f23948i0 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    int j() {
        return this.f24049i.getAndIncrement();
    }

    void j1(androidx.fragment.app.i iVar) {
        if (iVar == null || (iVar.equals(d0(iVar.f23963v)) && (iVar.f23924K == null || iVar.f23923J == this))) {
            androidx.fragment.app.i iVar2 = this.f24065y;
            this.f24065y = iVar;
            J(iVar2);
            J(this.f24065y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void k(androidx.fragment.app.n nVar, p283u1.k kVar, androidx.fragment.app.i iVar) {
        String str;
        if (this.f24062v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f24062v = nVar;
        this.f24063w = kVar;
        this.f24064x = iVar;
        if (iVar != null) {
            i(new g(iVar));
        } else if (nVar instanceof p283u1.q) {
            i((p283u1.q) nVar);
        }
        if (this.f24064x != null) {
            o1();
        }
        if (nVar instanceof p028c.y) {
            p028c.y yVar = (p028c.y) nVar;
            p028c.w wVarN = yVar.n();
            this.f24047g = wVarN;
            androidx.lifecycle.r rVar = yVar;
            if (iVar != null) {
                rVar = iVar;
            }
            wVarN.h(rVar, this.f24048h);
        }
        if (iVar != null) {
            this.f24038P = iVar.f23923J.p0(iVar);
        } else if (nVar instanceof V) {
            this.f24038P = t.k(((V) nVar).g());
        } else {
            this.f24038P = new t(false);
        }
        this.f24038P.p(O0());
        this.f24043c.A(this.f24038P);
        Object obj = this.f24062v;
        if ((obj instanceof W2.i) && iVar == null) {
            W2.f fVarJ = ((W2.i) obj).j();
            fVarJ.c("android:support:fragments", new W2.f.b() { // from class: u1.p
                @Override // W2.f.b
                public final Bundle a() {
                    return this.f43423a.f1();
                }
            });
            Bundle bundleA = fVarJ.a("android:support:fragments");
            if (bundleA != null) {
                d1(bundleA);
            }
        }
        Object obj2 = this.f24062v;
        if (obj2 instanceof p071f.f) {
            p071f.e eVarE = ((p071f.f) obj2).e();
            if (iVar != null) {
                str = iVar.f23963v + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f24026D = eVarE.m(str2 + "StartActivityForResult", new p085g.c(), new h());
            this.f24027E = eVarE.m(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f24028F = eVarE.m(str2 + "RequestPermissions", new p085g.b(), new a());
        }
        Object obj3 = this.f24062v;
        if (obj3 instanceof V0.d) {
            ((V0.d) obj3).t(this.f24056p);
        }
        Object obj4 = this.f24062v;
        if (obj4 instanceof V0.e) {
            ((V0.e) obj4).h(this.f24057q);
        }
        Object obj5 = this.f24062v;
        if (obj5 instanceof U0.r) {
            ((U0.r) obj5).c(this.f24058r);
        }
        Object obj6 = this.f24062v;
        if (obj6 instanceof U0.s) {
            ((U0.s) obj6).u(this.f24059s);
        }
        Object obj7 = this.f24062v;
        if ((obj7 instanceof InterfaceC1777w) && iVar == null) {
            ((InterfaceC1777w) obj7).x(this.f24060t);
        }
    }

    void l(androidx.fragment.app.i iVar) {
        if (H0(2)) {
            Log.v("FragmentManager", "attach: " + iVar);
        }
        if (iVar.f23931R) {
            iVar.f23931R = false;
            if (iVar.f23915B) {
                return;
            }
            this.f24043c.a(iVar);
            if (H0(2)) {
                Log.v("FragmentManager", "add from attach: " + iVar);
            }
            if (I0(iVar)) {
                this.f24030H = true;
            }
        }
    }

    void l1(androidx.fragment.app.i iVar) {
        if (H0(2)) {
            Log.v("FragmentManager", "show: " + iVar);
        }
        if (iVar.f23930Q) {
            iVar.f23930Q = false;
            iVar.f23944e0 = !iVar.f23944e0;
        }
    }

    public x m() {
        return new C1785a(this);
    }

    boolean n() {
        boolean zI0 = false;
        for (androidx.fragment.app.i iVar : this.f24043c.l()) {
            if (iVar != null) {
                zI0 = I0(iVar);
            }
            if (zI0) {
                return true;
            }
        }
        return false;
    }

    public int o0() {
        ArrayList arrayList = this.f24044d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    p283u1.k q0() {
        return this.f24063w;
    }

    public androidx.fragment.app.m s0() {
        androidx.fragment.app.m mVar = this.f24066z;
        if (mVar != null) {
            return mVar;
        }
        androidx.fragment.app.i iVar = this.f24064x;
        return iVar != null ? iVar.f23923J.s0() : this.f24023A;
    }

    v t(androidx.fragment.app.i iVar) {
        v vVarN = this.f24043c.n(iVar.f23963v);
        if (vVarN != null) {
            return vVarN;
        }
        v vVar = new v(this.f24054n, this.f24043c, iVar);
        vVar.o(this.f24062v.q().getClassLoader());
        vVar.s(this.f24061u);
        return vVar;
    }

    public List t0() {
        return this.f24043c.o();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.fragment.app.i iVar = this.f24064x;
        if (iVar != null) {
            sb2.append(iVar.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f24064x)));
            sb2.append("}");
        } else {
            androidx.fragment.app.n nVar = this.f24062v;
            if (nVar != null) {
                sb2.append(nVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f24062v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    void u(androidx.fragment.app.i iVar) {
        if (H0(2)) {
            Log.v("FragmentManager", "detach: " + iVar);
        }
        if (iVar.f23931R) {
            return;
        }
        iVar.f23931R = true;
        if (iVar.f23915B) {
            if (H0(2)) {
                Log.v("FragmentManager", "remove from detach: " + iVar);
            }
            this.f24043c.u(iVar);
            if (I0(iVar)) {
                this.f24030H = true;
            }
            k1(iVar);
        }
    }

    public androidx.fragment.app.n u0() {
        return this.f24062v;
    }

    void v() {
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        Q(4);
    }

    LayoutInflater.Factory2 v0() {
        return this.f24046f;
    }

    void w() {
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        Q(0);
    }

    p w0() {
        return this.f24054n;
    }

    void x(Configuration configuration, boolean z10) {
        if (z10 && (this.f24062v instanceof V0.d)) {
            n1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null) {
                iVar.h1(configuration);
                if (z10) {
                    iVar.f23925L.x(configuration, true);
                }
            }
        }
    }

    androidx.fragment.app.i x0() {
        return this.f24064x;
    }

    boolean y(MenuItem menuItem) {
        if (this.f24061u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f24043c.o()) {
            if (iVar != null && iVar.i1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public androidx.fragment.app.i y0() {
        return this.f24065y;
    }

    void z() {
        this.f24031I = false;
        this.f24032J = false;
        this.f24038P.p(false);
        Q(1);
    }

    G z0() {
        G g10 = this.f24024B;
        if (g10 != null) {
            return g10;
        }
        androidx.fragment.app.i iVar = this.f24064x;
        return iVar != null ? iVar.f23923J.z0() : this.f24025C;
    }

    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f24077q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f24078r;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f24077q = str;
            this.f24078r = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f24077q);
            parcel.writeInt(this.f24078r);
        }

        l(Parcel parcel) {
            this.f24077q = parcel.readString();
            this.f24078r = parcel.readInt();
        }
    }
}
