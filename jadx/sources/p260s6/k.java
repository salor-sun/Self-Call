package p260s6;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f42906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f42907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f42908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f42909d;

    public k(l lVar, l lVar2, l lVar3, l lVar4) {
        n.g(lVar, "topLeft");
        n.g(lVar2, "topRight");
        n.g(lVar3, "bottomLeft");
        n.g(lVar4, "bottomRight");
        this.f42906a = lVar;
        this.f42907b = lVar2;
        this.f42908c = lVar3;
        this.f42909d = lVar4;
    }

    public final l a() {
        return this.f42908c;
    }

    public final l b() {
        return this.f42909d;
    }

    public final l c() {
        return this.f42906a;
    }

    public final l d() {
        return this.f42907b;
    }

    public final boolean e() {
        return this.f42906a.a() > 0.0f || this.f42906a.b() > 0.0f || this.f42907b.a() > 0.0f || this.f42907b.b() > 0.0f || this.f42908c.a() > 0.0f || this.f42908c.b() > 0.0f || this.f42909d.a() > 0.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return n.c(this.f42906a, kVar.f42906a) && n.c(this.f42907b, kVar.f42907b) && n.c(this.f42908c, kVar.f42908c) && n.c(this.f42909d, kVar.f42909d);
    }

    public final boolean f() {
        return n.c(this.f42906a, this.f42907b) && n.c(this.f42906a, this.f42908c) && n.c(this.f42906a, this.f42909d);
    }

    public int hashCode() {
        return (((((this.f42906a.hashCode() * 31) + this.f42907b.hashCode()) * 31) + this.f42908c.hashCode()) * 31) + this.f42909d.hashCode();
    }

    public String toString() {
        return "ComputedBorderRadius(topLeft=" + this.f42906a + ", topRight=" + this.f42907b + ", bottomLeft=" + this.f42908c + ", bottomRight=" + this.f42909d + ")";
    }

    public k() {
        this(new l(0.0f, 0.0f), new l(0.0f, 0.0f), new l(0.0f, 0.0f), new l(0.0f, 0.0f));
    }
}
