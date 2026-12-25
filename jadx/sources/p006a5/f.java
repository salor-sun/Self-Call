package p006a5;

import Na.AbstractC1193n;
import Na.N;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f19948a = new f();

    private f() {
    }

    public static final byte[] a(String str) {
        n.g(str, "value");
        try {
            Charset charsetForName = Charset.forName("ASCII");
            n.f(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            n.f(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    public static final boolean b(byte[] bArr, byte[] bArr2, int i10) {
        n.g(bArr, "byteArray");
        n.g(bArr2, "pattern");
        if (bArr2.length + i10 > bArr.length) {
            return false;
        }
        Iterable iterableT = AbstractC1193n.T(bArr2);
        if ((iterableT instanceof Collection) && ((Collection) iterableT).isEmpty()) {
            return true;
        }
        Iterator it = iterableT.iterator();
        while (it.hasNext()) {
            int iNextInt = ((N) it).nextInt();
            if (bArr[i10 + iNextInt] != bArr2[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c(byte[] bArr, byte[] bArr2) {
        n.g(bArr, "byteArray");
        n.g(bArr2, "pattern");
        return b(bArr, bArr2, 0);
    }
}
