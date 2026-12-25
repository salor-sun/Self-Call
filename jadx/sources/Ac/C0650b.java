package Ac;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Ac.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0650b implements InterfaceC0651c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0651c f702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Function1 f703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Function2 f704s;

    /* JADX INFO: renamed from: Ac.b$a */
    static final class a implements InterfaceC0652d {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p026bb.D f706r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ InterfaceC0652d f707s;

        /* JADX INFO: renamed from: Ac.b$a$a, reason: collision with other inner class name */
        static final class C0009a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f708t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f710v;

            C0009a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f708t = obj;
                this.f710v |= Integer.MIN_VALUE;
                return a.this.d(null, this);
            }
        }

        a(p026bb.D d10, InterfaceC0652d interfaceC0652d) {
            this.f706r = d10;
            this.f707s = interfaceC0652d;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Ac.InterfaceC0652d
        public final Object d(Object obj, Qa.e eVar) {
            C0009a c0009a;
            if (eVar instanceof C0009a) {
                c0009a = (C0009a) eVar;
                int i10 = c0009a.f710v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0009a.f710v = i10 - Integer.MIN_VALUE;
                } else {
                    c0009a = new C0009a(eVar);
                }
            } else {
                c0009a = new C0009a(eVar);
            }
            Object obj2 = c0009a.f708t;
            Object objE = Ra.b.e();
            int i11 = c0009a.f710v;
            if (i11 == 0) {
                Ma.r.b(obj2);
                Object objC = C0650b.this.f703r.c(obj);
                Object obj3 = this.f706r.f27317q;
                if (obj3 != Bc.p.f2220a && ((Boolean) C0650b.this.f704s.w(obj3, objC)).booleanValue()) {
                    return Ma.D.f10906a;
                }
                this.f706r.f27317q = objC;
                InterfaceC0652d interfaceC0652d = this.f707s;
                c0009a.f710v = 1;
                if (interfaceC0652d.d(obj, c0009a) == objE) {
                    return objE;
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

    public C0650b(InterfaceC0651c interfaceC0651c, Function1 function1, Function2 function2) {
        this.f702q = interfaceC0651c;
        this.f703r = function1;
        this.f704s = function2;
    }

    @Override // Ac.InterfaceC0651c
    public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        p026bb.D d10 = new p026bb.D();
        d10.f27317q = Bc.p.f2220a;
        Object objA = this.f702q.a(new a(d10, interfaceC0652d), eVar);
        return objA == Ra.b.e() ? objA : Ma.D.f10906a;
    }
}
