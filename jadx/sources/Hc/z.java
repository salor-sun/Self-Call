package Hc;

import Na.AbstractC1199u;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class z implements Cloneable, InterfaceC0921e.a {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final b f7165U = new b(null);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final List f7166V = Ic.e.w(A.HTTP_2, A.HTTP_1_1);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final List f7167W = Ic.e.w(l.f7055i, l.f7057k);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C0919c f7168A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final q f7169B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Proxy f7170C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ProxySelector f7171D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final InterfaceC0918b f7172E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final SocketFactory f7173F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final SSLSocketFactory f7174G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final X509TrustManager f7175H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final List f7176I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final List f7177J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final HostnameVerifier f7178K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final C0923g f7179L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Uc.c f7180M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final int f7181N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final int f7182O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final int f7183P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final int f7184Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final int f7185R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final long f7186S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Mc.h f7187T;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p f7188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k f7189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f7190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f7191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r.c f7192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f7193v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final InterfaceC0918b f7194w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f7195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f7196y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final n f7197z;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a() {
            return z.f7167W;
        }

        public final List b() {
            return z.f7166V;
        }

        private b() {
        }
    }

    public z(a aVar) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorG;
        p026bb.n.g(aVar, "builder");
        this.f7188q = aVar.t();
        this.f7189r = aVar.q();
        this.f7190s = Ic.e.V(aVar.z());
        this.f7191t = Ic.e.V(aVar.B());
        this.f7192u = aVar.v();
        this.f7193v = aVar.I();
        this.f7194w = aVar.k();
        this.f7195x = aVar.w();
        this.f7196y = aVar.x();
        this.f7197z = aVar.s();
        this.f7168A = aVar.l();
        this.f7169B = aVar.u();
        this.f7170C = aVar.E();
        if (aVar.E() != null) {
            proxySelectorG = Tc.a.f16980a;
        } else {
            proxySelectorG = aVar.G();
            proxySelectorG = proxySelectorG == null ? ProxySelector.getDefault() : proxySelectorG;
            if (proxySelectorG == null) {
                proxySelectorG = Tc.a.f16980a;
            }
        }
        this.f7171D = proxySelectorG;
        this.f7172E = aVar.F();
        this.f7173F = aVar.K();
        List listR = aVar.r();
        this.f7176I = listR;
        this.f7177J = aVar.D();
        this.f7178K = aVar.y();
        this.f7181N = aVar.m();
        this.f7182O = aVar.p();
        this.f7183P = aVar.H();
        this.f7184Q = aVar.M();
        this.f7185R = aVar.C();
        this.f7186S = aVar.A();
        Mc.h hVarJ = aVar.J();
        this.f7187T = hVarJ == null ? new Mc.h() : hVarJ;
        if (listR == null || !listR.isEmpty()) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (aVar.L() != null) {
                        this.f7174G = aVar.L();
                        Uc.c cVarN = aVar.n();
                        p026bb.n.d(cVarN);
                        this.f7180M = cVarN;
                        X509TrustManager x509TrustManagerN = aVar.N();
                        p026bb.n.d(x509TrustManagerN);
                        this.f7175H = x509TrustManagerN;
                        C0923g c0923gO = aVar.o();
                        p026bb.n.d(cVarN);
                        this.f7179L = c0923gO.e(cVarN);
                    } else {
                        Rc.j.a aVar2 = Rc.j.f15613a;
                        X509TrustManager x509TrustManagerP = aVar2.g().p();
                        this.f7175H = x509TrustManagerP;
                        Rc.j jVarG = aVar2.g();
                        p026bb.n.d(x509TrustManagerP);
                        this.f7174G = jVarG.o(x509TrustManagerP);
                        Uc.c.a aVar3 = Uc.c.f17535a;
                        p026bb.n.d(x509TrustManagerP);
                        Uc.c cVarA = aVar3.a(x509TrustManagerP);
                        this.f7180M = cVarA;
                        C0923g c0923gO2 = aVar.o();
                        p026bb.n.d(cVarA);
                        this.f7179L = c0923gO2.e(cVarA);
                    }
                }
            }
            this.f7174G = null;
            this.f7180M = null;
            this.f7175H = null;
            this.f7179L = C0923g.f6918d;
        } else {
            this.f7174G = null;
            this.f7180M = null;
            this.f7175H = null;
            this.f7179L = C0923g.f6918d;
        }
        R();
    }

    private final void R() {
        List list = this.f7190s;
        p026bb.n.e(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f7190s).toString());
        }
        List list2 = this.f7191t;
        p026bb.n.e(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f7191t).toString());
        }
        List list3 = this.f7176I;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (this.f7174G == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f7180M == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f7175H == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f7174G != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f7180M != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f7175H != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!p026bb.n.c(this.f7179L, C0923g.f6918d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final HostnameVerifier A() {
        return this.f7178K;
    }

    public final List B() {
        return this.f7190s;
    }

    public final long C() {
        return this.f7186S;
    }

    public final List D() {
        return this.f7191t;
    }

    public a E() {
        return new a(this);
    }

    public H F(B b10, I i10) {
        p026bb.n.g(b10, "request");
        p026bb.n.g(i10, "listener");
        Vc.d dVar = new Vc.d(Lc.e.f9245i, b10, i10, new Random(), this.f7185R, null, this.f7186S);
        dVar.o(this);
        return dVar;
    }

    public final int G() {
        return this.f7185R;
    }

    public final List H() {
        return this.f7177J;
    }

    public final Proxy I() {
        return this.f7170C;
    }

    public final InterfaceC0918b K() {
        return this.f7172E;
    }

    public final ProxySelector L() {
        return this.f7171D;
    }

    public final int M() {
        return this.f7183P;
    }

    public final boolean N() {
        return this.f7193v;
    }

    public final SocketFactory O() {
        return this.f7173F;
    }

    public final SSLSocketFactory Q() {
        SSLSocketFactory sSLSocketFactory = this.f7174G;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int S() {
        return this.f7184Q;
    }

    public final X509TrustManager T() {
        return this.f7175H;
    }

    @Override // Hc.InterfaceC0921e.a
    public InterfaceC0921e c(B b10) {
        p026bb.n.g(b10, "request");
        return new Mc.e(this, b10, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final int d() {
        return this.f7181N;
    }

    public final n e() {
        return this.f7197z;
    }

    public final p f() {
        return this.f7188q;
    }

    public final InterfaceC0918b j() {
        return this.f7194w;
    }

    public final C0919c k() {
        return this.f7168A;
    }

    public final int l() {
        return this.f7181N;
    }

    public final Uc.c m() {
        return this.f7180M;
    }

    public final C0923g n() {
        return this.f7179L;
    }

    public final int o() {
        return this.f7182O;
    }

    public final k p() {
        return this.f7189r;
    }

    public final List q() {
        return this.f7176I;
    }

    public final n r() {
        return this.f7197z;
    }

    public final p t() {
        return this.f7188q;
    }

    public final q u() {
        return this.f7169B;
    }

    public final r.c v() {
        return this.f7192u;
    }

    public final boolean w() {
        return this.f7195x;
    }

    public final boolean x() {
        return this.f7196y;
    }

    public final Mc.h y() {
        return this.f7187T;
    }

    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private int f7198A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private int f7199B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private long f7200C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private Mc.h f7201D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f7202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k f7203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f7204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f7205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r.c f7206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private InterfaceC0918b f7208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private n f7211j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private C0919c f7212k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private q f7213l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Proxy f7214m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private ProxySelector f7215n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private InterfaceC0918b f7216o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private SocketFactory f7217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f7218q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private X509TrustManager f7219r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f7220s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List f7221t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private HostnameVerifier f7222u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private C0923g f7223v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private Uc.c f7224w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f7225x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f7226y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f7227z;

        public a() {
            this.f7202a = new p();
            this.f7203b = new k();
            this.f7204c = new ArrayList();
            this.f7205d = new ArrayList();
            this.f7206e = Ic.e.g(r.f7104b);
            this.f7207f = true;
            InterfaceC0918b interfaceC0918b = InterfaceC0918b.f6858b;
            this.f7208g = interfaceC0918b;
            this.f7209h = true;
            this.f7210i = true;
            this.f7211j = n.f7090b;
            this.f7213l = q.f7101b;
            this.f7216o = interfaceC0918b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            p026bb.n.f(socketFactory, "getDefault()");
            this.f7217p = socketFactory;
            b bVar = z.f7165U;
            this.f7220s = bVar.a();
            this.f7221t = bVar.b();
            this.f7222u = Uc.d.f17536a;
            this.f7223v = C0923g.f6918d;
            this.f7226y = 10000;
            this.f7227z = 10000;
            this.f7198A = 10000;
            this.f7200C = 1024L;
        }

        public final long A() {
            return this.f7200C;
        }

        public final List B() {
            return this.f7205d;
        }

        public final int C() {
            return this.f7199B;
        }

        public final List D() {
            return this.f7221t;
        }

        public final Proxy E() {
            return this.f7214m;
        }

        public final InterfaceC0918b F() {
            return this.f7216o;
        }

        public final ProxySelector G() {
            return this.f7215n;
        }

        public final int H() {
            return this.f7227z;
        }

        public final boolean I() {
            return this.f7207f;
        }

        public final Mc.h J() {
            return this.f7201D;
        }

        public final SocketFactory K() {
            return this.f7217p;
        }

        public final SSLSocketFactory L() {
            return this.f7218q;
        }

        public final int M() {
            return this.f7198A;
        }

        public final X509TrustManager N() {
            return this.f7219r;
        }

        public final a O(List list) {
            p026bb.n.g(list, "protocols");
            List listW0 = AbstractC1199u.W0(list);
            A a10 = A.H2_PRIOR_KNOWLEDGE;
            if (!listW0.contains(a10) && !listW0.contains(A.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listW0).toString());
            }
            if (listW0.contains(a10) && listW0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listW0).toString());
            }
            if (listW0.contains(A.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listW0).toString());
            }
            p026bb.n.e(listW0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (listW0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listW0.remove(A.SPDY_3);
            if (!p026bb.n.c(listW0, this.f7221t)) {
                this.f7201D = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(listW0);
            p026bb.n.f(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            this.f7221t = listUnmodifiableList;
            return this;
        }

        public final a P(long j10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "unit");
            this.f7227z = Ic.e.k("timeout", j10, timeUnit);
            return this;
        }

        public final a Q(long j10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "unit");
            this.f7198A = Ic.e.k("timeout", j10, timeUnit);
            return this;
        }

        public final a a(v vVar) {
            p026bb.n.g(vVar, "interceptor");
            this.f7204c.add(vVar);
            return this;
        }

        public final a b(v vVar) {
            p026bb.n.g(vVar, "interceptor");
            this.f7205d.add(vVar);
            return this;
        }

        public final z c() {
            return new z(this);
        }

        public final a d(C0919c c0919c) {
            this.f7212k = c0919c;
            return this;
        }

        public final a e(long j10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "unit");
            this.f7225x = Ic.e.k("timeout", j10, timeUnit);
            return this;
        }

        public final a f(long j10, TimeUnit timeUnit) {
            p026bb.n.g(timeUnit, "unit");
            this.f7226y = Ic.e.k("timeout", j10, timeUnit);
            return this;
        }

        public final a g(n nVar) {
            p026bb.n.g(nVar, "cookieJar");
            this.f7211j = nVar;
            return this;
        }

        public final a h(r rVar) {
            p026bb.n.g(rVar, "eventListener");
            this.f7206e = Ic.e.g(rVar);
            return this;
        }

        public final a i(boolean z10) {
            this.f7209h = z10;
            return this;
        }

        public final a j(boolean z10) {
            this.f7210i = z10;
            return this;
        }

        public final InterfaceC0918b k() {
            return this.f7208g;
        }

        public final C0919c l() {
            return this.f7212k;
        }

        public final int m() {
            return this.f7225x;
        }

        public final Uc.c n() {
            return this.f7224w;
        }

        public final C0923g o() {
            return this.f7223v;
        }

        public final int p() {
            return this.f7226y;
        }

        public final k q() {
            return this.f7203b;
        }

        public final List r() {
            return this.f7220s;
        }

        public final n s() {
            return this.f7211j;
        }

        public final p t() {
            return this.f7202a;
        }

        public final q u() {
            return this.f7213l;
        }

        public final r.c v() {
            return this.f7206e;
        }

        public final boolean w() {
            return this.f7209h;
        }

        public final boolean x() {
            return this.f7210i;
        }

        public final HostnameVerifier y() {
            return this.f7222u;
        }

        public final List z() {
            return this.f7204c;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(z zVar) {
            this();
            p026bb.n.g(zVar, "okHttpClient");
            this.f7202a = zVar.t();
            this.f7203b = zVar.p();
            AbstractC1199u.B(this.f7204c, zVar.B());
            AbstractC1199u.B(this.f7205d, zVar.D());
            this.f7206e = zVar.v();
            this.f7207f = zVar.N();
            this.f7208g = zVar.j();
            this.f7209h = zVar.w();
            this.f7210i = zVar.x();
            this.f7211j = zVar.r();
            this.f7212k = zVar.k();
            this.f7213l = zVar.u();
            this.f7214m = zVar.I();
            this.f7215n = zVar.L();
            this.f7216o = zVar.K();
            this.f7217p = zVar.O();
            this.f7218q = zVar.f7174G;
            this.f7219r = zVar.T();
            this.f7220s = zVar.q();
            this.f7221t = zVar.H();
            this.f7222u = zVar.A();
            this.f7223v = zVar.n();
            this.f7224w = zVar.m();
            this.f7225x = zVar.l();
            this.f7226y = zVar.o();
            this.f7227z = zVar.M();
            this.f7198A = zVar.S();
            this.f7199B = zVar.G();
            this.f7200C = zVar.C();
            this.f7201D = zVar.y();
        }
    }

    public z() {
        this(new a());
    }
}
