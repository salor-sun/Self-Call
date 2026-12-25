package p215p3;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.t;
import Ma.r;
import Ra.b;
import Sa.d;
import Wc.C1576k;
import Wc.InterfaceC1575j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p173m3.j;
import p173m3.n;
import p173m3.o;
import p173m3.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f41059t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f41060u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f41061v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f41062w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f41063x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f41064y;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f41063x = obj;
            this.f41064y |= Integer.MIN_VALUE;
            return e.f(null, this);
        }
    }

    private static final t c(n nVar) {
        t.a aVar = new t.a();
        for (Map.Entry entry : nVar.b().entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                aVar.d(str, (String) it.next());
            }
        }
        return aVar.e();
    }

    private static final n d(t tVar) {
        n.a aVar = new n.a();
        Iterator it = tVar.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            aVar.a((String) pair.getFirst(), (String) pair.getSecond());
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q e(D d10) {
        InterfaceC1575j interfaceC1575jP0;
        int iZ = d10.z();
        long jV0 = d10.v0();
        long jP0 = d10.p0();
        n nVarD = d(d10.S());
        E eM = d10.m();
        return new q(iZ, jV0, jP0, nVarD, (eM == null || (interfaceC1575jP0 = eM.P0()) == null) ? null : j.a(interfaceC1575jP0), d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(o oVar, Qa.e eVar) {
        a aVar;
        B.a aVar2;
        String strC;
        B.a aVar3;
        o oVar2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f41064y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f41064y = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f41063x;
        b.e();
        int i11 = aVar.f41064y;
        C cJ = null;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strC = (String) aVar.f41062w;
            aVar2 = (B.a) aVar.f41061v;
            aVar3 = (B.a) aVar.f41060u;
            oVar2 = (o) aVar.f41059t;
            r.b(obj);
            C1576k c1576k = (C1576k) obj;
            if (c1576k != null) {
                cJ = C.a.j(C.f6795a, c1576k, null, 1, null);
            } else {
                oVar = oVar2;
            }
            aVar2.g(strC, cJ);
            aVar3.f(c(oVar2.b()));
            return aVar3.b();
        }
        r.b(obj);
        aVar2 = new B.a();
        aVar2.m(oVar.d());
        strC = oVar.c();
        oVar.a();
        aVar3 = aVar2;
        oVar2 = oVar;
        aVar2.g(strC, cJ);
        aVar3.f(c(oVar2.b()));
        return aVar3.b();
    }
}
