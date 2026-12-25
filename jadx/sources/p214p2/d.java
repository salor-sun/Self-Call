package p214p2;

import G1.AbstractC0879a;
import p102h2.InterfaceC2473q;
import p102h2.z;

/* JADX INFO: loaded from: classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f41044b;

    public d(InterfaceC2473q interfaceC2473q, long j10) {
        super(interfaceC2473q);
        AbstractC0879a.a(interfaceC2473q.getPosition() >= j10);
        this.f41044b = j10;
    }

    @Override // p102h2.z, p102h2.InterfaceC2473q
    public long getLength() {
        return super.getLength() - this.f41044b;
    }

    @Override // p102h2.z, p102h2.InterfaceC2473q
    public long getPosition() {
        return super.getPosition() - this.f41044b;
    }

    @Override // p102h2.z, p102h2.InterfaceC2473q
    public long j() {
        return super.j() - this.f41044b;
    }
}
