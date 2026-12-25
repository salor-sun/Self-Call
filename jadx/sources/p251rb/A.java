package p251rb;

import Qb.f;
import p026bb.n;
import p182mc.j;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f42484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f42485b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(f fVar, j jVar) {
        super(null);
        n.g(fVar, "underlyingPropertyName");
        n.g(jVar, "underlyingType");
        this.f42484a = fVar;
        this.f42485b = jVar;
    }

    @Override // p251rb.r0
    public boolean a(f fVar) {
        n.g(fVar, "name");
        return n.c(this.f42484a, fVar);
    }

    public final f c() {
        return this.f42484a;
    }

    public final j d() {
        return this.f42485b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f42484a + ", underlyingType=" + this.f42485b + ')';
    }
}
