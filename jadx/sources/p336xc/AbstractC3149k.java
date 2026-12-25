package p336xc;

import Cc.K;
import Cc.z;
import Dc.a;
import Dc.b;
import Qa.e;
import Qa.f;
import Qa.i;
import Qa.j;
import Sa.h;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: xc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC3149k {
    public static final V a(N n10, i iVar, P p10, Function2 function2) {
        i iVarK = H.k(n10, iVar);
        W e10 = p10.g() ? new E0(iVarK, function2) : new W(iVarK, true);
        e10.a1(p10, e10, function2);
        return e10;
    }

    public static /* synthetic */ V b(N n10, i iVar, P p10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = j.f13810q;
        }
        if ((i10 & 2) != 0) {
            p10 = P.DEFAULT;
        }
        return AbstractC3145i.a(n10, iVar, p10, function2);
    }

    public static final InterfaceC3173w0 c(N n10, i iVar, P p10, Function2 function2) {
        i iVarK = H.k(n10, iVar);
        O0 f10 = p10.g() ? new F0(iVarK, function2) : new O0(iVarK, true);
        f10.a1(p10, f10, function2);
        return f10;
    }

    public static /* synthetic */ InterfaceC3173w0 d(N n10, i iVar, P p10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = j.f13810q;
        }
        if ((i10 & 2) != 0) {
            p10 = P.DEFAULT;
        }
        return AbstractC3145i.c(n10, iVar, p10, function2);
    }

    public static final Object e(i iVar, Function2 function2, e eVar) {
        Object objB1;
        i iVarA = eVar.a();
        i iVarJ = H.j(iVarA, iVar);
        AbstractC3179z0.i(iVarJ);
        if (iVarJ == iVarA) {
            z zVar = new z(iVarJ, eVar);
            objB1 = b.b(zVar, zVar, function2);
        } else {
            f.b bVar = f.f13808c;
            if (n.c(iVarJ.m(bVar), iVarA.m(bVar))) {
                Y0 y10 = new Y0(iVarJ, eVar);
                i iVarA2 = y10.a();
                Object objI = K.i(iVarA2, null);
                try {
                    Object objB = b.b(y10, y10, function2);
                    K.f(iVarA2, objI);
                    objB1 = objB;
                } catch (Throwable th) {
                    K.f(iVarA2, objI);
                    throw th;
                }
            } else {
                Z z10 = new Z(iVarJ, eVar);
                a.c(function2, z10, z10);
                objB1 = z10.b1();
            }
        }
        if (objB1 == Ra.b.e()) {
            h.c(eVar);
        }
        return objB1;
    }
}
