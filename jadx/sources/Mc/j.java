package Mc;

import Hc.C0917a;
import Hc.F;
import Hc.InterfaceC0921e;
import Hc.r;
import Hc.u;
import Na.AbstractC1199u;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f11053i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0917a f11054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f11055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0921e f11056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f11057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f11058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f11060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f11061h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            n.g(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                n.f(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            n.f(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11063b;

        public b(List list) {
            n.g(list, "routes");
            this.f11062a = list;
        }

        public final List a() {
            return this.f11062a;
        }

        public final boolean b() {
            return this.f11063b < this.f11062a.size();
        }

        public final F c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f11062a;
            int i10 = this.f11063b;
            this.f11063b = i10 + 1;
            return (F) list.get(i10);
        }
    }

    public j(C0917a c0917a, h hVar, InterfaceC0921e interfaceC0921e, r rVar) {
        n.g(c0917a, "address");
        n.g(hVar, "routeDatabase");
        n.g(interfaceC0921e, "call");
        n.g(rVar, "eventListener");
        this.f11054a = c0917a;
        this.f11055b = hVar;
        this.f11056c = interfaceC0921e;
        this.f11057d = rVar;
        this.f11058e = AbstractC1199u.l();
        this.f11060g = AbstractC1199u.l();
        this.f11061h = new ArrayList();
        f(c0917a.l(), c0917a.g());
    }

    private final boolean b() {
        return this.f11059f < this.f11058e.size();
    }

    private final Proxy d() throws SocketException, UnknownHostException {
        if (b()) {
            List list = this.f11058e;
            int i10 = this.f11059f;
            this.f11059f = i10 + 1;
            Proxy proxy = (Proxy) list.get(i10);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f11054a.l().h() + "; exhausted proxy configurations: " + this.f11058e);
    }

    private final void e(Proxy proxy) throws SocketException, UnknownHostException {
        String strH;
        int iM;
        List listA;
        ArrayList arrayList = new ArrayList();
        this.f11060g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.f11054a.l().h();
            iM = this.f11054a.l().m();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            a aVar = f11053i;
            n.f(socketAddressAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strH = aVar.a(inetSocketAddress);
            iM = inetSocketAddress.getPort();
        }
        if (1 > iM || iM >= 65536) {
            throw new SocketException("No route to " + strH + ':' + iM + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iM));
            return;
        }
        if (Ic.e.i(strH)) {
            listA = AbstractC1199u.e(InetAddress.getByName(strH));
        } else {
            this.f11057d.n(this.f11056c, strH);
            listA = this.f11054a.c().a(strH);
            if (listA.isEmpty()) {
                throw new UnknownHostException(this.f11054a.c() + " returned no addresses for " + strH);
            }
            this.f11057d.m(this.f11056c, strH, listA);
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iM));
        }
    }

    private final void f(u uVar, Proxy proxy) {
        this.f11057d.p(this.f11056c, uVar);
        List listG = g(proxy, uVar, this);
        this.f11058e = listG;
        this.f11059f = 0;
        this.f11057d.o(this.f11056c, uVar, listG);
    }

    private static final List g(Proxy proxy, u uVar, j jVar) {
        if (proxy != null) {
            return AbstractC1199u.e(proxy);
        }
        URI uriR = uVar.r();
        if (uriR.getHost() == null) {
            return Ic.e.w(Proxy.NO_PROXY);
        }
        List<Proxy> listSelect = jVar.f11054a.i().select(uriR);
        if (listSelect == null || listSelect.isEmpty()) {
            return Ic.e.w(Proxy.NO_PROXY);
        }
        n.f(listSelect, "proxiesOrNull");
        return Ic.e.V(listSelect);
    }

    public final boolean a() {
        return b() || !this.f11061h.isEmpty();
    }

    public final b c() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator it = this.f11060g.iterator();
            while (it.hasNext()) {
                F f10 = new F(this.f11054a, proxyD, (InetSocketAddress) it.next());
                if (this.f11055b.c(f10)) {
                    this.f11061h.add(f10);
                } else {
                    arrayList.add(f10);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC1199u.B(arrayList, this.f11061h);
            this.f11061h.clear();
        }
        return new b(arrayList);
    }
}
