package B;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: B.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0681x implements p170m0.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p012ab.a f931a;

    public C0681x(p012ab.a aVar) {
        this.f931a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D b(List list, C0681x c0681x, androidx.compose.ui.layout.m.a aVar) {
        List listC = AbstractC0673o.C(list, c0681x.f931a);
        if (listC != null) {
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                Pair pair = (Pair) listC.get(i10);
                androidx.compose.ui.layout.m mVar = (androidx.compose.ui.layout.m) pair.getFirst();
                p012ab.a aVar2 = (p012ab.a) pair.getSecond();
                androidx.compose.ui.layout.m.a.P(aVar, mVar, aVar2 != null ? ((K0.n) aVar2.invoke()).m() : K0.n.f8087b.b(), 0.0f, 2, null);
            }
        }
        return Ma.D.f10906a;
    }

    @Override // p170m0.s
    public p170m0.t d(androidx.compose.ui.layout.j jVar, final List list, long j10) {
        return androidx.compose.ui.layout.j.k0(jVar, K0.b.l(j10), K0.b.k(j10), null, new Function1() { // from class: B.w
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return C0681x.b(list, this, (androidx.compose.ui.layout.m.a) obj);
            }
        }, 4, null);
    }
}
