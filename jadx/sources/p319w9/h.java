package p319w9;

import J3.n;
import Na.AbstractC1199u;
import Y3.c;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements n {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str) {
        p026bb.n.g(str, "it");
        return str;
    }

    private final Object f(Uri uri, int i10, Object obj, Function1 function1) {
        List<String> pathSegments = uri.getPathSegments();
        p026bb.n.f(pathSegments, "getPathSegments(...)");
        String str = (String) AbstractC1199u.m0(pathSegments, i10);
        return str == null ? obj : function1.c(str);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public n.a a(f fVar, int i10, int i11, D3.h hVar) {
        p026bb.n.g(fVar, "model");
        p026bb.n.g(hVar, "options");
        return new n.a(new c(fVar), new a((String) f(fVar.b(), 0, null, new Function1() { // from class: w9.g
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return h.e((String) obj);
            }
        }), fVar.c(), fVar.a(), 1.0f));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean b(f fVar) {
        p026bb.n.g(fVar, "model");
        return true;
    }
}
