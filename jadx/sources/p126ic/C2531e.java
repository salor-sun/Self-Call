package p126ic;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import p182mc.j;
import p182mc.r;

/* JADX INFO: renamed from: ic.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2531e implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Collection f37856q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final u0 f37857r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r f37858s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j f37859t;

    public C2531e(Collection collection, u0 u0Var, r rVar, j jVar) {
        this.f37856q = collection;
        this.f37857r = u0Var;
        this.f37858s = rVar;
        this.f37859t = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return C2535g.x(this.f37856q, this.f37857r, this.f37858s, this.f37859t, (u0.a) obj);
    }
}
