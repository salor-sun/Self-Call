package p208oa;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f40779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f40780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f40781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f40782d;

    public g(String str, String str2, double d10, int i10) {
        n.g(str, "selection");
        n.g(str2, "order");
        this.f40779a = str;
        this.f40780b = str2;
        this.f40781c = d10;
        this.f40782d = i10;
    }

    public final String a() {
        return this.f40779a;
    }

    public final String b() {
        return this.f40780b;
    }

    public final double c() {
        return this.f40781c;
    }

    public final int d() {
        return this.f40782d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.c(this.f40779a, gVar.f40779a) && n.c(this.f40780b, gVar.f40780b) && Double.compare(this.f40781c, gVar.f40781c) == 0 && this.f40782d == gVar.f40782d;
    }

    public int hashCode() {
        return (((((this.f40779a.hashCode() * 31) + this.f40780b.hashCode()) * 31) + Double.hashCode(this.f40781c)) * 31) + Integer.hashCode(this.f40782d);
    }

    public String toString() {
        return "GetAssetsQuery(selection=" + this.f40779a + ", order=" + this.f40780b + ", limit=" + this.f40781c + ", offset=" + this.f40782d + ")";
    }
}
