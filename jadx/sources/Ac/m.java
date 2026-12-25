package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class m {

    public static final class a implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2 f722q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f723r;

        /* JADX INFO: renamed from: Ac.m$a$a, reason: collision with other inner class name */
        public static final class C0010a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f724t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f725u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f727w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f728x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            Object f729y;

            public C0010a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f724t = obj;
                this.f725u |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        public a(Function2 function2, InterfaceC0651c interfaceC0651c) {
            this.f722q = function2;
            this.f723r = interfaceC0651c;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.a(r2, r0) == r1) goto L27;
         */
        @Override // Ac.InterfaceC0651c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(Ac.InterfaceC0652d r7, Qa.e r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof Ac.m.a.C0010a
                if (r0 == 0) goto L13
                r0 = r8
                Ac.m$a$a r0 = (Ac.m.a.C0010a) r0
                int r1 = r0.f725u
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f725u = r1
                goto L18
            L13:
                Ac.m$a$a r0 = new Ac.m$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f724t
                java.lang.Object r1 = Ra.b.e()
                int r2 = r0.f725u
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                Ma.r.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f729y
                Bc.r r7 = (Bc.r) r7
                java.lang.Object r2 = r0.f728x
                Ac.d r2 = (Ac.InterfaceC0652d) r2
                java.lang.Object r4 = r0.f727w
                Ac.m$a r4 = (Ac.m.a) r4
                Ma.r.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                Ma.r.b(r8)
                Bc.r r8 = new Bc.r
                Qa.i r2 = r0.a()
                r8.<init>(r7, r2)
                kotlin.jvm.functions.Function2 r2 = r6.f722q     // Catch: java.lang.Throwable -> L86
                r0.f727w = r6     // Catch: java.lang.Throwable -> L86
                r0.f728x = r7     // Catch: java.lang.Throwable -> L86
                r0.f729y = r8     // Catch: java.lang.Throwable -> L86
                r0.f725u = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                p026bb.AbstractC1955m.a(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.w(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                p026bb.AbstractC1955m.a(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.u()
                Ac.c r7 = r4.f723r
                r8 = 0
                r0.f727w = r8
                r0.f728x = r8
                r0.f729y = r8
                r0.f725u = r3
                java.lang.Object r7 = r7.a(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                Ma.D r7 = Ma.D.f10906a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.u()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.m.a.a(Ac.d, Qa.e):java.lang.Object");
        }
    }

    public static final InterfaceC0651c b(InterfaceC0651c interfaceC0651c, Function2 function2) {
        return new a(function2, interfaceC0651c);
    }

    public static final void a(InterfaceC0652d interfaceC0652d) {
    }
}
