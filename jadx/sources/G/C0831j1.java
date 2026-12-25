package G;

import Ac.AbstractC0653e;
import Ma.AbstractC1151c;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Q.AbstractC1227h;
import Q.AbstractC1231l;
import Q.AbstractC1233n;
import Q.C1223d;
import Q.InterfaceC1226g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3154m0;
import p336xc.AbstractC3179z0;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.InterfaceC3173w0;
import p336xc.InterfaceC3178z;

/* JADX INFO: renamed from: G.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0831j1 extends AbstractC0873y {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final a f5854C = new a(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f5855D = 8;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Ac.t f5856E = Ac.I.a(J.a.c());

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final AtomicReference f5857F = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p225q.L f5858A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final c f5859B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f5860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0814e f5861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC3173w0 f5863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f5864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f5865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f5866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p225q.P f5867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I.c f5868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f5869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f5870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p225q.O f5871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final B0 f5872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p225q.O f5873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p225q.O f5874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f5875p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Set f5876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private InterfaceC3153m f5877r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5878s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5879t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f5880u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5881v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Ac.t f5882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final O.p f5883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final InterfaceC3178z f5884y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Qa.i f5885z;

    /* JADX INFO: renamed from: G.j1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(c cVar) {
            J.g gVar;
            J.g gVarAdd;
            do {
                gVar = (J.g) C0831j1.f5856E.getValue();
                gVarAdd = gVar.add((Object) cVar);
                if (gVar == gVarAdd) {
                    return;
                }
            } while (!C0831j1.f5856E.k(gVar, gVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(c cVar) {
            J.g gVar;
            J.g gVarRemove;
            do {
                gVar = (J.g) C0831j1.f5856E.getValue();
                gVarRemove = gVar.remove((Object) cVar);
                if (gVar == gVarRemove) {
                    return;
                }
            } while (!C0831j1.f5856E.k(gVar, gVarRemove));
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: G.j1$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f5886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f5887b;

        public b(boolean z10, Throwable th) {
            this.f5886a = z10;
            this.f5887b = th;
        }

        public Throwable a() {
            return this.f5887b;
        }
    }

    /* JADX INFO: renamed from: G.j1$c */
    private final class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: G.j1$d */
    public enum d {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork;


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f5896x = Ta.a.a(a());
    }

    /* JADX INFO: renamed from: G.j1$e */
    static final class e extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f5897u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f5898v;

        e(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            e eVar2 = new e(eVar);
            eVar2.f5898v = obj;
            return eVar2;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f5897u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            return Sa.b.a(((d) this.f5898v) == d.ShutDown);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(d dVar, Qa.e eVar) {
            return ((e) m(dVar, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: G.j1$f */
    static final class f extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f5899u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f5900v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f5901w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ p012ab.o f5903y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ InterfaceC0853r0 f5904z;

        /* JADX INFO: renamed from: G.j1$f$a */
        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f5905u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f5906v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ p012ab.o f5907w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ InterfaceC0853r0 f5908x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p012ab.o oVar, InterfaceC0853r0 interfaceC0853r0, Qa.e eVar) {
                super(2, eVar);
                this.f5907w = oVar;
                this.f5908x = interfaceC0853r0;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                a aVar = new a(this.f5907w, this.f5908x, eVar);
                aVar.f5906v = obj;
                return aVar;
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f5905u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    p336xc.N n10 = (p336xc.N) this.f5906v;
                    p012ab.o oVar = this.f5907w;
                    InterfaceC0853r0 interfaceC0853r0 = this.f5908x;
                    this.f5905u = 1;
                    if (oVar.r(n10, interfaceC0853r0, this) == objE) {
                        return objE;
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
            public final Object w(p336xc.N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(Ma.D.f10906a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(p012ab.o oVar, InterfaceC0853r0 interfaceC0853r0, Qa.e eVar) {
            super(2, eVar);
            this.f5903y = oVar;
            this.f5904z = interfaceC0853r0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x007a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x006f, LOOP:0: B:11:0x0033->B:28:0x007c, LOOP_END, TryCatch #0 {all -> 0x006f, blocks: (B:4:0x0007, B:6:0x0019, B:8:0x0022, B:11:0x0033, B:13:0x0043, B:15:0x004f, B:17:0x0058, B:19:0x0061, B:24:0x0071, B:25:0x0074, B:28:0x007c, B:38:0x00a5, B:29:0x007f, B:30:0x0085, B:32:0x008b, B:34:0x0093, B:37:0x00a1), top: B:48:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[EDGE_INSN: B:51:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:11:0x0033->B:28:0x007c], SYNTHETIC] */
        public static final Ma.D C(C0831j1 c0831j1, Set set, AbstractC1231l abstractC1231l) {
            InterfaceC3153m interfaceC3153mI0;
            synchronized (c0831j1.f5862c) {
                try {
                    if (((d) c0831j1.f5882w.getValue()).compareTo(d.Idle) >= 0) {
                        p225q.P p10 = c0831j1.f5867h;
                        if (set instanceof I.e) {
                            p225q.b0 b0VarA = ((I.e) set).a();
                            Object[] objArr = b0VarA.f41724b;
                            long[] jArr = b0VarA.f41723a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j10 = jArr[i10];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i10 != length) {
                                            break;
                                            break;
                                        }
                                        i10++;
                                    } else {
                                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((255 & j10) < 128) {
                                                Object obj = objArr[(i10 << 3) + i12];
                                                if (!(obj instanceof Q.W) || ((Q.W) obj).m(AbstractC1227h.a(1))) {
                                                    p10.h(obj);
                                                }
                                            }
                                            j10 >>= 8;
                                        }
                                        if (i11 != 8) {
                                            break;
                                        }
                                        if (i10 != length) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            for (Object obj2 : set) {
                                if (!(obj2 instanceof Q.W) || ((Q.W) obj2).m(AbstractC1227h.a(1))) {
                                    p10.h(obj2);
                                }
                            }
                        }
                        interfaceC3153mI0 = c0831j1.i0();
                    } else {
                        interfaceC3153mI0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (interfaceC3153mI0 != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                interfaceC3153mI0.H(Ma.q.b(Ma.D.f10906a));
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(Ma.D.f10906a);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            f fVar = C0831j1.this.new f(this.f5903y, this.f5904z, eVar);
            fVar.f5901w = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0096 A[Catch: all -> 0x009a, TryCatch #3 {all -> 0x009a, blocks: (B:24:0x0090, B:26:0x0096, B:29:0x009c), top: B:54:0x0090 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:37:0x00bc, B:39:0x00c2, B:42:0x00c8), top: B:48:0x00bc }] */
        /* JADX WARN: Code duplicated, block: B:48:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // Sa.a
        public final Object t(Object obj) throws Throwable {
            InterfaceC3173w0 interfaceC3173w0K;
            InterfaceC1226g interfaceC1226g;
            Throwable th;
            Object obj2;
            C0831j1 c0831j1;
            Object obj3;
            C0831j1 c0831j2;
            Object objE = Ra.b.e();
            int i10 = this.f5900v;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1226g = (InterfaceC1226g) this.f5899u;
                interfaceC3173w0K = (InterfaceC3173w0) this.f5901w;
                try {
                    Ma.r.b(obj);
                    interfaceC1226g.a();
                    obj3 = C0831j1.this.f5862c;
                    c0831j2 = C0831j1.this;
                    synchronized (obj3) {
                        try {
                            if (c0831j2.f5863d == interfaceC3173w0K) {
                                c0831j2.f5863d = null;
                            }
                            c0831j2.i0();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C0831j1.f5854C.d(C0831j1.this.f5859B);
                    return Ma.D.f10906a;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC1226g.a();
                    obj2 = C0831j1.this.f5862c;
                    c0831j1 = C0831j1.this;
                    synchronized (obj2) {
                        try {
                            if (c0831j1.f5863d == interfaceC3173w0K) {
                                c0831j1.f5863d = null;
                            }
                            c0831j1.i0();
                            C0831j1.f5854C.d(C0831j1.this.f5859B);
                            throw th;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            Ma.r.b(obj);
            interfaceC3173w0K = AbstractC3179z0.k(((p336xc.N) this.f5901w).getCoroutineContext());
            C0831j1.this.K0(interfaceC3173w0K);
            AbstractC1231l.a aVar = AbstractC1231l.f13229e;
            final C0831j1 c0831j3 = C0831j1.this;
            InterfaceC1226g interfaceC1226gH = aVar.h(new Function2() { // from class: G.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj4, Object obj5) {
                    return C0831j1.f.C(c0831j3, (Set) obj4, (AbstractC1231l) obj5);
                }
            });
            C0831j1.f5854C.c(C0831j1.this.f5859B);
            try {
                List listU0 = C0831j1.this.u0();
                int size = listU0.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((Q) listU0.get(i11)).z();
                }
                a aVar2 = new a(this.f5903y, this.f5904z, null);
                this.f5901w = interfaceC3173w0K;
                this.f5899u = interfaceC1226gH;
                this.f5900v = 1;
                if (p336xc.O.e(aVar2, this) == objE) {
                    return objE;
                }
                interfaceC1226g = interfaceC1226gH;
                interfaceC1226g.a();
                obj3 = C0831j1.this.f5862c;
                c0831j2 = C0831j1.this;
                synchronized (obj3) {
                    if (c0831j2.f5863d == interfaceC3173w0K) {
                        c0831j2.f5863d = null;
                    }
                    c0831j2.i0();
                    C0831j1.f5854C.d(C0831j1.this.f5859B);
                    return Ma.D.f10906a;
                }
            } catch (Throwable th5) {
                interfaceC1226g = interfaceC1226gH;
                th = th5;
                interfaceC1226g.a();
                obj2 = C0831j1.this.f5862c;
                c0831j1 = C0831j1.this;
                synchronized (obj2) {
                    if (c0831j1.f5863d == interfaceC3173w0K) {
                        c0831j1.f5863d = null;
                    }
                    c0831j1.i0();
                }
                C0831j1.f5854C.d(C0831j1.this.f5859B);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: G.j1$g */
    static final class g extends Sa.m implements p012ab.o {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        Object f5909A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        Object f5910B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        int f5911C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        /* synthetic */ Object f5912D;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f5914u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f5915v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f5916w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f5917x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f5918y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f5919z;

        g(Qa.e eVar) {
            super(3, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0077 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0079 A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:22:0x0079, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00bc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x002b, LOOP:3: B:27:0x0091->B:37:0x00be, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00ff A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x0101 A[Catch: all -> 0x002b, LOOP:5: B:41:0x00d1->B:51:0x0101, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000d, B:6:0x001a, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0071, B:24:0x0084, B:27:0x0091, B:29:0x009c, B:31:0x00a6, B:33:0x00ac, B:34:0x00b6, B:37:0x00be, B:38:0x00c1, B:41:0x00d1, B:43:0x00dc, B:45:0x00e6, B:47:0x00ec, B:48:0x00f9, B:51:0x0101, B:52:0x0104, B:22:0x0079), top: B:57:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0084 A[EDGE_INSN: B:61:0x0084->B:24:0x0084 BREAK  A[LOOP:1: B:12:0x0043->B:22:0x0079], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00c1 A[EDGE_INSN: B:66:0x00c1->B:38:0x00c1 BREAK  A[LOOP:3: B:27:0x0091->B:37:0x00be], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x0104 A[EDGE_INSN: B:71:0x0104->B:52:0x0104 BREAK  A[LOOP:5: B:41:0x00d1->B:51:0x0101], SYNTHETIC] */
        private static final void C(C0831j1 c0831j1, List list, List list2, List list3, p225q.P p10, p225q.P p11, p225q.P p12, p225q.P p13) {
            char c10;
            long j10;
            long j11;
            synchronized (c0831j1.f5862c) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Q q10 = (Q) list3.get(i10);
                        q10.x();
                        c0831j1.I0(q10);
                    }
                    list3.clear();
                    Object[] objArr = p10.f41724b;
                    long[] jArr = p10.f41723a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        j10 = 255;
                        while (true) {
                            long j12 = jArr[i11];
                            c10 = 7;
                            j11 = -9187201950435737472L;
                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((j12 & 255) < 128) {
                                        Q q11 = (Q) objArr[(i11 << 3) + i13];
                                        q11.x();
                                        c0831j1.I0(q11);
                                    }
                                    j12 >>= 8;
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
                        c10 = 7;
                        j10 = 255;
                        j11 = -9187201950435737472L;
                    }
                    p10.m();
                    Object[] objArr2 = p11.f41724b;
                    long[] jArr2 = p11.f41723a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j13 = jArr2[i14];
                            if ((((~j13) << c10) & j13 & j11) == j11) {
                                if (i14 != length2) {
                                    break;
                                    break;
                                }
                                i14++;
                            } else {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j13 & j10) < 128) {
                                        ((Q) objArr2[(i14 << 3) + i16]).y();
                                    }
                                    j13 >>= 8;
                                }
                                if (i15 != 8) {
                                    break;
                                } else if (i14 != length2) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    p11.m();
                    p12.m();
                    Object[] objArr3 = p13.f41724b;
                    long[] jArr3 = p13.f41723a;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i17 = 0;
                        while (true) {
                            long j14 = jArr3[i17];
                            if ((((~j14) << c10) & j14 & j11) == j11) {
                                if (i17 != length3) {
                                    break;
                                    break;
                                }
                                i17++;
                            } else {
                                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if ((j14 & j10) < 128) {
                                        Q q12 = (Q) objArr3[(i17 << 3) + i19];
                                        q12.x();
                                        c0831j1.I0(q12);
                                    }
                                    j14 >>= 8;
                                }
                                if (i18 != 8) {
                                    break;
                                } else if (i17 != length3) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                    }
                    p13.m();
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static final void D(List list, C0831j1 c0831j1) {
            list.clear();
            synchronized (c0831j1.f5862c) {
                try {
                    List list2 = c0831j1.f5870k;
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        list.add((C0865v0) list2.get(i10));
                    }
                    c0831j1.f5870k.clear();
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:111:0x01e9 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:112:0x01eb A[LOOP:4: B:99:0x01ba->B:112:0x01eb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:248:0x01ee A[EDGE_INSN: B:248:0x01ee->B:113:0x01ee BREAK  A[LOOP:4: B:99:0x01ba->B:112:0x01eb], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:253:0x0172 A[EDGE_INSN: B:253:0x0172->B:81:0x0172 BREAK  A[LOOP:6: B:66:0x0139->B:79:0x016d], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x016b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:79:0x016d A[LOOP:6: B:66:0x0139->B:79:0x016d, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r25v0, types: [q.P, q.b0] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20, types: [int] */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v22, types: [int] */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r4v15, types: [int] */
        /* JADX WARN: Type inference failed for: r4v22, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v24 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r8v4 */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        public static final Ma.D E(C0831j1 c0831j1, p225q.P p10, p225q.P p11, List list, List list2, p225q.P p12, List list3, p225q.P p13, Set set, long j10) {
            boolean z10;
            char c10;
            long j11;
            long j12;
            C0831j1 c0831j2 = c0831j1;
            List list4 = list;
            ?? r10 = list3;
            p13 = p13;
            if (c0831j2.o0()) {
                O.v vVar = O.v.f11819a;
                Object objA = vVar.a("Recomposer:animation");
                try {
                    c0831j2.f5861b.l(j10);
                    AbstractC1231l.f13229e.m();
                    Ma.D d10 = Ma.D.f10906a;
                    vVar.b(objA);
                } catch (Throwable th) {
                    O.v.f11819a.b(objA);
                    throw th;
                }
            }
            Object objA2 = O.v.f11819a.a("Recomposer:recompose");
            try {
                c0831j2.H0();
                synchronized (c0831j2.f5862c) {
                    try {
                        I.c cVar = c0831j2.f5868i;
                        Object[] objArr = cVar.f7230q;
                        int iO = cVar.o();
                        z10 = false;
                        for (int i10 = 0; i10 < iO; i10++) {
                            list4.add((Q) objArr[i10]);
                        }
                        c0831j2.f5868i.l();
                        Ma.D d11 = Ma.D.f10906a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                p10.m();
                p11.m();
                while (true) {
                    if (list4.isEmpty() && list2.isEmpty()) {
                        break;
                    }
                    List list5 = list4;
                    ?? r13 = r10;
                    try {
                        int size = list5.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            Q q10 = (Q) list5.get(i11);
                            Q qA0 = c0831j2.A0(q10, p10);
                            if (qA0 != null) {
                                r13.add(qA0);
                                Ma.D d12 = Ma.D.f10906a;
                            }
                            p11.h(q10);
                        }
                        list5.clear();
                        if (p10.e() || c0831j2.f5868i.o() != 0) {
                            synchronized (c0831j2.f5862c) {
                                try {
                                    List listV0 = c0831j2.v0();
                                    int size2 = listV0.size();
                                    for (int i12 = 0; i12 < size2; i12++) {
                                        Q q11 = (Q) listV0.get(i12);
                                        if (!p11.a(q11) && q11.o(set)) {
                                            list5.add(q11);
                                        }
                                    }
                                    I.c cVar2 = c0831j2.f5868i;
                                    int iO2 = cVar2.o();
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < iO2; i14++) {
                                        Q q12 = (Q) cVar2.f7230q[i14];
                                        if (!p11.a(q12) && !list5.contains(q12)) {
                                            list5.add(q12);
                                            i13++;
                                        } else if (i13 > 0) {
                                            Object[] objArr2 = cVar2.f7230q;
                                            objArr2[i14 - i13] = objArr2[i14];
                                        }
                                    }
                                    int i15 = iO2 - i13;
                                    AbstractC1193n.v(cVar2.f7230q, null, i15, iO2);
                                    cVar2.z(i15);
                                    Ma.D d13 = Ma.D.f10906a;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (list5.isEmpty()) {
                            try {
                                D(list2, c0831j2);
                                while (!list2.isEmpty()) {
                                    p12.v(c0831j2.z0(list2, p10));
                                    D(list2, c0831j2);
                                }
                                list4 = list5;
                                r10 = r13;
                                z10 = false;
                            } catch (Throwable th4) {
                                C0831j1.D0(c0831j2, th4, null, true, 2, null);
                                C(c0831j1, list5, list2, r13, p12, p13, p10, p11);
                                Ma.D d14 = Ma.D.f10906a;
                                O.v.f11819a.b(objA2);
                                return d14;
                            }
                        } else {
                            c0831j2 = c0831j1;
                            list4 = list;
                            r10 = list3;
                            z10 = false;
                        }
                    } catch (Throwable th5) {
                        try {
                            C0831j1.D0(c0831j1, th5, null, true, 2, null);
                            C(c0831j1, list, list2, list3, p12, p13, p10, p11);
                            Ma.D d15 = Ma.D.f10906a;
                            list.clear();
                            O.v.f11819a.b(objA2);
                            return d15;
                        } catch (Throwable th6) {
                            list.clear();
                            throw th6;
                        }
                    }
                    O.v.f11819a.b(objA2);
                    throw th;
                }
                AbstractC1231l abstractC1231lC = AbstractC1231l.f13229e.c();
                AbstractC1231l z11 = abstractC1231lC instanceof C1223d ? new Q.Z((C1223d) abstractC1231lC, null, null, true, false) : new Q.a0(abstractC1231lC, null, true, z10);
                try {
                    AbstractC1231l abstractC1231lL = z11.l();
                    try {
                        if (!r10.isEmpty()) {
                            c0831j2.f5860a = c0831j2.m0() + 1;
                            try {
                                int size3 = r10.size();
                                for (?? r11 = z10; r11 < size3; r11++) {
                                    p13.h((Q) r10.get(r11));
                                }
                                int size4 = r10.size();
                                for (?? r12 = z10; r12 < size4; r12++) {
                                    ((Q) r10.get(r12)).r();
                                }
                                r10.clear();
                            } catch (Throwable th7) {
                                try {
                                    C0831j1.D0(c0831j2, th7, null, false, 6, null);
                                    C(c0831j1, list4, list2, r10, p12, p13, p10, p11);
                                    Ma.D d16 = Ma.D.f10906a;
                                    list3.clear();
                                    z11.s(abstractC1231lL);
                                    z11.d();
                                    O.v.f11819a.b(objA2);
                                    return d16;
                                } catch (Throwable th8) {
                                    list3.clear();
                                    throw th8;
                                }
                            }
                        }
                        if (p12.e()) {
                            try {
                                p13.x(p12);
                                Object[] objArr3 = p12.f41724b;
                                long[] jArr = p12.f41723a;
                                c10 = 7;
                                int length = jArr.length - 2;
                                j11 = 128;
                                ?? r14 = z10;
                                if (length >= 0) {
                                    while (true) {
                                        long j13 = jArr[r14];
                                        j12 = 255;
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (r14 != length) {
                                                break;
                                                break;
                                            }
                                            r14++;
                                        } else {
                                            int i16 = 8 - ((~(r14 - length)) >>> 31);
                                            for (int i17 = 0; i17 < i16; i17++) {
                                                if ((j13 & 255) < 128) {
                                                    ((Q) objArr3[(r14 << 3) + i17]).f();
                                                }
                                                j13 >>= 8;
                                            }
                                            if (i16 != 8) {
                                                break;
                                            }
                                            if (r14 != length) {
                                                break;
                                            }
                                            r14++;
                                        }
                                    }
                                } else {
                                    j12 = 255;
                                }
                                p12.m();
                            } catch (Throwable th9) {
                                try {
                                    C0831j1.D0(c0831j1, th9, null, false, 6, null);
                                    C(c0831j1, list, list2, list3, p12, p13, p10, p11);
                                    Ma.D d17 = Ma.D.f10906a;
                                    p12.m();
                                    z11.s(abstractC1231lL);
                                    z11.d();
                                    O.v.f11819a.b(objA2);
                                    return d17;
                                } catch (Throwable th10) {
                                    p12.m();
                                    throw th10;
                                }
                            }
                        } else {
                            c10 = 7;
                            j11 = 128;
                            j12 = 255;
                        }
                        if (p13.e()) {
                            try {
                                Object[] objArr4 = p13.f41724b;
                                long[] jArr2 = p13.f41723a;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i18 = 0;
                                    while (true) {
                                        long j14 = jArr2[i18];
                                        if ((((~j14) << c10) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i18 != length2) {
                                                break;
                                                break;
                                            }
                                            i18++;
                                        } else {
                                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                            for (int i20 = 0; i20 < i19; i20++) {
                                                if ((j14 & j12) < j11) {
                                                    ((Q) objArr4[(i18 << 3) + i20]).y();
                                                }
                                                j14 >>= 8;
                                            }
                                            if (i19 != 8) {
                                                break;
                                            }
                                            if (i18 != length2) {
                                                break;
                                            }
                                            i18++;
                                        }
                                    }
                                }
                                p13.m();
                            } catch (Throwable th11) {
                                try {
                                    C0831j1.D0(c0831j1, th11, null, false, 6, null);
                                    C(c0831j1, list, list2, list3, p12, p13, p10, p11);
                                    Ma.D d18 = Ma.D.f10906a;
                                    p13.m();
                                    z11.s(abstractC1231lL);
                                    z11.d();
                                    O.v.f11819a.b(objA2);
                                    return d18;
                                } catch (Throwable th12) {
                                    p13.m();
                                    throw th12;
                                }
                            }
                        }
                        Ma.D d19 = Ma.D.f10906a;
                        z11.s(abstractC1231lL);
                        z11.d();
                        synchronized (c0831j1.f5862c) {
                            c0831j1.i0();
                        }
                        AbstractC1231l.f13229e.f();
                        p11.m();
                        p10.m();
                        c0831j1.f5876q = null;
                        O.v.f11819a.b(objA2);
                        return Ma.D.f10906a;
                    } catch (Throwable th13) {
                        z11.s(abstractC1231lL);
                        throw th13;
                    }
                } catch (Throwable th14) {
                    z11.d();
                    throw th14;
                }
            } catch (Throwable th15) {
                O.v.f11819a.b(objA2);
                throw th15;
            }
        }

        @Override // p012ab.o
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object r(p336xc.N n10, InterfaceC0853r0 interfaceC0853r0, Qa.e eVar) {
            g gVar = C0831j1.this.new g(eVar);
            gVar.f5912D = interfaceC0853r0;
            return gVar.t(Ma.D.f10906a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:17:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:20:0x00df  */
        /* JADX WARN: Code duplicated, block: B:23:0x0101  */
        /* JADX WARN: Code duplicated, block: B:25:0x010f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
            java.lang.StackOverflowError
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
            */
        @Override // Sa.a
        public final java.lang.Object t(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: G.C0831j1.g.t(java.lang.Object):java.lang.Object");
        }
    }

    public C0831j1(Qa.i iVar) {
        C0814e c0814e = new C0814e(new p012ab.a() { // from class: G.e1
            @Override // p012ab.a
            public final Object invoke() {
                return C0831j1.f0(this.f5815q);
            }
        });
        this.f5861b = c0814e;
        this.f5862c = new Object();
        this.f5865f = new ArrayList();
        this.f5867h = new p225q.P(0, 1, null);
        this.f5868i = new I.c(new Q[16], 0);
        this.f5869j = new ArrayList();
        this.f5870k = new ArrayList();
        this.f5871l = I.b.e(null, 1, null);
        this.f5872m = new B0();
        this.f5873n = p225q.a0.b();
        this.f5874o = I.b.e(null, 1, null);
        this.f5882w = Ac.I.a(d.Inactive);
        this.f5883x = new O.p();
        InterfaceC3178z interfaceC3178zA = AbstractC3179z0.a((InterfaceC3173w0) iVar.m(InterfaceC3173w0.f45394o));
        interfaceC3178zA.S(new Function1() { // from class: G.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C0831j1.k0(this.f5822q, (Throwable) obj);
            }
        });
        this.f5884y = interfaceC3178zA;
        this.f5885z = iVar.R0(c0814e).R0(interfaceC3178zA);
        this.f5859B = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Q A0(final Q q10, final p225q.P p10) {
        Set set;
        if (q10.s() || q10.h() || ((set = this.f5876q) != null && set.contains(q10))) {
            return null;
        }
        C1223d c1223dN = AbstractC1231l.f13229e.n(E0(q10), P0(q10, p10));
        try {
            AbstractC1231l abstractC1231lL = c1223dN.l();
            if (p10 != null) {
                try {
                    if (p10.e()) {
                        q10.q(new p012ab.a() { // from class: G.i1
                            @Override // p012ab.a
                            public final Object invoke() {
                                return C0831j1.B0(p10, q10);
                            }
                        });
                    }
                } catch (Throwable th) {
                    c1223dN.s(abstractC1231lL);
                    throw th;
                }
            }
            boolean zN = q10.n();
            c1223dN.s(abstractC1231lL);
            d0(c1223dN);
            if (zN) {
                return q10;
            }
            return null;
        } catch (Throwable th2) {
            d0(c1223dN);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[LOOP:0: B:5:0x000b->B:15:0x0040, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[EDGE_INSN: B:19:0x0043->B:16:0x0043 BREAK  A[LOOP:0: B:5:0x000b->B:15:0x0040], SYNTHETIC] */
    public static final Ma.D B0(p225q.P p10, Q q10) {
        Object[] objArr = p10.f41724b;
        long[] jArr = p10.f41723a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            q10.u(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return Ma.D.f10906a;
    }

    private final void C0(Throwable th, Q q10, boolean z10) throws Throwable {
        if (!((Boolean) f5857F.get()).booleanValue() || (th instanceof C0832k)) {
            synchronized (this.f5862c) {
                b bVar = this.f5880u;
                if (bVar != null) {
                    throw bVar.a();
                }
                this.f5880u = new b(false, th);
                Ma.D d10 = Ma.D.f10906a;
            }
            throw th;
        }
        synchronized (this.f5862c) {
            try {
                O.w.a("Error was captured in composition while live edit was enabled.", th);
                this.f5869j.clear();
                this.f5868i.l();
                this.f5867h = new p225q.P(0, 1, null);
                this.f5870k.clear();
                I.b.c(this.f5871l);
                this.f5873n.k();
                this.f5880u = new b(z10, th);
                if (q10 != null) {
                    I0(q10);
                }
                i0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static /* synthetic */ void D0(C0831j1 c0831j1, Throwable th, Q q10, boolean z10, int i10, Object obj) throws Throwable {
        if ((i10 & 2) != 0) {
            q10 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c0831j1.C0(th, q10, z10);
    }

    private final Function1 E0(final Q q10) {
        return new Function1() { // from class: G.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C0831j1.F0(q10, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D F0(Q q10, Object obj) {
        q10.b(obj);
        return Ma.D.f10906a;
    }

    private final Object G0(p012ab.o oVar, Qa.e eVar) {
        Object objF = AbstractC3145i.f(this.f5861b, new f(oVar, AbstractC0856s0.a(eVar.a()), null), eVar);
        return objF == Ra.b.e() ? objF : Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H0() {
        boolean zQ0;
        AbstractC1199u.l();
        synchronized (this.f5862c) {
            if (this.f5867h.d()) {
                return q0();
            }
            List listV0 = v0();
            Set setA = I.f.a(this.f5867h);
            this.f5867h = new p225q.P(0, 1, null);
            try {
                int size = listV0.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Q) listV0.get(i10)).p(setA);
                    if (((d) this.f5882w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f5862c) {
                    if (i0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zQ0 = q0();
                }
                return zQ0;
            } catch (Throwable th) {
                synchronized (this.f5862c) {
                    this.f5867h.i(setA);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(Q q10) {
        List arrayList = this.f5875p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f5875p = arrayList;
        }
        if (!arrayList.contains(q10)) {
            arrayList.add(q10);
        }
        L0(q10);
    }

    private final void J0(Q q10) {
        p225q.L l10 = this.f5858A;
        if (l10 != null) {
            Object[] objArr = l10.f41685a;
            int i10 = l10.f41686b;
            for (int i11 = 0; i11 < i10; i11++) {
                android.support.v4.media.session.b.a(objArr[i11]);
                if (q10 instanceof S.r) {
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(InterfaceC3173w0 interfaceC3173w0) {
        synchronized (this.f5862c) {
            Throwable th = this.f5864e;
            if (th != null) {
                throw th;
            }
            if (((d) this.f5882w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.f5863d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.f5863d = interfaceC3173w0;
            i0();
        }
    }

    private final void L0(Q q10) {
        if (this.f5865f.remove(q10)) {
            this.f5866g = null;
            O0(q10);
        }
    }

    private final void O0(Q q10) {
        p225q.L l10 = this.f5858A;
        if (l10 != null) {
            Object[] objArr = l10.f41685a;
            int i10 = l10.f41686b;
            for (int i11 = 0; i11 < i10; i11++) {
                android.support.v4.media.session.b.a(objArr[i11]);
                if (q10 instanceof S.r) {
                    throw null;
                }
            }
        }
    }

    private final Function1 P0(final Q q10, final p225q.P p10) {
        return new Function1() { // from class: G.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C0831j1.Q0(q10, p10, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D Q0(Q q10, p225q.P p10, Object obj) {
        q10.u(obj);
        if (p10 != null) {
            p10.h(obj);
        }
        return Ma.D.f10906a;
    }

    private final void c0(Q q10) {
        this.f5865f.add(q10);
        this.f5866g = null;
        J0(q10);
    }

    private final void d0(C1223d c1223d) {
        try {
            if (c1223d.C() instanceof AbstractC1233n.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c1223d.d();
        } catch (Throwable th) {
            c1223d.d();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e0(Qa.e eVar) {
        C3157o c3157o;
        if (r0()) {
            return Ma.D.f10906a;
        }
        C3157o c3157o2 = new C3157o(Ra.b.c(eVar), 1);
        c3157o2.D();
        synchronized (this.f5862c) {
            if (r0()) {
                c3157o = c3157o2;
            } else {
                this.f5877r = c3157o2;
                c3157o = null;
            }
        }
        if (c3157o != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            c3157o.H(Ma.q.b(Ma.D.f10906a));
        }
        Object objW = c3157o2.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D f0(C0831j1 c0831j1) {
        InterfaceC3153m interfaceC3153mI0;
        synchronized (c0831j1.f5862c) {
            interfaceC3153mI0 = c0831j1.i0();
            if (((d) c0831j1.f5882w.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw AbstractC3154m0.a("Recomposer shutdown; frame clock awaiter will never resume", c0831j1.f5864e);
            }
        }
        if (interfaceC3153mI0 != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153mI0.H(Ma.q.b(Ma.D.f10906a));
        }
        return Ma.D.f10906a;
    }

    private final void h0() {
        Iterator it = v0().iterator();
        while (it.hasNext()) {
            O0((Q) it.next());
        }
        this.f5865f.clear();
        this.f5866g = AbstractC1199u.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC3153m i0() {
        d dVar;
        if (((d) this.f5882w.getValue()).compareTo(d.ShuttingDown) <= 0) {
            h0();
            this.f5867h = new p225q.P(0, 1, null);
            this.f5868i.l();
            this.f5869j.clear();
            this.f5870k.clear();
            this.f5875p = null;
            InterfaceC3153m interfaceC3153m = this.f5877r;
            if (interfaceC3153m != null) {
                InterfaceC3153m.a.a(interfaceC3153m, null, 1, null);
            }
            this.f5877r = null;
            this.f5880u = null;
            return null;
        }
        if (this.f5880u != null) {
            dVar = d.Inactive;
        } else if (this.f5863d == null) {
            this.f5867h = new p225q.P(0, 1, null);
            this.f5868i.l();
            dVar = p0() ? d.InactivePendingWork : d.Inactive;
        } else {
            dVar = (this.f5868i.o() == 0 && !this.f5867h.e() && this.f5869j.isEmpty() && this.f5870k.isEmpty() && this.f5878s <= 0 && !p0() && !I.b.j(this.f5871l)) ? d.Idle : d.PendingWork;
        }
        this.f5882w.setValue(dVar);
        if (dVar != d.PendingWork) {
            return null;
        }
        InterfaceC3153m interfaceC3153m2 = this.f5877r;
        this.f5877r = null;
        return interfaceC3153m2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0() {
        int i10;
        p225q.U uB;
        synchronized (this.f5862c) {
            try {
                if (I.b.j(this.f5871l)) {
                    p225q.U uP = I.b.p(this.f5871l);
                    I.b.c(this.f5871l);
                    this.f5872m.b();
                    I.b.c(this.f5874o);
                    p225q.L l10 = new p225q.L(uP.d());
                    Object[] objArr = uP.f41685a;
                    int i11 = uP.f41686b;
                    for (int i12 = 0; i12 < i11; i12++) {
                        C0865v0 c0865v0 = (C0865v0) objArr[i12];
                        l10.k(Ma.v.a(c0865v0, this.f5873n.e(c0865v0)));
                    }
                    this.f5873n.k();
                    uB = l10;
                } else {
                    uB = p225q.V.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object[] objArr2 = uB.f41685a;
        int i13 = uB.f41686b;
        for (i10 = 0; i10 < i13; i10++) {
            Pair pair = (Pair) objArr2[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D k0(final C0831j1 c0831j1, final Throwable th) {
        InterfaceC3153m interfaceC3153m;
        InterfaceC3153m interfaceC3153m2;
        CancellationException cancellationExceptionA = AbstractC3154m0.a("Recomposer effect job completed", th);
        synchronized (c0831j1.f5862c) {
            try {
                InterfaceC3173w0 interfaceC3173w0 = c0831j1.f5863d;
                interfaceC3153m = null;
                if (interfaceC3173w0 != null) {
                    c0831j1.f5882w.setValue(d.ShuttingDown);
                    if (c0831j1.f5879t) {
                        interfaceC3153m2 = c0831j1.f5877r;
                        if (interfaceC3153m2 != null) {
                        }
                        c0831j1.f5877r = null;
                        interfaceC3173w0.S(new Function1() { // from class: G.h1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return C0831j1.l0(this.f5835q, th, (Throwable) obj);
                            }
                        });
                        interfaceC3153m = interfaceC3153m2;
                    } else {
                        interfaceC3173w0.j(cancellationExceptionA);
                    }
                    interfaceC3153m2 = null;
                    c0831j1.f5877r = null;
                    interfaceC3173w0.S(new Function1() { // from class: G.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj) {
                            return C0831j1.l0(this.f5835q, th, (Throwable) obj);
                        }
                    });
                    interfaceC3153m = interfaceC3153m2;
                } else {
                    c0831j1.f5864e = cancellationExceptionA;
                    c0831j1.f5882w.setValue(d.ShutDown);
                    Ma.D d10 = Ma.D.f10906a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC3153m != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153m.H(Ma.q.b(Ma.D.f10906a));
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D l0(C0831j1 c0831j1, Throwable th, Throwable th2) {
        synchronized (c0831j1.f5862c) {
            if (th == null) {
                th = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        AbstractC1151c.a(th, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            c0831j1.f5864e = th;
            c0831j1.f5882w.setValue(d.ShutDown);
        }
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0() {
        boolean zP0;
        synchronized (this.f5862c) {
            zP0 = p0();
        }
        return zP0;
    }

    private final boolean p0() {
        return !this.f5881v && this.f5861b.k();
    }

    private final boolean q0() {
        return this.f5868i.o() != 0 || p0() || I.b.j(this.f5871l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r0() {
        boolean z10;
        synchronized (this.f5862c) {
            z10 = this.f5867h.e() || this.f5868i.o() != 0 || p0();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s0() {
        boolean z10;
        synchronized (this.f5862c) {
            z10 = this.f5879t;
        }
        if (!z10) {
            return true;
        }
        Iterator it = this.f5884y.e().iterator();
        while (it.hasNext()) {
            if (((InterfaceC3173w0) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List u0() {
        List listV0;
        synchronized (this.f5862c) {
            listV0 = v0();
        }
        return listV0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List v0() {
        List list = this.f5866g;
        if (list != null) {
            return list;
        }
        List list2 = this.f5865f;
        List listL = list2.isEmpty() ? AbstractC1199u.l() : new ArrayList(list2);
        this.f5866g = listL;
        return listL;
    }

    private final void x0(Q q10) {
        synchronized (this.f5862c) {
            List list = this.f5870k;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (p026bb.n.c(((C0865v0) list.get(i10)).b(), q10)) {
                    Ma.D d10 = Ma.D.f10906a;
                    ArrayList arrayList = new ArrayList();
                    y0(arrayList, this, q10);
                    while (!arrayList.isEmpty()) {
                        z0(arrayList, null);
                        y0(arrayList, this, q10);
                    }
                    return;
                }
            }
        }
    }

    private static final void y0(List list, C0831j1 c0831j1, Q q10) {
        list.clear();
        synchronized (c0831j1.f5862c) {
            try {
                Iterator it = c0831j1.f5870k.iterator();
                while (it.hasNext()) {
                    C0865v0 c0865v0 = (C0865v0) it.next();
                    if (p026bb.n.c(c0865v0.b(), q10)) {
                        list.add(c0865v0);
                        it.remove();
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List z0(List list, p225q.P p10) {
        ArrayList<Pair> arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            Q qB = ((C0865v0) obj).b();
            Object arrayList2 = map.get(qB);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(qB, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            Q q10 = (Q) entry.getKey();
            List list2 = (List) entry.getValue();
            if (q10.s()) {
                AbstractC0867w.t("Check failed");
            }
            C1223d c1223dN = AbstractC1231l.f13229e.n(E0(q10), P0(q10, p10));
            try {
                AbstractC1231l abstractC1231lL = c1223dN.l();
                try {
                    synchronized (this.f5862c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                C0865v0 c0865v0 = (C0865v0) list2.get(i11);
                                p225q.O o10 = this.f5871l;
                                c0865v0.c();
                                Object objL = I.b.l(o10, null);
                                C0865v0 c0865v1 = (C0865v0) objL;
                                if (c0865v1 != null) {
                                    this.f5872m.e(c0865v1);
                                }
                                arrayList.add(Ma.v.a(c0865v0, objL));
                            }
                            if (C0835l.f5929b) {
                                int size3 = arrayList.size();
                                for (int i12 = 0; i12 < size3; i12++) {
                                    Pair pair = (Pair) arrayList.get(i12);
                                    if (pair.d() == null) {
                                        B0 b10 = this.f5872m;
                                        ((C0865v0) pair.c()).c();
                                        if (b10.c(null)) {
                                            ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(arrayList, 10));
                                            for (Pair pair2 : arrayList) {
                                                if (pair2.d() == null) {
                                                    B0 b11 = this.f5872m;
                                                    ((C0865v0) pair2.c()).c();
                                                    b11.d(null);
                                                }
                                                arrayList3.add(pair2);
                                            }
                                            arrayList = arrayList3;
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size4 = arrayList.size();
                    for (int i13 = 0; i13 < size4; i13++) {
                        if (((Pair) arrayList.get(i13)).d() != null) {
                            int size5 = arrayList.size();
                            for (int i14 = 0; i14 < size5; i14++) {
                                if (((Pair) arrayList.get(i14)).d() == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i15 = 0; i15 < size6; i15++) {
                                        Pair pair3 = (Pair) arrayList.get(i15);
                                        C0865v0 c0865v2 = pair3.d() == null ? (C0865v0) pair3.c() : null;
                                        if (c0865v2 != null) {
                                            arrayList4.add(c0865v2);
                                        }
                                    }
                                    synchronized (this.f5862c) {
                                        AbstractC1199u.B(this.f5870k, arrayList4);
                                        Ma.D d10 = Ma.D.f10906a;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i16 = 0; i16 < size7; i16++) {
                                        Object obj2 = arrayList.get(i16);
                                        if (((Pair) obj2).d() != null) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    q10.l(arrayList);
                    Ma.D d11 = Ma.D.f10906a;
                    c1223dN.s(abstractC1231lL);
                    d0(c1223dN);
                } catch (Throwable th2) {
                    c1223dN.s(abstractC1231lL);
                    throw th2;
                }
            } catch (Throwable th3) {
                d0(c1223dN);
                throw th3;
            }
        }
        return AbstractC1199u.U0(map.keySet());
    }

    public final void M0() {
        InterfaceC3153m interfaceC3153mI0;
        synchronized (this.f5862c) {
            if (this.f5881v) {
                this.f5881v = false;
                interfaceC3153mI0 = i0();
            } else {
                interfaceC3153mI0 = null;
            }
        }
        if (interfaceC3153mI0 != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153mI0.H(Ma.q.b(Ma.D.f10906a));
        }
    }

    public final Object N0(Qa.e eVar) {
        Object objG0 = G0(new g(null), eVar);
        return objG0 == Ra.b.e() ? objG0 : Ma.D.f10906a;
    }

    @Override // G.AbstractC0873y
    public void a(Q q10, Function2 function2) throws Throwable {
        Throwable th;
        boolean z10;
        boolean zS = q10.s();
        synchronized (this.f5862c) {
            try {
                if (((d) this.f5882w.getValue()).compareTo(d.ShuttingDown) > 0) {
                    try {
                        boolean zContains = v0().contains(q10);
                        z10 = !zContains;
                        if (!zContains) {
                            c0(q10);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    z10 = true;
                }
                try {
                    AbstractC1231l.a aVar = AbstractC1231l.f13229e;
                    C1223d c1223dN = aVar.n(E0(q10), P0(q10, null));
                    AbstractC1231l abstractC1231lL = c1223dN.l();
                    try {
                        q10.d(function2);
                        Ma.D d10 = Ma.D.f10906a;
                        c1223dN.s(abstractC1231lL);
                        d0(c1223dN);
                        if (!zS) {
                            aVar.f();
                        }
                        try {
                            x0(q10);
                            try {
                                q10.r();
                                q10.f();
                                if (zS) {
                                    return;
                                }
                                aVar.f();
                            } catch (Throwable th3) {
                                D0(this, th3, null, false, 6, null);
                            }
                        } catch (Throwable th4) {
                            C0(th4, q10, true);
                        }
                    } catch (Throwable th5) {
                        try {
                            c1223dN.s(abstractC1231lL);
                            throw th5;
                        } catch (Throwable th6) {
                            th = th6;
                            try {
                                d0(c1223dN);
                                throw th;
                            } catch (Throwable th7) {
                                th = th7;
                                C0(th, q10, true);
                                if (z10) {
                                    synchronized (this.f5862c) {
                                        L0(q10);
                                        Ma.D d11 = Ma.D.f10906a;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    this = this;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        }
    }

    @Override // G.AbstractC0873y
    public p225q.b0 b(Q q10, InterfaceC0872x1 interfaceC0872x1, Function2 function2) {
        try {
            InterfaceC0872x1 interfaceC0872x1C = q10.c(interfaceC0872x1);
            try {
                a(q10, function2);
                p225q.b0 b0VarA = (p225q.P) this.f5883x.a();
                if (b0VarA == null) {
                    b0VarA = p225q.c0.a();
                }
                q10.c(interfaceC0872x1C);
                this.f5883x.b(null);
                return b0VarA;
            } catch (Throwable th) {
                q10.c(interfaceC0872x1C);
                throw th;
            }
        } catch (Throwable th2) {
            this.f5883x.b(null);
            throw th2;
        }
    }

    @Override // G.AbstractC0873y
    public boolean d() {
        return ((Boolean) f5857F.get()).booleanValue();
    }

    @Override // G.AbstractC0873y
    public boolean e() {
        return false;
    }

    @Override // G.AbstractC0873y
    public boolean f() {
        return AbstractC0867w.B();
    }

    @Override // G.AbstractC0873y
    public long g() {
        return 1000;
    }

    public final void g0() {
        synchronized (this.f5862c) {
            try {
                if (((d) this.f5882w.getValue()).compareTo(d.Idle) >= 0) {
                    this.f5882w.setValue(d.ShuttingDown);
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC3173w0.a.a(this.f5884y, null, 1, null);
    }

    @Override // G.AbstractC0873y
    public InterfaceC0870x h() {
        return null;
    }

    @Override // G.AbstractC0873y
    public Qa.i j() {
        return this.f5885z;
    }

    @Override // G.AbstractC0873y
    public void l(C0865v0 c0865v0) {
        InterfaceC3153m interfaceC3153mI0;
        synchronized (this.f5862c) {
            this.f5870k.add(c0865v0);
            interfaceC3153mI0 = i0();
        }
        if (interfaceC3153mI0 != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153mI0.H(Ma.q.b(Ma.D.f10906a));
        }
    }

    @Override // G.AbstractC0873y
    public void m(Q q10) {
        InterfaceC3153m interfaceC3153mI0;
        synchronized (this.f5862c) {
            if (this.f5868i.m(q10)) {
                interfaceC3153mI0 = null;
            } else {
                this.f5868i.b(q10);
                interfaceC3153mI0 = i0();
            }
        }
        if (interfaceC3153mI0 != null) {
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153mI0.H(Ma.q.b(Ma.D.f10906a));
        }
    }

    public final long m0() {
        return this.f5860a;
    }

    @Override // G.AbstractC0873y
    public AbstractC0862u0 n(C0865v0 c0865v0) {
        AbstractC0862u0 abstractC0862u0;
        synchronized (this.f5862c) {
            abstractC0862u0 = (AbstractC0862u0) this.f5873n.u(c0865v0);
        }
        return abstractC0862u0;
    }

    public final Ac.G n0() {
        return this.f5882w;
    }

    @Override // G.AbstractC0873y
    public p225q.b0 o(Q q10, InterfaceC0872x1 interfaceC0872x1, p225q.b0 b0Var) {
        try {
            H0();
            q10.p(I.f.a(b0Var));
            InterfaceC0872x1 interfaceC0872x1C = q10.c(interfaceC0872x1);
            try {
                Q qA0 = A0(q10, null);
                if (qA0 != null) {
                    x0(q10);
                    qA0.r();
                    qA0.f();
                }
                p225q.b0 b0VarA = (p225q.P) this.f5883x.a();
                if (b0VarA == null) {
                    b0VarA = p225q.c0.a();
                }
                q10.c(interfaceC0872x1C);
                this.f5883x.b(null);
                return b0VarA;
            } catch (Throwable th) {
                q10.c(interfaceC0872x1C);
                throw th;
            }
        } catch (Throwable th2) {
            this.f5883x.b(null);
            throw th2;
        }
    }

    @Override // G.AbstractC0873y
    public void r(C0804a1 c0804a1) {
        p225q.P pB = (p225q.P) this.f5883x.a();
        if (pB == null) {
            pB = p225q.c0.b();
            this.f5883x.b(pB);
        }
        pB.h(c0804a1);
    }

    @Override // G.AbstractC0873y
    public void s(Q q10) {
        synchronized (this.f5862c) {
            try {
                Set linkedHashSet = this.f5876q;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f5876q = linkedHashSet;
                }
                linkedHashSet.add(q10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object t0(Qa.e eVar) {
        Object objJ = AbstractC0653e.j(n0(), new e(null), eVar);
        return objJ == Ra.b.e() ? objJ : Ma.D.f10906a;
    }

    @Override // G.AbstractC0873y
    public void v(Q q10) {
        synchronized (this.f5862c) {
            L0(q10);
            this.f5868i.r(q10);
            this.f5869j.remove(q10);
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public final void w0() {
        synchronized (this.f5862c) {
            this.f5881v = true;
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    @Override // G.AbstractC0873y
    public void p(Set set) {
    }
}
