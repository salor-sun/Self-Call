package p198o0;

import I.c;
import androidx.compose.ui.e;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p026bb.p;

/* JADX INFO: renamed from: o0.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2689c0 {

    /* JADX INFO: renamed from: o0.c0$a */
    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f40217r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar) {
            super(1);
            this.f40217r = cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(e.b bVar) {
            this.f40217r.b(bVar);
            return Boolean.TRUE;
        }
    }

    public static final int c(e.b bVar, e.b bVar2) {
        if (n.c(bVar, bVar2)) {
            return 2;
        }
        return T.c.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c d(e eVar, c cVar, c cVar2) {
        cVar2.b(eVar);
        a aVar = null;
        while (cVar2.o() != 0) {
            e eVar2 = (e) cVar2.t(cVar2.o() - 1);
            if (eVar2 instanceof androidx.compose.ui.a) {
                androidx.compose.ui.a aVar2 = (androidx.compose.ui.a) eVar2;
                cVar2.b(aVar2.e());
                cVar2.b(aVar2.f());
            } else if (eVar2 instanceof e.b) {
                cVar.b(eVar2);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                eVar2.b(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(X x10, e.c cVar) {
        n.e(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        x10.f(cVar);
    }
}
