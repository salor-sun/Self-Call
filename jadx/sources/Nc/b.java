package Nc;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.v;
import Ma.AbstractC1151c;
import Wc.InterfaceC1574i;
import Wc.K;
import java.io.IOException;
import java.net.ProtocolException;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f11748a;

    public b(boolean z10) {
        this.f11748a = z10;
    }

    private final boolean b(int i10) {
        if (i10 == 100) {
            return true;
        }
        return 102 <= i10 && i10 < 200;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Hc.D$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v4, types: [Hc.D$a] */
    @Override // Hc.v
    public D a(v.a aVar) throws IOException {
        boolean z10;
        ?? r10;
        ?? R10;
        D.a aVar2;
        n.g(aVar, "chain");
        g gVar = (g) aVar;
        Mc.c cVarG = gVar.g();
        n.d(cVarG);
        B bI = gVar.i();
        C c10 = bI.c();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cVarG.w(bI);
            ?? B10 = f.b(bI.j());
            try {
                if (B10 == 0 || c10 == null) {
                    cVarG.p();
                    z10 = true;
                    B10 = 0;
                } else {
                    if (q.y("100-continue", bI.f("Expect"), true)) {
                        cVarG.f();
                        D.a aVarR = cVarG.r(true);
                        try {
                            cVarG.t();
                            z10 = false;
                            aVar2 = aVarR;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarR;
                            if (e instanceof Pc.a) {
                                throw e;
                            }
                            R10 = r10;
                            if (!cVarG.k()) {
                                throw e;
                            }
                        }
                    } else {
                        z10 = true;
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        cVarG.p();
                        B10 = aVar2;
                        if (!cVarG.h().v()) {
                            cVarG.o();
                            B10 = aVar2;
                        }
                    } else if (c10.d()) {
                        cVarG.f();
                        c10.f(K.c(cVarG.c(bI, true)));
                        B10 = aVar2;
                    } else {
                        InterfaceC1574i interfaceC1574iC = K.c(cVarG.c(bI, false));
                        c10.f(interfaceC1574iC);
                        interfaceC1574iC.close();
                        B10 = aVar2;
                    }
                }
                if (c10 == null || !c10.d()) {
                    cVarG.e();
                }
                e = null;
                R10 = B10;
            } catch (IOException e11) {
                e = e11;
                r10 = B10;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (R10 == 0) {
            try {
                R10 = cVarG.r(false);
                n.d(R10);
                if (z10) {
                    cVarG.t();
                    z10 = false;
                }
            } catch (IOException e13) {
                if (e == null) {
                    throw e13;
                }
                AbstractC1151c.a(e, e13);
                throw e;
            }
        }
        D dC = R10.r(bI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int iZ = dC.z();
        if (b(iZ)) {
            D.a aVarR2 = cVarG.r(false);
            n.d(aVarR2);
            if (z10) {
                cVarG.t();
            }
            dC = aVarR2.r(bI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            iZ = dC.z();
        }
        cVarG.s(dC);
        D dC2 = (this.f11748a && iZ == 101) ? dC.a0().b(Ic.e.f7743c).c() : dC.a0().b(cVarG.q(dC)).c();
        if (q.y("close", dC2.r0().f("Connection"), true) || q.y("close", D.P(dC2, "Connection", null, 2, null), true)) {
            cVarG.o();
        }
        if (iZ == 204 || iZ == 205) {
            E eM = dC2.m();
            if ((eM != null ? eM.j() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(iZ);
                sb2.append(" had non-zero Content-Length: ");
                E eM2 = dC2.m();
                sb2.append(eM2 != null ? Long.valueOf(eM2.j()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return dC2;
    }
}
