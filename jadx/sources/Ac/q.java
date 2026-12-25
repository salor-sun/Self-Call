package Ac;

import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3145i;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.P;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class q {

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f773u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C f774v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f775w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ s f776x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Object f777y;

        /* JADX INFO: renamed from: Ac.q$a$a, reason: collision with other inner class name */
        static final class C0012a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f778u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            /* synthetic */ int f779v;

            C0012a(Qa.e eVar) {
                super(2, eVar);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                C0012a c0012a = new C0012a(eVar);
                c0012a.f779v = ((Number) obj).intValue();
                return c0012a;
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Ra.b.e();
                if (this.f778u != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                return Sa.b.a(this.f779v > 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                return z(((Number) obj).intValue(), (Qa.e) obj2);
            }

            public final Object z(int i10, Qa.e eVar) {
                return ((C0012a) m(Integer.valueOf(i10), eVar)).t(Ma.D.f10906a);
            }
        }

        static final class b extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f780u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            /* synthetic */ Object f781v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ InterfaceC0651c f782w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ s f783x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ Object f784y;

            /* JADX INFO: renamed from: Ac.q$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0013a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f785a;

                static {
                    int[] iArr = new int[A.values().length];
                    try {
                        iArr[A.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[A.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[A.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f785a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(InterfaceC0651c interfaceC0651c, s sVar, Object obj, Qa.e eVar) {
                super(2, eVar);
                this.f782w = interfaceC0651c;
                this.f783x = sVar;
                this.f784y = obj;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                b bVar = new b(this.f782w, this.f783x, this.f784y, eVar);
                bVar.f781v = obj;
                return bVar;
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f780u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    int i11 = C0013a.f785a[((A) this.f781v).ordinal()];
                    if (i11 == 1) {
                        InterfaceC0651c interfaceC0651c = this.f782w;
                        s sVar = this.f783x;
                        this.f780u = 1;
                        if (interfaceC0651c.a(sVar, this) == objE) {
                            return objE;
                        }
                    } else if (i11 != 2) {
                        if (i11 != 3) {
                            throw new Ma.n();
                        }
                        Object obj2 = this.f784y;
                        if (obj2 == y.f818a) {
                            this.f783x.l();
                        } else {
                            Sa.b.a(this.f783x.e(obj2));
                        }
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
            public final Object w(A a10, Qa.e eVar) {
                return ((b) m(a10, eVar)).t(Ma.D.f10906a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C c10, InterfaceC0651c interfaceC0651c, s sVar, Object obj, Qa.e eVar) {
            super(2, eVar);
            this.f774v = c10;
            this.f775w = interfaceC0651c;
            this.f776x = sVar;
            this.f777y = obj;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f774v, this.f775w, this.f776x, this.f777y, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (Ac.AbstractC0653e.e(r8, r1, r7) == r0) goto L28;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r7.f773u
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                Ma.r.b(r8)
                goto L5c
            L21:
                Ma.r.b(r8)
                goto L8d
            L25:
                Ma.r.b(r8)
                Ac.C r8 = r7.f774v
                Ac.C$a r1 = Ac.C.f665a
                Ac.C r6 = r1.c()
                if (r8 != r6) goto L3f
                Ac.c r8 = r7.f775w
                Ac.s r1 = r7.f776x
                r7.f773u = r5
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                Ac.C r8 = r7.f774v
                Ac.C r1 = r1.d()
                r5 = 0
                if (r8 != r1) goto L69
                Ac.s r8 = r7.f776x
                Ac.G r8 = r8.i()
                Ac.q$a$a r1 = new Ac.q$a$a
                r1.<init>(r5)
                r7.f773u = r4
                java.lang.Object r8 = Ac.AbstractC0653e.j(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                Ac.c r8 = r7.f775w
                Ac.s r1 = r7.f776x
                r7.f773u = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                Ac.C r8 = r7.f774v
                Ac.s r1 = r7.f776x
                Ac.G r1 = r1.i()
                Ac.c r8 = r8.a(r1)
                Ac.c r8 = Ac.AbstractC0653e.f(r8)
                Ac.q$a$b r1 = new Ac.q$a$b
                Ac.c r3 = r7.f775w
                Ac.s r4 = r7.f776x
                java.lang.Object r6 = r7.f777y
                r1.<init>(r3, r4, r6, r5)
                r7.f773u = r2
                java.lang.Object r8 = Ac.AbstractC0653e.e(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                Ma.D r8 = Ma.D.f10906a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.q.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final G a(t tVar) {
        return new u(tVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final B b(InterfaceC0651c interfaceC0651c, int i10) {
        Bc.e eVar;
        InterfaceC0651c interfaceC0651cJ;
        int iE = p111hb.g.e(i10, p364zc.g.f46180p.a()) - i10;
        if (!(interfaceC0651c instanceof Bc.e) || (interfaceC0651cJ = (eVar = (Bc.e) interfaceC0651c).j()) == null) {
            return new B(interfaceC0651c, iE, p364zc.a.SUSPEND, Qa.j.f13810q);
        }
        int i11 = eVar.f2183r;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iE = i11;
        } else if (eVar.f2184s == p364zc.a.SUSPEND) {
            if (i11 == 0) {
                iE = 0;
            }
        } else if (i10 == 0) {
            iE = 1;
        } else {
            iE = 0;
        }
        return new B(interfaceC0651cJ, iE, eVar.f2184s, eVar.f2182q);
    }

    private static final InterfaceC3173w0 c(N n10, Qa.i iVar, InterfaceC0651c interfaceC0651c, s sVar, C c10, Object obj) {
        return AbstractC3145i.c(n10, iVar, p026bb.n.c(c10, C.f665a.c()) ? P.DEFAULT : P.UNDISPATCHED, new a(c10, interfaceC0651c, sVar, obj, null));
    }

    public static final G d(InterfaceC0651c interfaceC0651c, N n10, C c10, Object obj) {
        B b10 = b(interfaceC0651c, 1);
        t tVarA = I.a(obj);
        return new u(tVarA, c(n10, b10.f664d, b10.f661a, tVarA, c10, obj));
    }
}
