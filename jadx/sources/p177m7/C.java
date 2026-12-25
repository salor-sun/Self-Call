package p177m7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class C extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f39343c;

    C(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f39343c = bArr;
    }

    @Override // p177m7.B
    final byte[] x() {
        return this.f39343c;
    }
}
