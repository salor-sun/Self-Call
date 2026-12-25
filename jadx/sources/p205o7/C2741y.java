package p205o7;

import A7.g;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import p177m7.C2661a;
import p177m7.C2663c;
import p191n7.a;
import p191n7.e;
import p191n7.f;
import p191n7.h;
import p219p7.AbstractC2806m;
import p219p7.AbstractC2807n;
import p225q.C2856a;

/* JADX INFO: renamed from: o7.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2741y implements f.a, f.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.f f40647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2719b f40648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2733p f40649e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f40652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final N f40653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40654j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C2722e f40658n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue f40646b = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f40650f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f40651g = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f40655k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C2661a f40656l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f40657m = 0;

    public C2741y(C2722e c2722e, e eVar) {
        this.f40658n = c2722e;
        a.f fVarH = eVar.h(c2722e.f40611D.getLooper(), this);
        this.f40647c = fVarH;
        this.f40648d = eVar.e();
        this.f40649e = new C2733p();
        this.f40652h = eVar.g();
        if (fVarH.i()) {
            this.f40653i = eVar.i(c2722e.f40617u, c2722e.f40611D);
        } else {
            this.f40653i = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(C2741y c2741y, A a10) {
        if (c2741y.f40655k.contains(a10) && !c2741y.f40654j) {
            if (c2741y.f40647c.p0()) {
                c2741y.g();
            } else {
                c2741y.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(C2741y c2741y, A a10) {
        C2663c[] c2663cArrG;
        if (c2741y.f40655k.remove(a10)) {
            c2741y.f40658n.f40611D.removeMessages(15, a10);
            c2741y.f40658n.f40611D.removeMessages(16, a10);
            C2663c c2663c = a10.f40534b;
            ArrayList arrayList = new ArrayList(c2741y.f40646b.size());
            for (U u10 : c2741y.f40646b) {
                if ((u10 instanceof G) && (c2663cArrG = ((G) u10).g(c2741y)) != null && b.b(c2663cArrG, c2663c)) {
                    arrayList.add(u10);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                U u11 = (U) arrayList.get(i10);
                c2741y.f40646b.remove(u11);
                u11.b(new h(c2663c));
            }
        }
    }

    private final C2663c c(C2663c[] c2663cArr) {
        if (c2663cArr != null && c2663cArr.length != 0) {
            C2663c[] c2663cArrN = this.f40647c.n();
            if (c2663cArrN == null) {
                c2663cArrN = new C2663c[0];
            }
            C2856a c2856a = new C2856a(c2663cArrN.length);
            for (C2663c c2663c : c2663cArrN) {
                c2856a.put(c2663c.b(), Long.valueOf(c2663c.c()));
            }
            for (C2663c c2663c2 : c2663cArr) {
                Long l10 = (Long) c2856a.get(c2663c2.b());
                if (l10 == null || l10.longValue() < c2663c2.c()) {
                    return c2663c2;
                }
            }
        }
        return null;
    }

    private final void d(C2661a c2661a) {
        Iterator it = this.f40650f.iterator();
        if (!it.hasNext()) {
            this.f40650f.clear();
            return;
        }
        android.support.v4.media.session.b.a(it.next());
        if (AbstractC2806m.a(c2661a, C2661a.f39357v)) {
            this.f40647c.d();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        AbstractC2807n.c(this.f40658n.f40611D);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z10) {
        AbstractC2807n.c(this.f40658n.f40611D);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f40646b.iterator();
        while (it.hasNext()) {
            U u10 = (U) it.next();
            if (!z10 || u10.f40574a == 2) {
                if (status != null) {
                    u10.a(status);
                } else {
                    u10.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void g() {
        ArrayList arrayList = new ArrayList(this.f40646b);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            U u10 = (U) arrayList.get(i10);
            if (!this.f40647c.p0()) {
                return;
            }
            if (m(u10)) {
                this.f40646b.remove(u10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        D();
        d(C2661a.f39357v);
        l();
        Iterator it = this.f40651g.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        g();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(int i10) {
        D();
        this.f40654j = true;
        this.f40649e.c(i10, this.f40647c.o());
        C2719b c2719b = this.f40648d;
        C2722e c2722e = this.f40658n;
        c2722e.f40611D.sendMessageDelayed(Message.obtain(c2722e.f40611D, 9, c2719b), 5000L);
        C2719b c2719b2 = this.f40648d;
        C2722e c2722e2 = this.f40658n;
        c2722e2.f40611D.sendMessageDelayed(Message.obtain(c2722e2.f40611D, 11, c2719b2), 120000L);
        this.f40658n.f40619w.c();
        Iterator it = this.f40651g.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private final void j() {
        this.f40658n.f40611D.removeMessages(12, this.f40648d);
        C2719b c2719b = this.f40648d;
        C2722e c2722e = this.f40658n;
        c2722e.f40611D.sendMessageDelayed(c2722e.f40611D.obtainMessage(12, c2719b), this.f40658n.f40613q);
    }

    private final void k(U u10) {
        u10.d(this.f40649e, a());
        try {
            u10.c(this);
        } catch (DeadObjectException unused) {
            x(1);
            this.f40647c.a("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void l() {
        if (this.f40654j) {
            C2722e c2722e = this.f40658n;
            c2722e.f40611D.removeMessages(11, this.f40648d);
            C2722e c2722e2 = this.f40658n;
            c2722e2.f40611D.removeMessages(9, this.f40648d);
            this.f40654j = false;
        }
    }

    private final boolean m(U u10) {
        if (!(u10 instanceof G)) {
            k(u10);
            return true;
        }
        G g10 = (G) u10;
        C2663c c2663cC = c(g10.g(this));
        if (c2663cC == null) {
            k(u10);
            return true;
        }
        Log.w("GoogleApiManager", this.f40647c.getClass().getName() + " could not execute call because it requires feature (" + c2663cC.b() + ", " + c2663cC.c() + ").");
        if (!this.f40658n.f40612E || !g10.f(this)) {
            g10.b(new h(c2663cC));
            return true;
        }
        A a10 = new A(this.f40648d, c2663cC, null);
        int iIndexOf = this.f40655k.indexOf(a10);
        if (iIndexOf >= 0) {
            A a11 = (A) this.f40655k.get(iIndexOf);
            this.f40658n.f40611D.removeMessages(15, a11);
            C2722e c2722e = this.f40658n;
            c2722e.f40611D.sendMessageDelayed(Message.obtain(c2722e.f40611D, 15, a11), 5000L);
            return false;
        }
        this.f40655k.add(a10);
        C2722e c2722e2 = this.f40658n;
        c2722e2.f40611D.sendMessageDelayed(Message.obtain(c2722e2.f40611D, 15, a10), 5000L);
        C2722e c2722e3 = this.f40658n;
        c2722e3.f40611D.sendMessageDelayed(Message.obtain(c2722e3.f40611D, 16, a10), 120000L);
        C2661a c2661a = new C2661a(2, null);
        if (n(c2661a)) {
            return false;
        }
        this.f40658n.e(c2661a, this.f40652h);
        return false;
    }

    private final boolean n(C2661a c2661a) {
        synchronized (C2722e.f40606H) {
            try {
                C2722e c2722e = this.f40658n;
                if (c2722e.f40608A == null || !c2722e.f40609B.contains(this.f40648d)) {
                    return false;
                }
                this.f40658n.f40608A.s(c2661a, this.f40652h);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean o(boolean z10) {
        AbstractC2807n.c(this.f40658n.f40611D);
        if (!this.f40647c.p0() || !this.f40651g.isEmpty()) {
            return false;
        }
        if (!this.f40649e.e()) {
            this.f40647c.a("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        j();
        return false;
    }

    public final void D() {
        AbstractC2807n.c(this.f40658n.f40611D);
        this.f40656l = null;
    }

    public final void E() {
        AbstractC2807n.c(this.f40658n.f40611D);
        if (this.f40647c.p0() || this.f40647c.c()) {
            return;
        }
        try {
            C2722e c2722e = this.f40658n;
            int iB = c2722e.f40619w.b(c2722e.f40617u, this.f40647c);
            if (iB == 0) {
                C2722e c2722e2 = this.f40658n;
                a.f fVar = this.f40647c;
                C c10 = new C(c2722e2, fVar, this.f40648d);
                if (fVar.i()) {
                    ((N) AbstractC2807n.f(this.f40653i)).r2(c10);
                }
                try {
                    this.f40647c.g(c10);
                    return;
                } catch (SecurityException e10) {
                    H(new C2661a(10), e10);
                    return;
                }
            }
            C2661a c2661a = new C2661a(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f40647c.getClass().getName() + " is not available: " + c2661a.toString());
            H(c2661a, null);
        } catch (IllegalStateException e11) {
            H(new C2661a(10), e11);
        }
    }

    public final void F(U u10) {
        AbstractC2807n.c(this.f40658n.f40611D);
        if (this.f40647c.p0()) {
            if (m(u10)) {
                j();
                return;
            } else {
                this.f40646b.add(u10);
                return;
            }
        }
        this.f40646b.add(u10);
        C2661a c2661a = this.f40656l;
        if (c2661a == null || !c2661a.e()) {
            E();
        } else {
            H(this.f40656l, null);
        }
    }

    final void G() {
        this.f40657m++;
    }

    public final void H(C2661a c2661a, Exception exc) {
        AbstractC2807n.c(this.f40658n.f40611D);
        N n10 = this.f40653i;
        if (n10 != null) {
            n10.s2();
        }
        D();
        this.f40658n.f40619w.c();
        d(c2661a);
        if ((this.f40647c instanceof p247r7.e) && c2661a.b() != 24) {
            this.f40658n.f40614r = true;
            C2722e c2722e = this.f40658n;
            c2722e.f40611D.sendMessageDelayed(c2722e.f40611D.obtainMessage(19), 300000L);
        }
        if (c2661a.b() == 4) {
            e(C2722e.f40605G);
            return;
        }
        if (this.f40646b.isEmpty()) {
            this.f40656l = c2661a;
            return;
        }
        if (exc != null) {
            AbstractC2807n.c(this.f40658n.f40611D);
            f(null, exc, false);
            return;
        }
        if (!this.f40658n.f40612E) {
            e(C2722e.f(this.f40648d, c2661a));
            return;
        }
        f(C2722e.f(this.f40648d, c2661a), null, true);
        if (this.f40646b.isEmpty() || n(c2661a) || this.f40658n.e(c2661a, this.f40652h)) {
            return;
        }
        if (c2661a.b() == 18) {
            this.f40654j = true;
        }
        if (!this.f40654j) {
            e(C2722e.f(this.f40648d, c2661a));
            return;
        }
        C2722e c2722e2 = this.f40658n;
        c2722e2.f40611D.sendMessageDelayed(Message.obtain(c2722e2.f40611D, 9, this.f40648d), 5000L);
    }

    public final void I(C2661a c2661a) {
        AbstractC2807n.c(this.f40658n.f40611D);
        a.f fVar = this.f40647c;
        fVar.a("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c2661a));
        H(c2661a, null);
    }

    public final void J() {
        AbstractC2807n.c(this.f40658n.f40611D);
        if (this.f40654j) {
            E();
        }
    }

    public final void K() {
        AbstractC2807n.c(this.f40658n.f40611D);
        e(C2722e.f40604F);
        this.f40649e.d();
        for (AbstractC2726i abstractC2726i : (AbstractC2726i[]) this.f40651g.keySet().toArray(new AbstractC2726i[0])) {
            F(new T(null, new g()));
        }
        d(new C2661a(4));
        if (this.f40647c.p0()) {
            this.f40647c.k(new C2740x(this));
        }
    }

    public final void L() {
        AbstractC2807n.c(this.f40658n.f40611D);
        if (this.f40654j) {
            l();
            C2722e c2722e = this.f40658n;
            e(c2722e.f40618v.e(c2722e.f40617u) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f40647c.a("Timing out connection while resuming.");
        }
    }

    public final boolean a() {
        return this.f40647c.i();
    }

    public final boolean b() {
        return o(true);
    }

    public final int p() {
        return this.f40652h;
    }

    final int q() {
        return this.f40657m;
    }

    public final a.f s() {
        return this.f40647c;
    }

    @Override // p205o7.InterfaceC2721d
    public final void t(Bundle bundle) {
        if (Looper.myLooper() == this.f40658n.f40611D.getLooper()) {
            h();
        } else {
            this.f40658n.f40611D.post(new RunnableC2737u(this));
        }
    }

    public final Map v() {
        return this.f40651g;
    }

    @Override // p205o7.InterfaceC2721d
    public final void x(int i10) {
        if (Looper.myLooper() == this.f40658n.f40611D.getLooper()) {
            i(i10);
        } else {
            this.f40658n.f40611D.post(new RunnableC2738v(this, i10));
        }
    }

    @Override // p205o7.InterfaceC2728k
    public final void z(C2661a c2661a) {
        H(c2661a, null);
    }
}
