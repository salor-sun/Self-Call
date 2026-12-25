package Dc;

import Cc.K;
import Cc.z;
import Ma.q;
import Ma.r;
import Qa.e;
import Qa.i;
import Sa.h;
import kotlin.jvm.functions.Function2;
import p026bb.J;
import p336xc.B;
import p336xc.D0;
import p336xc.U0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final void a(Function2 function2, Object obj, e eVar) {
        e eVarA = h.a(eVar);
        try {
            i iVarA = eVarA.a();
            Object objI = K.i(iVarA, null);
            try {
                h.b(eVarA);
                Object objD = !(function2 instanceof Sa.a) ? Ra.b.d(function2, obj, eVarA) : ((Function2) J.e(function2, 2)).w(obj, eVarA);
                K.f(iVarA, objI);
                if (objD != Ra.b.e()) {
                    eVarA.H(q.b(objD));
                }
            } catch (Throwable th) {
                K.f(iVarA, objI);
                throw th;
            }
        } catch (Throwable th2) {
            q.a aVar = q.f10928r;
            eVarA.H(q.b(r.a(th2)));
        }
    }

    public static final Object b(z zVar, Object obj, Function2 function2) {
        Object b10;
        try {
            b10 = !(function2 instanceof Sa.a) ? Ra.b.d(function2, obj, zVar) : ((Function2) J.e(function2, 2)).w(obj, zVar);
        } catch (Throwable th) {
            b10 = new B(th, false, 2, null);
        }
        if (b10 == Ra.b.e()) {
            return Ra.b.e();
        }
        Object objU0 = zVar.u0(b10);
        if (objU0 == D0.f45291b) {
            return Ra.b.e();
        }
        if (objU0 instanceof B) {
            throw ((B) objU0).f45272a;
        }
        return D0.h(objU0);
    }

    public static final Object c(z zVar, Object obj, Function2 function2) throws Throwable {
        Object b10;
        try {
            b10 = !(function2 instanceof Sa.a) ? Ra.b.d(function2, obj, zVar) : ((Function2) J.e(function2, 2)).w(obj, zVar);
        } catch (Throwable th) {
            b10 = new B(th, false, 2, null);
        }
        if (b10 == Ra.b.e()) {
            return Ra.b.e();
        }
        Object objU0 = zVar.u0(b10);
        if (objU0 == D0.f45291b) {
            return Ra.b.e();
        }
        if (objU0 instanceof B) {
            Throwable th2 = ((B) objU0).f45272a;
            if (!(th2 instanceof U0) || ((U0) th2).f45326q != zVar) {
                throw th2;
            }
            if (b10 instanceof B) {
                throw ((B) b10).f45272a;
            }
        } else {
            b10 = D0.h(objU0);
        }
        return b10;
    }
}
