package p061e3;

import Ma.v;
import Na.AbstractC1199u;
import Qa.i;
import Wc.Q;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import p026bb.E;
import p026bb.n;
import p075f3.InterfaceC2406m;
import p103h3.j;
import p103h3.k;
import p145k3.d;
import p145k3.f;
import p313w3.InterfaceC3095f;
import p313w3.h;
import p313w3.s;
import p313w3.z;
import p336xc.C3134c0;
import p336xc.K;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Integer.valueOf(((h) obj2).a()), Integer.valueOf(((h) obj).a()));
        }
    }

    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(Integer.valueOf(((InterfaceC3095f) obj2).a()), Integer.valueOf(((InterfaceC3095f) obj).a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N c(s sVar) {
        return O.a(Q0.b(null, 1, null).R0(C3134c0.c().b1()).R0(new a(K.f45304n, sVar)));
    }

    public static final h.a e(h.a aVar) {
        return aVar.k(new f(), E.b(String.class)).k(new d(), E.b(Q.class)).j(new p131j3.b(), E.b(C.class)).j(new p131j3.d(), E.b(C.class)).h(new k.a(), E.b(C.class)).h(new h3.c.a(), E.b(byte[].class));
    }

    public static final h.a f(h.a aVar, v.a aVar2) {
        if (s.a(aVar2)) {
            aVar.o(new p012ab.a() { // from class: e3.w
                @Override // p012ab.a
                public final Object invoke() {
                    return y.g();
                }
            });
            aVar.n(new p012ab.a() { // from class: e3.x
                @Override // p012ab.a
                public final Object invoke() {
                    return y.h();
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g() {
        p125ib.d dVarType;
        List listN0 = AbstractC1199u.N0(z.f44929a.f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listN0.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = (h) listN0.get(i10);
            n.e(hVar, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            j.a aVarB = hVar.b();
            Pair pairA = null;
            if (aVarB != null && (dVarType = hVar.type()) != null) {
                pairA = v.a(aVarB, dVarType);
            }
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h() {
        List listN0 = AbstractC1199u.N0(z.f44929a.e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listN0.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC2406m.a aVarB = ((InterfaceC3095f) listN0.get(i10)).b();
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        return arrayList;
    }

    public static final class a extends Qa.a implements K {
        public a(K.b bVar, s sVar) {
            super(bVar);
        }

        @Override // p336xc.K
        public void a0(i iVar, Throwable th) {
        }
    }
}
