package p336xc;

import Ma.D;
import Ma.r;
import Qa.e;
import Qa.i;
import Qa.j;
import Ra.b;
import Sa.m;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: xc.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3167t0 {

    /* JADX INFO: renamed from: xc.t0$a */
    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f45387u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f45388v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p012ab.a f45389w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p012ab.a aVar, e eVar) {
            super(2, eVar);
            this.f45389w = aVar;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f45389w, eVar);
            aVar.f45388v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            b.e();
            if (this.f45387u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return AbstractC3167t0.d(((N) this.f45388v).getCoroutineContext(), this.f45389w);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final Object b(i iVar, p012ab.a aVar, e eVar) {
        return AbstractC3145i.f(iVar, new a(aVar, null), eVar);
    }

    public static /* synthetic */ Object c(i iVar, p012ab.a aVar, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = j.f13810q;
        }
        return b(iVar, aVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(i iVar, p012ab.a aVar) throws Throwable {
        try {
            T0 t10 = new T0();
            t10.C(AbstractC3179z0.k(iVar));
            try {
                return aVar.invoke();
            } finally {
                t10.z();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
