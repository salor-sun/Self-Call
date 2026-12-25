package E;

import Ac.AbstractC0653e;
import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import G.InterfaceC0877z0;
import G.Q1;
import G.W1;
import G.c2;
import Na.AbstractC1199u;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p253s.AbstractC2954c;
import p253s.C2953b;
import p253s.InterfaceC2960i;

/* JADX INFO: loaded from: classes.dex */
public class Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f4112q = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2960i f4113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f4114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0877z0 f4115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0877z0 f4116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0877z0 f4117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0877z0 f4118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0877z0 f4119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0877z0 f4120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0877z0 f4121i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final InterfaceC0651c f4122j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f4123k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f4124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC0877z0 f4125m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC0877z0 f4126n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final InterfaceC0877z0 f4127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p295v.p f4128p;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4129u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4130v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f4132x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f4133y;

        static final class a extends p026bb.p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ p295v.k f4134r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ p026bb.A f4135s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p295v.k kVar, p026bb.A a10) {
                super(1);
                this.f4134r = kVar;
                this.f4135s = a10;
            }

            public final void a(C2953b c2953b) {
                p026bb.n.g(c2953b, "$this$animateTo");
                this.f4134r.a(((Number) c2953b.m()).floatValue() - this.f4135s.f27314q);
                this.f4135s.f27314q = ((Number) c2953b.m()).floatValue();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((C2953b) obj);
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
            super(2, eVar);
            this.f4132x = f10;
            this.f4133y = interfaceC2960i;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = Y.this.new b(this.f4132x, this.f4133y, eVar);
            bVar.f4130v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4129u;
            try {
                if (i10 == 0) {
                    Ma.r.b(obj);
                    p295v.k kVar = (p295v.k) this.f4130v;
                    p026bb.A a10 = new p026bb.A();
                    a10.f27314q = ((Number) Y.this.f4119g.getValue()).floatValue();
                    Y.this.f4120h.setValue(Sa.b.b(this.f4132x));
                    Y.this.A(true);
                    C2953b c2953bB = AbstractC2954c.b(a10.f27314q, 0.0f, 2, null);
                    Float fB = Sa.b.b(this.f4132x);
                    InterfaceC2960i interfaceC2960i = this.f4133y;
                    a aVar = new a(kVar, a10);
                    this.f4129u = 1;
                    if (C2953b.f(c2953bB, fB, interfaceC2960i, null, aVar, this, 4, null) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                Y.this.f4120h.setValue(null);
                Y.this.A(false);
                return Ma.D.f10906a;
            } catch (Throwable th) {
                Y.this.f4120h.setValue(null);
                Y.this.A(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p295v.k kVar, Qa.e eVar) {
            return ((b) m(kVar, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final class c implements InterfaceC0652d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f4136q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Y f4137r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ InterfaceC2960i f4138s;

        public static final class a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f4139t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4140u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f4142w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f4143x;

            public a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f4139t = obj;
                this.f4140u |= Integer.MIN_VALUE;
                return c.this.d(null, this);
            }
        }

        public c(Object obj, Y y10, InterfaceC2960i interfaceC2960i) {
            this.f4136q = obj;
            this.f4137r = y10;
            this.f4138s = interfaceC2960i;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0085  */
        /* JADX WARN: Code duplicated, block: B:30:0x009e  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:49:0x0118  */
        /* JADX WARN: Code duplicated, block: B:50:0x011a  */
        /* JADX WARN: Code duplicated, block: B:56:0x013d  */
        /* JADX WARN: Code duplicated, block: B:62:0x00ab A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x007f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x0125 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x00f9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Ac.InterfaceC0652d
        public Object d(Object obj, Qa.e eVar) throws Throwable {
            a aVar;
            Map map;
            c cVar;
            float fFloatValue;
            LinkedHashMap linkedHashMap;
            Object objK0;
            boolean z10;
            float fFloatValue2;
            LinkedHashMap linkedHashMap2;
            Object objK1;
            boolean z11;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f4140u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f4140u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object obj2 = aVar.f4139t;
            Object objE = Ra.b.e();
            int i11 = aVar.f4140u;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) aVar.f4143x;
                cVar = (c) aVar.f4142w;
                try {
                    Ma.r.b(obj2);
                    fFloatValue2 = ((Number) cVar.f4137r.f4119g.getValue()).floatValue();
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (Math.abs(((Number) entry.getKey()).floatValue() - fFloatValue2) < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (Sa.b.a(z11).booleanValue()) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    objK1 = AbstractC1199u.k0(linkedHashMap2.values());
                    if (objK1 == null) {
                        objK1 = cVar.f4137r.o();
                    }
                    cVar.f4137r.B(objK1);
                    return Ma.D.f10906a;
                } catch (Throwable th) {
                    th = th;
                    fFloatValue = ((Number) cVar.f4137r.f4119g.getValue()).floatValue();
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (Math.abs(((Number) entry2.getKey()).floatValue() - fFloatValue) < 0.5f) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (Sa.b.a(z10).booleanValue()) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    objK0 = AbstractC1199u.k0(linkedHashMap.values());
                    if (objK0 == null) {
                        objK0 = cVar.f4137r.o();
                    }
                    cVar.f4137r.B(objK0);
                    throw th;
                }
            }
            Ma.r.b(obj2);
            map = (Map) obj;
            try {
                Float fE = X.e(map, this.f4136q);
                if (fE == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                Y y10 = this.f4137r;
                float fFloatValue3 = fE.floatValue();
                InterfaceC2960i interfaceC2960i = this.f4138s;
                aVar.f4142w = this;
                aVar.f4143x = map;
                aVar.f4140u = 1;
                if (y10.h(fFloatValue3, interfaceC2960i, aVar) == objE) {
                    return objE;
                }
                cVar = this;
                fFloatValue2 = ((Number) cVar.f4137r.f4119g.getValue()).floatValue();
                linkedHashMap2 = new LinkedHashMap();
                while (r9.hasNext()) {
                    if (Math.abs(((Number) entry.getKey()).floatValue() - fFloatValue2) < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (Sa.b.a(z11).booleanValue()) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                objK1 = AbstractC1199u.k0(linkedHashMap2.values());
                if (objK1 == null) {
                    objK1 = cVar.f4137r.o();
                }
                cVar.f4137r.B(objK1);
                return Ma.D.f10906a;
            } catch (Throwable th2) {
                th = th2;
                cVar = this;
                fFloatValue = ((Number) cVar.f4137r.f4119g.getValue()).floatValue();
                linkedHashMap = new LinkedHashMap();
                while (r9.hasNext()) {
                    if (Math.abs(((Number) entry2.getKey()).floatValue() - fFloatValue) < 0.5f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (Sa.b.a(z10).booleanValue()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                objK0 = AbstractC1199u.k0(linkedHashMap.values());
                if (objK0 == null) {
                    objK0 = cVar.f4137r.o();
                }
                cVar.f4137r.B(objK0);
                throw th;
            }
        }
    }

    static final class d extends p026bb.p implements Function1 {
        d() {
            super(1);
        }

        public final void a(float f10) {
            float fFloatValue = ((Number) Y.this.f4119g.getValue()).floatValue() + f10;
            float fL = p111hb.g.l(fFloatValue, Y.this.r(), Y.this.q());
            float f11 = fFloatValue - fL;
            H hT = Y.this.t();
            Y.this.f4117e.setValue(Float.valueOf(fL + (hT == null ? 0.0f : hT.a(f11))));
            Y.this.f4118f.setValue(Float.valueOf(f11));
            Y.this.f4119g.setValue(Float.valueOf(fFloatValue));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a(((Number) obj).floatValue());
            return Ma.D.f10906a;
        }
    }

    static final class e extends p026bb.p implements p012ab.a {
        e() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            return Y.this.l();
        }
    }

    public static final class f implements InterfaceC0652d {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f4147r;

        public f(float f10) {
            this.f4147r = f10;
        }

        @Override // Ac.InterfaceC0652d
        public Object d(Object obj, Qa.e eVar) {
            Map map = (Map) obj;
            Float fE = X.e(map, Y.this.o());
            p026bb.n.d(fE);
            float fFloatValue = fE.floatValue();
            Object obj2 = map.get(Sa.b.b(X.c(((Number) Y.this.s().getValue()).floatValue(), fFloatValue, map.keySet(), Y.this.u(), this.f4147r, Y.this.v())));
            if (obj2 == null || !((Boolean) Y.this.n().c(obj2)).booleanValue()) {
                Y y10 = Y.this;
                Object objH = y10.h(fFloatValue, y10.m(), eVar);
                if (objH == Ra.b.e()) {
                    return objH;
                }
            } else {
                Object objJ = Y.j(Y.this, obj2, null, eVar, 2, null);
                if (objJ == Ra.b.e()) {
                    return objJ;
                }
            }
            return Ma.D.f10906a;
        }
    }

    static final class g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f4148t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f4149u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        float f4150v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f4151w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f4153y;

        g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f4151w = obj;
            this.f4153y |= Integer.MIN_VALUE;
            return Y.this.y(null, null, this);
        }
    }

    static final class h extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4154u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f4155v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f4156w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Y f4157x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f10, Y y10, Qa.e eVar) {
            super(2, eVar);
            this.f4156w = f10;
            this.f4157x = y10;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            h hVar = new h(this.f4156w, this.f4157x, eVar);
            hVar.f4155v = obj;
            return hVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f4154u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            ((p295v.k) this.f4155v).a(this.f4156w - ((Number) this.f4157x.f4119g.getValue()).floatValue());
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p295v.k kVar, Qa.e eVar) {
            return ((h) m(kVar, eVar)).t(Ma.D.f10906a);
        }
    }

    public static final class i implements InterfaceC0651c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC0651c f4158q;

        public static final class a implements InterfaceC0652d {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ InterfaceC0652d f4159q;

            /* JADX INFO: renamed from: E.Y$i$a$a, reason: collision with other inner class name */
            public static final class C0045a extends Sa.d {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                /* synthetic */ Object f4160t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f4161u;

                public C0045a(Qa.e eVar) {
                    super(eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    this.f4160t = obj;
                    this.f4161u |= Integer.MIN_VALUE;
                    return a.this.d(null, this);
                }
            }

            public a(InterfaceC0652d interfaceC0652d) {
                this.f4159q = interfaceC0652d;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Ac.InterfaceC0652d
            public Object d(Object obj, Qa.e eVar) {
                C0045a c0045a;
                if (eVar instanceof C0045a) {
                    c0045a = (C0045a) eVar;
                    int i10 = c0045a.f4161u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0045a.f4161u = i10 - Integer.MIN_VALUE;
                    } else {
                        c0045a = new C0045a(eVar);
                    }
                } else {
                    c0045a = new C0045a(eVar);
                }
                Object obj2 = c0045a.f4160t;
                Object objE = Ra.b.e();
                int i11 = c0045a.f4161u;
                if (i11 == 0) {
                    Ma.r.b(obj2);
                    InterfaceC0652d interfaceC0652d = this.f4159q;
                    if (Sa.b.a(!((Map) obj).isEmpty()).booleanValue()) {
                        c0045a.f4161u = 1;
                        if (interfaceC0652d.d(obj, c0045a) == objE) {
                            return objE;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj2);
                }
                return Ma.D.f10906a;
            }
        }

        public i(InterfaceC0651c interfaceC0651c) {
            this.f4158q = interfaceC0651c;
        }

        @Override // Ac.InterfaceC0651c
        public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
            Object objA = this.f4158q.a(new a(interfaceC0652d), eVar);
            return objA == Ra.b.e() ? objA : Ma.D.f10906a;
        }
    }

    static final class j extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final j f4163r = new j();

        j() {
            super(2);
        }

        public final float a(float f10, float f11) {
            return 0.0f;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return Float.valueOf(a(((Number) obj).floatValue(), ((Number) obj2).floatValue()));
        }
    }

    public Y(Object obj, InterfaceC2960i interfaceC2960i, Function1 function1) {
        p026bb.n.g(interfaceC2960i, "animationSpec");
        p026bb.n.g(function1, "confirmStateChange");
        this.f4113a = interfaceC2960i;
        this.f4114b = function1;
        this.f4115c = W1.d(obj, null, 2, null);
        this.f4116d = W1.d(Boolean.FALSE, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.f4117e = W1.d(fValueOf, null, 2, null);
        this.f4118f = W1.d(fValueOf, null, 2, null);
        this.f4119g = W1.d(fValueOf, null, 2, null);
        this.f4120h = W1.d(null, null, 2, null);
        this.f4121i = W1.d(Na.O.i(), null, 2, null);
        this.f4122j = AbstractC0653e.r(new i(Q1.j(new e())), 1);
        this.f4123k = Float.NEGATIVE_INFINITY;
        this.f4124l = Float.POSITIVE_INFINITY;
        this.f4125m = W1.d(j.f4163r, null, 2, null);
        this.f4126n = W1.d(fValueOf, null, 2, null);
        this.f4127o = W1.d(null, null, 2, null);
        this.f4128p = p295v.m.a(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(boolean z10) {
        this.f4116d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(Object obj) {
        this.f4115c.setValue(obj);
    }

    private final Object H(float f10, Qa.e eVar) {
        Object objA = p295v.p.a(p(), null, new h(f10, this, null), eVar, 1, null);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(float f10, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
        Object objA = p295v.p.a(p(), null, new b(f10, interfaceC2960i, null), eVar, 1, null);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    public static /* synthetic */ Object j(Y y10, Object obj, InterfaceC2960i interfaceC2960i, Qa.e eVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i10 & 2) != 0) {
            interfaceC2960i = y10.m();
        }
        return y10.i(obj, interfaceC2960i, eVar);
    }

    public final void C(float f10) {
        this.f4124l = f10;
    }

    public final void D(float f10) {
        this.f4123k = f10;
    }

    public final void E(H h10) {
        this.f4127o.setValue(h10);
    }

    public final void F(Function2 function2) {
        p026bb.n.g(function2, "<set-?>");
        this.f4125m.setValue(function2);
    }

    public final void G(float f10) {
        this.f4126n.setValue(Float.valueOf(f10));
    }

    public final Object i(Object obj, InterfaceC2960i interfaceC2960i, Qa.e eVar) {
        Object objA = this.f4122j.a(new c(obj, this, interfaceC2960i), eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    public final void k(Map map) {
        p026bb.n.g(map, "newAnchors");
        if (l().isEmpty()) {
            Float fE = X.e(map, o());
            if (fE == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.f4117e.setValue(fE);
            this.f4119g.setValue(fE);
        }
    }

    public final Map l() {
        return (Map) this.f4121i.getValue();
    }

    public final InterfaceC2960i m() {
        return this.f4113a;
    }

    public final Function1 n() {
        return this.f4114b;
    }

    public final Object o() {
        return this.f4115c.getValue();
    }

    public final p295v.p p() {
        return this.f4128p;
    }

    public final float q() {
        return this.f4124l;
    }

    public final float r() {
        return this.f4123k;
    }

    public final c2 s() {
        return this.f4117e;
    }

    public final H t() {
        return (H) this.f4127o.getValue();
    }

    public final Function2 u() {
        return (Function2) this.f4125m.getValue();
    }

    public final float v() {
        return ((Number) this.f4126n.getValue()).floatValue();
    }

    public final boolean w() {
        return ((Boolean) this.f4116d.getValue()).booleanValue();
    }

    public final Object x(float f10, Qa.e eVar) {
        Object objA = this.f4122j.a(new f(f10), eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x0230  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (H(r10, r0) == r1) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(java.util.Map r10, java.util.Map r11, Qa.e r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E.Y.y(java.util.Map, java.util.Map, Qa.e):java.lang.Object");
    }

    public final void z(Map map) {
        p026bb.n.g(map, "<set-?>");
        this.f4121i.setValue(map);
    }
}
