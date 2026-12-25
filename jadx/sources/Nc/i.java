package Nc;

import Hc.B;
import Hc.u;
import java.net.Proxy;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f11767a = new i();

    private i() {
    }

    private final boolean b(B b10, Proxy.Type type) {
        return !b10.i() && type == Proxy.Type.HTTP;
    }

    public final String a(B b10, Proxy.Type type) {
        n.g(b10, "request");
        n.g(type, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b10.j());
        sb2.append(' ');
        i iVar = f11767a;
        if (iVar.b(b10, type)) {
            sb2.append(b10.n());
        } else {
            sb2.append(iVar.c(b10.n()));
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        n.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(u uVar) {
        n.g(uVar, "url");
        String strD = uVar.d();
        String strF = uVar.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
