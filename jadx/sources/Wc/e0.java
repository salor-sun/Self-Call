package Wc;

import java.util.concurrent.locks.ReentrantLock;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 {
    public static final byte[] a(String str) {
        p026bb.n.g(str, "<this>");
        byte[] bytes = str.getBytes(C3086d.f44783b);
        p026bb.n.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static final ReentrantLock b() {
        return new ReentrantLock();
    }

    public static final String c(byte[] bArr) {
        p026bb.n.g(bArr, "<this>");
        return new String(bArr, C3086d.f44783b);
    }
}
