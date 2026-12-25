package R;

import I.f;
import J.e;
import Ma.v;
import Na.X;
import Q.AbstractC1231l;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p225q.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f13967a;

    public static final void b(e eVar, AbstractC1231l abstractC1231l, AbstractC1231l abstractC1231l2, Map map) {
        if (eVar.size() > 0) {
            android.support.v4.media.session.b.a(eVar.get(0));
            if (map == null) {
                throw null;
            }
            throw null;
        }
    }

    public static final void c(AbstractC1231l abstractC1231l, b0 b0Var) {
        e eVar = f13967a;
        if (eVar == null || eVar.isEmpty()) {
            return;
        }
        if (b0Var == null || f.a(b0Var) == null) {
            X.d();
        }
        if (eVar.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(eVar.get(0));
        throw null;
    }

    public static final void d(AbstractC1231l abstractC1231l) {
        e eVar = f13967a;
        if (eVar == null || eVar.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(eVar.get(0));
        throw null;
    }

    public static final Pair e(e eVar, AbstractC1231l abstractC1231l, boolean z10, Function1 function1, Function1 function2) {
        if (eVar.size() <= 0) {
            return v.a(new a(function1, function2), null);
        }
        android.support.v4.media.session.b.a(eVar.get(0));
        throw null;
    }
}
