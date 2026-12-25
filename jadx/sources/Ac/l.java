package Ac;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f720a = new Function1() { // from class: Ac.j
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return l.d(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f721b = new Function2() { // from class: Ac.k
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return Boolean.valueOf(l.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return p026bb.n.c(obj, obj2);
    }

    public static final InterfaceC0651c e(InterfaceC0651c interfaceC0651c) {
        return interfaceC0651c instanceof G ? interfaceC0651c : f(interfaceC0651c, f720a, f721b);
    }

    private static final InterfaceC0651c f(InterfaceC0651c interfaceC0651c, Function1 function1, Function2 function2) {
        if (interfaceC0651c instanceof C0650b) {
            C0650b c0650b = (C0650b) interfaceC0651c;
            if (c0650b.f703r == function1 && c0650b.f704s == function2) {
                return interfaceC0651c;
            }
        }
        return new C0650b(interfaceC0651c, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }
}
