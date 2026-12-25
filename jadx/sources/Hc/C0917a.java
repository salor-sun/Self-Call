package Hc;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: Hc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0917a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f6846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SocketFactory f6847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f6848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HostnameVerifier f6849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0923g f6850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0918b f6851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Proxy f6852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ProxySelector f6853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f6854i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f6855j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f6856k;

    public C0917a(String str, int i10, q qVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0923g c0923g, InterfaceC0918b interfaceC0918b, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        p026bb.n.g(str, "uriHost");
        p026bb.n.g(qVar, "dns");
        p026bb.n.g(socketFactory, "socketFactory");
        p026bb.n.g(interfaceC0918b, "proxyAuthenticator");
        p026bb.n.g(list, "protocols");
        p026bb.n.g(list2, "connectionSpecs");
        p026bb.n.g(proxySelector, "proxySelector");
        this.f6846a = qVar;
        this.f6847b = socketFactory;
        this.f6848c = sSLSocketFactory;
        this.f6849d = hostnameVerifier;
        this.f6850e = c0923g;
        this.f6851f = interfaceC0918b;
        this.f6852g = proxy;
        this.f6853h = proxySelector;
        this.f6854i = new u.a().o(sSLSocketFactory != null ? "https" : "http").e(str).k(i10).a();
        this.f6855j = Ic.e.V(list);
        this.f6856k = Ic.e.V(list2);
    }

    public final C0923g a() {
        return this.f6850e;
    }

    public final List b() {
        return this.f6856k;
    }

    public final q c() {
        return this.f6846a;
    }

    public final boolean d(C0917a c0917a) {
        p026bb.n.g(c0917a, "that");
        return p026bb.n.c(this.f6846a, c0917a.f6846a) && p026bb.n.c(this.f6851f, c0917a.f6851f) && p026bb.n.c(this.f6855j, c0917a.f6855j) && p026bb.n.c(this.f6856k, c0917a.f6856k) && p026bb.n.c(this.f6853h, c0917a.f6853h) && p026bb.n.c(this.f6852g, c0917a.f6852g) && p026bb.n.c(this.f6848c, c0917a.f6848c) && p026bb.n.c(this.f6849d, c0917a.f6849d) && p026bb.n.c(this.f6850e, c0917a.f6850e) && this.f6854i.m() == c0917a.f6854i.m();
    }

    public final HostnameVerifier e() {
        return this.f6849d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0917a)) {
            return false;
        }
        C0917a c0917a = (C0917a) obj;
        return p026bb.n.c(this.f6854i, c0917a.f6854i) && d(c0917a);
    }

    public final List f() {
        return this.f6855j;
    }

    public final Proxy g() {
        return this.f6852g;
    }

    public final InterfaceC0918b h() {
        return this.f6851f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f6854i.hashCode()) * 31) + this.f6846a.hashCode()) * 31) + this.f6851f.hashCode()) * 31) + this.f6855j.hashCode()) * 31) + this.f6856k.hashCode()) * 31) + this.f6853h.hashCode()) * 31) + Objects.hashCode(this.f6852g)) * 31) + Objects.hashCode(this.f6848c)) * 31) + Objects.hashCode(this.f6849d)) * 31) + Objects.hashCode(this.f6850e);
    }

    public final ProxySelector i() {
        return this.f6853h;
    }

    public final SocketFactory j() {
        return this.f6847b;
    }

    public final SSLSocketFactory k() {
        return this.f6848c;
    }

    public final u l() {
        return this.f6854i;
    }

    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Address{");
        sb3.append(this.f6854i.h());
        sb3.append(':');
        sb3.append(this.f6854i.m());
        sb3.append(", ");
        if (this.f6852g != null) {
            sb2 = new StringBuilder();
            sb2.append("proxy=");
            obj = this.f6852g;
        } else {
            sb2 = new StringBuilder();
            sb2.append("proxySelector=");
            obj = this.f6853h;
        }
        sb2.append(obj);
        sb3.append(sb2.toString());
        sb3.append('}');
        return sb3.toString();
    }
}
