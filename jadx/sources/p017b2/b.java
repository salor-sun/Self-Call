package p017b2;

import E2.i;
import E2.j;
import E2.r;

/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f26475p;

    public b(String str, r rVar) {
        super(str);
        this.f26475p = rVar;
    }

    @Override // E2.i
    protected j C(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f26475p.reset();
        }
        return this.f26475p.a(bArr, 0, i10);
    }
}
