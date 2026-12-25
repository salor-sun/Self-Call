package Sc;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f16435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f16436b;

    public interface a {
        boolean a(SSLSocket sSLSocket);

        m b(SSLSocket sSLSocket);
    }

    public l(a aVar) {
        p026bb.n.g(aVar, "socketAdapterFactory");
        this.f16435a = aVar;
    }

    private final synchronized m e(SSLSocket sSLSocket) {
        try {
            if (this.f16436b == null && this.f16435a.a(sSLSocket)) {
                this.f16436b = this.f16435a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f16436b;
    }

    @Override // Sc.m
    public boolean a(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        return this.f16435a.a(sSLSocket);
    }

    @Override // Sc.m
    public boolean b() {
        return true;
    }

    @Override // Sc.m
    public String c(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "sslSocket");
        m mVarE = e(sSLSocket);
        if (mVarE != null) {
            return mVarE.c(sSLSocket);
        }
        return null;
    }

    @Override // Sc.m
    public void d(SSLSocket sSLSocket, String str, List list) {
        p026bb.n.g(sSLSocket, "sslSocket");
        p026bb.n.g(list, "protocols");
        m mVarE = e(sSLSocket);
        if (mVarE != null) {
            mVarE.d(sSLSocket, str, list);
        }
    }
}
