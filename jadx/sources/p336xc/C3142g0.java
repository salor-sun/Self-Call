package p336xc;

/* JADX INFO: renamed from: xc.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3142g0 implements InterfaceC3163r0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f45357q;

    public C3142g0(boolean z10) {
        this.f45357q = z10;
    }

    @Override // p336xc.InterfaceC3163r0
    public boolean b() {
        return this.f45357q;
    }

    @Override // p336xc.InterfaceC3163r0
    public H0 c() {
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(b() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
