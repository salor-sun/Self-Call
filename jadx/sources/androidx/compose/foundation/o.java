package androidx.compose.foundation;

import Ma.D;
import kotlin.jvm.functions.Function2;
import p114i0.C2521q;
import p114i0.EnumC2522s;
import p114i0.u;
import p198o0.t0;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
final class o extends androidx.compose.ui.e.c implements t0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p309w.k f21636E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p309w.f f21637F;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21638t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f21639u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21641w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f21639u = obj;
            this.f21641w |= Integer.MIN_VALUE;
            return o.this.O1(this);
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21642t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21644v;

        b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f21642t = obj;
            this.f21644v |= Integer.MIN_VALUE;
            return o.this.P1(this);
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21645u;

        c(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return o.this.new c(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21645u;
            if (i10 == 0) {
                Ma.r.b(obj);
                o oVar = o.this;
                this.f21645u = 1;
                if (oVar.O1(this) == objE) {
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
        public final Object w(N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class d extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21647u;

        d(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return o.this.new d(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21647u;
            if (i10 == 0) {
                Ma.r.b(obj);
                o oVar = o.this;
                this.f21647u = 1;
                if (oVar.P1(this) == objE) {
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
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    public o(p309w.k kVar) {
        this.f21636E = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O1(Qa.e eVar) {
        a aVar;
        p309w.f fVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f21641w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f21641w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f21639u;
        Object objE = Ra.b.e();
        int i11 = aVar.f21641w;
        if (i11 == 0) {
            Ma.r.b(obj);
            if (this.f21637F == null) {
                p309w.f fVar2 = new p309w.f();
                p309w.k kVar = this.f21636E;
                aVar.f21638t = fVar2;
                aVar.f21641w = 1;
                if (kVar.a(fVar2, aVar) == objE) {
                    return objE;
                }
                fVar = fVar2;
            }
            return D.f10906a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fVar = (p309w.f) aVar.f21638t;
        Ma.r.b(obj);
        this.f21637F = fVar;
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P1(Qa.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f21644v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f21644v = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f21642t;
        Object objE = Ra.b.e();
        int i11 = bVar.f21644v;
        if (i11 == 0) {
            Ma.r.b(obj);
            p309w.f fVar = this.f21637F;
            if (fVar != null) {
                p309w.g gVar = new p309w.g(fVar);
                p309w.k kVar = this.f21636E;
                bVar.f21644v = 1;
                if (kVar.a(gVar, bVar) == objE) {
                    return objE;
                }
            }
            return D.f10906a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ma.r.b(obj);
        this.f21637F = null;
        return D.f10906a;
    }

    private final void Q1() {
        p309w.f fVar = this.f21637F;
        if (fVar != null) {
            this.f21636E.c(new p309w.g(fVar));
            this.f21637F = null;
        }
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        if (enumC2522s == EnumC2522s.Main) {
            int iF = c2521q.f();
            u.a aVar = u.f37500a;
            if (u.i(iF, aVar.a())) {
                AbstractC3149k.d(m1(), null, null, new c(null), 3, null);
            } else if (u.i(iF, aVar.b())) {
                AbstractC3149k.d(m1(), null, null, new d(null), 3, null);
            }
        }
    }

    @Override // p198o0.t0
    public void J0() {
        Q1();
    }

    public final void R1(p309w.k kVar) {
        if (p026bb.n.c(this.f21636E, kVar)) {
            return;
        }
        Q1();
        this.f21636E = kVar;
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        Q1();
    }
}
