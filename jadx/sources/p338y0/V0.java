package p338y0;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45574a;

    public V0(String str) {
        super(null);
        this.f45574a = str;
    }

    public final String a() {
        return this.f45574a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof V0) && n.c(this.f45574a, ((V0) obj).f45574a);
    }

    public int hashCode() {
        return this.f45574a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f45574a + ')';
    }
}
