package G8;

/* JADX INFO: loaded from: classes2.dex */
final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6401a = 3;

    private final boolean b(int i10) {
        return i10 % 10 == 1;
    }

    private final void c() {
        int i10 = this.f6401a + 2;
        this.f6401a = i10;
        if (b(i10)) {
            this.f6401a += 2;
        }
    }

    @Override // G8.f
    public int a() {
        int i10 = this.f6401a;
        c();
        return i10;
    }
}
