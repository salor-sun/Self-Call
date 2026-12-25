package Jc;

import Hc.B;
import Hc.C0917a;
import Hc.C0924h;
import Hc.D;
import Hc.F;
import Hc.InterfaceC0918b;
import Hc.o;
import Hc.q;
import Hc.u;
import Na.AbstractC1199u;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements InterfaceC0918b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f8034d;

    /* JADX INFO: renamed from: Jc.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0125a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8035a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8035a = iArr;
        }
    }

    public a(q qVar) {
        n.g(qVar, "defaultDns");
        this.f8034d = qVar;
    }

    private final InetAddress b(Proxy proxy, u uVar, q qVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0125a.f8035a[type.ordinal()]) == 1) {
            return (InetAddress) AbstractC1199u.j0(qVar.a(uVar.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        n.e(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        n.f(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // Hc.InterfaceC0918b
    public B a(F f10, D d10) {
        Proxy proxyB;
        q qVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C0917a c0917aA;
        n.g(d10, "response");
        List<C0924h> listU = d10.u();
        B bR0 = d10.r0();
        u uVarN = bR0.n();
        boolean z10 = d10.z() == 407;
        if (f10 == null || (proxyB = f10.b()) == null) {
            proxyB = Proxy.NO_PROXY;
        }
        for (C0924h c0924h : listU) {
            if (p308vc.q.y("Basic", c0924h.c(), true)) {
                if (f10 == null || (c0917aA = f10.a()) == null || (qVarC = c0917aA.c()) == null) {
                    qVarC = this.f8034d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxyB.address();
                    n.e(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    n.f(proxyB, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxyB, uVarN, qVarC), inetSocketAddress.getPort(), uVarN.q(), c0924h.b(), c0924h.c(), uVarN.s(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = uVarN.h();
                    n.f(proxyB, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxyB, uVarN, qVarC), uVarN.m(), uVarN.q(), c0924h.b(), c0924h.c(), uVarN.s(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    n.f(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    n.f(password, "auth.password");
                    return bR0.k().e(str, o.a(userName, new String(password), c0924h.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ a(q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? q.f7101b : qVar);
    }
}
