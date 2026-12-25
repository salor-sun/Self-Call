package Sc;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16427a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.a f16428b = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // Sc.l.a
        public boolean a(SSLSocket sSLSocket) {
            p026bb.n.g(sSLSocket, "sslSocket");
            Rc.c.f15592e.b();
            return false;
        }

        @Override // Sc.l.a
        public m b(SSLSocket sSLSocket) {
            p026bb.n.g(sSLSocket, "sslSocket");
            return new i();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l.a a() {
            return i.f16428b;
        }

        private b() {
        }
    }

    @Override // Sc.m
    public boolean a(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        return false;
    }

    @Override // Sc.m
    public boolean b() {
        return Rc.c.f15592e.b();
    }

    @Override // Sc.m
    public String c(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : p026bb.n.c(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // Sc.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        p026bb.n.g(sSLSocket, "sslSocket");
        p026bb.n.g(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((String[]) Rc.j.f15613a.b(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
