package S9;

import Na.AbstractC1193n;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f16243a;

    public g(String[] strArr) {
        n.g(strArr, "names");
        this.f16243a = strArr;
    }

    public final String[] a() {
        return this.f16243a;
    }

    public final g b(g gVar) {
        return gVar == null ? this : new g((String[]) AbstractC1193n.C(this.f16243a, gVar.f16243a));
    }
}
