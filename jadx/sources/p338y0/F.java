package p338y0;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f45518a;

    public F(E e10, D d10) {
        this.f45518a = d10;
    }

    public final D a() {
        return this.f45518a;
    }

    public final E b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        if (!n.c(this.f45518a, f10.f45518a)) {
            return false;
        }
        f10.getClass();
        return n.c(null, null);
    }

    public int hashCode() {
        D d10 = this.f45518a;
        if (d10 != null) {
            return d10.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "PlatformTextStyle(spanStyle=" + ((Object) null) + ", paragraphSyle=" + this.f45518a + ')';
    }
}
