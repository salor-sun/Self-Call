package B9;

import J3.h;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private A9.b f2113b;

    public b(h hVar) {
        n.g(hVar, "glideUrl");
        this.f2112a = hVar;
    }

    public final h a() {
        return this.f2112a;
    }

    public final A9.b b() {
        return this.f2113b;
    }

    public final void c(A9.b bVar) {
        this.f2113b = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && n.c(this.f2112a, ((b) obj).f2112a);
    }

    public int hashCode() {
        return this.f2112a.hashCode();
    }

    public String toString() {
        String string = this.f2112a.toString();
        n.f(string, "toString(...)");
        return string;
    }
}
