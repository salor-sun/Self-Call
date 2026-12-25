package p126ic;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
class T implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final v0 f37833q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f37834r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r0 f37835s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f37836t;

    public T(v0 v0Var, List list, r0 r0Var, boolean z10) {
        this.f37833q = v0Var;
        this.f37834r = list;
        this.f37835s = r0Var;
        this.f37836t = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return V.l(this.f37833q, this.f37834r, this.f37835s, this.f37836t, (g) obj);
    }
}
