package Hc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f7051e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0925i[] f7052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C0925i[] f7053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f7054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f7055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f7056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f7057k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f7060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f7061d;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static {
        C0925i c0925i = C0925i.f7022o1;
        C0925i c0925i2 = C0925i.f7025p1;
        C0925i c0925i3 = C0925i.f7028q1;
        C0925i c0925i4 = C0925i.f6980a1;
        C0925i c0925i5 = C0925i.f6992e1;
        C0925i c0925i6 = C0925i.f6983b1;
        C0925i c0925i7 = C0925i.f6995f1;
        C0925i c0925i8 = C0925i.f7013l1;
        C0925i c0925i9 = C0925i.f7010k1;
        C0925i[] c0925iArr = {c0925i, c0925i2, c0925i3, c0925i4, c0925i5, c0925i6, c0925i7, c0925i8, c0925i9};
        f7052f = c0925iArr;
        C0925i[] c0925iArr2 = {c0925i, c0925i2, c0925i3, c0925i4, c0925i5, c0925i6, c0925i7, c0925i8, c0925i9, C0925i.f6950L0, C0925i.f6952M0, C0925i.f7006j0, C0925i.f7009k0, C0925i.f6941H, C0925i.f6949L, C0925i.f7011l};
        f7053g = c0925iArr2;
        a aVarB = new a(true).b((C0925i[]) Arrays.copyOf(c0925iArr, c0925iArr.length));
        G g10 = G.TLS_1_3;
        G g11 = G.TLS_1_2;
        f7054h = aVarB.e(g10, g11).d(true).a();
        f7055i = new a(true).b((C0925i[]) Arrays.copyOf(c0925iArr2, c0925iArr2.length)).e(g10, g11).d(true).a();
        f7056j = new a(true).b((C0925i[]) Arrays.copyOf(c0925iArr2, c0925iArr2.length)).e(g10, g11, G.TLS_1_1, G.TLS_1_0).d(true).a();
        f7057k = new a(false).a();
    }

    public l(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f7058a = z10;
        this.f7059b = z11;
        this.f7060c = strArr;
        this.f7061d = strArr2;
    }

    private final l g(SSLSocket sSLSocket, boolean z10) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.f7060c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            p026bb.n.f(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = Ic.e.E(enabledCipherSuites2, this.f7060c, C0925i.f6981b.c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f7061d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            p026bb.n.f(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols = Ic.e.E(enabledProtocols2, this.f7061d, Pa.a.f());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        p026bb.n.f(supportedCipherSuites, "supportedCipherSuites");
        int iX = Ic.e.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", C0925i.f6981b.c());
        if (z10 && iX != -1) {
            p026bb.n.f(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iX];
            p026bb.n.f(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = Ic.e.o(enabledCipherSuites, str);
        }
        a aVar = new a(this);
        p026bb.n.f(enabledCipherSuites, "cipherSuitesIntersection");
        a aVarC = aVar.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        p026bb.n.f(enabledProtocols, "tlsVersionsIntersection");
        return aVarC.f((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).a();
    }

    public final void c(SSLSocket sSLSocket, boolean z10) {
        p026bb.n.g(sSLSocket, "sslSocket");
        l lVarG = g(sSLSocket, z10);
        if (lVarG.i() != null) {
            sSLSocket.setEnabledProtocols(lVarG.f7061d);
        }
        if (lVarG.d() != null) {
            sSLSocket.setEnabledCipherSuites(lVarG.f7060c);
        }
    }

    public final List d() {
        String[] strArr = this.f7060c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C0925i.f6981b.b(str));
        }
        return AbstractC1199u.U0(arrayList);
    }

    public final boolean e(SSLSocket sSLSocket) {
        p026bb.n.g(sSLSocket, "socket");
        if (!this.f7058a) {
            return false;
        }
        String[] strArr = this.f7061d;
        if (strArr != null && !Ic.e.u(strArr, sSLSocket.getEnabledProtocols(), Pa.a.f())) {
            return false;
        }
        String[] strArr2 = this.f7060c;
        return strArr2 == null || Ic.e.u(strArr2, sSLSocket.getEnabledCipherSuites(), C0925i.f6981b.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f7058a;
        l lVar = (l) obj;
        if (z10 != lVar.f7058a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f7060c, lVar.f7060c) && Arrays.equals(this.f7061d, lVar.f7061d) && this.f7059b == lVar.f7059b);
    }

    public final boolean f() {
        return this.f7058a;
    }

    public final boolean h() {
        return this.f7059b;
    }

    public int hashCode() {
        if (!this.f7058a) {
            return 17;
        }
        String[] strArr = this.f7060c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f7061d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f7059b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f7061d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(G.f6838r.a(str));
        }
        return AbstractC1199u.U0(arrayList);
    }

    public String toString() {
        if (!this.f7058a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f7059b + ')';
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f7063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f7064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7065d;

        public a(boolean z10) {
            this.f7062a = z10;
        }

        public final l a() {
            return new l(this.f7062a, this.f7065d, this.f7063b, this.f7064c);
        }

        public final a b(C0925i... c0925iArr) {
            p026bb.n.g(c0925iArr, "cipherSuites");
            if (!this.f7062a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(c0925iArr.length);
            for (C0925i c0925i : c0925iArr) {
                arrayList.add(c0925i.c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return c((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a c(String... strArr) {
            p026bb.n.g(strArr, "cipherSuites");
            if (!this.f7062a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f7063b = (String[]) strArr.clone();
            return this;
        }

        public final a d(boolean z10) {
            if (!this.f7062a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f7065d = z10;
            return this;
        }

        public final a e(G... gArr) {
            p026bb.n.g(gArr, "tlsVersions");
            if (!this.f7062a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(gArr.length);
            for (G g10 : gArr) {
                arrayList.add(g10.f());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return f((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a f(String... strArr) {
            p026bb.n.g(strArr, "tlsVersions");
            if (!this.f7062a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f7064c = (String[]) strArr.clone();
            return this;
        }

        public a(l lVar) {
            p026bb.n.g(lVar, "connectionSpec");
            this.f7062a = lVar.f();
            this.f7063b = lVar.f7060c;
            this.f7064c = lVar.f7061d;
            this.f7065d = lVar.h();
        }
    }
}
