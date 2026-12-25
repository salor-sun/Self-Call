package U9;

import p039ca.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f17434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f17435c;

    public b(String str, a0 a0Var) {
        p026bb.n.g(str, "name");
        this.f17433a = str;
        this.f17434b = a0Var;
    }

    public final g a() {
        g gVar = this.f17435c;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final a0 b() {
        return this.f17434b;
    }

    public final String c() {
        return this.f17433a;
    }

    public final void d(g gVar) {
        this.f17435c = gVar;
    }
}
