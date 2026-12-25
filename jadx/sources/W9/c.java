package W9;

import L9.x;
import Ma.j;
import android.os.Bundle;
import java.util.Map;
import kotlin.Lazy;
import p026bb.n;
import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Y9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x f18235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f18236b = j.b(new p012ab.a() { // from class: W9.b
        @Override // p012ab.a
        public final Object invoke() {
            return c.h(this.f18234q);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lazy f18237c;

    private final S9.b e() {
        return (S9.b) this.f18236b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S9.b h(c cVar) {
        return cVar.a().g(cVar);
    }

    public static /* synthetic */ void k(c cVar, String str, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEvent");
        }
        if ((i10 & 2) != 0) {
            bundle = Bundle.EMPTY;
        }
        cVar.i(str, bundle);
    }

    @Override // Y9.a
    public L9.c a() {
        x xVar = this.f18235a;
        L9.c cVarB = xVar != null ? xVar.b() : null;
        if (cVarB != null) {
            return cVarB;
        }
        throw new IllegalArgumentException("You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes.");
    }

    public a0 c() {
        return null;
    }

    public abstract e d();

    public final x f() {
        x xVar = this.f18235a;
        if (xVar != null) {
            return xVar;
        }
        throw new IllegalArgumentException("The module wasn't created! You can't access the runtime context.");
    }

    public final x g() {
        return this.f18235a;
    }

    public final void i(String str, Bundle bundle) {
        n.g(str, "name");
        S9.b bVarE = e();
        if (bVarE != null) {
            bVarE.a(str, bundle);
        }
    }

    public final void j(String str, Map map) {
        n.g(str, "name");
        n.g(map, "body");
        S9.b bVarE = e();
        if (bVarE != null) {
            bVarE.b(str, map);
        }
    }

    public final void l(Lazy lazy) {
        n.g(lazy, "<set-?>");
        this.f18237c = lazy;
    }

    public final void m(x xVar) {
        this.f18235a = xVar;
    }
}
