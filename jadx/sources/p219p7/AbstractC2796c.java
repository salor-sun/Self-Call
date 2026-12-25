package p219p7;

import android.accounts.Account;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p177m7.C2661a;
import p177m7.C2663c;
import p177m7.j;

/* JADX INFO: renamed from: p7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2796c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f41242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f41243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f41245e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f0 f41247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f41248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f41249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC2801h f41250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f41251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f41252l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC2804k f41255o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected InterfaceC0547c f41256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f41257q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private T f41259s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f41261u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f41262v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f41263w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f41264x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f41265y;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final C2663c[] f41237E = new C2663c[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f41236D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f41246f = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f41253m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f41254n = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f41258r = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f41260t = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C2661a f41266z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f41238A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile W f41239B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected AtomicInteger f41240C = new AtomicInteger(0);

    /* JADX INFO: renamed from: p7.c$a */
    public interface a {
        void t(Bundle bundle);

        void x(int i10);
    }

    /* JADX INFO: renamed from: p7.c$b */
    public interface b {
        void z(C2661a c2661a);
    }

    /* JADX INFO: renamed from: p7.c$c, reason: collision with other inner class name */
    public interface InterfaceC0547c {
        void c(C2661a c2661a);
    }

    /* JADX INFO: renamed from: p7.c$d */
    protected class d implements InterfaceC0547c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2796c f41267a;

        public d(AbstractC2796c abstractC2796c) {
            Objects.requireNonNull(abstractC2796c);
            this.f41267a = abstractC2796c;
        }

        @Override // p219p7.AbstractC2796c.InterfaceC0547c
        public final void c(C2661a c2661a) {
            if (c2661a.f()) {
                AbstractC2796c abstractC2796c = this.f41267a;
                abstractC2796c.e(null, abstractC2796c.A());
            } else {
                AbstractC2796c abstractC2796c2 = this.f41267a;
                if (abstractC2796c2.b0() != null) {
                    abstractC2796c2.b0().z(c2661a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: p7.c$e */
    public interface e {
        void a();
    }

    protected AbstractC2796c(Context context, Looper looper, AbstractC2801h abstractC2801h, j jVar, int i10, a aVar, b bVar, String str) {
        AbstractC2807n.g(context, "Context must not be null");
        this.f41248h = context;
        AbstractC2807n.g(looper, "Looper must not be null");
        this.f41249i = looper;
        AbstractC2807n.g(abstractC2801h, "Supervisor must not be null");
        this.f41250j = abstractC2801h;
        AbstractC2807n.g(jVar, "API availability must not be null");
        this.f41251k = jVar;
        this.f41252l = new P(this, looper);
        this.f41263w = i10;
        this.f41261u = aVar;
        this.f41262v = bVar;
        this.f41264x = str;
    }

    private final void f0(int i10, IInterface iInterface) {
        f0 f0Var;
        AbstractC2807n.a((i10 == 4) == (iInterface != null));
        synchronized (this.f41253m) {
            try {
                this.f41260t = i10;
                this.f41257q = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    T t10 = this.f41259s;
                    if (t10 != null) {
                        AbstractC2801h abstractC2801h = this.f41250j;
                        String strA = this.f41247g.a();
                        AbstractC2807n.f(strA);
                        abstractC2801h.d(strA, this.f41247g.b(), 4225, t10, Q(), this.f41247g.c());
                        this.f41259s = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    T t11 = this.f41259s;
                    if (t11 != null && (f0Var = this.f41247g) != null) {
                        String strA2 = f0Var.a();
                        String strB = f0Var.b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strA2).length() + 70 + String.valueOf(strB).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(strA2);
                        sb2.append(" on ");
                        sb2.append(strB);
                        Log.e("GmsClient", sb2.toString());
                        AbstractC2801h abstractC2801h2 = this.f41250j;
                        String strA3 = this.f41247g.a();
                        AbstractC2807n.f(strA3);
                        abstractC2801h2.d(strA3, this.f41247g.b(), 4225, t11, Q(), this.f41247g.c());
                        this.f41240C.incrementAndGet();
                    }
                    T t12 = new T(this, this.f41240C.get());
                    this.f41259s = t12;
                    f0 f0Var2 = (this.f41260t != 3 || z() == null) ? new f0(E(), D(), false, 4225, G()) : new f0(w().getPackageName(), z(), true, 4225, false);
                    this.f41247g = f0Var2;
                    if (f0Var2.c() && m() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f41247g.a())));
                    }
                    AbstractC2801h abstractC2801h3 = this.f41250j;
                    String strA4 = this.f41247g.a();
                    AbstractC2807n.f(strA4);
                    C2661a c2661aC = abstractC2801h3.c(new a0(strA4, this.f41247g.b(), 4225, this.f41247g.c()), t12, Q(), u());
                    if (!c2661aC.f()) {
                        String strA5 = this.f41247g.a();
                        String strB2 = this.f41247g.b();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strA5).length() + 34 + String.valueOf(strB2).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(strA5);
                        sb3.append(" on ");
                        sb3.append(strB2);
                        Log.w("GmsClient", sb3.toString());
                        int iB = c2661aC.b() == -1 ? 16 : c2661aC.b();
                        if (c2661aC.d() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c2661aC.d());
                        }
                        R(iB, bundle, this.f41240C.get());
                    }
                } else if (i10 == 4) {
                    AbstractC2807n.f(iInterface);
                    I(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract Set A();

    public final IInterface B() {
        IInterface iInterface;
        synchronized (this.f41253m) {
            try {
                if (this.f41260t == 5) {
                    throw new DeadObjectException();
                }
                p();
                IInterface iInterface2 = this.f41257q;
                AbstractC2807n.g(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String C();

    protected abstract String D();

    protected String E() {
        return "com.google.android.gms";
    }

    public C2798e F() {
        W w10 = this.f41239B;
        if (w10 == null) {
            return null;
        }
        return w10.f41223t;
    }

    protected boolean G() {
        return m() >= 211700000;
    }

    public boolean H() {
        return this.f41239B != null;
    }

    protected void I(IInterface iInterface) {
        this.f41243c = System.currentTimeMillis();
    }

    protected void J(C2661a c2661a) {
        this.f41244d = c2661a.b();
        this.f41245e = System.currentTimeMillis();
    }

    protected void K(int i10) {
        this.f41241a = i10;
        this.f41242b = System.currentTimeMillis();
    }

    protected void L(int i10, IBinder iBinder, Bundle bundle, int i11) {
        U u10 = new U(this, i10, iBinder, bundle);
        Handler handler = this.f41252l;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, u10));
    }

    public boolean M() {
        return false;
    }

    public void N(String str) {
        this.f41265y = str;
    }

    public void O(int i10) {
        int i11 = this.f41240C.get();
        Handler handler = this.f41252l;
        handler.sendMessage(handler.obtainMessage(6, i11, i10));
    }

    public boolean P() {
        return false;
    }

    protected final String Q() {
        String str = this.f41264x;
        return str == null ? this.f41248h.getClass().getName() : str;
    }

    protected final void R(int i10, Bundle bundle, int i11) {
        V v10 = new V(this, i10, bundle);
        Handler handler = this.f41252l;
        handler.sendMessage(handler.obtainMessage(7, i11, -1, v10));
    }

    final /* synthetic */ void S(W w10) {
        this.f41239B = w10;
        if (P()) {
            C2798e c2798e = w10.f41223t;
            C2808o.b().c(c2798e == null ? null : c2798e.f());
        }
    }

    final /* synthetic */ void T(int i10, IInterface iInterface) {
        f0(i10, null);
    }

    final /* synthetic */ boolean U(int i10, int i11, IInterface iInterface) {
        synchronized (this.f41253m) {
            try {
                if (this.f41260t != i10) {
                    return false;
                }
                f0(i11, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void V(int i10) {
        int i11;
        int i12;
        synchronized (this.f41253m) {
            i11 = this.f41260t;
        }
        if (i11 == 3) {
            this.f41238A = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = this.f41252l;
        handler.sendMessage(handler.obtainMessage(i12, this.f41240C.get(), 16));
    }

    final /* synthetic */ boolean W() {
        if (this.f41238A || TextUtils.isEmpty(C()) || TextUtils.isEmpty(z())) {
            return false;
        }
        try {
            Class.forName(C());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    final /* synthetic */ Object X() {
        return this.f41254n;
    }

    final /* synthetic */ void Y(InterfaceC2804k interfaceC2804k) {
        this.f41255o = interfaceC2804k;
    }

    final /* synthetic */ ArrayList Z() {
        return this.f41258r;
    }

    public void a(String str) {
        this.f41246f = str;
        f();
    }

    final /* synthetic */ a a0() {
        return this.f41261u;
    }

    final /* synthetic */ b b0() {
        return this.f41262v;
    }

    public boolean c() {
        boolean z10;
        synchronized (this.f41253m) {
            int i10 = this.f41260t;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    final /* synthetic */ C2661a c0() {
        return this.f41266z;
    }

    public String d() {
        f0 f0Var;
        if (!p0() || (f0Var = this.f41247g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return f0Var.b();
    }

    final /* synthetic */ void d0(C2661a c2661a) {
        this.f41266z = c2661a;
    }

    public void e(InterfaceC2802i interfaceC2802i, Set set) {
        Bundle bundleY = y();
        String str = Build.VERSION.SDK_INT < 31 ? this.f41265y : this.f41265y;
        int i10 = this.f41263w;
        int i11 = j.f39374a;
        Scope[] scopeArr = C2799f.f41298E;
        Bundle bundle = new Bundle();
        C2663c[] c2663cArr = C2799f.f41299F;
        C2799f c2799f = new C2799f(6, i10, i11, null, null, scopeArr, bundle, null, c2663cArr, c2663cArr, true, 0, false, str);
        c2799f.f41307t = this.f41248h.getPackageName();
        c2799f.f41310w = bundleY;
        if (set != null) {
            c2799f.f41309v = (Scope[]) set.toArray(new Scope[0]);
        }
        if (i()) {
            Account accountS = s();
            if (accountS == null) {
                accountS = new Account("<<default account>>", "com.google");
            }
            c2799f.f41311x = accountS;
            if (interfaceC2802i != null) {
                c2799f.f41308u = interfaceC2802i.asBinder();
            }
        } else if (M()) {
            c2799f.f41311x = s();
        }
        c2799f.f41312y = f41237E;
        c2799f.f41313z = t();
        if (P()) {
            c2799f.f41302C = true;
        }
        try {
            synchronized (this.f41254n) {
                try {
                    InterfaceC2804k interfaceC2804k = this.f41255o;
                    if (interfaceC2804k != null) {
                        interfaceC2804k.w1(new S(this, this.f41240C.get()), c2799f);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            O(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            L(8, null, null, this.f41240C.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            L(8, null, null, this.f41240C.get());
        }
    }

    final /* synthetic */ boolean e0() {
        return this.f41238A;
    }

    public void f() {
        this.f41240C.incrementAndGet();
        ArrayList arrayList = this.f41258r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Q) arrayList.get(i10)).d();
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f41254n) {
            this.f41255o = null;
        }
        f0(1, null);
    }

    public void g(InterfaceC0547c interfaceC0547c) {
        AbstractC2807n.g(interfaceC0547c, "Connection progress callbacks cannot be null.");
        this.f41256p = interfaceC0547c;
        f0(2, null);
    }

    public boolean h() {
        return true;
    }

    public boolean i() {
        return false;
    }

    public void k(e eVar) {
        eVar.a();
    }

    public abstract int m();

    public final C2663c[] n() {
        W w10 = this.f41239B;
        if (w10 == null) {
            return null;
        }
        return w10.f41221r;
    }

    public String o() {
        return this.f41246f;
    }

    protected final void p() {
        if (!p0()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public boolean p0() {
        boolean z10;
        synchronized (this.f41253m) {
            z10 = this.f41260t == 4;
        }
        return z10;
    }

    protected abstract IInterface q(IBinder iBinder);

    protected boolean r() {
        return false;
    }

    public abstract Account s();

    public C2663c[] t() {
        return f41237E;
    }

    protected abstract Executor u();

    public Bundle v() {
        return null;
    }

    public final Context w() {
        return this.f41248h;
    }

    public int x() {
        return this.f41263w;
    }

    protected abstract Bundle y();

    protected String z() {
        return null;
    }
}
