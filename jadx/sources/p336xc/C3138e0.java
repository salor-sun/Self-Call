package p336xc;

/* JADX INFO: renamed from: xc.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3138e0 implements InterfaceC3151l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3136d0 f45353a;

    public C3138e0(InterfaceC3136d0 interfaceC3136d0) {
        this.f45353a = interfaceC3136d0;
    }

    @Override // p336xc.InterfaceC3151l
    public void a(Throwable th) {
        this.f45353a.a();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f45353a + ']';
    }
}
