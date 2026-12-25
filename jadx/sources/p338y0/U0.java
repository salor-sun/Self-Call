package p338y0;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class U0 implements C3206d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45573a;

    public U0(String str) {
        this.f45573a = str;
    }

    public final String a() {
        return this.f45573a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof U0) && n.c(this.f45573a, ((U0) obj).f45573a);
    }

    public int hashCode() {
        return this.f45573a.hashCode();
    }

    public String toString() {
        return "UrlAnnotation(url=" + this.f45573a + ')';
    }
}
