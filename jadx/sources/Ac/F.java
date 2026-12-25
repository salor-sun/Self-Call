package Ac;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
final class F implements C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f678c;

    static final class a extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f679u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f680v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ int f681w;

        a(Qa.e eVar) {
            super(3, eVar);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return z((InterfaceC0652d) obj, ((Number) obj2).intValue(), (Qa.e) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x007d A[PHI: r1
          0x007d: PHI (r1v4 Ac.d) = (r1v3 Ac.d), (r1v9 Ac.d) binds: [B:27:0x007a, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x008e A[PHI: r1
          0x008e: PHI (r1v5 Ac.d) = (r1v3 Ac.d), (r1v4 Ac.d), (r1v11 Ac.d) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.d(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.d(r10, r9) == r0) goto L34;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r9.f679u
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3c
                if (r1 == r6) goto L38
                if (r1 == r5) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.f680v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r10)
                goto L8e
            L28:
                java.lang.Object r1 = r9.f680v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r10)
                goto L7d
            L30:
                java.lang.Object r1 = r9.f680v
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                Ma.r.b(r10)
                goto L64
            L38:
                Ma.r.b(r10)
                goto L9c
            L3c:
                Ma.r.b(r10)
                java.lang.Object r10 = r9.f680v
                r1 = r10
                Ac.d r1 = (Ac.InterfaceC0652d) r1
                int r10 = r9.f681w
                if (r10 <= 0) goto L53
                Ac.A r10 = Ac.A.START
                r9.f679u = r6
                java.lang.Object r10 = r1.d(r10, r9)
                if (r10 != r0) goto L9c
                goto L9b
            L53:
                Ac.F r10 = Ac.F.this
                long r6 = Ac.F.c(r10)
                r9.f680v = r1
                r9.f679u = r5
                java.lang.Object r10 = p336xc.Y.a(r6, r9)
                if (r10 != r0) goto L64
                goto L9b
            L64:
                Ac.F r10 = Ac.F.this
                long r5 = Ac.F.b(r10)
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L8e
                Ac.A r10 = Ac.A.STOP
                r9.f680v = r1
                r9.f679u = r4
                java.lang.Object r10 = r1.d(r10, r9)
                if (r10 != r0) goto L7d
                goto L9b
            L7d:
                Ac.F r10 = Ac.F.this
                long r4 = Ac.F.b(r10)
                r9.f680v = r1
                r9.f679u = r3
                java.lang.Object r10 = p336xc.Y.a(r4, r9)
                if (r10 != r0) goto L8e
                goto L9b
            L8e:
                Ac.A r10 = Ac.A.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r9.f680v = r3
                r9.f679u = r2
                java.lang.Object r10 = r1.d(r10, r9)
                if (r10 != r0) goto L9c
            L9b:
                return r0
            L9c:
                Ma.D r10 = Ma.D.f10906a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: Ac.F.a.t(java.lang.Object):java.lang.Object");
        }

        public final Object z(InterfaceC0652d interfaceC0652d, int i10, Qa.e eVar) {
            a aVar = F.this.new a(eVar);
            aVar.f680v = interfaceC0652d;
            aVar.f681w = i10;
            return aVar.t(Ma.D.f10906a);
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f683u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f684v;

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = new b(eVar);
            bVar.f684v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f683u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            return Sa.b.a(((A) this.f684v) != A.START);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(A a10, Qa.e eVar) {
            return ((b) m(a10, eVar)).t(Ma.D.f10906a);
        }
    }

    public F(long j10, long j11) {
        this.f677b = j10;
        this.f678c = j11;
        if (j10 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
        }
        if (j11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j11 + " ms) cannot be negative").toString());
    }

    @Override // Ac.C
    public InterfaceC0651c a(G g10) {
        return AbstractC0653e.f(AbstractC0653e.g(AbstractC0653e.s(g10, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f677b == f10.f677b && this.f678c == f10.f678c;
    }

    public int hashCode() {
        return (Long.hashCode(this.f677b) * 31) + Long.hashCode(this.f678c);
    }

    public String toString() {
        List listD = AbstractC1199u.d(2);
        if (this.f677b > 0) {
            listD.add("stopTimeout=" + this.f677b + "ms");
        }
        if (this.f678c < Long.MAX_VALUE) {
            listD.add("replayExpiration=" + this.f678c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + AbstractC1199u.t0(AbstractC1199u.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
