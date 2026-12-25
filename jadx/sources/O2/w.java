package O2;

import G1.AbstractC0879a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f12232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12233e;

    public w(int i10, int i11) {
        this.f12229a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f12232d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i10, int i11) {
        if (this.f12230b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f12232d;
            int length = bArr2.length;
            int i13 = this.f12233e;
            if (length < i13 + i12) {
                this.f12232d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f12232d, this.f12233e, i12);
            this.f12233e += i12;
        }
    }

    public boolean b(int i10) {
        if (!this.f12230b) {
            return false;
        }
        this.f12233e -= i10;
        this.f12230b = false;
        this.f12231c = true;
        return true;
    }

    public boolean c() {
        return this.f12231c;
    }

    public void d() {
        this.f12230b = false;
        this.f12231c = false;
    }

    public void e(int i10) {
        AbstractC0879a.g(!this.f12230b);
        boolean z10 = i10 == this.f12229a;
        this.f12230b = z10;
        if (z10) {
            this.f12233e = 3;
            this.f12231c = false;
        }
    }
}
