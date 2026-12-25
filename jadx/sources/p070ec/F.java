package p070ec;

import Lb.o;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class F implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f34649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f34650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final o f34651s;

    public F(K k10, boolean z10, o oVar) {
        this.f34649q = k10;
        this.f34650r = z10;
        this.f34651s = oVar;
    }

    @Override // p012ab.a
    public Object invoke() {
        return K.n(this.f34649q, this.f34650r, this.f34651s);
    }
}
