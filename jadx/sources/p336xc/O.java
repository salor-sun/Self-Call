package p336xc;

import Cc.C0706d;
import Cc.z;
import Dc.b;
import Qa.e;
import Qa.i;
import Sa.h;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O {
    public static final N a(i iVar) {
        if (iVar.m(InterfaceC3173w0.f45394o) == null) {
            iVar = iVar.R0(A0.b(null, 1, null));
        }
        return new C0706d(iVar);
    }

    public static final N b() {
        return new C0706d(Q0.b(null, 1, null).R0(C3134c0.c()));
    }

    public static final void c(N n10, CancellationException cancellationException) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) n10.getCoroutineContext().m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            interfaceC3173w0.j(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + n10).toString());
    }

    public static /* synthetic */ void d(N n10, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c(n10, cancellationException);
    }

    public static final Object e(Function2 function2, e eVar) {
        z zVar = new z(eVar.a(), eVar);
        Object objB = b.b(zVar, zVar, function2);
        if (objB == Ra.b.e()) {
            h.c(eVar);
        }
        return objB;
    }

    public static final void f(N n10) {
        AbstractC3179z0.i(n10.getCoroutineContext());
    }

    public static final boolean g(N n10) {
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) n10.getCoroutineContext().m(InterfaceC3173w0.f45394o);
        if (interfaceC3173w0 != null) {
            return interfaceC3173w0.b();
        }
        return true;
    }

    public static final N h(N n10, i iVar) {
        return new C0706d(n10.getCoroutineContext().R0(iVar));
    }
}
