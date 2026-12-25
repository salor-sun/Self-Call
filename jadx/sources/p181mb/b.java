package p181mb;

import java.util.Map;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class b implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f39531q;

    public b(Map map) {
        this.f39531q = map;
    }

    @Override // p012ab.a
    public Object invoke() {
        return Integer.valueOf(f.j(this.f39531q));
    }
}
