package p126ic;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p027bc.k;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
class U implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v0 f37837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f37838r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r0 f37839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f37840t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final k f37841u;

    public U(v0 v0Var, List list, r0 r0Var, boolean z10, k kVar) {
        this.f37837q = v0Var;
        this.f37838r = list;
        this.f37839s = r0Var;
        this.f37840t = z10;
        this.f37841u = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return V.o(this.f37837q, this.f37838r, this.f37839s, this.f37840t, this.f37841u, (g) obj);
    }
}
