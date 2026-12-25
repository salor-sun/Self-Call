package Rc;

import Na.AbstractC1199u;
import Sc.k;
import Sc.l;
import Sc.m;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f15586f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f15587g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Sc.j f15589e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f15587g;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Rc.b$b, reason: collision with other inner class name */
    public static final class C0218b implements Uc.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f15590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f15591b;

        public C0218b(X509TrustManager x509TrustManager, Method method) {
            n.g(x509TrustManager, "trustManager");
            n.g(method, "findByIssuerAndSignatureMethod");
            this.f15590a = x509TrustManager;
            this.f15591b = method;
        }

        @Override // Uc.e
        public X509Certificate a(X509Certificate x509Certificate) {
            n.g(x509Certificate, "cert");
            try {
                Object objInvoke = this.f15591b.invoke(this.f15590a, x509Certificate);
                n.e(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0218b)) {
                return false;
            }
            C0218b c0218b = (C0218b) obj;
            return n.c(this.f15590a, c0218b.f15590a) && n.c(this.f15591b, c0218b.f15591b);
        }

        public int hashCode() {
            return (this.f15590a.hashCode() * 31) + this.f15591b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f15590a + ", findByIssuerAndSignatureMethod=" + this.f15591b + ')';
        }
    }

    static {
        boolean z10 = false;
        if (j.f15613a.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f15587g = z10;
    }

    public b() {
        List listQ = AbstractC1199u.q(Sc.n.a.b(Sc.n.f16437j, null, 1, null), new l(Sc.h.f16419f.d()), new l(k.f16433a.a()), new l(Sc.i.f16427a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f15588d = arrayList;
        this.f15589e = Sc.j.f16429d.a();
    }

    @Override // Rc.j
    public Uc.c c(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        Sc.d dVarA = Sc.d.f16412d.a(x509TrustManager);
        return dVarA != null ? dVarA : super.c(x509TrustManager);
    }

    @Override // Rc.j
    public Uc.e d(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            n.f(declaredMethod, "method");
            return new C0218b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // Rc.j
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object next;
        n.g(sSLSocket, "sslSocket");
        n.g(list, "protocols");
        Iterator it = this.f15588d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).a(sSLSocket));
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sSLSocket, str, list);
        }
    }

    @Override // Rc.j
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i10) throws IOException {
        n.g(socket, "socket");
        n.g(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // Rc.j
    public String h(SSLSocket sSLSocket) {
        Object next;
        n.g(sSLSocket, "sslSocket");
        Iterator it = this.f15588d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((m) next).a(sSLSocket));
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sSLSocket);
        }
        return null;
    }

    @Override // Rc.j
    public Object i(String str) {
        n.g(str, "closer");
        return this.f15589e.a(str);
    }

    @Override // Rc.j
    public boolean j(String str) {
        n.g(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // Rc.j
    public void m(String str, Object obj) {
        n.g(str, "message");
        if (this.f15589e.b(obj)) {
            return;
        }
        j.l(this, str, 5, null, 4, null);
    }
}
