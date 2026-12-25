package Ac;

import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;

/* JADX INFO: renamed from: Ac.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC0656h {

    /* JADX INFO: renamed from: Ac.h$a */
    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f718u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f719v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0651c interfaceC0651c, Qa.e eVar) {
            super(2, eVar);
            this.f719v = interfaceC0651c;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f719v, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f718u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC0651c interfaceC0651c = this.f719v;
                this.f718u = 1;
                if (AbstractC0653e.d(interfaceC0651c, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final Object a(InterfaceC0651c interfaceC0651c, Qa.e eVar) {
        Object objA = interfaceC0651c.a(Bc.o.f2219q, eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    public static final Object b(InterfaceC0651c interfaceC0651c, Function2 function2, Qa.e eVar) {
        Object objD = AbstractC0653e.d(AbstractC0657i.b(AbstractC0653e.n(interfaceC0651c, function2), 0, null, 2, null), eVar);
        return objD == Ra.b.e() ? objD : Ma.D.f10906a;
    }

    public static final InterfaceC3173w0 c(InterfaceC0651c interfaceC0651c, N n10) {
        return AbstractC3149k.d(n10, null, null, new a(interfaceC0651c, null), 3, null);
    }
}
