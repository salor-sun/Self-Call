package Rc;

import Hc.A;
import Hc.z;
import Na.AbstractC1199u;
import Wc.C1573h;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile j f15614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f15615c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final j d() {
            Sc.e.f16415a.b();
            j jVarA = Rc.a.f15583e.a();
            if (jVarA != null) {
                return jVarA;
            }
            j jVarA2 = b.f15586f.a();
            n.d(jVarA2);
            return jVarA2;
        }

        private final j e() {
            i iVarA;
            c cVarA;
            d dVarB;
            if (j() && (dVarB = d.f15595e.b()) != null) {
                return dVarB;
            }
            if (i() && (cVarA = c.f15592e.a()) != null) {
                return cVarA;
            }
            if (k() && (iVarA = i.f15610e.a()) != null) {
                return iVarA;
            }
            h hVarA = h.f15608d.a();
            if (hVarA != null) {
                return hVarA;
            }
            j jVarA = e.f15599i.a();
            return jVarA != null ? jVarA : new j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            return n.c("BC", Security.getProviders()[0].getName());
        }

        private final boolean j() {
            return n.c("Conscrypt", Security.getProviders()[0].getName());
        }

        private final boolean k() {
            return n.c("OpenJSSE", Security.getProviders()[0].getName());
        }

        public final List b(List list) {
            n.g(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((A) obj) != A.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((A) it.next()).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List list) {
            n.g(list, "protocols");
            C1573h c1573h = new C1573h();
            for (String str : b(list)) {
                c1573h.writeByte(str.length());
                c1573h.O(str);
            }
            return c1573h.s0();
        }

        public final j g() {
            return j.f15614b;
        }

        public final boolean h() {
            return n.c("Dalvik", System.getProperty("java.vm.name"));
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f15613a = aVar;
        f15614b = aVar.f();
        f15615c = Logger.getLogger(z.class.getName());
    }

    public static /* synthetic */ void l(j jVar, String str, int i10, Throwable th, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i11 & 2) != 0) {
            i10 = 4;
        }
        if ((i11 & 4) != 0) {
            th = null;
        }
        jVar.k(str, i10, th);
    }

    public void b(SSLSocket sSLSocket) {
        n.g(sSLSocket, "sslSocket");
    }

    public Uc.c c(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        return new Uc.a(d(x509TrustManager));
    }

    public Uc.e d(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        n.f(acceptedIssuers, "trustManager.acceptedIssuers");
        return new Uc.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List list) {
        n.g(sSLSocket, "sslSocket");
        n.g(list, "protocols");
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
        n.g(socket, "socket");
        n.g(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i10);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        n.g(sSLSocket, "sslSocket");
        return null;
    }

    public Object i(String str) {
        n.g(str, "closer");
        if (f15615c.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        n.g(str, "hostname");
        return true;
    }

    public void k(String str, int i10, Throwable th) {
        n.g(str, "message");
        f15615c.log(i10 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void m(String str, Object obj) {
        n.g(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        k(str, 5, (Throwable) obj);
    }

    public SSLContext n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        n.f(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        try {
            SSLContext sSLContextN = n();
            sSLContextN.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextN.getSocketFactory();
            n.f(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        n.d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                n.e(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        n.f(string, "toString(this)");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        n.f(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
