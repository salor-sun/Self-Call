package p305v9;

import B9.b;
import J3.h;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f44631a;

    public D(h hVar) {
        n.g(hVar, "glideUrl");
        this.f44631a = hVar;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a() {
        return new b(this.f44631a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D) && n.c(this.f44631a, ((D) obj).f44631a);
    }

    public int hashCode() {
        return this.f44631a.hashCode();
    }

    public String toString() {
        return "UrlModelProvider(glideUrl=" + this.f44631a + ")";
    }
}
