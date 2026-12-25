package Pc;

import Hc.A;
import Hc.B;
import Hc.D;
import Hc.t;
import Hc.z;
import Wc.Y;
import Wc.a0;
import Wc.b0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Nc.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f13051g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final List f13052h = Ic.e.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List f13053i = Ic.e.w("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mc.f f13054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Nc.g f13055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f13056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile i f13057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A f13058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f13059f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a(B b10) {
            p026bb.n.g(b10, "request");
            t tVarG = b10.g();
            ArrayList arrayList = new ArrayList(tVarG.size() + 4);
            arrayList.add(new c(c.f12941g, b10.j()));
            arrayList.add(new c(c.f12942h, Nc.i.f11767a.c(b10.n())));
            String strF = b10.f("Host");
            if (strF != null) {
                arrayList.add(new c(c.f12944j, strF));
            }
            arrayList.add(new c(c.f12943i, b10.n().q()));
            int size = tVarG.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strN = tVarG.n(i10);
                Locale locale = Locale.US;
                p026bb.n.f(locale, "US");
                String lowerCase = strN.toLowerCase(locale);
                p026bb.n.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!g.f13052h.contains(lowerCase) || (p026bb.n.c(lowerCase, "te") && p026bb.n.c(tVarG.r(i10), "trailers"))) {
                    arrayList.add(new c(lowerCase, tVarG.r(i10)));
                }
            }
            return arrayList;
        }

        public final D.a b(t tVar, A a10) throws ProtocolException {
            p026bb.n.g(tVar, "headerBlock");
            p026bb.n.g(a10, "protocol");
            t.a aVar = new t.a();
            int size = tVar.size();
            Nc.k kVarA = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strN = tVar.n(i10);
                String strR = tVar.r(i10);
                if (p026bb.n.c(strN, ":status")) {
                    kVarA = Nc.k.f11770d.a("HTTP/1.1 " + strR);
                } else if (!g.f13053i.contains(strN)) {
                    aVar.c(strN, strR);
                }
            }
            if (kVarA != null) {
                return new D.a().p(a10).g(kVarA.f11772b).m(kVarA.f11773c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        private a() {
        }
    }

    public g(z zVar, Mc.f fVar, Nc.g gVar, f fVar2) {
        p026bb.n.g(zVar, "client");
        p026bb.n.g(fVar, "connection");
        p026bb.n.g(gVar, "chain");
        p026bb.n.g(fVar2, "http2Connection");
        this.f13054a = fVar;
        this.f13055b = gVar;
        this.f13056c = fVar2;
        List listH = zVar.H();
        A a10 = A.H2_PRIOR_KNOWLEDGE;
        this.f13058e = listH.contains(a10) ? a10 : A.HTTP_2;
    }

    @Override // Nc.d
    public void a() {
        i iVar = this.f13057d;
        p026bb.n.d(iVar);
        iVar.n().close();
    }

    @Override // Nc.d
    public a0 b(D d10) {
        p026bb.n.g(d10, "response");
        i iVar = this.f13057d;
        p026bb.n.d(iVar);
        return iVar.p();
    }

    @Override // Nc.d
    public Mc.f c() {
        return this.f13054a;
    }

    @Override // Nc.d
    public void cancel() {
        this.f13059f = true;
        i iVar = this.f13057d;
        if (iVar != null) {
            iVar.f(b.CANCEL);
        }
    }

    @Override // Nc.d
    public long d(D d10) {
        p026bb.n.g(d10, "response");
        if (Nc.e.b(d10)) {
            return Ic.e.v(d10);
        }
        return 0L;
    }

    @Override // Nc.d
    public D.a e(boolean z10) throws IOException {
        i iVar = this.f13057d;
        if (iVar == null) {
            throw new IOException("stream wasn't created");
        }
        D.a aVarB = f13051g.b(iVar.C(), this.f13058e);
        if (z10 && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // Nc.d
    public void f() {
        this.f13056c.flush();
    }

    @Override // Nc.d
    public Y g(B b10, long j10) {
        p026bb.n.g(b10, "request");
        i iVar = this.f13057d;
        p026bb.n.d(iVar);
        return iVar.n();
    }

    @Override // Nc.d
    public void h(B b10) throws IOException {
        p026bb.n.g(b10, "request");
        if (this.f13057d != null) {
            return;
        }
        this.f13057d = this.f13056c.W0(f13051g.a(b10), b10.c() != null);
        if (this.f13059f) {
            i iVar = this.f13057d;
            p026bb.n.d(iVar);
            iVar.f(b.CANCEL);
            throw new IOException("Canceled");
        }
        i iVar2 = this.f13057d;
        p026bb.n.d(iVar2);
        b0 b0VarV = iVar2.v();
        long jH = this.f13055b.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        b0VarV.g(jH, timeUnit);
        i iVar3 = this.f13057d;
        p026bb.n.d(iVar3);
        iVar3.E().g(this.f13055b.j(), timeUnit);
    }
}
