package Bc;

import Ac.InterfaceC0652d;
import Cc.K;
import kotlin.jvm.functions.Function2;
import p026bb.J;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object b(Qa.i iVar, Object obj, Object obj2, Function2 function2, Qa.e eVar) {
        Object objI = K.i(iVar, obj2);
        try {
            w wVar = new w(eVar, iVar);
            Object objD = !(function2 instanceof Sa.a) ? Ra.b.d(function2, obj, wVar) : ((Function2) J.e(function2, 2)).w(obj, wVar);
            K.f(iVar, objI);
            if (objD == Ra.b.e()) {
                Sa.h.c(eVar);
            }
            return objD;
        } catch (Throwable th) {
            K.f(iVar, objI);
            throw th;
        }
    }

    public static /* synthetic */ Object c(Qa.i iVar, Object obj, Object obj2, Function2 function2, Qa.e eVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = K.g(iVar);
        }
        return b(iVar, obj, obj2, function2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0652d d(InterfaceC0652d interfaceC0652d, Qa.i iVar) {
        return ((interfaceC0652d instanceof v) || (interfaceC0652d instanceof o)) ? interfaceC0652d : new y(interfaceC0652d, iVar);
    }
}
