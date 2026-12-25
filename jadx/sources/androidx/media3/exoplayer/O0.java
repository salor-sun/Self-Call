package androidx.media3.exoplayer;

import D1.C0739v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public interface O0 {

    public interface a {
        void a(N0 n10);
    }

    static int B(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    static int E(int i10) {
        return i10 & 64;
    }

    static int R(int i10) {
        return i10 & 7;
    }

    static int k(int i10) {
        return i10 & 384;
    }

    static boolean l(int i10, boolean z10) {
        int iR = R(i10);
        if (iR != 4) {
            return z10 && iR == 3;
        }
        return true;
    }

    static int o(int i10, int i11, int i12, int i13, int i14) {
        return B(i10, i11, i12, i13, i14, 0);
    }

    static int p(int i10, int i11, int i12, int i13) {
        return B(i10, i11, i12, 0, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, i13);
    }

    static int q(int i10) {
        return i10 & 32;
    }

    static int s(int i10) {
        return i10 & 24;
    }

    static int t(int i10) {
        return p(i10, 0, 0, 0);
    }

    static int x(int i10) {
        return i10 & 3584;
    }

    void H(a aVar);

    int L();

    int b(C0739v c0739v);

    int d();

    String getName();

    void h();
}
