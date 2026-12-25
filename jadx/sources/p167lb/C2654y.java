package p167lb;

import p012ab.a;
import p251rb.InterfaceC2928b;

/* JADX INFO: renamed from: lb.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2654y implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC2928b f39139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f39140r;

    public C2654y(InterfaceC2928b interfaceC2928b, int i10) {
        this.f39139q = interfaceC2928b;
        this.f39140r = i10;
    }

    @Override // p012ab.a
    public Object invoke() {
        return A.I(this.f39139q, this.f39140r);
    }
}
