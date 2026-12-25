package Sc;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16433a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.a f16434b = new a();

    public static final class a implements l.a {
        a() {
        }

        @Override // Sc.l.a
        public boolean a(SSLSocket sSLSocket) {
            p026bb.n.g(sSLSocket, "sslSocket");
            return Rc.d.f15595e.c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // Sc.l.a
        public m b(SSLSocket sSLSocket) {
            p026bb.n.g(sSLSocket, "sslSocket");
            return new k();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l.a a() {
            return k.f16434b;
        }

        private b() {
        }
    }

    @Override // Sc.m
    public boolean a(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // Sc.m
    public boolean b() {
        return Rc.d.f15595e.c();
    }

    @Override // Sc.m
    public String c(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // Sc.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        p026bb.n.g(sSLSocket, "sslSocket");
        p026bb.n.g(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) Rc.j.f15613a.b(list).toArray(new String[0]));
        }
    }
}
