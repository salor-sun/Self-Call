package p278ta;

import Ma.D;
import Xa.b;
import Xa.c;
import android.content.ContentResolver;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final void a(ContentResolver contentResolver, Uri uri, Uri uri2) throws IOException {
        n.g(contentResolver, "<this>");
        n.g(uri, "from");
        n.g(uri2, "to");
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri2);
            if (inputStreamOpenInputStream != null && outputStreamOpenOutputStream != null) {
                try {
                    b.b(inputStreamOpenInputStream, outputStreamOpenOutputStream, 0, 2, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            D d10 = D.f10906a;
            c.a(outputStreamOpenOutputStream, null);
            c.a(inputStreamOpenInputStream, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                c.a(inputStreamOpenInputStream, th3);
                throw th4;
            }
        }
    }
}
