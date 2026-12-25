package p338y0;

import B0.AbstractC0689h;
import B0.p;
import B0.q;
import B0.r;
import E0.e;
import I0.a;
import I0.j;
import I0.o;
import K0.v;
import K0.w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.P;
import p001a0.Z;
import p001a0.w0;
import p026bb.n;
import p029c0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f45537a = w.d(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f45538b = w.d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f45539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f45540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o f45541e;

    static {
        Z.a aVar = Z.f19739b;
        f45539c = aVar.d();
        long jA = aVar.a();
        f45540d = jA;
        f45541e = o.f7333a.b(jA);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184  */
    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:0x018d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0193  */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x019b  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:11:0x003a A[PHI: r11
      0x003a: PHI (r11v6 long) = 
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v7 long)
     binds: [B:40:0x00a9, B:52:0x00db, B:49:0x00cf, B:46:0x00c3, B:43:0x00b7, B:38:0x009b, B:33:0x008c, B:27:0x0074, B:24:0x006c, B:21:0x0060, B:18:0x0054, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0156  */
    /* JADX WARN: Code duplicated, block: B:88:0x015d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162  */
    /* JADX WARN: Code duplicated, block: B:91:0x0166  */
    /* JADX WARN: Code duplicated, block: B:92:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0174  */
    /* JADX WARN: Code duplicated, block: B:97:0x0178  */
    public static final H0 b(H0 h10, long j10, P p10, float f10, long j11, r rVar, p pVar, q qVar, AbstractC0689h abstractC0689h, String str, long j12, a aVar, I0.p pVar2, e eVar, long j13, j jVar, w0 w0Var, E e10, g gVar) {
        long jK;
        I0.p pVar3;
        long jD;
        o oVarB;
        AbstractC0689h abstractC0689hI;
        r rVarN;
        p pVarL;
        q qVarM;
        long jO;
        I0.p pVarU;
        e eVarP;
        g gVarH;
        String strJ = str;
        a aVarE = aVar;
        j jVarS = jVar;
        w0 w0VarR = w0Var;
        if (!(v.f(j11) == 0)) {
            jK = j11;
            if (!v.e(jK, h10.k())) {
                pVar3 = pVar2;
                jD = j13;
            }
            if (p10 != null) {
                oVarB = o.f7333a.a(p10, f10);
            } else {
                oVarB = o.f7333a.b(j10);
            }
            o oVarF = h10.t().f(oVarB);
            if (abstractC0689h == null) {
                abstractC0689hI = h10.i();
            } else {
                abstractC0689hI = abstractC0689h;
            }
            if (v.f(jK) == 0) {
                jK = h10.k();
            }
            if (rVar == null) {
                rVarN = h10.n();
            } else {
                rVarN = rVar;
            }
            if (pVar == null) {
                pVarL = h10.l();
            } else {
                pVarL = pVar;
            }
            if (qVar == null) {
                qVarM = h10.m();
            } else {
                qVarM = qVar;
            }
            if (strJ == null) {
                strJ = h10.j();
            }
            if (v.f(j12) == 0) {
                jO = h10.o();
            } else {
                jO = j12;
            }
            if (aVarE == null) {
                aVarE = h10.e();
            }
            if (pVar3 == null) {
                pVarU = h10.u();
            } else {
                pVarU = pVar3;
            }
            if (eVar == null) {
                eVarP = h10.p();
            } else {
                eVarP = eVar;
            }
            if (jD == 16) {
                jD = h10.d();
            }
            if (jVarS == null) {
                jVarS = h10.s();
            }
            if (w0VarR == null) {
                w0VarR = h10.r();
            }
            w0 w0Var2 = w0VarR;
            c(h10, e10);
            if (gVar == null) {
                gVarH = h10.h();
            } else {
                gVarH = gVar;
            }
            return new H0(oVarF, jK, rVarN, pVarL, qVarM, abstractC0689hI, strJ, jO, aVarE, pVarU, eVarP, jD, jVarS, w0Var2, (E) null, gVarH, (DefaultConstructorMarker) null);
        }
        jK = j11;
        if ((p10 != null || j10 == 16 || Z.m(j10, h10.t().b())) && ((pVar == null || n.c(pVar, h10.l())) && ((rVar == null || n.c(rVar, h10.n())) && (abstractC0689h == null || abstractC0689h == h10.i())))) {
            if ((v.f(j12) == 0) || v.e(j12, h10.o())) {
                if ((jVarS == null || n.c(jVarS, h10.s())) && n.c(p10, h10.t().i()) && ((p10 == null || f10 == h10.t().a()) && ((qVar == null || n.c(qVar, h10.m())) && ((strJ == null || n.c(strJ, h10.j())) && (aVarE == null || n.c(aVarE, h10.e())))))) {
                    if (pVar2 != null) {
                        pVar3 = pVar2;
                        if (n.c(pVar3, h10.u())) {
                        }
                    } else {
                        pVar3 = pVar2;
                    }
                    if (eVar == null || n.c(eVar, h10.p())) {
                        if (j13 != 16) {
                            jD = j13;
                            if (Z.m(jD, h10.d())) {
                            }
                        } else {
                            jD = j13;
                        }
                        if ((w0VarR == null || n.c(w0VarR, h10.r())) && (gVar == null || n.c(gVar, h10.h()))) {
                            return h10;
                        }
                    }
                } else {
                    pVar3 = pVar2;
                }
                jD = j13;
            } else {
                pVar3 = pVar2;
                jD = j13;
            }
        } else {
            pVar3 = pVar2;
            jD = j13;
        }
        if (p10 != null) {
            oVarB = o.f7333a.a(p10, f10);
        } else {
            oVarB = o.f7333a.b(j10);
        }
        o oVarF2 = h10.t().f(oVarB);
        if (abstractC0689h == null) {
            abstractC0689hI = h10.i();
        } else {
            abstractC0689hI = abstractC0689h;
        }
        if (v.f(jK) == 0) {
            jK = h10.k();
        }
        if (rVar == null) {
            rVarN = h10.n();
        } else {
            rVarN = rVar;
        }
        if (pVar == null) {
            pVarL = h10.l();
        } else {
            pVarL = pVar;
        }
        if (qVar == null) {
            qVarM = h10.m();
        } else {
            qVarM = qVar;
        }
        if (strJ == null) {
            strJ = h10.j();
        }
        if (v.f(j12) == 0) {
            jO = h10.o();
        } else {
            jO = j12;
        }
        if (aVarE == null) {
            aVarE = h10.e();
        }
        if (pVar3 == null) {
            pVarU = h10.u();
        } else {
            pVarU = pVar3;
        }
        if (eVar == null) {
            eVarP = h10.p();
        } else {
            eVarP = eVar;
        }
        if (jD == 16) {
            jD = h10.d();
        }
        if (jVarS == null) {
            jVarS = h10.s();
        }
        if (w0VarR == null) {
            w0VarR = h10.r();
        }
        w0 w0Var3 = w0VarR;
        c(h10, e10);
        if (gVar == null) {
            gVarH = h10.h();
        } else {
            gVarH = gVar;
        }
        return new H0(oVarF2, jK, rVarN, pVarL, qVarM, abstractC0689hI, strJ, jO, aVarE, pVarU, eVarP, jD, jVarS, w0Var3, (E) null, gVarH, (DefaultConstructorMarker) null);
    }

    private static final E c(H0 h10, E e10) {
        h10.q();
        return e10;
    }

    public static final H0 d(H0 h10) {
        o oVarD = h10.t().d(new p012ab.a() { // from class: y0.I0
            @Override // p012ab.a
            public final Object invoke() {
                return J0.e();
            }
        });
        long jK = v.f(h10.k()) == 0 ? f45537a : h10.k();
        r rVarN = h10.n();
        if (rVarN == null) {
            rVarN = r.f1000r.c();
        }
        r rVar = rVarN;
        p pVarL = h10.l();
        p pVarC = p.c(pVarL != null ? pVarL.i() : p.f979b.b());
        q qVarM = h10.m();
        q qVarB = q.b(qVarM != null ? qVarM.h() : q.f983b.a());
        AbstractC0689h abstractC0689hI = h10.i();
        if (abstractC0689hI == null) {
            abstractC0689hI = AbstractC0689h.f955b.a();
        }
        AbstractC0689h abstractC0689h = abstractC0689hI;
        String strJ = h10.j();
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        long jO = v.f(h10.o()) == 0 ? f45538b : h10.o();
        a aVarE = h10.e();
        a aVarB = a.b(aVarE != null ? aVarE.h() : a.f7250b.a());
        I0.p pVarU = h10.u();
        if (pVarU == null) {
            pVarU = I0.p.f7336c.a();
        }
        I0.p pVar = pVarU;
        e eVarP = h10.p();
        if (eVarP == null) {
            eVarP = e.f4426s.a();
        }
        e eVar = eVarP;
        long jD = h10.d();
        if (jD == 16) {
            jD = f45539c;
        }
        long j10 = jD;
        j jVarS = h10.s();
        if (jVarS == null) {
            jVarS = j.f7318b.b();
        }
        j jVar = jVarS;
        w0 w0VarR = h10.r();
        if (w0VarR == null) {
            w0VarR = w0.f19787d.a();
        }
        w0 w0Var = w0VarR;
        h10.q();
        g gVarH = h10.h();
        if (gVarH == null) {
            gVarH = p029c0.j.f27566a;
        }
        return new H0(oVarD, jK, rVar, pVarC, qVarB, abstractC0689h, str, jO, aVarB, pVar, eVar, j10, jVar, w0Var, (E) null, gVarH, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o e() {
        return f45541e;
    }
}
