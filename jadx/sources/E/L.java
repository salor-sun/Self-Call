package E;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A.a f3932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A.a f3933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.a f3934c;

    public L(A.a aVar, A.a aVar2, A.a aVar3) {
        p026bb.n.g(aVar, "small");
        p026bb.n.g(aVar2, "medium");
        p026bb.n.g(aVar3, "large");
        this.f3932a = aVar;
        this.f3933b = aVar2;
        this.f3934c = aVar3;
    }

    public final A.a a() {
        return this.f3934c;
    }

    public final A.a b() {
        return this.f3932a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return p026bb.n.c(this.f3932a, l10.f3932a) && p026bb.n.c(this.f3933b, l10.f3933b) && p026bb.n.c(this.f3934c, l10.f3934c);
    }

    public int hashCode() {
        return (((this.f3932a.hashCode() * 31) + this.f3933b.hashCode()) * 31) + this.f3934c.hashCode();
    }

    public String toString() {
        return "Shapes(small=" + this.f3932a + ", medium=" + this.f3933b + ", large=" + this.f3934c + ')';
    }

    public /* synthetic */ L(A.a aVar, A.a aVar2, A.a aVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? A.g.c(K0.h.j(4)) : aVar, (i10 & 2) != 0 ? A.g.c(K0.h.j(4)) : aVar2, (i10 & 4) != 0 ? A.g.c(K0.h.j(0)) : aVar3);
    }
}
