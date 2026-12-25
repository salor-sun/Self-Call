package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f33880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f33881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f33882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f33883d;

    public m(l lVar, l lVar2, l lVar3, l lVar4) {
        p026bb.n.g(lVar, "top");
        p026bb.n.g(lVar2, "right");
        p026bb.n.g(lVar3, "bottom");
        p026bb.n.g(lVar4, "left");
        this.f33880a = lVar;
        this.f33881b = lVar2;
        this.f33882c = lVar3;
        this.f33883d = lVar4;
    }

    public final l a() {
        return this.f33882c;
    }

    public final l b() {
        return this.f33883d;
    }

    public final l c() {
        return this.f33881b;
    }

    public final l d() {
        return this.f33880a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f33880a == mVar.f33880a && this.f33881b == mVar.f33881b && this.f33882c == mVar.f33882c && this.f33883d == mVar.f33883d;
    }

    public int hashCode() {
        return (((((this.f33880a.hashCode() * 31) + this.f33881b.hashCode()) * 31) + this.f33882c.hashCode()) * 31) + this.f33883d.hashCode();
    }

    public String toString() {
        return "SafeAreaViewEdges(top=" + this.f33880a + ", right=" + this.f33881b + ", bottom=" + this.f33882c + ", left=" + this.f33883d + ")";
    }
}
