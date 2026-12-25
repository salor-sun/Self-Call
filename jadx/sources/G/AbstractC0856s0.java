package G;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: G.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0856s0 {
    public static final InterfaceC0853r0 a(Qa.i iVar) {
        InterfaceC0853r0 interfaceC0853r0 = (InterfaceC0853r0) iVar.m(InterfaceC0853r0.f5978b);
        if (interfaceC0853r0 != null) {
            return interfaceC0853r0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final Object b(Function1 function1, Qa.e eVar) {
        return a(eVar.a()).z(function1, eVar);
    }
}
