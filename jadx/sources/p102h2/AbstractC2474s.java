package p102h2;

import D1.J;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.EOFException;

/* JADX INFO: renamed from: h2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2474s {
    public static void a(boolean z10, String str) throws J {
        if (!z10) {
            throw J.a(str, null);
        }
    }

    public static int b(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static boolean c(InterfaceC2473q interfaceC2473q, byte[] bArr, int i10, int i11, boolean z10) throws EOFException {
        try {
            return interfaceC2473q.c(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int d(InterfaceC2473q interfaceC2473q, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int iL = interfaceC2473q.l(bArr, i10 + i12, i11 - i12);
            if (iL == -1) {
                break;
            }
            i12 += iL;
        }
        return i12;
    }

    public static boolean e(InterfaceC2473q interfaceC2473q, byte[] bArr, int i10, int i11) {
        try {
            interfaceC2473q.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean f(InterfaceC2473q interfaceC2473q, int i10) {
        try {
            interfaceC2473q.m(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
