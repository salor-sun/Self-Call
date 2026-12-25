package p295v;

import K0.y;
import K0.z;
import Ma.D;
import Ma.r;
import Sa.m;
import Z.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.n;
import p114i0.C;
import p114i0.C2521q;
import p114i0.EnumC2522s;
import p114i0.J;
import p114i0.Q;
import p198o0.AbstractC2703k;
import p198o0.AbstractC2705m;
import p198o0.t0;
import p281u.h;
import p309w.k;
import p336xc.AbstractC3149k;
import p336xc.N;
import p336xc.O;
import p364zc.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends AbstractC2705m implements t0 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private s f44178G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Function1 f44179H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f44180I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private k f44181J;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private g f44183L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private p309w.b f44184M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f44185N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Q f44187P;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Function1 f44182K = new Function1() { // from class: v.d
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return Boolean.valueOf(j.T1(this.f44167q, (C) obj));
        }
    };

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f44186O = Z.e.f19049b.c();

    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: v.j$a$a, reason: collision with other inner class name */
        static final class C0599a extends m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            final /* synthetic */ p012ab.a f44189A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            final /* synthetic */ p012ab.a f44190B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            final /* synthetic */ Function2 f44191C;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f44192u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f44193v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ J f44194w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ j f44195x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ o f44196y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ Function1 f44197z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0599a(J j10, j jVar, o oVar, Function1 function1, p012ab.a aVar, p012ab.a aVar2, Function2 function2, Qa.e eVar) {
                super(2, eVar);
                this.f44194w = j10;
                this.f44195x = jVar;
                this.f44196y = oVar;
                this.f44197z = function1;
                this.f44189A = aVar;
                this.f44190B = aVar2;
                this.f44191C = function2;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                C0599a c0599a = new C0599a(this.f44194w, this.f44195x, this.f44196y, this.f44197z, this.f44189A, this.f44190B, this.f44191C, eVar);
                c0599a.f44193v = obj;
                return c0599a;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0055  */
            /* JADX WARN: Code duplicated, block: B:29:0x0067  */
            @Override // Sa.a
            public final Object t(Object obj) {
                N n10;
                C0599a c0599a;
                CancellationException cancellationException;
                g gVar;
                Object objE = Ra.b.e();
                int i10 = this.f44192u;
                if (i10 == 0) {
                    r.b(obj);
                    n10 = (N) this.f44193v;
                    try {
                        J j10 = this.f44194w;
                        s sVar = this.f44195x.f44178G;
                        o oVar = this.f44196y;
                        Function1 function1 = this.f44197z;
                        p012ab.a aVar = this.f44189A;
                        p012ab.a aVar2 = this.f44190B;
                        Function2 function2 = this.f44191C;
                        this.f44193v = n10;
                        this.f44192u = 1;
                        c0599a = this;
                        try {
                            if (p295v.c.b(j10, sVar, oVar, function1, aVar, aVar2, function2, c0599a) == objE) {
                                return objE;
                            }
                        } catch (CancellationException e10) {
                            e = e10;
                            cancellationException = e;
                            gVar = c0599a.f44195x.f44183L;
                            if (gVar != null) {
                                p364zc.k.b(gVar.d(v.b.a.f44143a));
                            }
                            if (!O.g(n10)) {
                                throw cancellationException;
                            }
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c0599a = this;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n10 = (N) this.f44193v;
                    try {
                        r.b(obj);
                    } catch (CancellationException e12) {
                        cancellationException = e12;
                        c0599a = this;
                        gVar = c0599a.f44195x.f44183L;
                        if (gVar != null) {
                            p364zc.k.b(gVar.d(v.b.a.f44143a));
                        }
                        if (!O.g(n10)) {
                            throw cancellationException;
                        }
                    }
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((C0599a) m(n10, eVar)).t(D.f10906a);
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D f(j jVar, p128j0.d dVar, C c10, C c11, Z.e eVar) {
            jVar.f44186O = Z.e.f19049b.c();
            if (((Boolean) jVar.g2().c(c10)).booleanValue()) {
                if (!jVar.f44185N) {
                    if (jVar.f44183L == null) {
                        jVar.f44183L = p364zc.j.b(Integer.MAX_VALUE, null, null, 6, null);
                    }
                    jVar.o2();
                }
                p128j0.e.c(dVar, c10);
                long jP = Z.e.p(c11.h(), eVar.t());
                g gVar = jVar.f44183L;
                if (gVar != null) {
                    p364zc.k.b(gVar.d(new v.b.c(jP, null)));
                }
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D g(p128j0.d dVar, J j10, j jVar, C c10) {
            p128j0.e.c(dVar, c10);
            float fE = j10.getViewConfiguration().e();
            long jB = dVar.b(z.a(fE, fE));
            dVar.e();
            g gVar = jVar.f44183L;
            if (gVar != null) {
                p364zc.k.b(gVar.d(new v.b.d(m.k(jB), null)));
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D h(j jVar) {
            g gVar = jVar.f44183L;
            if (gVar != null) {
                p364zc.k.b(gVar.d(v.b.a.f44143a));
            }
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(j jVar) {
            return !jVar.n2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D j(j jVar, p026bb.C c10, p128j0.d dVar, C c11, Z.e eVar) {
            if (h.f43313i) {
                long jF = p170m0.j.f(AbstractC2703k.k(jVar));
                if (!Z.e.j(jF, c10.f27316q)) {
                    jVar.f44186O = Z.e.q(jVar.f44186O, Z.e.p(jF, c10.f27316q));
                }
                c10.f27316q = jF;
            }
            p128j0.e.d(dVar, c11, jVar.f44186O);
            g gVar = jVar.f44183L;
            if (gVar != null) {
                p364zc.k.b(gVar.d(new p295v.b.C0598b(eVar.t(), null)));
            }
            return D.f10906a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(final J j10, Qa.e eVar) {
            final p128j0.d dVar = new p128j0.d();
            final p026bb.C c10 = new p026bb.C();
            c10.f27316q = h.f43313i ? p170m0.j.f(AbstractC2703k.k(j.this)) : Z.e.f19049b.c();
            final j jVar = j.this;
            o oVar = new o() { // from class: v.e
                @Override // p012ab.o
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return j.a.f(jVar, dVar, (C) obj, (C) obj2, (Z.e) obj3);
                }
            };
            final j jVar2 = j.this;
            Function1 function1 = new Function1() { // from class: v.f
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return j.a.g(dVar, j10, jVar2, (C) obj);
                }
            };
            final j jVar3 = j.this;
            p012ab.a aVar = new p012ab.a() { // from class: v.g
                @Override // p012ab.a
                public final Object invoke() {
                    return j.a.h(jVar3);
                }
            };
            final j jVar4 = j.this;
            p012ab.a aVar2 = new p012ab.a() { // from class: v.h
                @Override // p012ab.a
                public final Object invoke() {
                    return Boolean.valueOf(j.a.i(jVar4));
                }
            };
            final j jVar5 = j.this;
            Object objE = O.e(new C0599a(j10, j.this, oVar, function1, aVar, aVar2, new Function2() { // from class: v.i
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return j.a.j(jVar5, c10, dVar, (C) obj, (e) obj2);
                }
            }, null), eVar);
            return objE == Ra.b.e() ? objE : D.f10906a;
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f44198t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f44200v;

        b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44198t = obj;
            this.f44200v |= Integer.MIN_VALUE;
            return j.this.k2(this);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44201t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44202u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44203v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f44205x;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44203v = obj;
            this.f44205x |= Integer.MIN_VALUE;
            return j.this.l2(null, this);
        }
    }

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44206t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f44207u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f44209w;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44207u = obj;
            this.f44209w |= Integer.MIN_VALUE;
            return j.this.m2(null, this);
        }
    }

    static final class e extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44210u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f44211v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f44212w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f44213x;

        static final class a extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f44215u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f44216v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            /* synthetic */ Object f44217w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ p026bb.D f44218x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ j f44219y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p026bb.D d10, j jVar, Qa.e eVar) {
                super(2, eVar);
                this.f44218x = d10;
                this.f44219y = jVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                a aVar = new a(this.f44218x, this.f44219y, eVar);
                aVar.f44217w = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // Sa.a
            public final Object t(Object obj) {
                Function1 function1;
                Object obj2;
                p295v.b bVar;
                p026bb.D d10;
                Object objE = Ra.b.e();
                int i10 = this.f44216v;
                if (i10 == 0) {
                    r.b(obj);
                    function1 = (Function1) this.f44217w;
                    obj2 = this.f44218x.f27317q;
                    if (!(obj2 instanceof v.b.d) || (obj2 instanceof v.b.a)) {
                        return D.f10906a;
                    }
                    bVar = null;
                    p295v.b.C0598b c0598b = obj2 instanceof p295v.b.C0598b ? (p295v.b.C0598b) obj2 : null;
                    if (c0598b != null) {
                        function1.c(c0598b);
                    }
                    d10 = this.f44218x;
                    g gVar = this.f44219y.f44183L;
                    if (gVar != null) {
                        this.f44217w = function1;
                        this.f44215u = d10;
                        this.f44216v = 1;
                        obj = gVar.g(this);
                        if (obj == objE) {
                            return objE;
                        }
                    }
                    d10.f27317q = bVar;
                    obj2 = this.f44218x.f27317q;
                    if (obj2 instanceof v.b.d) {
                    }
                    return D.f10906a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d10 = (p026bb.D) this.f44215u;
                function1 = (Function1) this.f44217w;
                r.b(obj);
                bVar = (p295v.b) obj;
                d10.f27317q = bVar;
                obj2 = this.f44218x.f27317q;
                if (obj2 instanceof v.b.d) {
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(Function1 function1, Qa.e eVar) {
                return ((a) m(function1, eVar)).t(D.f10906a);
            }
        }

        e(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = j.this.new e(eVar);
            eVar2.f44213x = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034 A[PHI: r1 r3
          0x0034: PHI (r1v14 bb.D) = (r1v6 bb.D), (r1v19 bb.D) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r3v8 xc.N) = (r3v5 xc.N), (r3v11 xc.N) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x005e A[PHI: r4
          0x005e: PHI (r4v7 xc.N) = (r4v0 xc.N), (r4v3 xc.N), (r4v3 xc.N), (r4v3 xc.N), (r4v5 xc.N), (r4v8 xc.N) binds: [B:18:0x0056, B:45:0x00dc, B:47:0x00eb, B:41:0x00d5, B:30:0x008e, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0064  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082  */
        /* JADX WARN: Code duplicated, block: B:31:0x0090  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00da A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: CancellationException -> 0x00d8, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00dc -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00eb -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fb -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.j.e.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((e) m(n10, eVar)).t(D.f10906a);
        }
    }

    public j(Function1 function1, boolean z10, k kVar, s sVar) {
        this.f44178G = sVar;
        this.f44179H = function1;
        this.f44180I = z10;
        this.f44181J = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T1(j jVar, C c10) {
        return ((Boolean) jVar.f44179H.c(c10)).booleanValue();
    }

    private final Q h2() {
        return p114i0.O.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k2(Qa.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f44200v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f44200v = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f44198t;
        Object objE = Ra.b.e();
        int i11 = bVar.f44200v;
        if (i11 == 0) {
            r.b(obj);
            p309w.b bVar2 = this.f44184M;
            if (bVar2 != null) {
                k kVar = this.f44181J;
                if (kVar != null) {
                    p309w.a aVar = new p309w.a(bVar2);
                    bVar.f44200v = 1;
                    if (kVar.a(aVar, bVar) == objE) {
                        return objE;
                    }
                }
            }
            j2(y.f8114a.a());
            return D.f10906a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        this.f44184M = null;
        j2(y.f8114a.a());
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l2(v.b.c cVar, Qa.e eVar) {
        c cVar2;
        k kVar;
        p309w.b bVar;
        v.b.c cVar3;
        p309w.b bVar2;
        if (eVar instanceof c) {
            cVar2 = (c) eVar;
            int i10 = cVar2.f44205x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f44205x = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(eVar);
            }
        } else {
            cVar2 = new c(eVar);
        }
        Object obj = cVar2.f44203v;
        Object objE = Ra.b.e();
        int i11 = cVar2.f44205x;
        if (i11 == 0) {
            r.b(obj);
            p309w.b bVar3 = this.f44184M;
            if (bVar3 != null && (kVar = this.f44181J) != null) {
                p309w.a aVar = new p309w.a(bVar3);
                cVar2.f44201t = cVar;
                cVar2.f44205x = 1;
                if (kVar.a(aVar, cVar2) != objE) {
                }
                return objE;
            }
            this.f44184M = bVar;
            i2(cVar.a());
            return D.f10906a;
        }
        if (i11 == 1) {
            cVar = (v.b.c) cVar2.f44201t;
            r.b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (p309w.b) cVar2.f44202u;
            cVar3 = (v.b.c) cVar2.f44201t;
            r.b(obj);
        }
        bVar = bVar2;
        cVar = cVar3;
        this.f44184M = bVar;
        i2(cVar.a());
        return D.f10906a;
        bVar = new p309w.b();
        k kVar2 = this.f44181J;
        if (kVar2 != null) {
            cVar2.f44201t = cVar;
            cVar2.f44202u = bVar;
            cVar2.f44205x = 2;
            if (kVar2.a(bVar, cVar2) != objE) {
                cVar3 = cVar;
                bVar2 = bVar;
                bVar = bVar2;
                cVar = cVar3;
            }
            return objE;
        }
        this.f44184M = bVar;
        i2(cVar.a());
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m2(v.b.d dVar, Qa.e eVar) {
        d dVar2;
        if (eVar instanceof d) {
            dVar2 = (d) eVar;
            int i10 = dVar2.f44209w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f44209w = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(eVar);
            }
        } else {
            dVar2 = new d(eVar);
        }
        Object obj = dVar2.f44207u;
        Object objE = Ra.b.e();
        int i11 = dVar2.f44209w;
        if (i11 == 0) {
            r.b(obj);
            p309w.b bVar = this.f44184M;
            if (bVar != null) {
                k kVar = this.f44181J;
                if (kVar != null) {
                    p309w.c cVar = new p309w.c(bVar);
                    dVar2.f44206t = dVar;
                    dVar2.f44209w = 1;
                    if (kVar.a(cVar, dVar2) == objE) {
                        return objE;
                    }
                }
            }
            j2(dVar.a());
            return D.f10906a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (v.b.d) dVar2.f44206t;
        r.b(obj);
        this.f44184M = null;
        j2(dVar.a());
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o2() {
        this.f44185N = true;
        AbstractC3149k.d(m1(), null, null, new e(null), 3, null);
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        if (this.f44180I && this.f44187P == null) {
            this.f44187P = (Q) M1(h2());
        }
        Q q10 = this.f44187P;
        if (q10 != null) {
            q10.I0(c2521q, enumC2522s, j10);
        }
    }

    @Override // p198o0.t0
    public void J0() {
        Q q10 = this.f44187P;
        if (q10 != null) {
            q10.J0();
        }
    }

    public final void e2() {
        p309w.b bVar = this.f44184M;
        if (bVar != null) {
            k kVar = this.f44181J;
            if (kVar != null) {
                kVar.c(new p309w.a(bVar));
            }
            this.f44184M = null;
        }
    }

    public abstract Object f2(Function2 function2, Qa.e eVar);

    protected final Function1 g2() {
        return this.f44179H;
    }

    public abstract void i2(long j10);

    public abstract void j2(long j10);

    public abstract boolean n2();

    public final void p2(Function1 function1, boolean z10, k kVar, s sVar, boolean z11) {
        Q q10;
        this.f44179H = function1;
        boolean z12 = true;
        if (this.f44180I != z10) {
            this.f44180I = z10;
            if (!z10) {
                e2();
                Q q11 = this.f44187P;
                if (q11 != null) {
                    P1(q11);
                }
                this.f44187P = null;
            }
            z11 = true;
        }
        if (!n.c(this.f44181J, kVar)) {
            e2();
            this.f44181J = kVar;
        }
        if (this.f44178G != sVar) {
            this.f44178G = sVar;
        } else {
            z12 = z11;
        }
        if (!z12 || (q10 = this.f44187P) == null) {
            return;
        }
        q10.r0();
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        this.f44185N = false;
        e2();
        this.f44186O = Z.e.f19049b.c();
    }
}
