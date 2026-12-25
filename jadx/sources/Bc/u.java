package Bc;

import Cc.z;
import kotlin.jvm.functions.Function2;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    public static final void b(final r rVar, Qa.i iVar) {
        if (((Number) iVar.M0(0, new Function2() { // from class: Bc.t
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return Integer.valueOf(u.c(rVar, ((Integer) obj).intValue(), (Qa.i.b) obj2));
            }
        })).intValue() == rVar.f2225v) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + rVar.f2224u + ",\n\t\tbut emission happened in " + iVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(r rVar, int i10, Qa.i.b bVar) {
        Qa.i.c key = bVar.getKey();
        Qa.i.b bVarM = rVar.f2224u.m(key);
        if (key != InterfaceC3173w0.f45394o) {
            if (bVar != bVarM) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) bVarM;
        p026bb.n.e(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC3173w0 interfaceC3173w0D = d((InterfaceC3173w0) bVar, interfaceC3173w0);
        if (interfaceC3173w0D == interfaceC3173w0) {
            return interfaceC3173w0 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC3173w0D + ", expected child of " + interfaceC3173w0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final InterfaceC3173w0 d(InterfaceC3173w0 interfaceC3173w0, InterfaceC3173w0 interfaceC3173w1) {
        while (interfaceC3173w0 != null) {
            if (interfaceC3173w0 == interfaceC3173w1 || !(interfaceC3173w0 instanceof z)) {
                return interfaceC3173w0;
            }
            interfaceC3173w0 = ((z) interfaceC3173w0).f0();
        }
        return null;
    }
}
