package p253s;

import G.InterfaceC0877z0;
import G.W1;
import G.c2;
import Ma.D;
import Ma.r;
import Qa.e;
import Ra.b;
import Sa.m;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.z;
import p111hb.g;

/* JADX INFO: renamed from: s.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2953b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f42653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f42654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2962k f42656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0877z0 f42657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0877z0 f42658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final H f42659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L f42660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC2968q f42661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC2968q f42662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AbstractC2968q f42663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AbstractC2968q f42664l;

    /* JADX INFO: renamed from: s.b$a */
    static final class a extends m implements Function1 {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        final /* synthetic */ long f42665A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        final /* synthetic */ Function1 f42666B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f42667u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f42668v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f42669w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Object f42671y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ InterfaceC2955d f42672z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, InterfaceC2955d interfaceC2955d, long j10, Function1 function1, e eVar) {
            super(1, eVar);
            this.f42671y = obj;
            this.f42672z = interfaceC2955d;
            this.f42665A = j10;
            this.f42666B = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D D(C2953b c2953b, C2962k c2962k, Function1 function1, z zVar, C2959h c2959h) {
            S.p(c2959h, c2953b.j());
            Object objH = c2953b.h(c2959h.e());
            if (!n.c(objH, c2959h.e())) {
                c2953b.j().v(objH);
                c2962k.v(objH);
                if (function1 != null) {
                    function1.c(c2953b);
                }
                c2959h.a();
                zVar.f27359q = true;
            } else if (function1 != null) {
                function1.c(c2953b);
            }
            return D.f10906a;
        }

        public final e A(e eVar) {
            return C2953b.this.new a(this.f42671y, this.f42672z, this.f42665A, this.f42666B, eVar);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object c(e eVar) {
            return ((a) A(eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            C2962k c2962k;
            z zVar;
            Object objE = b.e();
            int i10 = this.f42669w;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    C2953b.this.j().w((AbstractC2968q) C2953b.this.l().a().c(this.f42671y));
                    C2953b.this.r(this.f42672z.g());
                    C2953b.this.q(true);
                    final C2962k c2962kB = AbstractC2963l.b(C2953b.this.j(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    final z zVar2 = new z();
                    InterfaceC2955d interfaceC2955d = this.f42672z;
                    long j10 = this.f42665A;
                    final C2953b c2953b = C2953b.this;
                    final Function1 function1 = this.f42666B;
                    Function1 function2 = new Function1() { // from class: s.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object c(Object obj2) {
                            return C2953b.a.D(c2953b, c2962kB, function1, zVar2, (C2959h) obj2);
                        }
                    };
                    this.f42667u = c2962kB;
                    this.f42668v = zVar2;
                    this.f42669w = 1;
                    if (S.f(c2962kB, interfaceC2955d, j10, function2, this) == objE) {
                        return objE;
                    }
                    c2962k = c2962kB;
                    zVar = zVar2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zVar = (z) this.f42668v;
                    c2962k = (C2962k) this.f42667u;
                    r.b(obj);
                }
                EnumC2956e enumC2956e = zVar.f27359q ? EnumC2956e.BoundReached : EnumC2956e.Finished;
                C2953b.this.i();
                return new C2958g(c2962k, enumC2956e);
            } catch (CancellationException e10) {
                C2953b.this.i();
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    static final class C0568b extends m implements Function1 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42673u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Object f42675w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0568b(Object obj, e eVar) {
            super(1, eVar);
            this.f42675w = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object c(e eVar) {
            return ((C0568b) z(eVar)).t(D.f10906a);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            b.e();
            if (this.f42673u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            C2953b.this.i();
            Object objH = C2953b.this.h(this.f42675w);
            C2953b.this.j().v(objH);
            C2953b.this.r(objH);
            return D.f10906a;
        }

        public final e z(e eVar) {
            return C2953b.this.new C0568b(this.f42675w, eVar);
        }
    }

    public C2953b(Object obj, V v10, Object obj2, String str) {
        this.f42653a = v10;
        this.f42654b = obj2;
        this.f42655c = str;
        this.f42656d = new C2962k(v10, obj, null, 0L, 0L, false, 60, null);
        this.f42657e = W1.d(Boolean.FALSE, null, 2, null);
        this.f42658f = W1.d(obj, null, 2, null);
        this.f42659g = new H();
        this.f42660h = new L(0.0f, 0.0f, obj2, 3, null);
        AbstractC2968q abstractC2968qO = o();
        AbstractC2968q abstractC2968q = abstractC2968qO instanceof C2964m ? AbstractC2954c.f42680e : abstractC2968qO instanceof C2965n ? AbstractC2954c.f42681f : abstractC2968qO instanceof C2966o ? AbstractC2954c.f42682g : AbstractC2954c.f42683h;
        n.e(abstractC2968q, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f42661i = abstractC2968q;
        AbstractC2968q abstractC2968qO2 = o();
        AbstractC2968q abstractC2968q2 = abstractC2968qO2 instanceof C2964m ? AbstractC2954c.f42676a : abstractC2968qO2 instanceof C2965n ? AbstractC2954c.f42677b : abstractC2968qO2 instanceof C2966o ? AbstractC2954c.f42678c : AbstractC2954c.f42679d;
        n.e(abstractC2968q2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f42662j = abstractC2968q2;
        this.f42663k = abstractC2968q;
        this.f42664l = abstractC2968q2;
    }

    public static /* synthetic */ Object f(C2953b c2953b, Object obj, InterfaceC2960i interfaceC2960i, Object obj2, Function1 function1, e eVar, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            interfaceC2960i = c2953b.f42660h;
        }
        InterfaceC2960i interfaceC2960i2 = interfaceC2960i;
        if ((i10 & 4) != 0) {
            obj2 = c2953b.n();
        }
        Object obj4 = obj2;
        if ((i10 & 8) != 0) {
            function1 = null;
        }
        return c2953b.e(obj, interfaceC2960i2, obj4, function1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(Object obj) {
        if (n.c(this.f42663k, this.f42661i) && n.c(this.f42664l, this.f42662j)) {
            return obj;
        }
        AbstractC2968q abstractC2968q = (AbstractC2968q) this.f42653a.a().c(obj);
        int iB = abstractC2968q.b();
        boolean z10 = false;
        for (int i10 = 0; i10 < iB; i10++) {
            if (abstractC2968q.a(i10) < this.f42663k.a(i10) || abstractC2968q.a(i10) > this.f42664l.a(i10)) {
                abstractC2968q.e(i10, g.l(abstractC2968q.a(i10), this.f42663k.a(i10), this.f42664l.a(i10)));
                z10 = true;
            }
        }
        return z10 ? this.f42653a.b().c(abstractC2968q) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        C2962k c2962k = this.f42656d;
        c2962k.q().d();
        c2962k.t(Long.MIN_VALUE);
        q(false);
    }

    private final Object p(InterfaceC2955d interfaceC2955d, Object obj, Function1 function1, e eVar) {
        return H.e(this.f42659g, null, new a(obj, interfaceC2955d, this.f42656d.n(), function1, null), eVar, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(boolean z10) {
        this.f42657e.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(Object obj) {
        this.f42658f.setValue(obj);
    }

    public final Object e(Object obj, InterfaceC2960i interfaceC2960i, Object obj2, Function1 function1, e eVar) {
        return p(AbstractC2957f.a(interfaceC2960i, this.f42653a, m(), obj, obj2), obj2, function1, eVar);
    }

    public final c2 g() {
        return this.f42656d;
    }

    public final C2962k j() {
        return this.f42656d;
    }

    public final Object k() {
        return this.f42658f.getValue();
    }

    public final V l() {
        return this.f42653a;
    }

    public final Object m() {
        return this.f42656d.getValue();
    }

    public final Object n() {
        return this.f42653a.b().c(o());
    }

    public final AbstractC2968q o() {
        return this.f42656d.q();
    }

    public final Object s(Object obj, e eVar) {
        Object objE = H.e(this.f42659g, null, new C0568b(obj, null), eVar, 1, null);
        return objE == b.e() ? objE : D.f10906a;
    }

    public /* synthetic */ C2953b(Object obj, V v10, Object obj2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, v10, (i10 & 4) != 0 ? null : obj2, (i10 & 8) != 0 ? "Animatable" : str);
    }

    public /* synthetic */ C2953b(Object obj, V v10, Object obj2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, v10, (i10 & 4) != 0 ? null : obj2);
    }

    public /* synthetic */ C2953b(Object obj, V v10, Object obj2) {
        this(obj, v10, obj2, "Animatable");
    }
}
