package E;

import G.AbstractC0806b0;
import G.InterfaceC0838m;
import Na.AbstractC1199u;
import androidx.compose.ui.platform.AbstractC1716q0;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.J0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p336xc.AbstractC3149k;

/* JADX INFO: loaded from: classes.dex */
public abstract class X {

    static final class a extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f4076r = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final B w(Object obj, Object obj2) {
            return new B(K0.h.j(56), null);
        }
    }

    static final class b extends p026bb.p implements p012ab.o {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Map f4077r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Y f4078s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p295v.s f4079t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f4080u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ p309w.k f4081v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f4082w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ H f4083x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Function2 f4084y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ float f4085z;

        static final class a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            final /* synthetic */ float f4086A;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4087u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Y f4088v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ Map f4089w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ H f4090x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ K0.d f4091y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ Function2 f4092z;

            /* JADX INFO: renamed from: E.X$b$a$a, reason: collision with other inner class name */
            static final class C0043a extends p026bb.p implements Function2 {

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ Map f4093r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ Function2 f4094s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ K0.d f4095t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0043a(Map map, Function2 function2, K0.d dVar) {
                    super(2);
                    this.f4093r = map;
                    this.f4094s = function2;
                    this.f4095t = dVar;
                }

                public final float a(float f10, float f11) {
                    return ((a0) this.f4094s.w(Na.O.j(this.f4093r, Float.valueOf(f10)), Na.O.j(this.f4093r, Float.valueOf(f11)))).a(this.f4095t, f10, f11);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                    return Float.valueOf(a(((Number) obj).floatValue(), ((Number) obj2).floatValue()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Y y10, Map map, H h10, K0.d dVar, Function2 function2, float f10, Qa.e eVar) {
                super(2, eVar);
                this.f4088v = y10;
                this.f4089w = map;
                this.f4090x = h10;
                this.f4091y = dVar;
                this.f4092z = function2;
                this.f4086A = f10;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f4088v, this.f4089w, this.f4090x, this.f4091y, this.f4092z, this.f4086A, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f4087u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    Map mapL = this.f4088v.l();
                    this.f4088v.z(this.f4089w);
                    this.f4088v.E(this.f4090x);
                    this.f4088v.F(new C0043a(this.f4089w, this.f4092z, this.f4091y));
                    this.f4088v.G(this.f4091y.S0(this.f4086A));
                    Y y10 = this.f4088v;
                    Map map = this.f4089w;
                    this.f4087u = 1;
                    if (y10.y(mapL, map, this) == objE) {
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

        /* JADX INFO: renamed from: E.X$b$b, reason: collision with other inner class name */
        static final class C0044b extends Sa.m implements p012ab.o {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4096u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f4097v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            /* synthetic */ float f4098w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Y f4099x;

            /* JADX INFO: renamed from: E.X$b$b$a */
            static final class a extends Sa.m implements Function2 {

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f4100u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ Y f4101v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ float f4102w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(Y y10, float f10, Qa.e eVar) {
                    super(2, eVar);
                    this.f4101v = y10;
                    this.f4102w = f10;
                }

                @Override // Sa.a
                public final Qa.e m(Object obj, Qa.e eVar) {
                    return new a(this.f4101v, this.f4102w, eVar);
                }

                @Override // Sa.a
                public final Object t(Object obj) {
                    Object objE = Ra.b.e();
                    int i10 = this.f4100u;
                    if (i10 == 0) {
                        Ma.r.b(obj);
                        Y y10 = this.f4101v;
                        float f10 = this.f4102w;
                        this.f4100u = 1;
                        if (y10.x(f10, this) == objE) {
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
            C0044b(Y y10, Qa.e eVar) {
                super(3, eVar);
                this.f4099x = y10;
            }

            @Override // p012ab.o
            public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
                return z((p336xc.N) obj, ((Number) obj2).floatValue(), (Qa.e) obj3);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Ra.b.e();
                if (this.f4096u != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ma.r.b(obj);
                AbstractC3149k.d((p336xc.N) this.f4097v, null, null, new a(this.f4099x, this.f4098w, null), 3, null);
                return Ma.D.f10906a;
            }

            public final Object z(p336xc.N n10, float f10, Qa.e eVar) {
                C0044b c0044b = new C0044b(this.f4099x, eVar);
                c0044b.f4097v = n10;
                c0044b.f4098w = f10;
                return c0044b.t(Ma.D.f10906a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Map map, Y y10, p295v.s sVar, boolean z10, p309w.k kVar, boolean z11, H h10, Function2 function2, float f10) {
            super(3);
            this.f4077r = map;
            this.f4078s = y10;
            this.f4079t = sVar;
            this.f4080u = z10;
            this.f4081v = kVar;
            this.f4082w = z11;
            this.f4083x = h10;
            this.f4084y = function2;
            this.f4085z = f10;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, InterfaceC0838m interfaceC0838m, int i10) {
            p026bb.n.g(eVar, "$this$composed");
            interfaceC0838m.B(1735465469);
            if (this.f4077r.isEmpty()) {
                throw new IllegalArgumentException("You must have at least one anchor.");
            }
            if (!(AbstractC1199u.c0(this.f4077r.values()).size() == this.f4077r.size())) {
                throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
            }
            K0.d dVar = (K0.d) interfaceC0838m.R(AbstractC1716q0.d());
            this.f4078s.k(this.f4077r);
            Map map = this.f4077r;
            AbstractC0806b0.d(map, new a(this.f4078s, map, this.f4083x, dVar, this.f4084y, this.f4085z, null), interfaceC0838m, 8);
            androidx.compose.ui.e eVarH = p295v.m.h(androidx.compose.ui.e.f21722a, this.f4078s.p(), this.f4079t, this.f4080u, this.f4081v, this.f4078s.w(), null, new C0044b(this.f4078s, null), this.f4082w, 32, null);
            interfaceC0838m.V();
            return eVarH;
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
        }
    }

    public static final class c extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Y f4103r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Map f4104s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p295v.s f4105t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ boolean f4106u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f4107v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p309w.k f4108w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Function2 f4109x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ H f4110y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ float f4111z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Y y10, Map map, p295v.s sVar, boolean z10, boolean z11, p309w.k kVar, Function2 function2, H h10, float f10) {
            super(1);
            this.f4103r = y10;
            this.f4104s = map;
            this.f4105t = sVar;
            this.f4106u = z10;
            this.f4107v = z11;
            this.f4108w = kVar;
            this.f4109x = function2;
            this.f4110y = h10;
            this.f4111z = f10;
        }

        public final void a(J0 j10) {
            p026bb.n.g(j10, "$this$null");
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(float f10, float f11, Set set, Function2 function2, float f12, float f13) {
        List listD = d(f10, set);
        int size = listD.size();
        if (size == 0) {
            return f11;
        }
        if (size == 1) {
            return ((Number) listD.get(0)).floatValue();
        }
        float fFloatValue = ((Number) listD.get(0)).floatValue();
        float fFloatValue2 = ((Number) listD.get(1)).floatValue();
        return (f11 > f10 ? f12 > (-f13) && f10 > ((Number) function2.w(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue))).floatValue() : f12 >= f13 || f10 >= ((Number) function2.w(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue()) ? fFloatValue2 : fFloatValue;
    }

    private static final List d(float f10, Set set) {
        Set set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set2) {
            if (((Number) obj).floatValue() <= ((double) f10) + 0.001d) {
                arrayList.add(obj);
            }
        }
        Float fZ0 = AbstractC1199u.z0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() >= ((double) f10) - 0.001d) {
                arrayList2.add(obj2);
            }
        }
        Float fB0 = AbstractC1199u.B0(arrayList2);
        if (fZ0 == null) {
            return AbstractC1199u.p(fB0);
        }
        if (fB0 == null) {
            return AbstractC1199u.e(fZ0);
        }
        return p026bb.n.b(fZ0, fB0) ? AbstractC1199u.e(Float.valueOf(f10)) : AbstractC1199u.o(fZ0, fB0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float e(Map map, Object obj) {
        Object next;
        Iterator it = map.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!p026bb.n.c(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        return (Float) entry.getKey();
    }

    public static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, Y y10, Map map, p295v.s sVar, boolean z10, boolean z11, p309w.k kVar, Function2 function2, H h10, float f10) {
        p026bb.n.g(eVar, "$this$swipeable");
        p026bb.n.g(y10, "state");
        p026bb.n.g(map, "anchors");
        p026bb.n.g(sVar, "orientation");
        p026bb.n.g(function2, "thresholds");
        return androidx.compose.ui.c.b(eVar, I0.b() ? new c(y10, map, sVar, z10, z11, kVar, function2, h10, f10) : I0.a(), new b(map, y10, sVar, z10, kVar, z11, h10, function2, f10));
    }
}
