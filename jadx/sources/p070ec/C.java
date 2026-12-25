package p070ec;

import Lb.o;
import p012ab.a;
import p098gc.N;

/* JADX INFO: loaded from: classes2.dex */
class C implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f34640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final o f34641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final N f34642s;

    public C(K k10, o oVar, N n10) {
        this.f34640q = k10;
        this.f34641r = oVar;
        this.f34642s = n10;
    }

    @Override // p012ab.a
    public Object invoke() {
        return K.v(this.f34640q, this.f34641r, this.f34642s);
    }
}
