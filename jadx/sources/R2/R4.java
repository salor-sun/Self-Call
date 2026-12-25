package R2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public abstract class R4 extends Service {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f14693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C1273b3 f14694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C1365n f14695u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f14691q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f14692r = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Map f14696v = new C2856a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14697w = false;

    private static final class b {
        public static boolean a(IllegalStateException illegalStateException) {
            return S4.a(illegalStateException);
        }
    }

    public interface c {
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d implements C1281c3.h {
        private d() {
        }

        @Override // R2.C1281c3.h
        public void a(C1281c3 c1281c3) {
            R4.this.t(c1281c3, false);
        }

        @Override // R2.C1281c3.h
        public boolean b(C1281c3 c1281c3) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 31 || i10 >= 33 || R4.this.j().j()) {
                return true;
            }
            return R4.this.t(c1281c3, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e extends InterfaceC1404s.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f14699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f14700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set f14701d = Collections.synchronizedSet(new HashSet());

        public e(R4 r10) {
            this.f14699b = new WeakReference(r10);
            this.f14700c = new Handler(r10.getApplicationContext().getMainLooper());
        }

        public static /* synthetic */ void x(e eVar, InterfaceC1389q interfaceC1389q, S2.q.b bVar, C1317h c1317h, boolean z10) {
            eVar.f14701d.remove(interfaceC1389q);
            try {
                try {
                    R4 r10 = (R4) eVar.f14699b.get();
                    if (r10 == null) {
                        V6.a(interfaceC1389q);
                        return;
                    }
                    int i10 = c1317h.f15057a;
                    int i11 = c1317h.f15058b;
                    C1281c3.g gVar = new C1281c3.g(bVar, i10, i11, z10, new D6.a(interfaceC1389q, i11), c1317h.f15061e, c1317h.f15062f);
                    C1281c3 c1281c3R = r10.r(gVar);
                    if (c1281c3R == null) {
                        V6.a(interfaceC1389q);
                        return;
                    } else {
                        r10.f(c1281c3R);
                        c1281c3R.n(interfaceC1389q, gVar);
                        return;
                    }
                } catch (Exception e10) {
                    AbstractC0899v.j("MSessionService", "Failed to add a session to session service", e10);
                    V6.a(interfaceC1389q);
                    return;
                }
            } catch (Throwable th) {
                V6.a(interfaceC1389q);
                throw th;
            }
            V6.a(interfaceC1389q);
            throw th;
        }

        @Override // R2.InterfaceC1404s
        public void K1(final InterfaceC1389q interfaceC1389q, Bundle bundle) {
            if (interfaceC1389q == null || bundle == null) {
                V6.a(interfaceC1389q);
                return;
            }
            try {
                final C1317h c1317hA = C1317h.a(bundle);
                R4 r10 = (R4) this.f14699b.get();
                if (r10 == null) {
                    V6.a(interfaceC1389q);
                    return;
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                if (callingPid == 0) {
                    callingPid = c1317hA.f15060d;
                }
                final S2.q.b bVar = new S2.q.b(c1317hA.f15059c, callingPid, callingUid);
                final boolean zB = S2.q.a(r10.getApplicationContext()).b(bVar);
                this.f14701d.add(interfaceC1389q);
                try {
                    this.f14700c.post(new Runnable() { // from class: R2.T4
                        @Override // java.lang.Runnable
                        public final void run() {
                            R4.e.x(this.f14754q, interfaceC1389q, bVar, c1317hA, zB);
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            } catch (RuntimeException e10) {
                AbstractC0899v.j("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e10);
                V6.a(interfaceC1389q);
            }
        }

        public void z() {
            this.f14699b.clear();
            this.f14700c.removeCallbacksAndMessages(null);
            Iterator it = this.f14701d.iterator();
            while (it.hasNext()) {
                V6.a((InterfaceC1389q) it.next());
            }
            this.f14701d.clear();
        }
    }

    public static /* synthetic */ void a(D3 d10, Intent intent) {
        C1281c3.g gVarF0 = d10.f0();
        if (gVarF0 == null) {
            gVarF0 = g(intent);
        }
        if (d10.B0(gVarF0, intent)) {
            return;
        }
        AbstractC0899v.b("MSessionService", "Ignored unrecognized media button intent.");
    }

    public static /* synthetic */ void c(R4 r10, C1281c3 c1281c3) {
        r10.j().f(c1281c3);
        c1281c3.r(new d());
    }

    public static /* synthetic */ void d(R4 r10, C1281c3 c1281c3) {
        r10.j().m(c1281c3);
        c1281c3.a();
    }

    private static C1281c3.g g(Intent intent) {
        ComponentName component = intent.getComponent();
        return new C1281c3.g(new S2.q.b(component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService", -1, -1), 1008000300, 7, false, null, Bundle.EMPTY, 0);
    }

    private C1365n h() {
        if (this.f14695u == null) {
            this.f14695u = new C1365n(this);
        }
        return this.f14695u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c i() {
        synchronized (this.f14691q) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1273b3 j() {
        return k(null);
    }

    private C1273b3 k(W2 w10) {
        if (this.f14694t == null) {
            if (w10 == null) {
                AbstractC0879a.j(getBaseContext(), "Accessing service context before onCreate()");
                w10 = new C1373o.b(getApplicationContext()).e();
            }
            this.f14694t = new C1273b3(this, w10, h());
        }
        return this.f14694t;
    }

    private boolean n() {
        List listM = m();
        for (int i10 = 0; i10 < listM.size(); i10++) {
            if (((C1281c3) listM.get(i10)).j().v0()) {
                return true;
            }
        }
        return false;
    }

    private void q() {
        this.f14692r.post(new Runnable() { // from class: R2.N4
            @Override // java.lang.Runnable
            public final void run() {
                this.f14622q.i();
            }
        });
    }

    public final void f(final C1281c3 c1281c3) {
        C1281c3 c1281c4;
        AbstractC0879a.f(c1281c3, "session must not be null");
        boolean z10 = true;
        AbstractC0879a.b(!c1281c3.o(), "session is already released");
        synchronized (this.f14691q) {
            c1281c4 = (C1281c3) this.f14696v.get(c1281c3.d());
            if (c1281c4 != null && c1281c4 != c1281c3) {
                z10 = false;
            }
            AbstractC0879a.b(z10, "Session ID should be unique");
            this.f14696v.put(c1281c3.d(), c1281c3);
        }
        if (c1281c4 == null) {
            G1.Y.f1(this.f14692r, new Runnable() { // from class: R2.O4
                @Override // java.lang.Runnable
                public final void run() {
                    R4.c(this.f14639q, c1281c3);
                }
            });
        }
    }

    IBinder l() {
        return ((e) AbstractC0879a.i(this.f14693s)).asBinder();
    }

    public final List m() {
        ArrayList arrayList;
        synchronized (this.f14691q) {
            arrayList = new ArrayList(this.f14696v.values());
        }
        return arrayList;
    }

    public boolean o() {
        return j().j();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String action;
        C1281c3 c1281c3R;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            return l();
        }
        if (!action.equals("android.media.browse.MediaBrowserService") || (c1281c3R = r(C1281c3.g.a())) == null) {
            return null;
        }
        f(c1281c3R);
        return c1281c3R.f();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f14693s = new e(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        e eVar = this.f14693s;
        if (eVar != null) {
            eVar.z();
            this.f14693s = null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i10, int i11) {
        String strA;
        if (intent == null) {
            return 1;
        }
        C1365n c1365nH = h();
        Uri data = intent.getData();
        C1281c3 c1281c3K = data != null ? C1281c3.k(data) : null;
        if (c1365nH.e(intent)) {
            if (c1281c3K == null) {
                c1281c3K = r(C1281c3.g.a());
                if (c1281c3K == null) {
                    return 1;
                }
                f(c1281c3K);
            }
            final D3 d3E = c1281c3K.e();
            d3E.X().post(new Runnable() { // from class: R2.P4
                @Override // java.lang.Runnable
                public final void run() {
                    R4.a(d3E, intent);
                }
            });
        } else {
            if (c1281c3K == null || !c1365nH.d(intent) || (strA = c1365nH.a(intent)) == null) {
                return 1;
            }
            j().k(c1281c3K, strA, c1365nH.b(intent));
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (o() && n()) {
            return;
        }
        u();
    }

    public final boolean p(C1281c3 c1281c3) {
        boolean zContainsKey;
        synchronized (this.f14691q) {
            zContainsKey = this.f14696v.containsKey(c1281c3.d());
        }
        return zContainsKey;
    }

    public abstract C1281c3 r(C1281c3.g gVar);

    public abstract void s(C1281c3 c1281c3, boolean z10);

    boolean t(C1281c3 c1281c3, boolean z10) {
        try {
            s(c1281c3, j().o(z10));
            return true;
        } catch (IllegalStateException e10) {
            if (Build.VERSION.SDK_INT < 31 || !b.a(e10)) {
                throw e10;
            }
            AbstractC0899v.e("MSessionService", "Failed to start foreground", e10);
            q();
            return false;
        }
    }

    public void u() {
        j().g();
        List listM = m();
        for (int i10 = 0; i10 < listM.size(); i10++) {
            ((C1281c3) listM.get(i10)).j().H(false);
        }
        stopSelf();
    }

    public final void v(final C1281c3 c1281c3) {
        AbstractC0879a.f(c1281c3, "session must not be null");
        synchronized (this.f14691q) {
            AbstractC0879a.b(this.f14696v.containsKey(c1281c3.d()), "session not found");
            this.f14696v.remove(c1281c3.d());
        }
        G1.Y.f1(this.f14692r, new Runnable() { // from class: R2.Q4
            @Override // java.lang.Runnable
            public final void run() {
                R4.d(this.f14675q, c1281c3);
            }
        });
    }
}
