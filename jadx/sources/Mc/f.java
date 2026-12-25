package Mc;

import Hc.A;
import Hc.B;
import Hc.C0917a;
import Hc.C0923g;
import Hc.D;
import Hc.F;
import Hc.InterfaceC0921e;
import Hc.l;
import Hc.r;
import Hc.s;
import Hc.u;
import Hc.z;
import Na.AbstractC1199u;
import Pc.m;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.b0;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Pc.f.c implements Hc.j {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f11019t = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f11020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f11021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f11022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Socket f11023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s f11024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A f11025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Pc.f f11026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private InterfaceC1575j f11027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC1574i f11028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11030m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11031n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11032o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11033p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11034q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f11035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11036s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11037a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11037a = iArr;
        }
    }

    static final class c extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ C0923g f11038r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ s f11039s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ C0917a f11040t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C0923g c0923g, s sVar, C0917a c0917a) {
            super(0);
            this.f11038r = c0923g;
            this.f11039s = sVar;
            this.f11040t = c0917a;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            Uc.c cVarD = this.f11038r.d();
            n.d(cVarD);
            return cVarD.a(this.f11039s.d(), this.f11040t.l().h());
        }
    }

    static final class d extends p implements p012ab.a {
        d() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            s sVar = f.this.f11024g;
            n.d(sVar);
            List<Certificate> listD = sVar.d();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listD, 10));
            for (Certificate certificate : listD) {
                n.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public static final class e extends Vc.d.AbstractC0260d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Mc.c f11042t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InterfaceC1575j interfaceC1575j, InterfaceC1574i interfaceC1574i, Mc.c cVar) {
            super(true, interfaceC1575j, interfaceC1574i);
            this.f11042t = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f11042t.a(-1L, true, true, null);
        }
    }

    public f(g gVar, F f10) {
        n.g(gVar, "connectionPool");
        n.g(f10, "route");
        this.f11020c = gVar;
        this.f11021d = f10;
        this.f11034q = 1;
        this.f11035r = new ArrayList();
        this.f11036s = Long.MAX_VALUE;
    }

    private final boolean B(List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F f10 = (F) it.next();
            Proxy.Type type = f10.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f11021d.b().type() == type2 && n.c(this.f11021d.d(), f10.d())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int i10) throws SocketException {
        Socket socket = this.f11023f;
        n.d(socket);
        InterfaceC1575j interfaceC1575j = this.f11027j;
        n.d(interfaceC1575j);
        InterfaceC1574i interfaceC1574i = this.f11028k;
        n.d(interfaceC1574i);
        socket.setSoTimeout(0);
        Pc.f fVarA = new Pc.f.a(true, Lc.e.f9245i).q(socket, this.f11021d.a().l().h(), interfaceC1575j, interfaceC1574i).k(this).l(i10).a();
        this.f11026i = fVarA;
        this.f11034q = Pc.f.f12974S.a().d();
        Pc.f.i1(fVarA, false, null, 3, null);
    }

    private final boolean G(u uVar) {
        s sVar;
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        u uVarL = this.f11021d.a().l();
        if (uVar.m() != uVarL.m()) {
            return false;
        }
        if (n.c(uVar.h(), uVarL.h())) {
            return true;
        }
        if (!this.f11030m && (sVar = this.f11024g) != null) {
            n.d(sVar);
            if (e(uVar, sVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(u uVar, s sVar) {
        List listD = sVar.d();
        if (!listD.isEmpty()) {
            Uc.d dVar = Uc.d.f17536a;
            String strH = uVar.h();
            Object obj = listD.get(0);
            n.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(strH, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i10, int i11, InterfaceC0921e interfaceC0921e, r rVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyB = this.f11021d.b();
        C0917a c0917aA = this.f11021d.a();
        Proxy.Type type = proxyB.type();
        int i12 = type == null ? -1 : b.f11037a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = c0917aA.j().createSocket();
            n.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyB);
        }
        this.f11022e = socketCreateSocket;
        rVar.j(interfaceC0921e, this.f11021d.d(), proxyB);
        socketCreateSocket.setSoTimeout(i11);
        try {
            Rc.j.f15613a.g().f(socketCreateSocket, this.f11021d.d(), i10);
            try {
                this.f11027j = K.d(K.m(socketCreateSocket));
                this.f11028k = K.c(K.i(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (n.c(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f11021d.d());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void i(Mc.b bVar) throws Throwable {
        C0917a c0917aA = this.f11021d.a();
        SSLSocketFactory sSLSocketFactoryK = c0917aA.k();
        SSLSocket sSLSocket = null;
        try {
            n.d(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f11022e, c0917aA.l().h(), c0917aA.l().m(), true);
            n.e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                l lVarA = bVar.a(sSLSocket2);
                if (lVarA.h()) {
                    Rc.j.f15613a.g().e(sSLSocket2, c0917aA.l().h(), c0917aA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                s.a aVar = s.f7105e;
                n.f(session, "sslSocketSession");
                s sVarB = aVar.b(session);
                HostnameVerifier hostnameVerifierE = c0917aA.e();
                n.d(hostnameVerifierE);
                if (hostnameVerifierE.verify(c0917aA.l().h(), session)) {
                    C0923g c0923gA = c0917aA.a();
                    n.d(c0923gA);
                    this.f11024g = new s(sVarB.e(), sVarB.a(), sVarB.c(), new c(c0923gA, sVarB, c0917aA));
                    c0923gA.b(c0917aA.l().h(), new d());
                    String strH = lVarA.h() ? Rc.j.f15613a.g().h(sSLSocket2) : null;
                    this.f11023f = sSLSocket2;
                    this.f11027j = K.d(K.m(sSLSocket2));
                    this.f11028k = K.c(K.i(sSLSocket2));
                    this.f11025h = strH != null ? A.f6775r.a(strH) : A.HTTP_1_1;
                    Rc.j.f15613a.g().b(sSLSocket2);
                    return;
                }
                List listD = sVarB.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c0917aA.l().h() + " not verified (no certificates)");
                }
                Object obj = listD.get(0);
                n.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                throw new SSLPeerUnverifiedException(q.l("\n              |Hostname " + c0917aA.l().h() + " not verified:\n              |    certificate: " + C0923g.f6917c.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + Uc.d.f17536a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Rc.j.f15613a.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    Ic.e.n(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i10, int i11, int i12, InterfaceC0921e interfaceC0921e, r rVar) throws IOException {
        B bL = l();
        u uVarN = bL.n();
        for (int i13 = 0; i13 < 21; i13++) {
            h(i10, i11, interfaceC0921e, rVar);
            bL = k(i11, i12, bL, uVarN);
            if (bL == null) {
                return;
            }
            Socket socket = this.f11022e;
            if (socket != null) {
                Ic.e.n(socket);
            }
            this.f11022e = null;
            this.f11028k = null;
            this.f11027j = null;
            rVar.h(interfaceC0921e, this.f11021d.d(), this.f11021d.b(), null);
        }
    }

    private final B k(int i10, int i11, B b10, u uVar) throws IOException {
        String str = "CONNECT " + Ic.e.T(uVar, true) + " HTTP/1.1";
        while (true) {
            InterfaceC1575j interfaceC1575j = this.f11027j;
            n.d(interfaceC1575j);
            InterfaceC1574i interfaceC1574i = this.f11028k;
            n.d(interfaceC1574i);
            Oc.b bVar = new Oc.b(null, this, interfaceC1575j, interfaceC1574i);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC1575j.g().g(i10, timeUnit);
            interfaceC1574i.g().g(i11, timeUnit);
            bVar.A(b10.g(), str);
            bVar.a();
            D.a aVarE = bVar.e(false);
            n.d(aVarE);
            D dC = aVarE.r(b10).c();
            bVar.z(dC);
            int iZ = dC.z();
            if (iZ == 200) {
                if (interfaceC1575j.f().t0() && interfaceC1574i.f().t0()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iZ != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + dC.z());
            }
            B bA = this.f11021d.a().h().a(this.f11021d, dC);
            if (bA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (q.y("close", D.P(dC, "Connection", null, 2, null), true)) {
                return bA;
            }
            b10 = bA;
        }
    }

    private final B l() {
        B b10 = new B.a().l(this.f11021d.a().l()).g("CONNECT", null).e("Host", Ic.e.T(this.f11021d.a().l(), true)).e("Proxy-Connection", "Keep-Alive").e("User-Agent", "okhttp/4.12.0").b();
        B bA = this.f11021d.a().h().a(this.f11021d, new D.a().r(b10).p(A.HTTP_1_1).g(407).m("Preemptive Authenticate").b(Ic.e.f7743c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return bA == null ? b10 : bA;
    }

    private final void m(Mc.b bVar, int i10, InterfaceC0921e interfaceC0921e, r rVar) throws Throwable {
        if (this.f11021d.a().k() != null) {
            rVar.C(interfaceC0921e);
            i(bVar);
            rVar.B(interfaceC0921e, this.f11024g);
            if (this.f11025h == A.HTTP_2) {
                F(i10);
                return;
            }
            return;
        }
        List listF = this.f11021d.a().f();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(a10)) {
            this.f11023f = this.f11022e;
            this.f11025h = A.HTTP_1_1;
        } else {
            this.f11023f = this.f11022e;
            this.f11025h = a10;
            F(i10);
        }
    }

    public F A() {
        return this.f11021d;
    }

    public final void C(long j10) {
        this.f11036s = j10;
    }

    public final void D(boolean z10) {
        this.f11029l = z10;
    }

    public Socket E() {
        Socket socket = this.f11023f;
        n.d(socket);
        return socket;
    }

    public final synchronized void H(Mc.e eVar, IOException iOException) {
        try {
            n.g(eVar, "call");
            if (iOException instanceof Pc.n) {
                if (((Pc.n) iOException).f13121q == Pc.b.REFUSED_STREAM) {
                    int i10 = this.f11033p + 1;
                    this.f11033p = i10;
                    if (i10 > 1) {
                        this.f11029l = true;
                        this.f11031n++;
                    }
                } else if (((Pc.n) iOException).f13121q != Pc.b.CANCEL || !eVar.J()) {
                    this.f11029l = true;
                    this.f11031n++;
                }
            } else if (!v() || (iOException instanceof Pc.a)) {
                this.f11029l = true;
                if (this.f11032o == 0) {
                    if (iOException != null) {
                        g(eVar.l(), this.f11021d, iOException);
                    }
                    this.f11031n++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Pc.f.c
    public synchronized void a(Pc.f fVar, m mVar) {
        n.g(fVar, "connection");
        n.g(mVar, "settings");
        this.f11034q = mVar.d();
    }

    @Override // Pc.f.c
    public void b(Pc.i iVar) {
        n.g(iVar, "stream");
        iVar.d(Pc.b.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f11022e;
        if (socket != null) {
            Ic.e.n(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[LOOP:0: B:69:0x0092->B:61:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x013f A[SYNTHETIC] */
    public final void f(int i10, int i11, int i12, int i13, boolean z10, InterfaceC0921e interfaceC0921e, r rVar) throws Throwable {
        IOException iOException;
        Socket socket;
        Socket socket2;
        InterfaceC0921e interfaceC0921e2 = interfaceC0921e;
        r rVar2 = rVar;
        n.g(interfaceC0921e2, "call");
        n.g(rVar2, "eventListener");
        if (this.f11025h != null) {
            throw new IllegalStateException("already connected");
        }
        List listB = this.f11021d.a().b();
        Mc.b bVar = new Mc.b(listB);
        if (this.f11021d.a().k() == null) {
            if (!listB.contains(l.f7057k)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strH = this.f11021d.a().l().h();
            if (!Rc.j.f15613a.g().j(strH)) {
                throw new i(new UnknownServiceException("CLEARTEXT communication to " + strH + " not permitted by network security policy"));
            }
        } else if (this.f11021d.a().f().contains(A.H2_PRIOR_KNOWLEDGE)) {
            throw new i(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        i iVar = null;
        while (true) {
            try {
                if (this.f11021d.c()) {
                    r rVar3 = rVar2;
                    InterfaceC0921e interfaceC0921e3 = interfaceC0921e2;
                    try {
                        j(i10, i11, i12, interfaceC0921e3, rVar3);
                        interfaceC0921e2 = interfaceC0921e3;
                        rVar2 = rVar3;
                        try {
                            if (this.f11022e != null) {
                                break;
                            } else {
                                break;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            iOException = e;
                            socket = this.f11023f;
                            if (socket != null) {
                                Ic.e.n(socket);
                            }
                            socket2 = this.f11022e;
                            if (socket2 != null) {
                                Ic.e.n(socket2);
                            }
                            this.f11023f = null;
                            this.f11022e = null;
                            this.f11027j = null;
                            this.f11028k = null;
                            this.f11024g = null;
                            this.f11025h = null;
                            this.f11026i = null;
                            this.f11034q = 1;
                            rVar2.i(interfaceC0921e2, this.f11021d.d(), this.f11021d.b(), null, iOException);
                            if (iVar == null) {
                                iVar = new i(iOException);
                            } else {
                                iVar.a(iOException);
                            }
                            if (z10) {
                                throw iVar;
                            }
                            if (bVar.b(iOException)) {
                                throw iVar;
                            }
                            interfaceC0921e2 = interfaceC0921e;
                            rVar2 = rVar;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        interfaceC0921e2 = interfaceC0921e3;
                        rVar2 = rVar3;
                    }
                } else {
                    h(i10, i11, interfaceC0921e2, rVar2);
                }
                try {
                    m(bVar, i13, interfaceC0921e2, rVar2);
                    rVar2.h(interfaceC0921e2, this.f11021d.d(), this.f11021d.b(), this.f11025h);
                    break;
                } catch (IOException e12) {
                    e = e12;
                    iOException = e;
                    socket = this.f11023f;
                    if (socket != null) {
                        Ic.e.n(socket);
                    }
                    socket2 = this.f11022e;
                    if (socket2 != null) {
                        Ic.e.n(socket2);
                    }
                    this.f11023f = null;
                    this.f11022e = null;
                    this.f11027j = null;
                    this.f11028k = null;
                    this.f11024g = null;
                    this.f11025h = null;
                    this.f11026i = null;
                    this.f11034q = 1;
                    rVar2.i(interfaceC0921e2, this.f11021d.d(), this.f11021d.b(), null, iOException);
                    if (iVar == null) {
                        iVar = new i(iOException);
                    } else {
                        iVar.a(iOException);
                    }
                    if (z10) {
                        throw iVar;
                    }
                    if (bVar.b(iOException)) {
                        throw iVar;
                    }
                    interfaceC0921e2 = interfaceC0921e;
                    rVar2 = rVar;
                }
            } catch (IOException e13) {
                e = e13;
            }
            interfaceC0921e2 = interfaceC0921e;
            rVar2 = rVar;
        }
        if (this.f11021d.c() && this.f11022e == null) {
            throw new i(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f11036s = System.nanoTime();
    }

    public final void g(z zVar, F f10, IOException iOException) {
        n.g(zVar, "client");
        n.g(f10, "failedRoute");
        n.g(iOException, "failure");
        if (f10.b().type() != Proxy.Type.DIRECT) {
            C0917a c0917aA = f10.a();
            c0917aA.i().connectFailed(c0917aA.l().r(), f10.b().address(), iOException);
        }
        zVar.y().b(f10);
    }

    public final List n() {
        return this.f11035r;
    }

    public final long o() {
        return this.f11036s;
    }

    public final boolean p() {
        return this.f11029l;
    }

    public final int q() {
        return this.f11031n;
    }

    public s r() {
        return this.f11024g;
    }

    public final synchronized void s() {
        this.f11032o++;
    }

    public final boolean t(C0917a c0917a, List list) {
        n.g(c0917a, "address");
        if (Ic.e.f7748h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f11035r.size() >= this.f11034q || this.f11029l || !this.f11021d.a().d(c0917a)) {
            return false;
        }
        if (n.c(c0917a.l().h(), A().a().l().h())) {
            return true;
        }
        if (this.f11026i == null || list == null || !B(list) || c0917a.e() != Uc.d.f17536a || !G(c0917a.l())) {
            return false;
        }
        try {
            C0923g c0923gA = c0917a.a();
            n.d(c0923gA);
            String strH = c0917a.l().h();
            s sVarR = r();
            n.d(sVarR);
            c0923gA.a(strH, sVarR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object objA;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f11021d.a().l().h());
        sb2.append(':');
        sb2.append(this.f11021d.a().l().m());
        sb2.append(", proxy=");
        sb2.append(this.f11021d.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f11021d.d());
        sb2.append(" cipherSuite=");
        s sVar = this.f11024g;
        if (sVar == null || (objA = sVar.a()) == null) {
            objA = "none";
        }
        sb2.append(objA);
        sb2.append(" protocol=");
        sb2.append(this.f11025h);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u(boolean z10) {
        long j10;
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f11022e;
        n.d(socket);
        Socket socket2 = this.f11023f;
        n.d(socket2);
        InterfaceC1575j interfaceC1575j = this.f11027j;
        n.d(interfaceC1575j);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Pc.f fVar = this.f11026i;
        if (fVar != null) {
            return fVar.R0(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.f11036s;
        }
        if (j10 < 10000000000L || !z10) {
            return true;
        }
        return Ic.e.G(socket2, interfaceC1575j);
    }

    public final boolean v() {
        return this.f11026i != null;
    }

    public final Nc.d w(z zVar, Nc.g gVar) throws SocketException {
        n.g(zVar, "client");
        n.g(gVar, "chain");
        Socket socket = this.f11023f;
        n.d(socket);
        InterfaceC1575j interfaceC1575j = this.f11027j;
        n.d(interfaceC1575j);
        InterfaceC1574i interfaceC1574i = this.f11028k;
        n.d(interfaceC1574i);
        Pc.f fVar = this.f11026i;
        if (fVar != null) {
            return new Pc.g(zVar, this, gVar, fVar);
        }
        socket.setSoTimeout(gVar.k());
        b0 b0VarG = interfaceC1575j.g();
        long jH = gVar.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b0VarG.g(jH, timeUnit);
        interfaceC1574i.g().g(gVar.j(), timeUnit);
        return new Oc.b(zVar, this, interfaceC1575j, interfaceC1574i);
    }

    public final Vc.d.AbstractC0260d x(Mc.c cVar) throws SocketException {
        n.g(cVar, "exchange");
        Socket socket = this.f11023f;
        n.d(socket);
        InterfaceC1575j interfaceC1575j = this.f11027j;
        n.d(interfaceC1575j);
        InterfaceC1574i interfaceC1574i = this.f11028k;
        n.d(interfaceC1574i);
        socket.setSoTimeout(0);
        z();
        return new e(interfaceC1575j, interfaceC1574i, cVar);
    }

    public final synchronized void y() {
        this.f11030m = true;
    }

    public final synchronized void z() {
        this.f11029l = true;
    }
}
