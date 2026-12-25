package Ac;

import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1955m;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class p {

    public static final class a implements InterfaceC0652d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2 f761q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p026bb.D f762r;

        /* JADX INFO: renamed from: Ac.p$a$a, reason: collision with other inner class name */
        public static final class C0011a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f763t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f764u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f765v;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f767x;

            public C0011a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f764u = obj;
                this.f765v |= Integer.MIN_VALUE;
                return a.this.d(null, this);
            }
        }

        public a(Function2 function2, p026bb.D d10) {
            this.f761q = function2;
            this.f762r = d10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Ac.InterfaceC0652d
        public Object d(Object obj, Qa.e eVar) {
            C0011a c0011a;
            a aVar;
            if (eVar instanceof C0011a) {
                c0011a = (C0011a) eVar;
                int i10 = c0011a.f765v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0011a.f765v = i10 - Integer.MIN_VALUE;
                } else {
                    c0011a = new C0011a(eVar);
                }
            } else {
                c0011a = new C0011a(eVar);
            }
            Object objW = c0011a.f764u;
            Object objE = Ra.b.e();
            int i11 = c0011a.f765v;
            if (i11 == 0) {
                Ma.r.b(objW);
                Function2 function2 = this.f761q;
                c0011a.f763t = this;
                c0011a.f767x = obj;
                c0011a.f765v = 1;
                AbstractC1955m.a(6);
                objW = function2.w(obj, c0011a);
                AbstractC1955m.a(7);
                if (objW == objE) {
                    return objE;
                }
                aVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c0011a.f767x;
                aVar = (a) c0011a.f763t;
                Ma.r.b(objW);
            }
            if (!((Boolean) objW).booleanValue()) {
                return Ma.D.f10906a;
            }
            aVar.f762r.f27317q = obj;
            throw new Bc.a(aVar);
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f768t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f769u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f770v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f771w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f772x;

        b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f771w = obj;
            this.f772x |= Integer.MIN_VALUE;
            return AbstractC0653e.j(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(InterfaceC0651c interfaceC0651c, Function2 function2, Qa.e eVar) {
        b bVar;
        Function2 function3;
        p026bb.D d10;
        Bc.a e10;
        InterfaceC0652d interfaceC0652d;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f772x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f772x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f771w;
        Object objE = Ra.b.e();
        int i11 = bVar.f772x;
        if (i11 == 0) {
            Ma.r.b(obj);
            p026bb.D d11 = new p026bb.D();
            d11.f27317q = Bc.p.f2220a;
            InterfaceC0652d aVar = new a(function2, d11);
            try {
                bVar.f768t = function2;
                bVar.f769u = d11;
                bVar.f770v = aVar;
                bVar.f772x = 1;
                if (interfaceC0651c.a(aVar, bVar) == objE) {
                    return objE;
                }
                function3 = function2;
                d10 = d11;
            } catch (Bc.a e11) {
                function3 = function2;
                d10 = d11;
                e10 = e11;
                interfaceC0652d = aVar;
                Bc.l.a(e10, interfaceC0652d);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0652d = (a) bVar.f770v;
            d10 = (p026bb.D) bVar.f769u;
            function3 = (Function2) bVar.f768t;
            try {
                Ma.r.b(obj);
            } catch (Bc.a e12) {
                e10 = e12;
                Bc.l.a(e10, interfaceC0652d);
            }
        }
        Object obj2 = d10.f27317q;
        if (obj2 != Bc.p.f2220a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }
}
