package B;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: B.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0677t implements p170m0.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0677t f920a = new C0677t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function1 f921b = new Function1() { // from class: B.s
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return C0677t.b((androidx.compose.ui.layout.m.a) obj);
        }
    };

    private C0677t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D b(androidx.compose.ui.layout.m.a aVar) {
        return Ma.D.f10906a;
    }

    @Override // p170m0.s
    public p170m0.t d(androidx.compose.ui.layout.j jVar, List list, long j10) {
        return androidx.compose.ui.layout.j.k0(jVar, K0.b.l(j10), K0.b.k(j10), null, f921b, 4, null);
    }
}
