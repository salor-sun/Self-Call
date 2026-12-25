package Hc;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7103a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f7104b = new a();

    public static final class a extends r {
        a() {
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        r a(InterfaceC0921e interfaceC0921e);
    }

    public void A(InterfaceC0921e interfaceC0921e, D d10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(d10, "response");
    }

    public void B(InterfaceC0921e interfaceC0921e, s sVar) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void C(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void a(InterfaceC0921e interfaceC0921e, D d10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(d10, "cachedResponse");
    }

    public void b(InterfaceC0921e interfaceC0921e, D d10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(d10, "response");
    }

    public void c(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void d(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(iOException, "ioe");
    }

    public void f(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void g(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void h(InterfaceC0921e interfaceC0921e, InetSocketAddress inetSocketAddress, Proxy proxy, A a10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(inetSocketAddress, "inetSocketAddress");
        p026bb.n.g(proxy, "proxy");
    }

    public void i(InterfaceC0921e interfaceC0921e, InetSocketAddress inetSocketAddress, Proxy proxy, A a10, IOException iOException) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(inetSocketAddress, "inetSocketAddress");
        p026bb.n.g(proxy, "proxy");
        p026bb.n.g(iOException, "ioe");
    }

    public void j(InterfaceC0921e interfaceC0921e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(inetSocketAddress, "inetSocketAddress");
        p026bb.n.g(proxy, "proxy");
    }

    public void k(InterfaceC0921e interfaceC0921e, j jVar) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(jVar, "connection");
    }

    public void l(InterfaceC0921e interfaceC0921e, j jVar) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(jVar, "connection");
    }

    public void m(InterfaceC0921e interfaceC0921e, String str, List list) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(str, "domainName");
        p026bb.n.g(list, "inetAddressList");
    }

    public void n(InterfaceC0921e interfaceC0921e, String str) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(str, "domainName");
    }

    public void o(InterfaceC0921e interfaceC0921e, u uVar, List list) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(uVar, "url");
        p026bb.n.g(list, "proxies");
    }

    public void p(InterfaceC0921e interfaceC0921e, u uVar) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(uVar, "url");
    }

    public void q(InterfaceC0921e interfaceC0921e, long j10) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void r(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void s(InterfaceC0921e interfaceC0921e, IOException iOException) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(iOException, "ioe");
    }

    public void t(InterfaceC0921e interfaceC0921e, B b10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(b10, "request");
    }

    public void u(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void v(InterfaceC0921e interfaceC0921e, long j10) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void w(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }

    public void x(InterfaceC0921e interfaceC0921e, IOException iOException) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(iOException, "ioe");
    }

    public void y(InterfaceC0921e interfaceC0921e, D d10) {
        p026bb.n.g(interfaceC0921e, "call");
        p026bb.n.g(d10, "response");
    }

    public void z(InterfaceC0921e interfaceC0921e) {
        p026bb.n.g(interfaceC0921e, "call");
    }
}
