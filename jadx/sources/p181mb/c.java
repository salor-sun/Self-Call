package p181mb;

import java.util.Map;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class c implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f39532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f39533r;

    public c(Class cls, Map map) {
        this.f39532q = cls;
        this.f39533r = map;
    }

    @Override // p012ab.a
    public Object invoke() {
        return f.l(this.f39532q, this.f39533r);
    }
}
