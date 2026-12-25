package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f33884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f33885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f33886c;

    public n(a aVar, o oVar, m mVar) {
        p026bb.n.g(aVar, "insets");
        p026bb.n.g(oVar, "mode");
        p026bb.n.g(mVar, "edges");
        this.f33884a = aVar;
        this.f33885b = oVar;
        this.f33886c = mVar;
    }

    public final m a() {
        return this.f33886c;
    }

    public final a b() {
        return this.f33884a;
    }

    public final o c() {
        return this.f33885b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return p026bb.n.c(this.f33884a, nVar.f33884a) && this.f33885b == nVar.f33885b && p026bb.n.c(this.f33886c, nVar.f33886c);
    }

    public int hashCode() {
        return (((this.f33884a.hashCode() * 31) + this.f33885b.hashCode()) * 31) + this.f33886c.hashCode();
    }

    public String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f33884a + ", mode=" + this.f33885b + ", edges=" + this.f33886c + ")";
    }
}
