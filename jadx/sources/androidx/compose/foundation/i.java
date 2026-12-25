package androidx.compose.foundation;

import Ma.D;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.d1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p114i0.J;
import p114i0.O;
import p114i0.Q;
import p198o0.AbstractC2700i;
import p198o0.InterfaceC2698h;
import p198o0.y0;
import p225q.AbstractC2875u;
import p225q.I;
import p295v.t;
import p295v.w;
import p296v0.A;
import p296v0.C;
import p296v0.C3040g;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.Y;

/* JADX INFO: loaded from: classes.dex */
final class i extends androidx.compose.foundation.a implements InterfaceC2698h {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f21512c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private p012ab.a f21513d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private p012ab.a f21514e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f21515f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final I f21516g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final I f21517h0;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC3173w0 f21518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21519b;

        public a(InterfaceC3173w0 interfaceC3173w0) {
            this.f21518a = interfaceC3173w0;
        }

        public final boolean a() {
            return this.f21519b;
        }

        public final InterfaceC3173w0 b() {
            return this.f21518a;
        }

        public final void c(boolean z10) {
            this.f21519b = z10;
        }
    }

    static final class b implements PointerInputEventHandler {

        static final class a extends Sa.m implements p012ab.o {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f21521u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f21522v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            /* synthetic */ long f21523w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ i f21524x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, Qa.e eVar) {
                super(3, eVar);
                this.f21524x = iVar;
            }

            @Override // p012ab.o
            public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
                return z((t) obj, ((Z.e) obj2).t(), (Qa.e) obj3);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f21521u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    t tVar = (t) this.f21522v;
                    long j10 = this.f21523w;
                    if (this.f21524x.j2()) {
                        i iVar = this.f21524x;
                        this.f21521u = 1;
                        if (iVar.l2(tVar, j10, this) == objE) {
                            return objE;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                return D.f10906a;
            }

            public final Object z(t tVar, long j10, Qa.e eVar) {
                a aVar = new a(this.f21524x, eVar);
                aVar.f21522v = tVar;
                aVar.f21523w = j10;
                return aVar.t(D.f10906a);
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D d(i iVar, Z.e eVar) {
            p012ab.a aVar = iVar.f21514e0;
            if (aVar != null) {
                aVar.invoke();
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D e(i iVar, Z.e eVar) {
            p012ab.a aVar = iVar.f21513d0;
            if (aVar != null) {
                aVar.invoke();
            }
            if (iVar.E2()) {
                ((p058e0.a) AbstractC2700i.a(iVar, AbstractC1716q0.f())).a(p058e0.b.f34343a.f());
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D f(i iVar, Z.e eVar) {
            if (iVar.j2()) {
                iVar.k2().invoke();
            }
            return D.f10906a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(J j10, Qa.e eVar) {
            Function1 function1;
            Function1 function2;
            if (!i.this.j2() || i.this.f21514e0 == null) {
                function1 = null;
            } else {
                final i iVar = i.this;
                function1 = new Function1() { // from class: androidx.compose.foundation.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return i.b.d(iVar, (Z.e) obj);
                    }
                };
            }
            if (!i.this.j2() || i.this.f21513d0 == null) {
                function2 = null;
            } else {
                final i iVar2 = i.this;
                function2 = new Function1() { // from class: androidx.compose.foundation.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj) {
                        return i.b.e(iVar2, (Z.e) obj);
                    }
                };
            }
            a aVar = new a(i.this, null);
            final i iVar3 = i.this;
            Object objJ = w.j(j10, function1, function2, aVar, new Function1() { // from class: androidx.compose.foundation.l
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return i.b.f(iVar3, (Z.e) obj);
                }
            }, eVar);
            return objJ == Ra.b.e() ? objJ : D.f10906a;
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21525u;

        c(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return i.this.new c(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21525u;
            if (i10 == 0) {
                Ma.r.b(obj);
                long jC = ((d1) AbstractC2700i.a(i.this, AbstractC1716q0.m())).c();
                this.f21525u = 1;
                if (Y.a(jC, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            p012ab.a aVar = i.this.f21513d0;
            if (aVar != null) {
                aVar.invoke();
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
        long f21527u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        long f21528v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21529w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ long f21531y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, Qa.e eVar) {
            super(2, eVar);
            this.f21531y = j10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return i.this.new d(this.f21531y, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        
            if (p336xc.Y.a(r4 - r6, r10) == r0) goto L18;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r10.f21529w
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                Ma.r.b(r11)
                goto L63
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                long r4 = r10.f21528v
                long r6 = r10.f21527u
                Ma.r.b(r11)
                goto L46
            L22:
                Ma.r.b(r11)
                androidx.compose.foundation.i r11 = androidx.compose.foundation.i.this
                G.W0 r1 = androidx.compose.ui.platform.AbstractC1716q0.m()
                java.lang.Object r11 = p198o0.AbstractC2700i.a(r11, r1)
                androidx.compose.ui.platform.d1 r11 = (androidx.compose.ui.platform.d1) r11
                long r6 = r11.b()
                long r4 = r11.a()
                r10.f21527u = r6
                r10.f21528v = r4
                r10.f21529w = r3
                java.lang.Object r11 = p336xc.Y.a(r6, r10)
                if (r11 != r0) goto L46
                goto L62
            L46:
                androidx.compose.foundation.i r11 = androidx.compose.foundation.i.this
                q.I r11 = androidx.compose.foundation.i.A2(r11)
                long r8 = r10.f21531y
                java.lang.Object r11 = r11.b(r8)
                androidx.compose.foundation.i$a r11 = (androidx.compose.foundation.i.a) r11
                if (r11 == 0) goto L59
                r11.c(r3)
            L59:
                long r4 = r4 - r6
                r10.f21529w = r2
                java.lang.Object r11 = p336xc.Y.a(r4, r10)
                if (r11 != r0) goto L63
            L62:
                return r0
            L63:
                androidx.compose.foundation.i r11 = androidx.compose.foundation.i.this
                ab.a r11 = r11.k2()
                r11.invoke()
                Ma.D r11 = Ma.D.f10906a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.i.d.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    public /* synthetic */ i(p012ab.a aVar, String str, p012ab.a aVar2, p012ab.a aVar3, boolean z10, p309w.k kVar, p281u.p pVar, boolean z11, boolean z12, String str2, C3040g c3040g, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, str, aVar2, aVar3, z10, kVar, pVar, z11, z12, str2, c3040g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D2(i iVar) {
        p012ab.a aVar = iVar.f21513d0;
        if (aVar == null) {
            return true;
        }
        aVar.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004a A[LOOP:0: B:5:0x0018->B:15:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:2: B:20:0x0065->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0056 A[EDGE_INSN: B:34:0x0056->B:17:0x0056 BREAK  A[LOOP:0: B:5:0x0018->B:15:0x004a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[EDGE_INSN: B:39:0x0099->B:31:0x0099 BREAK  A[LOOP:2: B:20:0x0065->B:30:0x0096], SYNTHETIC] */
    private final void F2() {
        long j10;
        long j11;
        long j12;
        I i10 = this.f21516g0;
        Object[] objArr = i10.f41805c;
        long[] jArr = i10.f41803a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            j10 = 128;
            j11 = 255;
            while (true) {
                long j13 = jArr[i11];
                j12 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j13 & 255) < 128) {
                            InterfaceC3173w0.a.a((InterfaceC3173w0) objArr[(i11 << 3) + i13], null, 1, null);
                        }
                        j13 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        } else {
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
        }
        i10.g();
        I i14 = this.f21517h0;
        Object[] objArr2 = i14.f41805c;
        long[] jArr2 = i14.f41803a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i15 = 0;
            while (true) {
                long j14 = jArr2[i15];
                if ((((~j14) << 7) & j14 & j12) == j12) {
                    if (i15 != length2) {
                        break;
                        break;
                    }
                    i15++;
                } else {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j14 & j11) < j10) {
                            InterfaceC3173w0.a.a(((a) objArr2[(i15 << 3) + i17]).b(), null, 1, null);
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        break;
                    } else if (i15 != length2) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        i14.g();
    }

    public final boolean E2() {
        return this.f21515f0;
    }

    public final void G2(boolean z10) {
        this.f21515f0 = z10;
    }

    public final void H2(p012ab.a aVar, String str, p012ab.a aVar2, p012ab.a aVar3, p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str2, C3040g c3040g) {
        boolean z12;
        if (!p026bb.n.c(this.f21512c0, str)) {
            this.f21512c0 = str;
            y0.b(this);
        }
        if ((this.f21513d0 == null) != (aVar2 == null)) {
            g2();
            y0.b(this);
            z12 = true;
        } else {
            z12 = false;
        }
        this.f21513d0 = aVar2;
        if ((this.f21514e0 == null) != (aVar3 == null)) {
            z12 = true;
        }
        this.f21514e0 = aVar3;
        boolean z13 = j2() == z11 ? z12 : true;
        y2(kVar, pVar, z10, z11, str2, c3040g, aVar);
        if (z13) {
            w2();
        }
    }

    @Override // androidx.compose.foundation.a
    public void c2(C c10) {
        if (this.f21513d0 != null) {
            A.j(c10, this.f21512c0, new p012ab.a() { // from class: androidx.compose.foundation.h
                @Override // p012ab.a
                public final Object invoke() {
                    return Boolean.valueOf(i.D2(this.f21511q));
                }
            });
        }
    }

    @Override // androidx.compose.foundation.a
    public Q e2() {
        return O.a(new b());
    }

    @Override // androidx.compose.foundation.a
    protected void q2() {
        F2();
    }

    @Override // androidx.compose.foundation.a
    protected boolean r2(KeyEvent keyEvent) {
        boolean z10;
        long jA = p100h0.d.a(keyEvent);
        if (this.f21513d0 == null || this.f21516g0.b(jA) != null) {
            z10 = false;
        } else {
            this.f21516g0.q(jA, AbstractC3149k.d(m1(), null, null, new c(null), 3, null));
            z10 = true;
        }
        a aVar = (a) this.f21517h0.b(jA);
        if (aVar != null) {
            if (aVar.b().b()) {
                InterfaceC3173w0.a.a(aVar.b(), null, 1, null);
                if (!aVar.a()) {
                    k2().invoke();
                    this.f21517h0.n(jA);
                    return z10;
                }
            } else {
                this.f21517h0.n(jA);
            }
        }
        return z10;
    }

    @Override // androidx.compose.foundation.a
    protected boolean s2(KeyEvent keyEvent) {
        p012ab.a aVar;
        long jA = p100h0.d.a(keyEvent);
        boolean z10 = false;
        if (this.f21516g0.b(jA) != null) {
            InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) this.f21516g0.b(jA);
            if (interfaceC3173w0 != null) {
                if (interfaceC3173w0.b()) {
                    InterfaceC3173w0.a.a(interfaceC3173w0, null, 1, null);
                } else {
                    z10 = true;
                }
            }
            this.f21516g0.n(jA);
        }
        if (this.f21514e0 != null) {
            if (this.f21517h0.b(jA) != null) {
                if (!z10 && (aVar = this.f21514e0) != null) {
                    aVar.invoke();
                }
                this.f21517h0.n(jA);
            } else if (!z10) {
                this.f21517h0.q(jA, new a(AbstractC3149k.d(m1(), null, null, new d(jA, null), 3, null)));
            }
        } else if (!z10) {
            k2().invoke();
        }
        return true;
    }

    @Override // androidx.compose.ui.e.c
    public void y1() {
        super.y1();
        F2();
    }

    private i(p012ab.a aVar, String str, p012ab.a aVar2, p012ab.a aVar3, boolean z10, p309w.k kVar, p281u.p pVar, boolean z11, boolean z12, String str2, C3040g c3040g) {
        super(kVar, pVar, z11, z12, str2, c3040g, aVar, null);
        this.f21512c0 = str;
        this.f21513d0 = aVar2;
        this.f21514e0 = aVar3;
        this.f21515f0 = z10;
        this.f21516g0 = AbstractC2875u.a();
        this.f21517h0 = AbstractC2875u.a();
    }
}
