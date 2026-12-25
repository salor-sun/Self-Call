package p295v;

import K0.y;
import Ma.D;
import Ma.r;
import Qa.e;
import Sa.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p281u.q;
import p309w.k;
import p336xc.AbstractC3149k;
import p336xc.N;
import p336xc.P;

/* JADX INFO: loaded from: classes.dex */
public final class o extends j {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private p f44226Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private s f44227R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f44228S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private p012ab.o f44229T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private p012ab.o f44230U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f44231V;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44232u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f44233v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function2 f44234w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ o f44235x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, o oVar, e eVar) {
            super(2, eVar);
            this.f44234w = function2;
            this.f44235x = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D C(k kVar, o oVar, p295v.b.C0598b c0598b) {
            kVar.a(m.i(oVar.w2(c0598b.a()), oVar.f44227R));
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object w(k kVar, e eVar) {
            return ((a) m(kVar, eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f44234w, this.f44235x, eVar);
            aVar.f44233v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f44232u;
            if (i10 == 0) {
                r.b(obj);
                final k kVar = (k) this.f44233v;
                Function2 function2 = this.f44234w;
                final o oVar = this.f44235x;
                Function1 function1 = new Function1() { // from class: v.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj2) {
                        return o.a.C(kVar, oVar, (b.C0598b) obj2);
                    }
                };
                this.f44232u = 1;
                if (function2.w(function1, this) == objE) {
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
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44236u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f44237v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f44239x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, e eVar) {
            super(2, eVar);
            this.f44239x = j10;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = o.this.new b(this.f44239x, eVar);
            bVar.f44237v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f44236u;
            if (i10 == 0) {
                r.b(obj);
                N n10 = (N) this.f44237v;
                p012ab.o oVar = o.this.f44229T;
                Z.e eVarD = Z.e.d(this.f44239x);
                this.f44236u = 1;
                if (oVar.r(n10, eVarD, this) == objE) {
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
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44240u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f44241v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f44243x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, e eVar) {
            super(2, eVar);
            this.f44243x = j10;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            c cVar = o.this.new c(this.f44243x, eVar);
            cVar.f44241v = obj;
            return cVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f44240u;
            if (i10 == 0) {
                r.b(obj);
                N n10 = (N) this.f44241v;
                p012ab.o oVar = o.this.f44230U;
                Float fB = Sa.b.b(m.j(o.this.v2(this.f44243x), o.this.f44227R));
                this.f44240u = 1;
                if (oVar.r(n10, fB, this) == objE) {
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
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    public o(p pVar, Function1 function1, s sVar, boolean z10, k kVar, boolean z11, p012ab.o oVar, p012ab.o oVar2, boolean z12) {
        super(function1, z10, kVar, sVar);
        this.f44226Q = pVar;
        this.f44227R = sVar;
        this.f44228S = z11;
        this.f44229T = oVar;
        this.f44230U = oVar2;
        this.f44231V = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long v2(long j10) {
        return y.e(j10, this.f44231V ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long w2(long j10) {
        return Z.e.r(j10, this.f44231V ? -1.0f : 1.0f);
    }

    @Override // p295v.j
    public Object f2(Function2 function2, e eVar) {
        Object objB = this.f44226Q.b(q.UserInput, new a(function2, this, null), eVar);
        return objB == Ra.b.e() ? objB : D.f10906a;
    }

    @Override // p295v.j
    public void i2(long j10) {
        if (!t1() || n.c(this.f44229T, m.f44220a)) {
            return;
        }
        AbstractC3149k.d(m1(), null, P.UNDISPATCHED, new b(j10, null), 1, null);
    }

    @Override // p295v.j
    public void j2(long j10) {
        if (!t1() || n.c(this.f44230U, m.f44221b)) {
            return;
        }
        AbstractC3149k.d(m1(), null, P.UNDISPATCHED, new c(j10, null), 1, null);
    }

    @Override // p295v.j
    public boolean n2() {
        return this.f44228S;
    }

    public final void x2(p pVar, Function1 function1, s sVar, boolean z10, k kVar, boolean z11, p012ab.o oVar, p012ab.o oVar2, boolean z12) {
        boolean z13;
        boolean z14 = true;
        if (n.c(this.f44226Q, pVar)) {
            z13 = false;
        } else {
            this.f44226Q = pVar;
            z13 = true;
        }
        if (this.f44227R != sVar) {
            this.f44227R = sVar;
            z13 = true;
        }
        if (this.f44231V != z12) {
            this.f44231V = z12;
        } else {
            z14 = z13;
        }
        this.f44229T = oVar;
        this.f44230U = oVar2;
        this.f44228S = z11;
        p2(function1, z10, kVar, sVar, z14);
    }
}
