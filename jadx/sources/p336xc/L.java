package p336xc;

import Cc.AbstractC0708f;
import Ma.AbstractC1151c;
import Qa.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class L {
    public static final void a(i iVar, Throwable th) {
        try {
            K k10 = (K) iVar.m(K.f45304n);
            if (k10 != null) {
                k10.a0(iVar, th);
            } else {
                AbstractC0708f.a(iVar, th);
            }
        } catch (Throwable th2) {
            AbstractC0708f.a(iVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        AbstractC1151c.a(runtimeException, th);
        return runtimeException;
    }
}
