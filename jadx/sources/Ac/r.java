package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class r {

    public static final class a implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f786q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2 f787r;

        /* JADX INFO: renamed from: Ac.r$a$a, reason: collision with other inner class name */
        public static final class C0014a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ InterfaceC0652d f788q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ Function2 f789r;

            /* JADX INFO: renamed from: Ac.r$a$a$a, reason: collision with other inner class name */
            public static final class C0015a extends Sa.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                /* synthetic */ Object f790t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f791u;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                Object f793w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                Object f794x;

                public C0015a(Qa.e eVar) {
                    super(eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    this.f790t = obj;
                    this.f791u |= Integer.MIN_VALUE;
                    return C0014a.this.d(null, this);
                }
            }

            public C0014a(InterfaceC0652d interfaceC0652d, Function2 function2) {
                this.f788q = interfaceC0652d;
                this.f789r = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.d(r2, r0) == r1) goto L22;
             */
            @Override // Ac.InterfaceC0652d
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object d(java.lang.Object r6, Qa.e r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof Ac.r.a.C0014a.C0015a
                    if (r0 == 0) goto L13
                    r0 = r7
                    Ac.r$a$a$a r0 = (Ac.r.a.C0014a.C0015a) r0
                    int r1 = r0.f791u
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f791u = r1
                    goto L18
                L13:
                    Ac.r$a$a$a r0 = new Ac.r$a$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f790t
                    java.lang.Object r1 = Ra.b.e()
                    int r2 = r0.f791u
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    Ma.r.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f794x
                    Ac.d r6 = (Ac.InterfaceC0652d) r6
                    java.lang.Object r2 = r0.f793w
                    Ma.r.b(r7)
                    goto L5c
                L3e:
                    Ma.r.b(r7)
                    Ac.d r7 = r5.f788q
                    kotlin.jvm.functions.Function2 r2 = r5.f789r
                    r0.f793w = r6
                    r0.f794x = r7
                    r0.f791u = r4
                    r4 = 6
                    p026bb.AbstractC1955m.a(r4)
                    java.lang.Object r2 = r2.w(r6, r0)
                    r4 = 7
                    p026bb.AbstractC1955m.a(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.f793w = r7
                    r0.f794x = r7
                    r0.f791u = r3
                    java.lang.Object r6 = r6.d(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    Ma.D r6 = Ma.D.f10906a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: Ac.r.a.C0014a.d(java.lang.Object, Qa.e):java.lang.Object");
            }
        }

        public a(InterfaceC0651c interfaceC0651c, Function2 function2) {
            this.f786q = interfaceC0651c;
            this.f787r = function2;
        }

        @Override // Ac.InterfaceC0651c
        public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            Object objA = this.f786q.a(new C0014a(interfaceC0652d, this.f787r), eVar);
            return objA == Ra.b.e() ? objA : Ma.D.f10906a;
        }
    }

    public static final InterfaceC0651c a(InterfaceC0651c interfaceC0651c, Function2 function2) {
        return new a(interfaceC0651c, function2);
    }
}
