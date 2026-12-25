package Bc;

import Ac.InterfaceC0652d;
import Cc.K;
import Ma.D;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
final class y implements InterfaceC0652d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qa.i f2234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f2235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Function2 f2236s;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2237u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f2238v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f2239w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            super(2, eVar);
            this.f2239w = interfaceC0652d;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f2239w, eVar);
            aVar.f2238v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f2237u;
            if (i10 == 0) {
                Ma.r.b(obj);
                Object obj2 = this.f2238v;
                InterfaceC0652d interfaceC0652d = this.f2239w;
                this.f2237u = 1;
                if (interfaceC0652d.d(obj2, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(Object obj, Qa.e eVar) {
            return ((a) m(obj, eVar)).t(D.f10906a);
        }
    }

    public y(InterfaceC0652d interfaceC0652d, Qa.i iVar) {
        this.f2234q = iVar;
        this.f2235r = K.g(iVar);
        this.f2236s = new a(interfaceC0652d, null);
    }

    @Override // Ac.InterfaceC0652d
    public Object d(Object obj, Qa.e eVar) {
        Object objB = f.b(this.f2234q, obj, this.f2235r, this.f2236s, eVar);
        return objB == Ra.b.e() ? objB : D.f10906a;
    }
}
