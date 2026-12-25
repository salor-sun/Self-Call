package p313w3;

import Ma.D;
import Qa.e;
import Sa.d;
import Sa.h;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1797e;
import androidx.lifecycle.InterfaceC1809q;
import androidx.lifecycle.r;
import p026bb.n;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44911t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44912u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44913v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f44914w;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44913v = obj;
            this.f44914w |= Integer.MIN_VALUE;
            return q.a(null, this);
        }
    }

    public static final class b implements InterfaceC1797e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ InterfaceC3153m f44915q;

        b(InterfaceC3153m interfaceC3153m) {
            this.f44915q = interfaceC3153m;
        }

        @Override // androidx.lifecycle.InterfaceC1797e
        public void onStart(r rVar) {
            InterfaceC3153m interfaceC3153m = this.f44915q;
            Ma.q.a aVar = Ma.q.f10928r;
            interfaceC3153m.H(Ma.q.b(D.f10906a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(AbstractC1803k abstractC1803k, e eVar) throws Throwable {
        a aVar;
        AbstractC1803k abstractC1803k2;
        p026bb.D d10;
        Throwable th;
        InterfaceC1809q interfaceC1809q;
        InterfaceC1809q interfaceC1809q2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f44914w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f44914w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f44913v;
        Object objE = Ra.b.e();
        int i11 = aVar.f44914w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = (p026bb.D) aVar.f44912u;
            abstractC1803k2 = (AbstractC1803k) aVar.f44911t;
            try {
                Ma.r.b(obj);
                interfaceC1809q2 = (InterfaceC1809q) d10.f27317q;
                if (interfaceC1809q2 != null) {
                    abstractC1803k2.d(interfaceC1809q2);
                }
                return D.f10906a;
            } catch (Throwable th2) {
                th = th2;
                interfaceC1809q = (InterfaceC1809q) d10.f27317q;
                if (interfaceC1809q != null) {
                    abstractC1803k2.d(interfaceC1809q);
                }
                throw th;
            }
        }
        Ma.r.b(obj);
        if (abstractC1803k.b().f(AbstractC1803k.b.STARTED)) {
            return D.f10906a;
        }
        p026bb.D d11 = new p026bb.D();
        try {
            aVar.f44911t = abstractC1803k;
            aVar.f44912u = d11;
            aVar.f44914w = 1;
            C3157o c3157o = new C3157o(Ra.b.c(aVar), 1);
            c3157o.D();
            b bVar = new b(c3157o);
            d11.f27317q = bVar;
            n.d(bVar);
            abstractC1803k.a(bVar);
            Object objW = c3157o.w();
            if (objW == Ra.b.e()) {
                h.c(aVar);
            }
            if (objW == objE) {
                return objE;
            }
            abstractC1803k2 = abstractC1803k;
            d10 = d11;
            interfaceC1809q2 = (InterfaceC1809q) d10.f27317q;
            if (interfaceC1809q2 != null) {
                abstractC1803k2.d(interfaceC1809q2);
            }
            return D.f10906a;
        } catch (Throwable th3) {
            abstractC1803k2 = abstractC1803k;
            d10 = d11;
            th = th3;
            interfaceC1809q = (InterfaceC1809q) d10.f27317q;
            if (interfaceC1809q != null) {
                abstractC1803k2.d(interfaceC1809q);
            }
            throw th;
        }
    }
}
