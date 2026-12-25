package B;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class T implements p170m0.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p012ab.a f852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f853b;

    public T(p012ab.a aVar, p012ab.a aVar2) {
        this.f852a = aVar;
        this.f853b = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D b(List list, List list2, androidx.compose.ui.layout.m.a aVar) {
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Pair pair = (Pair) list.get(i10);
                androidx.compose.ui.layout.m.a.P(aVar, (androidx.compose.ui.layout.m) pair.getFirst(), ((K0.n) pair.getSecond()).m(), 0.0f, 2, null);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Pair pair2 = (Pair) list2.get(i11);
                androidx.compose.ui.layout.m mVar = (androidx.compose.ui.layout.m) pair2.getFirst();
                p012ab.a aVar2 = (p012ab.a) pair2.getSecond();
                androidx.compose.ui.layout.m.a.P(aVar, mVar, aVar2 != null ? ((K0.n) aVar2.invoke()).m() : K0.n.f8087b.b(), 0.0f, 2, null);
            }
        }
        return Ma.D.f10906a;
    }

    @Override // p170m0.s
    public p170m0.t d(androidx.compose.ui.layout.j jVar, List list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (!(((p170m0.r) obj).b() instanceof W)) {
                arrayList.add(obj);
            }
        }
        List list2 = (List) this.f853b.invoke();
        final ArrayList arrayList2 = null;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Z.g gVar = (Z.g) list2.get(i11);
                Pair pair = gVar != null ? new Pair(((p170m0.r) arrayList.get(i11)).U(K0.c.b(0, (int) Math.floor(gVar.f() - gVar.e()), 0, (int) Math.floor(gVar.c() - gVar.h()), 5, null)), K0.n.c(K0.n.d((((long) Math.round(gVar.e())) << 32) | (((long) Math.round(gVar.h())) & 4294967295L)))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Object obj2 = list.get(i12);
            if (((p170m0.r) obj2).b() instanceof W) {
                arrayList4.add(obj2);
            }
        }
        final List listC = AbstractC0673o.C(arrayList4, this.f852a);
        return androidx.compose.ui.layout.j.k0(jVar, K0.b.l(j10), K0.b.k(j10), null, new Function1() { // from class: B.S
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj3) {
                return T.b(arrayList2, listC, (androidx.compose.ui.layout.m.a) obj3);
            }
        }, 4, null);
    }
}
