package Hc;

import Na.AbstractC1199u;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7105e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f7106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0925i f7107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f7108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f7109d;

    public static final class a {

        /* JADX INFO: renamed from: Hc.s$a$a, reason: collision with other inner class name */
        static final class C0099a extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ List f7110r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0099a(List list) {
                super(0);
                this.f7110r = list;
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.f7110r;
            }
        }

        static final class b extends p026bb.p implements p012ab.a {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ List f7111r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list) {
                super(0);
                this.f7111r = list;
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.f7111r;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final List c(Certificate[] certificateArr) {
            return certificateArr != null ? Ic.e.w(Arrays.copyOf(certificateArr, certificateArr.length)) : AbstractC1199u.l();
        }

        public final s a(G g10, C0925i c0925i, List list, List list2) {
            p026bb.n.g(g10, "tlsVersion");
            p026bb.n.g(c0925i, "cipherSuite");
            p026bb.n.g(list, "peerCertificates");
            p026bb.n.g(list2, "localCertificates");
            return new s(g10, c0925i, Ic.e.V(list2), new C0099a(Ic.e.V(list)));
        }

        public final s b(SSLSession sSLSession) throws IOException {
            List listL;
            p026bb.n.g(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (p026bb.n.c(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : p026bb.n.c(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C0925i c0925iB = C0925i.f6981b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (p026bb.n.c("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            G gA = G.f6838r.a(protocol);
            try {
                listL = c(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listL = AbstractC1199u.l();
            }
            return new s(gA, c0925iB, c(sSLSession.getLocalCertificates()), new b(listL));
        }

        private a() {
        }
    }

    static final class b extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p012ab.a f7112r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p012ab.a aVar) {
            super(0);
            this.f7112r = aVar;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            try {
                return (List) this.f7112r.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return AbstractC1199u.l();
            }
        }
    }

    public s(G g10, C0925i c0925i, List list, p012ab.a aVar) {
        p026bb.n.g(g10, "tlsVersion");
        p026bb.n.g(c0925i, "cipherSuite");
        p026bb.n.g(list, "localCertificates");
        p026bb.n.g(aVar, "peerCertificatesFn");
        this.f7106a = g10;
        this.f7107b = c0925i;
        this.f7108c = list;
        this.f7109d = Ma.j.b(new b(aVar));
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        p026bb.n.f(type, "type");
        return type;
    }

    public final C0925i a() {
        return this.f7107b;
    }

    public final List c() {
        return this.f7108c;
    }

    public final List d() {
        return (List) this.f7109d.getValue();
    }

    public final G e() {
        return this.f7106a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f7106a == this.f7106a && p026bb.n.c(sVar.f7107b, this.f7107b) && p026bb.n.c(sVar.d(), d()) && p026bb.n.c(sVar.f7108c, this.f7108c);
    }

    public int hashCode() {
        return ((((((527 + this.f7106a.hashCode()) * 31) + this.f7107b.hashCode()) * 31) + d().hashCode()) * 31) + this.f7108c.hashCode();
    }

    public String toString() {
        List listD = d();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Handshake{tlsVersion=");
        sb2.append(this.f7106a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f7107b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List list = this.f7108c;
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
