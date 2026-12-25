package p253s;

import G.AbstractC0856s0;
import Ma.r;
import Qa.e;
import Qa.i;
import Ra.b;
import Sa.d;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import p026bb.D;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f42629t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f42630u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f42631v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f42632w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f42633x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f42634y;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f42633x = obj;
            this.f42634y |= Integer.MIN_VALUE;
            return S.f(null, null, 0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object f(final C2962k c2962k, InterfaceC2955d interfaceC2955d, long j10, final Function1 function1, e eVar) {
        a aVar;
        final D d10;
        final C2962k c2962k2;
        C2962k c2962k3;
        D d11;
        Function1 function2;
        C2959h c2959h;
        C2959h c2959h2;
        Function1 function3;
        final InterfaceC2955d interfaceC2955d2 = interfaceC2955d;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f42634y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42634y = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f42633x;
        Object objE = b.e();
        int i11 = aVar2.f42634y;
        if (i11 == 0) {
            r.b(obj);
            final Object objF = interfaceC2955d2.f(0L);
            final AbstractC2968q abstractC2968qB = interfaceC2955d2.b(0L);
            d10 = new D();
            if (j10 == Long.MIN_VALUE) {
                try {
                    final float fO = o(aVar2.a());
                    c2962k2 = c2962k;
                    try {
                        Function1 function4 = new Function1() { // from class: s.M
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj2) {
                                return S.h(d10, objF, interfaceC2955d2, abstractC2968qB, c2962k2, fO, function1, ((Long) obj2).longValue());
                            }
                        };
                        d11 = d10;
                        try {
                            aVar2.f42629t = c2962k2;
                            aVar2.f42630u = interfaceC2955d2;
                            aVar2.f42631v = function1;
                            aVar2.f42632w = d11;
                            aVar2.f42634y = 1;
                            if (k(interfaceC2955d2, function4, aVar2) != objE) {
                                c2962k3 = c2962k2;
                                function2 = function1;
                                d10 = d11;
                            }
                            return objE;
                        } catch (CancellationException e10) {
                            e = e10;
                            c2962k3 = c2962k2;
                            d10 = d11;
                            c2959h = (C2959h) d10.f27317q;
                            if (c2959h != null) {
                                c2959h.j(false);
                            }
                            c2959h2 = (C2959h) d10.f27317q;
                            if (c2959h2 != null && c2959h2.c() == c2962k3.n()) {
                                c2962k3.u(false);
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c2962k3 = c2962k2;
                        c2959h = (C2959h) d10.f27317q;
                        if (c2959h != null) {
                            c2959h.j(false);
                        }
                        c2959h2 = (C2959h) d10.f27317q;
                        if (c2959h2 != null) {
                            c2962k3.u(false);
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    c2962k2 = c2962k;
                }
            } else {
                d11 = d10;
                try {
                    C2959h c2959h3 = new C2959h(objF, interfaceC2955d2.e(), abstractC2968qB, j10, interfaceC2955d2.g(), j10, true, new p012ab.a() { // from class: s.N
                        @Override // p012ab.a
                        public final Object invoke() {
                            return S.j(c2962k);
                        }
                    });
                    n(c2959h3, j10, o(aVar2.a()), interfaceC2955d2, c2962k, function1);
                    d11.f27317q = c2959h3;
                    c2962k3 = c2962k;
                    interfaceC2955d2 = interfaceC2955d;
                    function2 = function1;
                    d10 = d11;
                } catch (CancellationException e13) {
                    e = e13;
                    c2962k3 = c2962k;
                    d10 = d11;
                    c2959h = (C2959h) d10.f27317q;
                    if (c2959h != null) {
                        c2959h.j(false);
                    }
                    c2959h2 = (C2959h) d10.f27317q;
                    if (c2959h2 != null) {
                        c2962k3.u(false);
                    }
                    throw e;
                }
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = (D) aVar2.f42632w;
            function2 = (Function1) aVar2.f42631v;
            interfaceC2955d2 = (InterfaceC2955d) aVar2.f42630u;
            c2962k3 = (C2962k) aVar2.f42629t;
            try {
                r.b(obj);
            } catch (CancellationException e14) {
                e = e14;
                c2959h = (C2959h) d10.f27317q;
                if (c2959h != null) {
                    c2959h.j(false);
                }
                c2959h2 = (C2959h) d10.f27317q;
                if (c2959h2 != null) {
                    c2962k3.u(false);
                }
                throw e;
            }
        }
        do {
            Object obj2 = d10.f27317q;
            n.d(obj2);
            if (!((C2959h) obj2).g()) {
                return Ma.D.f10906a;
            }
            final float fO2 = o(aVar2.a());
            final D d12 = d10;
            final Function1 function5 = function2;
            final InterfaceC2955d interfaceC2955d3 = interfaceC2955d2;
            final C2962k c2962k4 = c2962k3;
            try {
                function3 = new Function1() { // from class: s.O
                    @Override // kotlin.jvm.functions.Function1
                    public final Object c(Object obj3) {
                        return S.g(d12, fO2, interfaceC2955d3, c2962k4, function5, ((Long) obj3).longValue());
                    }
                };
                d10 = d12;
                interfaceC2955d2 = interfaceC2955d3;
                c2962k3 = c2962k4;
                function2 = function5;
                aVar2.f42629t = c2962k3;
                aVar2.f42630u = interfaceC2955d2;
                aVar2.f42631v = function2;
                aVar2.f42632w = d10;
                aVar2.f42634y = 2;
            } catch (CancellationException e15) {
                e = e15;
                d10 = d12;
                c2962k3 = c2962k4;
                c2959h = (C2959h) d10.f27317q;
                if (c2959h != null) {
                    c2959h.j(false);
                }
                c2959h2 = (C2959h) d10.f27317q;
                if (c2959h2 != null) {
                    c2962k3.u(false);
                }
                throw e;
            }
        } while (k(interfaceC2955d2, function3, aVar2) != objE);
        return objE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D g(D d10, float f10, InterfaceC2955d interfaceC2955d, C2962k c2962k, Function1 function1, long j10) {
        Object obj = d10.f27317q;
        n.d(obj);
        n((C2959h) obj, j10, f10, interfaceC2955d, c2962k, function1);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D h(D d10, Object obj, InterfaceC2955d interfaceC2955d, AbstractC2968q abstractC2968q, final C2962k c2962k, float f10, Function1 function1, long j10) {
        C2959h c2959h = new C2959h(obj, interfaceC2955d.e(), abstractC2968q, j10, interfaceC2955d.g(), j10, true, new p012ab.a() { // from class: s.Q
            @Override // p012ab.a
            public final Object invoke() {
                return S.i(c2962k);
            }
        });
        n(c2959h, j10, f10, interfaceC2955d, c2962k, function1);
        d10.f27317q = c2959h;
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D i(C2962k c2962k) {
        c2962k.u(false);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D j(C2962k c2962k) {
        c2962k.u(false);
        return Ma.D.f10906a;
    }

    private static final Object k(InterfaceC2955d interfaceC2955d, final Function1 function1, e eVar) {
        return interfaceC2955d.a() ? C.a(function1, eVar) : AbstractC0856s0.b(new Function1() { // from class: s.P
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return S.l(function1, ((Long) obj).longValue());
            }
        }, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(Function1 function1, long j10) {
        return function1.c(Long.valueOf(j10));
    }

    private static final void m(C2959h c2959h, long j10, long j11, InterfaceC2955d interfaceC2955d, C2962k c2962k, Function1 function1) {
        c2959h.i(j10);
        c2959h.k(interfaceC2955d.f(j11));
        c2959h.l(interfaceC2955d.b(j11));
        if (interfaceC2955d.c(j11)) {
            c2959h.h(c2959h.c());
            c2959h.j(false);
        }
        p(c2959h, c2962k);
        function1.c(c2959h);
    }

    private static final void n(C2959h c2959h, long j10, float f10, InterfaceC2955d interfaceC2955d, C2962k c2962k, Function1 function1) {
        m(c2959h, j10, f10 == 0.0f ? interfaceC2955d.d() : (long) ((j10 - c2959h.d()) / f10), interfaceC2955d, c2962k, function1);
    }

    public static final float o(i iVar) {
        T.i iVar2 = (T.i) iVar.m(T.i.f16481d);
        float fM = iVar2 != null ? iVar2.M() : 1.0f;
        if (!(fM >= 0.0f)) {
            I.b("negative scale factor");
        }
        return fM;
    }

    public static final void p(C2959h c2959h, C2962k c2962k) {
        c2962k.v(c2959h.e());
        r.f(c2962k.q(), c2959h.f());
        c2962k.s(c2959h.b());
        c2962k.t(c2959h.c());
        c2962k.u(c2959h.g());
    }
}
