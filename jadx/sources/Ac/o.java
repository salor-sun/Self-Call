package Ac;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f756a = Cc.E.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    static final class a extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f757u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f758v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f759w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function2 f760x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Qa.e eVar) {
            super(3, eVar);
            this.f760x = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.d(r6, r5) == r0) goto L15;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r5.f757u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                Ma.r.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f758v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r6)
                goto L39
            L22:
                Ma.r.b(r6)
                java.lang.Object r6 = r5.f758v
                r1 = r6
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                java.lang.Object r6 = r5.f759w
                kotlin.jvm.functions.Function2 r4 = r5.f760x
                r5.f758v = r1
                r5.f757u = r3
                java.lang.Object r6 = r4.w(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.f758v = r3
                r5.f757u = r2
                java.lang.Object r6 = r1.d(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                Ma.D r6 = Ma.D.f10906a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.o.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object r(InterfaceC0652d interfaceC0652d, Object obj, Qa.e eVar) {
            a aVar = new a(this.f760x, eVar);
            aVar.f758v = interfaceC0652d;
            aVar.f759w = obj;
            return aVar.t(Ma.D.f10906a);
        }
    }

    public static final InterfaceC0651c a(InterfaceC0651c interfaceC0651c, Function2 function2) {
        return AbstractC0653e.s(interfaceC0651c, new a(function2, null));
    }

    public static final InterfaceC0651c b(InterfaceC0651c interfaceC0651c, p012ab.o oVar) {
        return new Bc.i(oVar, interfaceC0651c, null, 0, null, 28, null);
    }
}
