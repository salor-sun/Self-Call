package p354z2;

import G1.H;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f45996a = new H(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45997b;

    private long a(InterfaceC2473q interfaceC2473q) {
        int i10 = 0;
        interfaceC2473q.o(this.f45996a.f(), 0, 1);
        int i11 = this.f45996a.f()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        interfaceC2473q.o(this.f45996a.f(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f45996a.f()[i10] & 255) + (i14 << 8);
        }
        this.f45997b += i13 + 1;
        return i14;
    }

    public boolean b(InterfaceC2473q interfaceC2473q) {
        long length = interfaceC2473q.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        interfaceC2473q.o(this.f45996a.f(), 0, 4);
        long jO = this.f45996a.O();
        this.f45997b = 4;
        while (jO != 440786851) {
            int i11 = this.f45997b + 1;
            this.f45997b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC2473q.o(this.f45996a.f(), 0, 1);
            jO = ((jO << 8) & (-256)) | ((long) (this.f45996a.f()[0] & 255));
        }
        long jA = a(interfaceC2473q);
        long j11 = this.f45997b;
        if (jA != Long.MIN_VALUE && (length == -1 || j11 + jA < length)) {
            while (true) {
                int i12 = this.f45997b;
                long j12 = j11 + jA;
                if (i12 < j12) {
                    if (a(interfaceC2473q) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(interfaceC2473q);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i13 = (int) jA2;
                        interfaceC2473q.k(i13);
                        this.f45997b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
        }
        return false;
    }
}
