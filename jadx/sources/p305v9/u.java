package p305v9;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44759a;

    public u(String str) {
        n.g(str, "data");
        this.f44759a = str;
    }

    @Override // p305v9.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a() {
        return this.f44759a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && n.c(this.f44759a, ((u) obj).f44759a);
    }

    public int hashCode() {
        return this.f44759a.hashCode();
    }

    public String toString() {
        return "RawModelProvider(data=" + this.f44759a + ")";
    }
}
