package U8;

import Ma.D;
import Na.AbstractC1193n;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final String b(File file) {
        n.g(file, "file");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        D d10 = D.f10906a;
                        Xa.c.a(fileInputStream, null);
                        byte[] bArrDigest = messageDigest.digest();
                        n.f(bArrDigest, "digest(...)");
                        return AbstractC1193n.l0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: U8.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object c(Object obj) {
                                return d.c(((Byte) obj).byteValue());
                            }
                        }, 30, null);
                    }
                    messageDigest.update(bArr, 0, i10);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(fileInputStream, th);
                        throw th2;
                    }
                }
                e.printStackTrace();
                return null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        n.f(str, "format(...)");
        return str;
    }
}
