package Hc;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0917a f6835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f6836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f6837c;

    public F(C0917a c0917a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        p026bb.n.g(c0917a, "address");
        p026bb.n.g(proxy, "proxy");
        p026bb.n.g(inetSocketAddress, "socketAddress");
        this.f6835a = c0917a;
        this.f6836b = proxy;
        this.f6837c = inetSocketAddress;
    }

    public final C0917a a() {
        return this.f6835a;
    }

    public final Proxy b() {
        return this.f6836b;
    }

    public final boolean c() {
        return this.f6835a.k() != null && this.f6836b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f6837c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return p026bb.n.c(f10.f6835a, this.f6835a) && p026bb.n.c(f10.f6836b, this.f6836b) && p026bb.n.c(f10.f6837c, this.f6837c);
    }

    public int hashCode() {
        return ((((527 + this.f6835a.hashCode()) * 31) + this.f6836b.hashCode()) * 31) + this.f6837c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f6837c + '}';
    }
}
