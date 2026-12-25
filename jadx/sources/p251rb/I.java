package p251rb;

import Na.O;
import Qb.f;
import java.util.List;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f42496b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(List list) {
        super(null);
        n.g(list, "underlyingPropertyNamesToTypes");
        this.f42495a = list;
        this.f42496b = O.r(c());
    }

    @Override // p251rb.r0
    public boolean a(f fVar) {
        n.g(fVar, "name");
        return this.f42496b.containsKey(fVar);
    }

    public List c() {
        return this.f42495a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + c() + ')';
    }
}
