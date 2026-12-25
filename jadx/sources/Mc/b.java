package Mc;

import Hc.l;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10967d;

    public b(List list) {
        n.g(list, "connectionSpecs");
        this.f10964a = list;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f10964a.size();
        for (int i10 = this.f10965b; i10 < size; i10++) {
            if (((l) this.f10964a.get(i10)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final l a(SSLSocket sSLSocket) throws UnknownServiceException {
        l lVar;
        n.g(sSLSocket, "sslSocket");
        int i10 = this.f10965b;
        int size = this.f10964a.size();
        while (true) {
            if (i10 >= size) {
                lVar = null;
                break;
            }
            lVar = (l) this.f10964a.get(i10);
            if (lVar.e(sSLSocket)) {
                this.f10965b = i10 + 1;
                break;
            }
            i10++;
        }
        if (lVar != null) {
            this.f10966c = c(sSLSocket);
            lVar.c(sSLSocket, this.f10967d);
            return lVar;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f10967d);
        sb2.append(", modes=");
        sb2.append(this.f10964a);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        n.d(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        n.f(string, "toString(this)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    public final boolean b(IOException iOException) {
        n.g(iOException, "e");
        this.f10967d = true;
        if (!this.f10966c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }
}
