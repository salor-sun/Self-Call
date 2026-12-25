package androidx.compose.foundation;

import K0.s;
import Ma.D;
import android.view.KeyEvent;
import androidx.compose.foundation.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p114i0.C2521q;
import p114i0.EnumC2522s;
import p114i0.Q;
import p114i0.u;
import p198o0.AbstractC2700i;
import p198o0.AbstractC2701i0;
import p198o0.AbstractC2705m;
import p198o0.F0;
import p198o0.InterfaceC2698h;
import p198o0.InterfaceC2699h0;
import p198o0.InterfaceC2702j;
import p198o0.t0;
import p198o0.x0;
import p198o0.y0;
import p225q.AbstractC2875u;
import p225q.I;
import p295v.t;
import p296v0.A;
import p296v0.C;
import p296v0.C3040g;
import p336xc.AbstractC3149k;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.O;
import p336xc.Y;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AbstractC2705m implements t0, p100h0.e, x0, F0, InterfaceC2698h, InterfaceC2699h0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final C0297a f21393a0 = new C0297a(null);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f21394b0 = 8;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p309w.k f21395G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p281u.p f21396H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f21397I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f21398J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private C3040g f21399K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f21400L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private p012ab.a f21401M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final boolean f21402N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final p281u.k f21403O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p281u.p f21404P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private Q f21405Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private InterfaceC2702j f21406R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private p309w.n f21407S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private p309w.f f21408T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final I f21409U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private long f21410V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private p309w.k f21411W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f21412X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private InterfaceC3173w0 f21413Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final Object f21414Z;

    /* JADX INFO: renamed from: androidx.compose.foundation.a$a, reason: collision with other inner class name */
    public static final class C0297a {
        public /* synthetic */ C0297a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0297a() {
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21415u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f21416v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.f f21417w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p309w.k kVar, p309w.f fVar, Qa.e eVar) {
            super(2, eVar);
            this.f21416v = kVar;
            this.f21417w = fVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new b(this.f21416v, this.f21417w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21415u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = this.f21416v;
                p309w.f fVar = this.f21417w;
                this.f21415u = 1;
                if (kVar.a(fVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21418u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f21419v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.g f21420w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p309w.k kVar, p309w.g gVar, Qa.e eVar) {
            super(2, eVar);
            this.f21419v = kVar;
            this.f21420w = gVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new c(this.f21419v, this.f21420w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21418u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = this.f21419v;
                p309w.g gVar = this.f21420w;
                this.f21418u = 1;
                if (kVar.a(gVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* synthetic */ class d extends AbstractC1954l implements Function1 {
        d(Object obj) {
            super(1, obj, a.class, "onFocusChange", "onFocusChange(Z)V", 0);
        }

        public final void J(boolean z10) {
            ((a) this.f27342r).t2(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            J(((Boolean) obj).booleanValue());
            return D.f10906a;
        }
    }

    static final class e extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ a f21421A;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f21422u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21423v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f21424w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ t f21425x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ long f21426y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ p309w.k f21427z;

        /* JADX INFO: renamed from: androidx.compose.foundation.a$e$a, reason: collision with other inner class name */
        static final class C0298a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f21428u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f21429v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ a f21430w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ long f21431x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ p309w.k f21432y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0298a(a aVar, long j10, p309w.k kVar, Qa.e eVar) {
                super(2, eVar);
                this.f21430w = aVar;
                this.f21431x = j10;
                this.f21432y = kVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new C0298a(this.f21430w, this.f21431x, this.f21432y, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                p309w.n nVar;
                Object objE = Ra.b.e();
                int i10 = this.f21429v;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    if (this.f21430w.f2()) {
                        long jA = p281u.g.a();
                        this.f21429v = 1;
                        if (Y.a(jA, this) != objE) {
                        }
                    }
                    return objE;
                }
                if (i10 == 1) {
                    Ma.r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    nVar = (p309w.n) this.f21428u;
                    Ma.r.b(obj);
                }
                this.f21430w.f21407S = nVar;
                return D.f10906a;
                p309w.n nVar2 = new p309w.n(this.f21431x, null);
                p309w.k kVar = this.f21432y;
                this.f21428u = nVar2;
                this.f21429v = 2;
                if (kVar.a(nVar2, this) != objE) {
                    nVar = nVar2;
                    this.f21430w.f21407S = nVar;
                    return D.f10906a;
                }
                return objE;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((C0298a) m(n10, eVar)).t(D.f10906a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(t tVar, long j10, p309w.k kVar, a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f21425x = tVar;
            this.f21426y = j10;
            this.f21427z = kVar;
            this.f21421A = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = new e(this.f21425x, this.f21426y, this.f21427z, this.f21421A, eVar);
            eVar2.f21424w = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.a(r2, r16) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.a(r5, r16) == r1) goto L41;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.a.e.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((e) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class f extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21433u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.n f21434v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.k f21435w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(p309w.n nVar, p309w.k kVar, Qa.e eVar) {
            super(2, eVar);
            this.f21434v = nVar;
            this.f21435w = kVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new f(this.f21434v, this.f21435w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21433u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.m mVar = new p309w.m(this.f21434v);
                p309w.k kVar = this.f21435w;
                this.f21433u = 1;
                if (kVar.a(mVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class g extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21436u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21437v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f21439x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p309w.k f21440y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j10, p309w.k kVar, Qa.e eVar) {
            super(2, eVar);
            this.f21439x = j10;
            this.f21440y = kVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new g(this.f21439x, this.f21440y, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            if (r8.a(r1, r7) == r0) goto L22;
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
                int r1 = r7.f21437v
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                Ma.r.b(r8)
                goto L64
            L16:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1e:
                java.lang.Object r1 = r7.f21436u
                w.o r1 = (p309w.o) r1
                Ma.r.b(r8)
                goto L57
            L26:
                Ma.r.b(r8)
                goto L3e
            L2a:
                Ma.r.b(r8)
                androidx.compose.foundation.a r8 = androidx.compose.foundation.a.this
                xc.w0 r8 = androidx.compose.foundation.a.X1(r8)
                if (r8 == 0) goto L3e
                r7.f21437v = r5
                java.lang.Object r8 = p336xc.AbstractC3179z0.g(r8, r7)
                if (r8 != r0) goto L3e
                goto L63
            L3e:
                w.n r8 = new w.n
                long r5 = r7.f21439x
                r8.<init>(r5, r2)
                w.o r1 = new w.o
                r1.<init>(r8)
                w.k r5 = r7.f21440y
                r7.f21436u = r1
                r7.f21437v = r4
                java.lang.Object r8 = r5.a(r8, r7)
                if (r8 != r0) goto L57
                goto L63
            L57:
                w.k r8 = r7.f21440y
                r7.f21436u = r2
                r7.f21437v = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L64
            L63:
                return r0
            L64:
                Ma.D r8 = Ma.D.f10906a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.a.g.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((g) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class h extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21441u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.n f21442v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.k f21443w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(p309w.n nVar, p309w.k kVar, Qa.e eVar) {
            super(2, eVar);
            this.f21442v = nVar;
            this.f21443w = kVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new h(this.f21442v, this.f21443w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21441u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.o oVar = new p309w.o(this.f21442v);
                p309w.k kVar = this.f21443w;
                this.f21441u = 1;
                if (kVar.a(oVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((h) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class i extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21444u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f21445v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.n f21446w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ a f21447x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(p309w.k kVar, p309w.n nVar, a aVar, Qa.e eVar) {
            super(2, eVar);
            this.f21445v = kVar;
            this.f21446w = nVar;
            this.f21447x = aVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new i(this.f21445v, this.f21446w, this.f21447x, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r7.a(r1, r6) == r0) goto L15;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r6.f21444u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                Ma.r.b(r7)
                goto L3b
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                Ma.r.b(r7)
                goto L2e
            L1e:
                Ma.r.b(r7)
                long r4 = p281u.g.a()
                r6.f21444u = r3
                java.lang.Object r7 = p336xc.Y.a(r4, r6)
                if (r7 != r0) goto L2e
                goto L3a
            L2e:
                w.k r7 = r6.f21445v
                w.n r1 = r6.f21446w
                r6.f21444u = r2
                java.lang.Object r7 = r7.a(r1, r6)
                if (r7 != r0) goto L3b
            L3a:
                return r0
            L3b:
                androidx.compose.foundation.a r7 = r6.f21447x
                w.n r0 = r6.f21446w
                androidx.compose.foundation.a.b2(r7, r0)
                Ma.D r7 = Ma.D.f10906a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.a.i.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((i) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class j extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21448u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f21449v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.n f21450w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(p309w.k kVar, p309w.n nVar, Qa.e eVar) {
            super(2, eVar);
            this.f21449v = kVar;
            this.f21450w = nVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new j(this.f21449v, this.f21450w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21448u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = this.f21449v;
                p309w.n nVar = this.f21450w;
                this.f21448u = 1;
                if (kVar.a(nVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
            }
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((j) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class k extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21451u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.n f21453w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(p309w.n nVar, Qa.e eVar) {
            super(2, eVar);
            this.f21453w = nVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new k(this.f21453w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21451u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = a.this.f21395G;
                if (kVar != null) {
                    p309w.m mVar = new p309w.m(this.f21453w);
                    this.f21451u = 1;
                    if (kVar.a(mVar, this) == objE) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((k) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class l extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21454u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.n f21456w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(p309w.n nVar, Qa.e eVar) {
            super(2, eVar);
            this.f21456w = nVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new l(this.f21456w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21454u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = a.this.f21395G;
                if (kVar != null) {
                    p309w.n nVar = this.f21456w;
                    this.f21454u = 1;
                    if (kVar.a(nVar, this) == objE) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((l) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class m extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21457u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.n f21459w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(p309w.n nVar, Qa.e eVar) {
            super(2, eVar);
            this.f21459w = nVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new m(this.f21459w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f21457u;
            if (i10 == 0) {
                Ma.r.b(obj);
                p309w.k kVar = a.this.f21395G;
                if (kVar != null) {
                    p309w.o oVar = new p309w.o(this.f21459w);
                    this.f21457u = 1;
                    if (kVar.a(oVar, this) == objE) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((m) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class n extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21460u;

        n(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new n(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f21460u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            a.this.h2();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((n) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class o extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21462u;

        o(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return a.this.new o(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f21462u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            a.this.i2();
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((o) m(n10, eVar)).t(D.f10906a);
        }
    }

    public /* synthetic */ a(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, pVar, z10, z11, str, c3040g, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d2(a aVar) {
        aVar.f21401M.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f2() {
        return androidx.compose.foundation.e.h(this) || p281u.g.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h2() {
        if (this.f21408T == null) {
            p309w.f fVar = new p309w.f();
            p309w.k kVar = this.f21395G;
            if (kVar != null) {
                AbstractC3149k.d(m1(), null, null, new b(kVar, fVar, null), 3, null);
            }
            this.f21408T = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2() {
        p309w.f fVar = this.f21408T;
        if (fVar != null) {
            p309w.g gVar = new p309w.g(fVar);
            p309w.k kVar = this.f21395G;
            if (kVar != null) {
                AbstractC3149k.d(m1(), null, null, new c(kVar, gVar, null), 3, null);
            }
            this.f21408T = null;
        }
    }

    private final void p2() {
        if (this.f21406R != null) {
            return;
        }
        p281u.p pVar = this.f21397I ? this.f21404P : this.f21396H;
        if (pVar != null) {
            if (this.f21395G == null) {
                this.f21395G = p309w.j.a();
            }
            this.f21403O.f2(this.f21395G);
            p309w.k kVar = this.f21395G;
            p026bb.n.d(kVar);
            InterfaceC2702j interfaceC2702jB = pVar.b(kVar);
            M1(interfaceC2702jB);
            this.f21406R = interfaceC2702jB;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[LOOP:0: B:11:0x0019->B:21:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[EDGE_INSN: B:25:0x0062->B:22:0x0062 BREAK  A[LOOP:0: B:11:0x0019->B:21:0x005f], SYNTHETIC] */
    public final void t2(boolean z10) {
        if (z10) {
            p2();
            return;
        }
        if (this.f21395G != null) {
            I i10 = this.f21409U;
            Object[] objArr = i10.f41805c;
            long[] jArr = i10.f41803a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                AbstractC3149k.d(m1(), null, null, new k((p309w.n) objArr[(i11 << 3) + i13], null), 3, null);
                            }
                            j10 >>= 8;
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
            }
        }
        this.f21409U.g();
        q2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D u2(a aVar) {
        p281u.m mVar = (p281u.m) AbstractC2700i.a(aVar, p.c());
        if (!(mVar instanceof p281u.p)) {
            p323x.a.a(androidx.compose.foundation.e.m(mVar));
        }
        p281u.p pVar = aVar.f21404P;
        p281u.p pVar2 = (p281u.p) mVar;
        aVar.f21404P = pVar2;
        if (pVar != null && !p026bb.n.c(pVar2, pVar)) {
            aVar.v2();
        }
        return D.f10906a;
    }

    private final void v2() {
        InterfaceC2702j interfaceC2702j = this.f21406R;
        if (interfaceC2702j == null && this.f21412X) {
            return;
        }
        if (interfaceC2702j != null) {
            P1(interfaceC2702j);
        }
        this.f21406R = null;
        p2();
    }

    private final boolean x2() {
        return this.f21411W == null;
    }

    @Override // p100h0.e
    public final boolean E0(KeyEvent keyEvent) {
        boolean z10;
        p2();
        long jA = p100h0.d.a(keyEvent);
        if (this.f21400L && androidx.compose.foundation.e.l(keyEvent)) {
            if (this.f21409U.a(jA)) {
                z10 = false;
            } else {
                p309w.n nVar = new p309w.n(this.f21410V, null);
                this.f21409U.q(jA, nVar);
                if (this.f21395G != null) {
                    AbstractC3149k.d(m1(), null, null, new l(nVar, null), 3, null);
                }
                z10 = true;
            }
            return r2(keyEvent) || z10;
        }
        if (this.f21400L && androidx.compose.foundation.e.j(keyEvent)) {
            p309w.n nVar2 = (p309w.n) this.f21409U.n(jA);
            if (nVar2 != null) {
                if (this.f21395G != null) {
                    AbstractC3149k.d(m1(), null, null, new m(nVar2, null), 3, null);
                }
                s2(keyEvent);
            }
            if (nVar2 != null) {
                return true;
            }
        }
        return false;
    }

    @Override // p198o0.F0
    public Object I() {
        return this.f21414Z;
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        Q qE2;
        long jA = s.a(j10);
        this.f21410V = Z.e.e((((long) Float.floatToRawIntBits(K0.n.g(jA))) << 32) | (((long) Float.floatToRawIntBits(K0.n.h(jA))) & 4294967295L));
        p2();
        if (this.f21400L && enumC2522s == EnumC2522s.Main) {
            int iF = c2521q.f();
            u.a aVar = u.f37500a;
            if (u.i(iF, aVar.a())) {
                AbstractC3149k.d(m1(), null, null, new n(null), 3, null);
            } else if (u.i(iF, aVar.b())) {
                AbstractC3149k.d(m1(), null, null, new o(null), 3, null);
            }
        }
        if (this.f21405Q == null && (qE2 = e2()) != null) {
            this.f21405Q = (Q) M1(qE2);
        }
        Q q10 = this.f21405Q;
        if (q10 != null) {
            q10.I0(c2521q, enumC2522s, j10);
        }
    }

    @Override // p198o0.t0
    public void J0() {
        p309w.f fVar;
        p309w.k kVar = this.f21395G;
        if (kVar != null && (fVar = this.f21408T) != null) {
            kVar.c(new p309w.g(fVar));
        }
        this.f21408T = null;
        Q q10 = this.f21405Q;
        if (q10 != null) {
            q10.J0();
        }
    }

    @Override // p198o0.x0
    public final void P(C c10) {
        C3040g c3040g = this.f21399K;
        if (c3040g != null) {
            p026bb.n.d(c3040g);
            A.q(c10, c3040g.p());
        }
        A.h(c10, this.f21398J, new p012ab.a() { // from class: u.b
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(a.d2(this.f43299q));
            }
        });
        if (this.f21400L) {
            this.f21403O.P(c10);
        } else {
            A.c(c10);
        }
        c2(c10);
    }

    @Override // p198o0.x0
    public final boolean d1() {
        return true;
    }

    public abstract Q e2();

    @Override // p198o0.InterfaceC2699h0
    public void g0() {
        if (this.f21397I) {
            AbstractC2701i0.a(this, new p012ab.a() { // from class: u.a
                @Override // p012ab.a
                public final Object invoke() {
                    return androidx.compose.foundation.a.u2(this.f43298q);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[LOOP:0: B:13:0x0029->B:23:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[EDGE_INSN: B:27:0x0068->B:24:0x0068 BREAK  A[LOOP:0: B:13:0x0029->B:23:0x0065], SYNTHETIC] */
    protected final void g2() {
        p309w.k kVar = this.f21395G;
        if (kVar != null) {
            p309w.n nVar = this.f21407S;
            if (nVar != null) {
                kVar.c(new p309w.m(nVar));
            }
            p309w.f fVar = this.f21408T;
            if (fVar != null) {
                kVar.c(new p309w.g(fVar));
            }
            I i10 = this.f21409U;
            Object[] objArr = i10.f41805c;
            long[] jArr = i10.f41803a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                kVar.c(new p309w.m((p309w.n) objArr[(i11 << 3) + i13]));
                            }
                            j10 >>= 8;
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
            }
        }
        this.f21407S = null;
        this.f21408T = null;
        this.f21409U.g();
    }

    protected final boolean j2() {
        return this.f21400L;
    }

    protected final p012ab.a k2() {
        return this.f21401M;
    }

    protected final Object l2(t tVar, long j10, Qa.e eVar) {
        Object objE;
        p309w.k kVar = this.f21395G;
        return (kVar == null || (objE = O.e(new e(tVar, j10, kVar, this, null), eVar)) != Ra.b.e()) ? D.f10906a : objE;
    }

    protected final void m2() {
        p309w.k kVar = this.f21395G;
        if (kVar != null) {
            InterfaceC3173w0 interfaceC3173w0 = this.f21413Y;
            if (interfaceC3173w0 == null || !interfaceC3173w0.b()) {
                p309w.n nVar = this.f21407S;
                if (nVar != null) {
                    AbstractC3149k.d(m1(), null, null, new f(nVar, kVar, null), 3, null);
                }
            } else {
                InterfaceC3173w0 interfaceC3173w1 = this.f21413Y;
                if (interfaceC3173w1 != null) {
                    InterfaceC3173w0.a.a(interfaceC3173w1, null, 1, null);
                }
            }
            this.f21407S = null;
        }
    }

    protected final void n2(long j10) {
        a aVar;
        p309w.k kVar = this.f21395G;
        if (kVar != null) {
            InterfaceC3173w0 interfaceC3173w0 = this.f21413Y;
            if (interfaceC3173w0 == null || !interfaceC3173w0.b()) {
                aVar = this;
                p309w.n nVar = aVar.f21407S;
                if (nVar != null) {
                    AbstractC3149k.d(m1(), null, null, new h(nVar, kVar, null), 3, null);
                }
            } else {
                aVar = this;
                AbstractC3149k.d(m1(), null, null, aVar.new g(j10, kVar, null), 3, null);
            }
            aVar.f21407S = null;
        }
    }

    protected final void o2(long j10) {
        p309w.k kVar = this.f21395G;
        if (kVar != null) {
            p309w.n nVar = new p309w.n(j10, null);
            if (f2()) {
                this.f21413Y = AbstractC3149k.d(m1(), null, null, new i(kVar, nVar, this, null), 3, null);
            } else {
                this.f21407S = nVar;
                AbstractC3149k.d(m1(), null, null, new j(kVar, nVar, null), 3, null);
            }
        }
    }

    protected void q2() {
    }

    @Override // androidx.compose.ui.e.c
    public final boolean r1() {
        return this.f21402N;
    }

    protected abstract boolean r2(KeyEvent keyEvent);

    @Override // p100h0.e
    public final boolean s0(KeyEvent keyEvent) {
        return false;
    }

    protected abstract boolean s2(KeyEvent keyEvent);

    @Override // androidx.compose.ui.e.c
    public final void w1() {
        g0();
        if (!this.f21412X) {
            p2();
        }
        if (this.f21400L) {
            M1(this.f21403O);
        }
    }

    protected final D w2() {
        Q q10 = this.f21405Q;
        if (q10 == null) {
            return null;
        }
        q10.r0();
        return D.f10906a;
    }

    @Override // androidx.compose.ui.e.c
    public final void x1() {
        g2();
        if (this.f21411W == null) {
            this.f21395G = null;
        }
        InterfaceC2702j interfaceC2702j = this.f21406R;
        if (interfaceC2702j != null) {
            P1(interfaceC2702j);
        }
        this.f21406R = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    protected final void y2(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar) {
        boolean z12;
        boolean z13;
        if (p026bb.n.c(this.f21411W, kVar)) {
            z12 = false;
        } else {
            g2();
            this.f21411W = kVar;
            this.f21395G = kVar;
            z12 = true;
        }
        if (!p026bb.n.c(this.f21396H, pVar)) {
            this.f21396H = pVar;
            z12 = true;
        }
        if (this.f21397I != z10) {
            this.f21397I = z10;
            if (z10) {
                g0();
            }
            z12 = true;
        }
        if (this.f21400L != z11) {
            if (z11) {
                M1(this.f21403O);
            } else {
                P1(this.f21403O);
                g2();
            }
            y0.b(this);
            this.f21400L = z11;
        }
        if (!p026bb.n.c(this.f21398J, str)) {
            this.f21398J = str;
            y0.b(this);
        }
        if (!p026bb.n.c(this.f21399K, c3040g)) {
            this.f21399K = c3040g;
            y0.b(this);
        }
        this.f21401M = aVar;
        if (this.f21412X != x2()) {
            boolean zX2 = x2();
            this.f21412X = zX2;
            z13 = (zX2 || this.f21406R != null) ? z12 : true;
        }
        if (z13) {
            v2();
        }
        this.f21403O.f2(this.f21395G);
    }

    private a(p309w.k kVar, p281u.p pVar, boolean z10, boolean z11, String str, C3040g c3040g, p012ab.a aVar) {
        this.f21395G = kVar;
        this.f21396H = pVar;
        this.f21397I = z10;
        this.f21398J = str;
        this.f21399K = c3040g;
        this.f21400L = z11;
        this.f21401M = aVar;
        this.f21403O = new p281u.k(this.f21395G, androidx.compose.ui.focus.n.f21800a.c(), new d(this), null);
        this.f21409U = AbstractC2875u.a();
        this.f21410V = Z.e.f19049b.c();
        this.f21411W = this.f21395G;
        this.f21412X = x2();
        this.f21414Z = f21393a0;
    }

    public void c2(C c10) {
    }
}
