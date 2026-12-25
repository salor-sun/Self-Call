package Hc;

import Na.AbstractC1199u;
import Wc.C1576k;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Hc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0923g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6917c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0923g f6918d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f6919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uc.c f6920b;

    /* JADX INFO: renamed from: Hc.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f6921a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final C0923g a() {
            return new C0923g(AbstractC1199u.Y0(this.f6921a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: Hc.g$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Certificate certificate) {
            p026bb.n.g(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + b((X509Certificate) certificate).f();
        }

        public final C1576k b(X509Certificate x509Certificate) {
            p026bb.n.g(x509Certificate, "<this>");
            C1576k.a aVar = C1576k.f18363t;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            p026bb.n.f(encoded, "publicKey.encoded");
            return C1576k.a.j(aVar, encoded, 0, 0, 3, null).I();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: Hc.g$c */
    static final class c extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ List f6923s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f6924t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, String str) {
            super(0);
            this.f6923s = list;
            this.f6924t = str;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            List<Certificate> listA;
            Uc.c cVarD = C0923g.this.d();
            if (cVarD == null || (listA = cVarD.a(this.f6923s, this.f6924t)) == null) {
                listA = this.f6923s;
            }
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA, 10));
            for (Certificate certificate : listA) {
                p026bb.n.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C0923g(Set set, Uc.c cVar) {
        p026bb.n.g(set, "pins");
        this.f6919a = set;
        this.f6920b = cVar;
    }

    public final void a(String str, List list) {
        p026bb.n.g(str, "hostname");
        p026bb.n.g(list, "peerCertificates");
        b(str, new c(list, str));
    }

    public final void b(String str, p012ab.a aVar) throws SSLPeerUnverifiedException {
        p026bb.n.g(str, "hostname");
        p026bb.n.g(aVar, "cleanedPeerCertificatesFn");
        List listC = c(str);
        if (listC.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) aVar.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f6917c.a(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(str);
        sb2.append(":");
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.session.b.a(it2.next());
            sb2.append("\n    ");
            sb2.append((Object) null);
        }
        String string = sb2.toString();
        p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List c(String str) {
        p026bb.n.g(str, "hostname");
        Set set = this.f6919a;
        List listL = AbstractC1199u.l();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listL;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public final Uc.c d() {
        return this.f6920b;
    }

    public final C0923g e(Uc.c cVar) {
        p026bb.n.g(cVar, "certificateChainCleaner");
        return p026bb.n.c(this.f6920b, cVar) ? this : new C0923g(this.f6919a, cVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0923g)) {
            return false;
        }
        C0923g c0923g = (C0923g) obj;
        return p026bb.n.c(c0923g.f6919a, this.f6919a) && p026bb.n.c(c0923g.f6920b, this.f6920b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f6919a.hashCode()) * 41;
        Uc.c cVar = this.f6920b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ C0923g(Set set, Uc.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}
