package G;

import Q.AbstractC1231l;
import Q.AbstractC1241w;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
final class T extends Q.W implements U {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p012ab.a f5733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final P1 f5734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f5735t = new a(AbstractC1241w.M().i());

    public static final class a extends Q.X implements U.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0075a f5736h = new C0075a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f5737i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f5738j = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f5739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5740d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p225q.S f5741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f5742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5743g;

        /* JADX INFO: renamed from: G.T$a$a, reason: collision with other inner class name */
        public static final class C0075a {
            public /* synthetic */ C0075a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Object a() {
                return a.f5738j;
            }

            private C0075a() {
            }
        }

        public a(long j10) {
            super(j10);
            this.f5741e = p225q.T.a();
            this.f5742f = f5738j;
        }

        @Override // G.U.a
        public Object a() {
            return this.f5742f;
        }

        @Override // G.U.a
        public p225q.S b() {
            return this.f5741e;
        }

        @Override // Q.X
        public void c(Q.X x10) {
            p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) x10;
            m(aVar.b());
            this.f5742f = aVar.f5742f;
            this.f5743g = aVar.f5743g;
        }

        @Override // Q.X
        public Q.X d(long j10) {
            return new a(j10);
        }

        public final Object j() {
            return this.f5742f;
        }

        public final boolean k(U u10, AbstractC1231l abstractC1231l) {
            boolean z10;
            boolean z11;
            synchronized (AbstractC1241w.O()) {
                z10 = true;
                z11 = (this.f5739c == abstractC1231l.i() && this.f5740d == abstractC1231l.j()) ? false : true;
            }
            if (this.f5742f == f5738j || (z11 && this.f5743g != l(u10, abstractC1231l))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (AbstractC1241w.O()) {
                this.f5739c = abstractC1231l.i();
                this.f5740d = abstractC1231l.j();
                Ma.D d10 = Ma.D.f10906a;
            }
            return z10;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[DONT_GENERATE, LOOP:3: B:43:0x00c4->B:44:0x00c6, LOOP_END] */
        public final int l(U u10, AbstractC1231l abstractC1231l) {
            p225q.S sB;
            int iA;
            int i10;
            int i11;
            int i12;
            synchronized (AbstractC1241w.O()) {
                sB = b();
            }
            int i13 = 7;
            if (!sB.h()) {
                return 7;
            }
            I.c cVarA = Q1.a();
            Object[] objArr = cVarA.f7230q;
            int iO = cVarA.o();
            for (int i14 = 0; i14 < iO; i14++) {
                ((V) objArr[i14]).b(u10);
            }
            try {
                Object[] objArr2 = sB.f41680b;
                int[] iArr = sB.f41681c;
                long[] jArr = sB.f41679a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    iA = 7;
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr[i15];
                        if ((((~j10) << i13) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8;
                            int i17 = 8 - ((~(i15 - length)) >>> 31);
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j10 & 255) < 128) {
                                    int i19 = (i15 << 3) + i18;
                                    i11 = i13;
                                    Q.V v10 = (Q.V) objArr2[i19];
                                    i12 = i16;
                                    if (iArr[i19] == 1) {
                                        Q.X xV = v10 instanceof T ? ((T) v10).v(abstractC1231l) : AbstractC1241w.L(v10.x(), abstractC1231l);
                                        iA = (((iA * 31) + O.r.a(xV)) * 31) + Long.hashCode(xV.f());
                                    }
                                } else {
                                    i11 = i13;
                                    i12 = i16;
                                }
                                j10 >>= i12;
                                i18++;
                                i16 = i12;
                                i13 = i11;
                            }
                            i10 = i13;
                            if (i17 != i16) {
                                break;
                            }
                        } else {
                            i10 = i13;
                        }
                        if (i15 != length) {
                            i15++;
                            i13 = i10;
                        } else {
                            i13 = iA;
                        }
                    }
                    Ma.D d10 = Ma.D.f10906a;
                    return iA;
                }
                iA = i13;
                Ma.D d11 = Ma.D.f10906a;
                return iA;
            } finally {
                Object[] objArr3 = cVarA.f7230q;
                int iO2 = cVarA.o();
                for (int i20 = 0; i20 < iO2; i20++) {
                    ((V) objArr3[i20]).a(u10);
                }
            }
        }

        public void m(p225q.S s10) {
            this.f5741e = s10;
        }

        public final void n(Object obj) {
            this.f5742f = obj;
        }

        public final void o(int i10) {
            this.f5743g = i10;
        }

        public final void p(long j10) {
            this.f5739c = j10;
        }

        public final void q(int i10) {
            this.f5740d = i10;
        }
    }

    public T(p012ab.a aVar, P1 p10) {
        this.f5733r = aVar;
        this.f5734s = p10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D A(T t10, O.i iVar, p225q.K k10, int i10, Object obj) {
        if (obj == t10) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof Q.V) {
            k10.u(obj, Math.min(iVar.a() - i10, k10.e(obj, Integer.MAX_VALUE)));
        }
        return Ma.D.f10906a;
    }

    private final String D() {
        a aVar = (a) AbstractC1241w.K(this.f5735t);
        return aVar.k(this, AbstractC1231l.f13229e.c()) ? String.valueOf(aVar.j()) : "<Not calculated>";
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[Catch: all -> 0x0043, LOOP:1: B:16:0x0056->B:30:0x00ab, LOOP_END, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x0026, B:10:0x0036, B:13:0x0046, B:16:0x0056, B:18:0x0069, B:20:0x0074, B:22:0x007e, B:24:0x0097, B:26:0x009d, B:30:0x00ab, B:31:0x00b1), top: B:87:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x00b1 A[EDGE_INSN: B:92:0x00b1->B:31:0x00b1 BREAK  A[LOOP:1: B:16:0x0056->B:30:0x00ab], SYNTHETIC] */
    private final a w(a aVar, AbstractC1231l abstractC1231l, boolean z10, p012ab.a aVar2) {
        AbstractC1231l.a aVar3;
        P1 p1C;
        int i10;
        a aVar4 = aVar;
        int i11 = 0;
        if (!aVar4.k(this, abstractC1231l)) {
            final p225q.K k10 = new p225q.K(0, 1, null);
            final O.i iVar = (O.i) R1.f5726a.a();
            if (iVar == null) {
                iVar = new O.i(0);
                R1.f5726a.b(iVar);
            }
            final int iA = iVar.a();
            I.c cVarA = Q1.a();
            Object[] objArr = cVarA.f7230q;
            int iO = cVarA.o();
            for (int i12 = 0; i12 < iO; i12++) {
                ((V) objArr[i12]).b(this);
            }
            try {
                iVar.b(iA + 1);
                Object objG = AbstractC1231l.f13229e.g(new Function1() { // from class: G.S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return T.A(this.f5728q, iVar, k10, iA, obj);
                    }
                }, null, aVar2);
                iVar.b(iA);
                Object[] objArr2 = cVarA.f7230q;
                int iO2 = cVarA.o();
                for (int i13 = 0; i13 < iO2; i13++) {
                    ((V) objArr2[i13]).a(this);
                }
                synchronized (AbstractC1241w.O()) {
                    try {
                        aVar3 = AbstractC1231l.f13229e;
                        AbstractC1231l abstractC1231lC = aVar3.c();
                        if (aVar4.j() == a.f5736h.a() || (p1C = c()) == null || !p1C.b(objG, aVar4.j())) {
                            aVar4 = (a) AbstractC1241w.V(this.f5735t, this, abstractC1231lC);
                            aVar4.m(k10);
                            aVar4.o(aVar4.l(this, abstractC1231lC));
                            aVar4.n(objG);
                        } else {
                            aVar4.m(k10);
                            aVar4.o(aVar4.l(this, abstractC1231lC));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                O.i iVar2 = (O.i) R1.f5726a.a();
                if (iVar2 == null || iVar2.a() != 0) {
                    return aVar4;
                }
                aVar3.f();
                synchronized (AbstractC1241w.O()) {
                    AbstractC1231l abstractC1231lC2 = aVar3.c();
                    aVar4.p(abstractC1231lC2.i());
                    aVar4.q(abstractC1231lC2.j());
                    Ma.D d10 = Ma.D.f10906a;
                }
                return aVar4;
            } catch (Throwable th2) {
                Object[] objArr3 = cVarA.f7230q;
                int iO3 = cVarA.o();
                for (int i14 = 0; i14 < iO3; i14++) {
                    ((V) objArr3[i14]).a(this);
                }
                throw th2;
            }
        }
        if (z10) {
            I.c cVarA2 = Q1.a();
            Object[] objArr4 = cVarA2.f7230q;
            int iO4 = cVarA2.o();
            for (int i15 = 0; i15 < iO4; i15++) {
                ((V) objArr4[i15]).b(this);
            }
            try {
                p225q.S sB = aVar4.b();
                O.i iVar3 = (O.i) R1.f5726a.a();
                if (iVar3 == null) {
                    iVar3 = new O.i(0);
                    R1.f5726a.b(iVar3);
                }
                int iA2 = iVar3.a();
                Object[] objArr5 = sB.f41680b;
                int[] iArr = sB.f41681c;
                long[] jArr = sB.f41679a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j10 = jArr[i16];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i16 != length) {
                                break;
                                break;
                            }
                            i16++;
                            i11 = 0;
                        } else {
                            int i17 = 8;
                            int i18 = 8 - ((~(i16 - length)) >>> 31);
                            while (i11 < i18) {
                                if ((j10 & 255) < 128) {
                                    int i19 = (i16 << 3) + i11;
                                    i10 = i17;
                                    Q.V v10 = (Q.V) objArr5[i19];
                                    iVar3.b(iA2 + iArr[i19]);
                                    Function1 function1G = abstractC1231l.g();
                                    if (function1G != null) {
                                        function1G.c(v10);
                                    }
                                } else {
                                    i10 = i17;
                                }
                                j10 >>= i10;
                                i11++;
                                i17 = i10;
                            }
                            if (i18 != i17) {
                                break;
                            }
                            if (i16 != length) {
                                break;
                            }
                            i16++;
                            i11 = 0;
                        }
                    }
                }
                iVar3.b(iA2);
                Ma.D d11 = Ma.D.f10906a;
            } finally {
                Object[] objArr6 = cVarA2.f7230q;
                int iO5 = cVarA2.o();
                for (int i20 = 0; i20 < iO5; i20++) {
                    ((V) objArr6[i20]).a(this);
                }
            }
        }
        return aVar4;
    }

    @Override // G.U
    public P1 c() {
        return this.f5734s;
    }

    @Override // G.c2
    public Object getValue() {
        AbstractC1231l.a aVar = AbstractC1231l.f13229e;
        Function1 function1G = aVar.c().g();
        if (function1G != null) {
            function1G.c(this);
        }
        AbstractC1231l abstractC1231lC = aVar.c();
        return w((a) AbstractC1241w.L(this.f5735t, abstractC1231lC), abstractC1231lC, true, this.f5733r).j();
    }

    @Override // G.U
    public U.a l() {
        AbstractC1231l abstractC1231lC = AbstractC1231l.f13229e.c();
        return w((a) AbstractC1241w.L(this.f5735t, abstractC1231lC), abstractC1231lC, false, this.f5733r);
    }

    public String toString() {
        return "DerivedState(value=" + D() + ")@" + hashCode();
    }

    public final Q.X v(AbstractC1231l abstractC1231l) {
        return w((a) AbstractC1241w.L(this.f5735t, abstractC1231l), abstractC1231l, false, this.f5733r);
    }

    @Override // Q.V
    public Q.X x() {
        return this.f5735t;
    }

    @Override // Q.V
    public void z(Q.X x10) {
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f5735t = (a) x10;
    }
}
