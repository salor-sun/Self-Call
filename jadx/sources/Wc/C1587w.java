package Wc;

import java.io.RandomAccessFile;

/* JADX INFO: renamed from: Wc.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1587w extends AbstractC1578m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final RandomAccessFile f18405u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1587w(boolean z10, RandomAccessFile randomAccessFile) {
        super(z10);
        p026bb.n.g(randomAccessFile, "randomAccessFile");
        this.f18405u = randomAccessFile;
    }

    @Override // Wc.AbstractC1578m
    protected synchronized void o() {
        this.f18405u.close();
    }

    @Override // Wc.AbstractC1578m
    protected synchronized int s(long j10, byte[] bArr, int i10, int i11) {
        p026bb.n.g(bArr, "array");
        this.f18405u.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.f18405u.read(bArr, i10, i11 - i12);
            if (i13 == -1) {
                if (i12 != 0) {
                    break;
                }
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }

    @Override // Wc.AbstractC1578m
    protected synchronized long u() {
        return this.f18405u.length();
    }
}
