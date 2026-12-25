package p293ub;

import java.util.List;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f43841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f43842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f43843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f43844d;

    public C(List list, Set set, List list2, Set set2) {
        n.g(list, "allDependencies");
        n.g(set, "modulesWhoseInternalsAreVisible");
        n.g(list2, "directExpectedByDependencies");
        n.g(set2, "allExpectedByDependencies");
        this.f43841a = list;
        this.f43842b = set;
        this.f43843c = list2;
        this.f43844d = set2;
    }

    @Override // p293ub.B
    public List a() {
        return this.f43841a;
    }

    @Override // p293ub.B
    public List b() {
        return this.f43843c;
    }

    @Override // p293ub.B
    public Set c() {
        return this.f43842b;
    }
}
