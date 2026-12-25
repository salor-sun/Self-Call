package Rc;

import Na.AbstractC1199u;
import Sc.k;
import Sc.l;
import Sc.m;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0217a f15583e = new C0217a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f15584f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f15585d;

    /* JADX INFO: renamed from: Rc.a$a, reason: collision with other inner class name */
    public static final class C0217a {
        public /* synthetic */ C0217a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f15584f;
        }

        private C0217a() {
        }
    }

    static {
        f15584f = j.f15613a.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List listQ = AbstractC1199u.q(Sc.c.f16411a.a(), new l(Sc.h.f16419f.d()), new l(k.f16433a.a()), new l(Sc.i.f16427a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((m) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.f15585d = arrayList;
    }

    @Override // Rc.j
    public Uc.c c(X509TrustManager x509TrustManager) {
        n.g(x509TrustManager, "trustManager");
        Sc.d dVarA = Sc.d.f16412d.a(x509TrustManager);
        return dVarA != null ? dVarA : super.c(x509TrustManager);
    }

    @Override // Rc.j
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object next;
        n.g(sSLSocket, "sslSocket");
        n.g(list, "protocols");
        Iterator it = this.f15585d.iterator();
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
    public String h(SSLSocket sSLSocket) {
        Object next;
        n.g(sSLSocket, "sslSocket");
        Iterator it = this.f15585d.iterator();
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
    public boolean j(String str) {
        n.g(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
