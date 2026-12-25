package p070ec;

import Sb.p;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class G implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f34652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p f34653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final EnumC2362d f34654s;

    public G(K k10, p pVar, EnumC2362d enumC2362d) {
        this.f34652q = k10;
        this.f34653r = pVar;
        this.f34654s = enumC2362d;
    }

    @Override // p012ab.a
    public Object invoke() {
        return K.p(this.f34652q, this.f34653r, this.f34654s);
    }
}
