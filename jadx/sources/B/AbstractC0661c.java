package B;

import G.AbstractC0807b1;
import G.AbstractC0823h;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.g2;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p198o0.InterfaceC2696g;
import p338y0.C3206d;

/* JADX INFO: renamed from: B.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0661c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pair f862a = new Pair(AbstractC1199u.l(), AbstractC1199u.l());

    /* JADX INFO: renamed from: B.c$a */
    static final class a implements p170m0.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f863a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ma.D b(List list, androidx.compose.ui.layout.m.a aVar) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.m.a.S(aVar, (androidx.compose.ui.layout.m) list.get(i10), 0, 0, 0.0f, 4, null);
            }
            return Ma.D.f10906a;
        }

        @Override // p170m0.s
        public final p170m0.t d(androidx.compose.ui.layout.j jVar, List list, long j10) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((p170m0.r) list.get(i10)).U(j10));
            }
            return androidx.compose.ui.layout.j.k0(jVar, K0.b.l(j10), K0.b.k(j10), null, new Function1() { // from class: B.b
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return AbstractC0661c.a.b(arrayList, (androidx.compose.ui.layout.m.a) obj);
                }
            }, 4, null);
        }
    }

    public static final void b(final C3206d c3206d, final List list, InterfaceC0838m interfaceC0838m, final int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(-1794596951);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.W(c3206d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= interfaceC0838mJ.E(list) ? 32 : 16;
        }
        int i12 = 0;
        if (interfaceC0838mJ.p((i11 & 19) != 18, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(-1794596951, i11, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:67)");
            }
            int size = list.size();
            int i13 = 0;
            while (i13 < size) {
                C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i13);
                p012ab.o oVar = (p012ab.o) c0618d.a();
                int iB = c0618d.b();
                int iC = c0618d.c();
                Object objC = interfaceC0838mJ.C();
                if (objC == InterfaceC0838m.f5942a.a()) {
                    objC = a.f863a;
                    interfaceC0838mJ.u(objC);
                }
                p170m0.s sVar = (p170m0.s) objC;
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.f21722a;
                int iHashCode = Long.hashCode(AbstractC0823h.b(interfaceC0838mJ, i12));
                G.I iS = interfaceC0838mJ.s();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(interfaceC0838mJ, aVar);
                InterfaceC2696g.a aVar2 = InterfaceC2696g.f40281k;
                p012ab.a aVarA = aVar2.a();
                if (interfaceC0838mJ.l() == null) {
                    AbstractC0823h.d();
                }
                interfaceC0838mJ.J();
                if (interfaceC0838mJ.g()) {
                    interfaceC0838mJ.b(aVarA);
                } else {
                    interfaceC0838mJ.t();
                }
                InterfaceC0838m interfaceC0838mA = g2.a(interfaceC0838mJ);
                int i14 = i12;
                g2.b(interfaceC0838mA, sVar, aVar2.e());
                g2.b(interfaceC0838mA, iS, aVar2.g());
                Function2 function2B = aVar2.b();
                if (interfaceC0838mA.g() || !p026bb.n.c(interfaceC0838mA.C(), Integer.valueOf(iHashCode))) {
                    interfaceC0838mA.u(Integer.valueOf(iHashCode));
                    interfaceC0838mA.n(Integer.valueOf(iHashCode), function2B);
                }
                g2.b(interfaceC0838mA, eVarE, aVar2.f());
                oVar.r(c3206d.subSequence(iB, iC).i(), interfaceC0838mJ, Integer.valueOf(i14));
                interfaceC0838mJ.w();
                i13++;
                i12 = i14;
            }
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: B.a
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return AbstractC0661c.c(c3206d, list, i10, (InterfaceC0838m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D c(C3206d c3206d, List list, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        b(c3206d, list, interfaceC0838m, AbstractC0807b1.a(i10 | 1));
        return Ma.D.f10906a;
    }

    public static final boolean d(C3206d c3206d) {
        return c3206d.n("androidx.compose.foundation.text.inlineContent", 0, c3206d.i().length());
    }

    public static final Pair e(C3206d c3206d, Map map) {
        if (map == null || map.isEmpty()) {
            return f862a;
        }
        List listH = c3206d.h("androidx.compose.foundation.text.inlineContent", 0, c3206d.i().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listH.size();
        for (int i10 = 0; i10 < size; i10++) {
            android.support.v4.media.session.b.a(map.get(((C3206d.C0618d) listH.get(i10)).g()));
        }
        return new Pair(arrayList, arrayList2);
    }
}
