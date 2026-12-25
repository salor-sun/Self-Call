package Bc;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.D;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.O;
import p336xc.P;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p012ab.o f2196u;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2197u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f2198v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f2200x;

        /* JADX INFO: renamed from: Bc.i$a$a, reason: collision with other inner class name */
        static final class C0024a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ D f2201q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ N f2202r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ i f2203s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ InterfaceC0652d f2204t;

            /* JADX INFO: renamed from: Bc.i$a$a$a, reason: collision with other inner class name */
            static final class C0025a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f2205u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ i f2206v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ InterfaceC0652d f2207w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ Object f2208x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0025a(i iVar, InterfaceC0652d interfaceC0652d, Object obj, Qa.e eVar) {
                    super(2, eVar);
                    this.f2206v = iVar;
                    this.f2207w = interfaceC0652d;
                    this.f2208x = obj;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new C0025a(this.f2206v, this.f2207w, this.f2208x, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f2205u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        p012ab.o oVar = this.f2206v.f2196u;
                        InterfaceC0652d interfaceC0652d = this.f2207w;
                        Object obj2 = this.f2208x;
                        this.f2205u = 1;
                        if (oVar.r(interfaceC0652d, obj2, this) == objE) {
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
                    return ((C0025a) m(n10, eVar)).t(Ma.D.f10906a);
                }
            }

            /* JADX INFO: renamed from: Bc.i$a$a$b */
            static final class b extends Sa.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                Object f2209t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                Object f2210u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                Object f2211v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                /* synthetic */ Object f2212w;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                int f2214y;

                b(Qa.e eVar) {
                    super(eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    this.f2212w = obj;
                    this.f2214y |= Integer.MIN_VALUE;
                    return C0024a.this.d(null, this);
                }
            }

            C0024a(D d10, N n10, i iVar, InterfaceC0652d interfaceC0652d) {
                this.f2201q = d10;
                this.f2202r = n10;
                this.f2203s = iVar;
                this.f2204t = interfaceC0652d;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Ac.InterfaceC0652d
            public final Object d(Object obj, Qa.e eVar) {
                b bVar;
                C0024a c0024a;
                if (eVar instanceof b) {
                    bVar = (b) eVar;
                    int i10 = bVar.f2214y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f2214y = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(eVar);
                    }
                } else {
                    bVar = new b(eVar);
                }
                Object obj2 = bVar.f2212w;
                Object objE = Ra.b.e();
                int i11 = bVar.f2214y;
                if (i11 == 0) {
                    Ma.r.b(obj2);
                    InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) this.f2201q.f27317q;
                    if (interfaceC3173w0 != null) {
                        interfaceC3173w0.j(new j());
                        bVar.f2209t = this;
                        bVar.f2210u = obj;
                        bVar.f2211v = interfaceC3173w0;
                        bVar.f2214y = 1;
                        if (interfaceC3173w0.N0(bVar) == objE) {
                            return objE;
                        }
                    }
                    c0024a = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = bVar.f2210u;
                    c0024a = (C0024a) bVar.f2209t;
                    Ma.r.b(obj2);
                }
                c0024a.f2201q.f27317q = AbstractC3149k.d(c0024a.f2202r, null, P.UNDISPATCHED, new C0025a(c0024a.f2203s, c0024a.f2204t, obj, null), 1, null);
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            super(2, eVar);
            this.f2200x = interfaceC0652d;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = i.this.new a(this.f2200x, eVar);
            aVar.f2198v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f2197u;
            if (i10 == 0) {
                Ma.r.b(obj);
                N n10 = (N) this.f2198v;
                D d10 = new D();
                i iVar = i.this;
                InterfaceC0651c interfaceC0651c = iVar.f2192t;
                C0024a c0024a = new C0024a(d10, n10, iVar, this.f2200x);
                this.f2197u = 1;
                if (interfaceC0651c.a(c0024a, this) == objE) {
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

    public /* synthetic */ i(p012ab.o oVar, InterfaceC0651c interfaceC0651c, Qa.i iVar, int i10, p364zc.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, interfaceC0651c, (i11 & 4) != 0 ? Qa.j.f13810q : iVar, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? p364zc.a.SUSPEND : aVar);
    }

    @Override // Bc.e
    protected e h(Qa.i iVar, int i10, p364zc.a aVar) {
        return new i(this.f2196u, this.f2192t, iVar, i10, aVar);
    }

    @Override // Bc.g
    protected Object s(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        Object objE = O.e(new a(interfaceC0652d, null), eVar);
        return objE == Ra.b.e() ? objE : Ma.D.f10906a;
    }

    public i(p012ab.o oVar, InterfaceC0651c interfaceC0651c, Qa.i iVar, int i10, p364zc.a aVar) {
        super(interfaceC0651c, iVar, i10, aVar);
        this.f2196u = oVar;
    }
}
