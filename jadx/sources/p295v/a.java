package p295v;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p281u.q;
import p281u.s;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes.dex */
final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f44135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f44136b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f44137c = new s();

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    static final class C0597a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44138u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ q f44140w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function2 f44141x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0597a(q qVar, Function2 function2, e eVar) {
            super(2, eVar);
            this.f44140w = qVar;
            this.f44141x = function2;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return a.this.new C0597a(this.f44140w, this.f44141x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f44138u;
            if (i10 == 0) {
                r.b(obj);
                s sVar = a.this.f44137c;
                k kVar = a.this.f44136b;
                q qVar = this.f44140w;
                Function2 function2 = this.f44141x;
                this.f44138u = 1;
                if (sVar.d(kVar, qVar, function2, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((C0597a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final class b implements k {
        b() {
        }

        @Override // p295v.k
        public void a(float f10) {
            a.this.e().c(Float.valueOf(f10));
        }
    }

    public a(Function1 function1) {
        this.f44135a = function1;
    }

    @Override // p295v.p
    public Object b(q qVar, Function2 function2, e eVar) {
        Object objE = O.e(new C0597a(qVar, function2, null), eVar);
        return objE == Ra.b.e() ? objE : D.f10906a;
    }

    public final Function1 e() {
        return this.f44135a;
    }
}
