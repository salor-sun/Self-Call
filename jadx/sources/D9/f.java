package D9;

import D3.h;
import J3.n;
import Na.AbstractC1199u;
import java.util.List;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements n {
    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(e eVar, int i10, int i11, h hVar) {
        p026bb.n.g(eVar, "model");
        p026bb.n.g(hVar, "options");
        List<String> pathSegments = eVar.a().getPathSegments();
        p026bb.n.f(pathSegments, "getPathSegments(...)");
        return new n.a(new Y3.c(eVar), new d(q.H(AbstractC1199u.t0(pathSegments, "/", null, null, 0, null, null, 62, null), "\\", "/", false, 4, null)));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(e eVar) {
        p026bb.n.g(eVar, "model");
        return true;
    }
}
