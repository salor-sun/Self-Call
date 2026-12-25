package Ma;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f10939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f10940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f10941s;

    public u(Object obj, Object obj2, Object obj3) {
        this.f10939q = obj;
        this.f10940r = obj2;
        this.f10941s = obj3;
    }

    public final Object a() {
        return this.f10939q;
    }

    public final Object b() {
        return this.f10940r;
    }

    public final Object c() {
        return this.f10941s;
    }

    public final Object d() {
        return this.f10939q;
    }

    public final Object e() {
        return this.f10940r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return p026bb.n.c(this.f10939q, uVar.f10939q) && p026bb.n.c(this.f10940r, uVar.f10940r) && p026bb.n.c(this.f10941s, uVar.f10941s);
    }

    public final Object f() {
        return this.f10941s;
    }

    public int hashCode() {
        Object obj = this.f10939q;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10940r;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f10941s;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f10939q + ", " + this.f10940r + ", " + this.f10941s + ')';
    }
}
