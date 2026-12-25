package Nc;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.m;
import Hc.n;
import Hc.v;
import Hc.x;
import Na.AbstractC1199u;
import Wc.C1584t;
import Wc.K;
import java.util.List;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f11747a;

    public a(n nVar) {
        p026bb.n.g(nVar, "cookieJar");
        this.f11747a = nVar;
    }

    private final String b(List list) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            m mVar = (m) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.g());
            sb2.append('=');
            sb2.append(mVar.i());
            i10 = i11;
        }
        String string = sb2.toString();
        p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // Hc.v
    public D a(v.a aVar) {
        E eM;
        p026bb.n.g(aVar, "chain");
        B b10 = aVar.b();
        B.a aVarK = b10.k();
        C c10 = b10.c();
        if (c10 != null) {
            x xVarB = c10.b();
            if (xVarB != null) {
                aVarK.e("Content-Type", xVarB.toString());
            }
            long jA = c10.a();
            if (jA != -1) {
                aVarK.e("Content-Length", String.valueOf(jA));
                aVarK.i("Transfer-Encoding");
            } else {
                aVarK.e("Transfer-Encoding", "chunked");
                aVarK.i("Content-Length");
            }
        }
        boolean z10 = false;
        if (b10.f("Host") == null) {
            aVarK.e("Host", Ic.e.U(b10.n(), false, 1, null));
        }
        if (b10.f("Connection") == null) {
            aVarK.e("Connection", "Keep-Alive");
        }
        if (b10.f("Accept-Encoding") == null && b10.f("Range") == null) {
            aVarK.e("Accept-Encoding", "gzip");
            z10 = true;
        }
        List listB = this.f11747a.b(b10.n());
        if (!listB.isEmpty()) {
            aVarK.e("Cookie", b(listB));
        }
        if (b10.f("User-Agent") == null) {
            aVarK.e("User-Agent", "okhttp/4.12.0");
        }
        D dA = aVar.a(aVarK.b());
        e.f(this.f11747a, b10.n(), dA.S());
        D.a aVarR = dA.a0().r(b10);
        if (z10 && q.y("gzip", D.P(dA, "Content-Encoding", null, 2, null), true) && e.b(dA) && (eM = dA.m()) != null) {
            C1584t c1584t = new C1584t(eM.P0());
            aVarR.k(dA.S().p().h("Content-Encoding").h("Content-Length").e());
            aVarR.b(new h(D.P(dA, "Content-Type", null, 2, null), -1L, K.d(c1584t)));
        }
        return aVarR.c();
    }
}
