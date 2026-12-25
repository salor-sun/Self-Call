package p173m3;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f39298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f39300c;

    public o(String str, String str2, n nVar, p pVar) {
        this.f39298a = str;
        this.f39299b = str2;
        this.f39300c = nVar;
    }

    public final p a() {
        return null;
    }

    public final n b() {
        return this.f39300c;
    }

    public final String c() {
        return this.f39299b;
    }

    public final String d() {
        return this.f39298a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return n.c(this.f39298a, oVar.f39298a) && n.c(this.f39299b, oVar.f39299b) && n.c(this.f39300c, oVar.f39300c) && n.c(null, null);
    }

    public int hashCode() {
        return ((((this.f39298a.hashCode() * 31) + this.f39299b.hashCode()) * 31) + this.f39300c.hashCode()) * 31;
    }

    public String toString() {
        return "NetworkRequest(url=" + this.f39298a + ", method=" + this.f39299b + ", headers=" + this.f39300c + ", body=" + ((Object) null) + ')';
    }
}
