package Nc;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.F;
import Hc.u;
import Hc.v;
import Hc.z;
import Na.AbstractC1199u;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11768b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f11769a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(z zVar) {
        n.g(zVar, "client");
        this.f11769a = zVar;
    }

    private final B b(D d10, String str) {
        String strP;
        u uVarP;
        if (!this.f11769a.w() || (strP = D.P(d10, "Location", null, 2, null)) == null || (uVarP = d10.r0().n().p(strP)) == null) {
            return null;
        }
        if (!n.c(uVarP.q(), d10.r0().n().q()) && !this.f11769a.x()) {
            return null;
        }
        B.a aVarK = d10.r0().k();
        if (f.b(str)) {
            int iZ = d10.z();
            f fVar = f.f11754a;
            boolean z10 = fVar.d(str) || iZ == 308 || iZ == 307;
            if (!fVar.c(str) || iZ == 308 || iZ == 307) {
                aVarK.g(str, z10 ? d10.r0().c() : null);
            } else {
                aVarK.g("GET", null);
            }
            if (!z10) {
                aVarK.i("Transfer-Encoding");
                aVarK.i("Content-Length");
                aVarK.i("Content-Type");
            }
        }
        if (!Ic.e.j(d10.r0().n(), uVarP)) {
            aVarK.i("Authorization");
        }
        return aVarK.l(uVarP).b();
    }

    private final B c(D d10, Mc.c cVar) throws ProtocolException {
        Mc.f fVarH;
        F fA = (cVar == null || (fVarH = cVar.h()) == null) ? null : fVarH.A();
        int iZ = d10.z();
        String strJ = d10.r0().j();
        if (iZ != 307 && iZ != 308) {
            if (iZ == 401) {
                return this.f11769a.j().a(fA, d10);
            }
            if (iZ == 421) {
                C c10 = d10.r0().c();
                if ((c10 != null && c10.e()) || cVar == null || !cVar.l()) {
                    return null;
                }
                cVar.h().y();
                return d10.r0();
            }
            if (iZ == 503) {
                D dB0 = d10.b0();
                if ((dB0 == null || dB0.z() != 503) && g(d10, Integer.MAX_VALUE) == 0) {
                    return d10.r0();
                }
                return null;
            }
            if (iZ == 407) {
                n.d(fA);
                if (fA.b().type() == Proxy.Type.HTTP) {
                    return this.f11769a.K().a(fA, d10);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iZ == 408) {
                if (!this.f11769a.N()) {
                    return null;
                }
                C c11 = d10.r0().c();
                if (c11 != null && c11.e()) {
                    return null;
                }
                D dB1 = d10.b0();
                if ((dB1 == null || dB1.z() != 408) && g(d10, 0) <= 0) {
                    return d10.r0();
                }
                return null;
            }
            switch (iZ) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(d10, strJ);
    }

    private final boolean d(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z10;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, Mc.e eVar, B b10, boolean z10) {
        if (this.f11769a.N()) {
            return !(z10 && f(iOException, b10)) && d(iOException, z10) && eVar.y();
        }
        return false;
    }

    private final boolean f(IOException iOException, B b10) {
        C c10 = b10.c();
        return (c10 != null && c10.e()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(D d10, int i10) {
        String strP = D.P(d10, "Retry-After", null, 2, null);
        if (strP == null) {
            return i10;
        }
        if (!new o("\\d+").d(strP)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strP);
        n.f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // Hc.v
    public D a(v.a aVar) {
        D dA;
        n.g(aVar, "chain");
        g gVar = (g) aVar;
        B bI = gVar.i();
        Mc.e eVarE = gVar.e();
        List listL = AbstractC1199u.l();
        int i10 = 0;
        D d10 = null;
        while (true) {
            boolean z10 = true;
            while (true) {
                eVarE.j(bI, z10);
                try {
                    if (eVarE.J()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        dA = gVar.a(bI);
                    } catch (Mc.i e10) {
                        if (!e(e10.c(), eVarE, bI, false)) {
                            throw Ic.e.b0(e10.b(), listL);
                        }
                        listL = AbstractC1199u.G0(listL, e10.b());
                        eVarE.k(true);
                        z10 = false;
                    } catch (IOException e11) {
                        if (!e(e11, eVarE, bI, !(e11 instanceof Pc.a))) {
                            throw Ic.e.b0(e11, listL);
                        }
                        listL = AbstractC1199u.G0(listL, e11);
                        eVarE.k(true);
                        z10 = false;
                    }
                    eVarE.k(true);
                    z10 = false;
                } catch (Throwable th) {
                    eVarE.k(true);
                    throw th;
                }
            }
            if (d10 != null) {
                dA = dA.a0().o(d10.a0().b(null).c()).c();
            }
            d10 = dA;
            Mc.c cVarP = eVarE.p();
            B bC = c(d10, cVarP);
            if (bC == null) {
                if (cVarP != null && cVarP.m()) {
                    eVarE.B();
                }
                eVarE.k(false);
                return d10;
            }
            C c10 = bC.c();
            if (c10 != null && c10.e()) {
                eVarE.k(false);
                return d10;
            }
            E eM = d10.m();
            if (eM != null) {
                Ic.e.m(eM);
            }
            i10++;
            if (i10 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i10);
            }
            eVarE.k(true);
            bI = bC;
        }
    }
}
