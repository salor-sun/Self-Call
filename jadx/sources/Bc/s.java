package Bc;

import Ac.InterfaceC0652d;
import p026bb.AbstractC1954l;
import p026bb.J;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p012ab.o f2228a;

    /* synthetic */ class a extends AbstractC1954l implements p012ab.o {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f2229z = new a();

        a() {
            super(3, InterfaceC0652d.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Object r(InterfaceC0652d interfaceC0652d, Object obj, Qa.e eVar) {
            return interfaceC0652d.d(obj, eVar);
        }
    }

    static {
        a aVar = a.f2229z;
        p026bb.n.e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f2228a = (p012ab.o) J.e(aVar, 3);
    }
}
