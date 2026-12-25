package p337y;

import K0.b;
import Ma.D;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p170m0.s;
import p170m0.t;

/* JADX INFO: loaded from: classes.dex */
final class Q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f45420a = new Q();

    private Q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D b(m.a aVar) {
        return D.f10906a;
    }

    @Override // p170m0.s
    public t d(j jVar, List list, long j10) {
        return j.k0(jVar, b.j(j10) ? b.l(j10) : 0, b.i(j10) ? b.k(j10) : 0, null, new Function1() { // from class: y.P
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Q.b((m.a) obj);
            }
        }, 4, null);
    }
}
