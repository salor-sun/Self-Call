package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class n {

    public static final class a implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f730q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2 f731r;

        public a(InterfaceC0651c interfaceC0651c, Function2 function2) {
            this.f730q = interfaceC0651c;
            this.f731r = function2;
        }

        @Override // Ac.InterfaceC0651c
        public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            Object objA = this.f730q.a(new b(new p026bb.z(), interfaceC0652d, this.f731r), eVar);
            return objA == Ra.b.e() ? objA : Ma.D.f10906a;
        }
    }

    static final class b implements InterfaceC0652d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p026bb.z f732q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f733r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2 f734s;

        static final class a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f735t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f736u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            /* synthetic */ Object f737v;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f739x;

            a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f737v = obj;
                this.f739x |= Integer.MIN_VALUE;
                return b.this.d(null, this);
            }
        }

        b(p026bb.z zVar, InterfaceC0652d interfaceC0652d, Function2 function2) {
            this.f732q = zVar;
            this.f733r = interfaceC0652d;
            this.f734s = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.d(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.d(r7, r0) == r1) goto L33;
         */
        @Override // Ac.InterfaceC0652d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object d(java.lang.Object r7, Qa.e r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof Ac.n.b.a
                if (r0 == 0) goto L13
                r0 = r8
                Ac.n$b$a r0 = (Ac.n.b.a) r0
                int r1 = r0.f739x
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f739x = r1
                goto L18
            L13:
                Ac.n$b$a r0 = new Ac.n$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f737v
                java.lang.Object r1 = Ra.b.e()
                int r2 = r0.f739x
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                Ma.r.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f736u
                java.lang.Object r2 = r0.f735t
                Ac.n$b r2 = (Ac.n.b) r2
                Ma.r.b(r8)
                goto L6c
            L41:
                Ma.r.b(r8)
                goto L59
            L45:
                Ma.r.b(r8)
                bb.z r8 = r6.f732q
                boolean r8 = r8.f27359q
                if (r8 == 0) goto L5c
                Ac.d r8 = r6.f733r
                r0.f739x = r5
                java.lang.Object r7 = r8.d(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                Ma.D r7 = Ma.D.f10906a
                return r7
            L5c:
                kotlin.jvm.functions.Function2 r8 = r6.f734s
                r0.f735t = r6
                r0.f736u = r7
                r0.f739x = r4
                java.lang.Object r8 = r8.w(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                bb.z r8 = r2.f732q
                r8.f27359q = r5
                Ac.d r8 = r2.f733r
                r2 = 0
                r0.f735t = r2
                r0.f736u = r2
                r0.f739x = r3
                java.lang.Object r7 = r8.d(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                Ma.D r7 = Ma.D.f10906a
                return r7
            L8b:
                Ma.D r7 = Ma.D.f10906a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.n.b.d(java.lang.Object, Qa.e):java.lang.Object");
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f740t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f741u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f742v;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f741u = obj;
            this.f742v |= Integer.MIN_VALUE;
            return n.c(null, null, null, this);
        }
    }

    public static final class d implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f743q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f744r;

        public static final class a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f745t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f746u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f748w;

            public a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f745t = obj;
                this.f746u |= Integer.MIN_VALUE;
                return d.this.a(null, this);
            }
        }

        public d(InterfaceC0651c interfaceC0651c, int i10) {
            this.f743q = interfaceC0651c;
            this.f744r = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Ac.InterfaceC0651c
        public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            a aVar;
            Bc.a e10;
            Object obj;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f746u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f746u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object obj2 = aVar.f745t;
            Object objE = Ra.b.e();
            int i11 = aVar.f746u;
            if (i11 == 0) {
                Ma.r.b(obj2);
                Object obj3 = new Object();
                p026bb.B b10 = new p026bb.B();
                try {
                    InterfaceC0651c interfaceC0651c = this.f743q;
                    e eVar2 = new e(b10, this.f744r, interfaceC0652d, obj3);
                    aVar.f748w = obj3;
                    aVar.f746u = 1;
                    if (interfaceC0651c.a(eVar2, aVar) == objE) {
                        return objE;
                    }
                } catch (Bc.a e11) {
                    e10 = e11;
                    obj = obj3;
                    Bc.l.a(e10, obj);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f748w;
                try {
                    Ma.r.b(obj2);
                } catch (Bc.a e12) {
                    e10 = e12;
                    Bc.l.a(e10, obj);
                }
            }
            return Ma.D.f10906a;
        }
    }

    static final class e implements InterfaceC0652d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p026bb.B f749q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f750r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f751s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Object f752t;

        static final class a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f753t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f755v;

            a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f753t = obj;
                this.f755v |= Integer.MIN_VALUE;
                return e.this.d(null, this);
            }
        }

        e(p026bb.B b10, int i10, InterfaceC0652d interfaceC0652d, Object obj) {
            this.f749q = b10;
            this.f750r = i10;
            this.f751s = interfaceC0652d;
            this.f752t = obj;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r7.d(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (Ac.n.c(r7, r6, r2, r0) == r1) goto L25;
         */
        @Override // Ac.InterfaceC0652d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object d(java.lang.Object r6, Qa.e r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof Ac.n.e.a
                if (r0 == 0) goto L13
                r0 = r7
                Ac.n$e$a r0 = (Ac.n.e.a) r0
                int r1 = r0.f755v
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f755v = r1
                goto L18
            L13:
                Ac.n$e$a r0 = new Ac.n$e$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f753t
                java.lang.Object r1 = Ra.b.e()
                int r2 = r0.f755v
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                Ma.r.b(r7)
                goto L61
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                Ma.r.b(r7)
                goto L51
            L38:
                Ma.r.b(r7)
                bb.B r7 = r5.f749q
                int r2 = r7.f27315q
                int r2 = r2 + r4
                r7.f27315q = r2
                int r7 = r5.f750r
                if (r2 >= r7) goto L54
                Ac.d r7 = r5.f751s
                r0.f755v = r4
                java.lang.Object r6 = r7.d(r6, r0)
                if (r6 != r1) goto L51
                goto L60
            L51:
                Ma.D r6 = Ma.D.f10906a
                return r6
            L54:
                Ac.d r7 = r5.f751s
                java.lang.Object r2 = r5.f752t
                r0.f755v = r3
                java.lang.Object r6 = Ac.n.a(r7, r6, r2, r0)
                if (r6 != r1) goto L61
            L60:
                return r1
            L61:
                Ma.D r6 = Ma.D.f10906a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.n.e.d(java.lang.Object, Qa.e):java.lang.Object");
        }
    }

    public static final InterfaceC0651c b(InterfaceC0651c interfaceC0651c, Function2 function2) {
        return new a(interfaceC0651c, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(InterfaceC0652d interfaceC0652d, Object obj, Object obj2, Qa.e eVar) {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f742v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f742v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj3 = cVar.f741u;
        Object objE = Ra.b.e();
        int i11 = cVar.f742v;
        if (i11 == 0) {
            Ma.r.b(obj3);
            cVar.f740t = obj2;
            cVar.f742v = 1;
            if (interfaceC0652d.d(obj, cVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = cVar.f740t;
            Ma.r.b(obj3);
        }
        throw new Bc.a(obj2);
    }

    public static final InterfaceC0651c d(InterfaceC0651c interfaceC0651c, int i10) {
        if (i10 > 0) {
            return new d(interfaceC0651c, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " should be positive").toString());
    }
}
