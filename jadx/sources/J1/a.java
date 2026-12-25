package J1;

import D1.F;
import G1.AbstractC0879a;
import G1.Y;
import Hc.C;
import Hc.C0920d;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import I1.AbstractC0927b;
import I1.B;
import I1.f;
import I1.k;
import I1.n;
import I1.u;
import I1.w;
import I1.x;
import I1.y;
import android.net.Uri;
import com.google.common.util.concurrent.v;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p009a8.m;

/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC0927b implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0921e.a f7759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f7760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f7761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0920d f7762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x f7763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f7764j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n f7765k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private D f7766l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InputStream f7767m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f7769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f7770p;

    /* JADX INFO: renamed from: J1.a$a, reason: collision with other inner class name */
    class C0113a implements InterfaceC0922f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v f7771q;

        C0113a(v vVar) {
            this.f7771q = vVar;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            this.f7771q.F(iOException);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, D d10) {
            this.f7771q.E(d10);
        }
    }

    public static final class b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x f7773a = new x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0921e.a f7774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private B f7776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C0920d f7777e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private m f7778f;

        public b(InterfaceC0921e.a aVar) {
            this.f7774b = aVar;
        }

        @Override // I1.f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = new a(this.f7774b, this.f7775c, this.f7777e, this.f7773a, this.f7778f, null);
            B b10 = this.f7776d;
            if (b10 != null) {
                aVar.i(b10);
            }
            return aVar;
        }

        public final b c(Map map) {
            this.f7773a.a(map);
            return this;
        }
    }

    static {
        F.a("media3.datasource.okhttp");
    }

    /* synthetic */ a(InterfaceC0921e.a aVar, String str, C0920d c0920d, x xVar, m mVar, C0113a c0113a) {
        this(aVar, str, c0920d, xVar, mVar);
    }

    private void t() {
        D d10 = this.f7766l;
        if (d10 != null) {
            ((E) AbstractC0879a.e(d10.m())).close();
        }
        this.f7767m = null;
    }

    private D u(InterfaceC0921e interfaceC0921e) throws IOException {
        v vVarI = v.I();
        interfaceC0921e.P(new C0113a(vVarI));
        try {
            return (D) vVarI.get();
        } catch (InterruptedException unused) {
            interfaceC0921e.cancel();
            throw new InterruptedIOException();
        } catch (ExecutionException e10) {
            throw new IOException(e10);
        }
    }

    private Hc.B v(n nVar) throws u {
        long j10 = nVar.f7414g;
        long j11 = nVar.f7415h;
        Hc.u uVarL = Hc.u.l(nVar.f7408a.toString());
        if (uVarL == null) {
            throw new u("Malformed URL", nVar, 1004, 1);
        }
        Hc.B.a aVarL = new Hc.B.a().l(uVarL);
        C0920d c0920d = this.f7762h;
        if (c0920d != null) {
            aVarL.c(c0920d);
        }
        HashMap map = new HashMap();
        x xVar = this.f7763i;
        if (xVar != null) {
            map.putAll(xVar.b());
        }
        map.putAll(this.f7760f.b());
        map.putAll(nVar.f7412e);
        for (Map.Entry entry : map.entrySet()) {
            aVarL.e((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = y.a(j10, j11);
        if (strA != null) {
            aVarL.a("Range", strA);
        }
        String str = this.f7761g;
        if (str != null) {
            aVarL.a("User-Agent", str);
        }
        if (!nVar.d(1)) {
            aVarL.a("Accept-Encoding", "identity");
        }
        byte[] bArr = nVar.f7411d;
        aVarL.g(nVar.b(), bArr != null ? C.c(bArr) : nVar.f7410c == 2 ? C.c(Y.f6145f) : null);
        return aVarL.b();
    }

    private int w(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f7769o;
        if (j10 != -1) {
            long j11 = j10 - this.f7770p;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) Y.l(this.f7767m)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f7770p += (long) i12;
        p(i12);
        return i12;
    }

    private void x(long j10, n nVar) throws u {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            try {
                int i10 = ((InputStream) Y.l(this.f7767m)).read(bArr, 0, (int) Math.min(j10, 4096));
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i10 == -1) {
                    throw new u(nVar, 2008, 1);
                }
                j10 -= (long) i10;
                p(i10);
            } catch (IOException e10) {
                if (!(e10 instanceof u)) {
                    throw new u(nVar, 2000, 1);
                }
                throw ((u) e10);
            }
        }
    }

    @Override // I1.f
    public void close() {
        if (this.f7768n) {
            this.f7768n = false;
            q();
            t();
        }
        this.f7766l = null;
        this.f7765k = null;
    }

    @Override // I1.f
    public Uri f() {
        D d10 = this.f7766l;
        if (d10 != null) {
            return Uri.parse(d10.r0().n().toString());
        }
        n nVar = this.f7765k;
        if (nVar != null) {
            return nVar.f7408a;
        }
        return null;
    }

    @Override // I1.f
    public long g(n nVar) throws u {
        byte[] bArrB;
        this.f7765k = nVar;
        long j10 = 0;
        this.f7770p = 0L;
        this.f7769o = 0L;
        r(nVar);
        try {
            D dU = u(this.f7759e.c(v(nVar)));
            this.f7766l = dU;
            E e10 = (E) AbstractC0879a.e(dU.m());
            this.f7767m = e10.a();
            int iZ = dU.z();
            if (!dU.U()) {
                if (iZ == 416) {
                    if (nVar.f7414g == y.c(dU.S().b("Content-Range"))) {
                        this.f7768n = true;
                        s(nVar);
                        long j11 = nVar.f7415h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                try {
                    bArrB = p037c8.a.b((InputStream) AbstractC0879a.e(this.f7767m));
                } catch (IOException unused) {
                    bArrB = Y.f6145f;
                }
                byte[] bArr = bArrB;
                Map mapQ = dU.S().q();
                t();
                throw new w(iZ, dU.W(), iZ == 416 ? new k(2008) : null, mapQ, nVar, bArr);
            }
            Hc.x xVarM = e10.m();
            String string = xVarM != null ? xVarM.toString() : "";
            m mVar = this.f7764j;
            if (mVar != null && !mVar.apply(string)) {
                t();
                throw new I1.v(string, nVar);
            }
            if (iZ == 200) {
                long j12 = nVar.f7414g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            long j13 = nVar.f7415h;
            if (j13 != -1) {
                this.f7769o = j13;
            } else {
                long j14 = e10.j();
                this.f7769o = j14 != -1 ? j14 - j10 : -1L;
            }
            this.f7768n = true;
            s(nVar);
            try {
                x(j10, nVar);
                return this.f7769o;
            } catch (u e11) {
                t();
                throw e11;
            }
        } catch (IOException e12) {
            throw u.c(e12, nVar, 1);
        }
    }

    @Override // I1.f
    public Map h() {
        D d10 = this.f7766l;
        return d10 == null ? Collections.EMPTY_MAP : d10.S().q();
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws u {
        try {
            return w(bArr, i10, i11);
        } catch (IOException e10) {
            throw u.c(e10, (n) Y.l(this.f7765k), 2);
        }
    }

    private a(InterfaceC0921e.a aVar, String str, C0920d c0920d, x xVar, m mVar) {
        super(true);
        this.f7759e = (InterfaceC0921e.a) AbstractC0879a.e(aVar);
        this.f7761g = str;
        this.f7762h = c0920d;
        this.f7763i = xVar;
        this.f7764j = mVar;
        this.f7760f = new x();
    }
}
