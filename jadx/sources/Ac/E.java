package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
final class E implements C {

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f669u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f670v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ G f671w;

        /* JADX INFO: renamed from: Ac.E$a$a, reason: collision with other inner class name */
        static final class C0006a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p026bb.z f672q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ InterfaceC0652d f673r;

            /* JADX INFO: renamed from: Ac.E$a$a$a, reason: collision with other inner class name */
            static final class C0007a extends Sa.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                /* synthetic */ Object f674t;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                int f676v;

                C0007a(Qa.e eVar) {
                    super(eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    this.f674t = obj;
                    this.f676v |= Integer.MIN_VALUE;
                    return C0006a.this.a(0, this);
                }
            }

            C0006a(p026bb.z zVar, InterfaceC0652d interfaceC0652d) {
                this.f672q = zVar;
                this.f673r = interfaceC0652d;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object a(int i10, Qa.e eVar) {
                C0007a c0007a;
                if (eVar instanceof C0007a) {
                    c0007a = (C0007a) eVar;
                    int i11 = c0007a.f676v;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0007a.f676v = i11 - Integer.MIN_VALUE;
                    } else {
                        c0007a = new C0007a(eVar);
                    }
                } else {
                    c0007a = new C0007a(eVar);
                }
                Object obj = c0007a.f674t;
                Object objE = Ra.b.e();
                int i12 = c0007a.f676v;
                if (i12 == 0) {
                    Ma.r.b(obj);
                    if (i10 > 0) {
                        p026bb.z zVar = this.f672q;
                        if (!zVar.f27359q) {
                            zVar.f27359q = true;
                            InterfaceC0652d interfaceC0652d = this.f673r;
                            A a10 = A.START;
                            c0007a.f676v = 1;
                            if (interfaceC0652d.d(a10, c0007a) == objE) {
                                return objE;
                            }
                        }
                    }
                    return Ma.D.f10906a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return Ma.D.f10906a;
            }

            @Override // Ac.InterfaceC0652d
            public /* bridge */ /* synthetic */ Object d(Object obj, Qa.e eVar) {
                return a(((Number) obj).intValue(), eVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(G g10, Qa.e eVar) {
            super(2, eVar);
            this.f671w = g10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = new a(this.f671w, eVar);
            aVar.f670v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f669u;
            if (i10 == 0) {
                Ma.r.b(obj);
                InterfaceC0652d interfaceC0652d = (InterfaceC0652d) this.f670v;
                p026bb.z zVar = new p026bb.z();
                G g10 = this.f671w;
                C0006a c0006a = new C0006a(zVar, interfaceC0652d);
                this.f669u = 1;
                if (g10.a(c0006a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            throw new Ma.g();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            return ((a) m(interfaceC0652d, eVar)).t(Ma.D.f10906a);
        }
    }

    @Override // Ac.C
    public InterfaceC0651c a(G g10) {
        return AbstractC0653e.k(new a(g10, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
