package p070ec;

import Sb.p;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class E implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f34646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p f34647r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final EnumC2362d f34648s;

    public E(K k10, p pVar, EnumC2362d enumC2362d) {
        this.f34646q = k10;
        this.f34647r = pVar;
        this.f34648s = enumC2362d;
    }

    @Override // p012ab.a
    public Object invoke() {
        return K.k(this.f34646q, this.f34647r, this.f34648s);
    }
}
