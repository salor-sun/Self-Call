package Y6;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p093g7.InterfaceC2420d;

/* JADX INFO: loaded from: classes2.dex */
abstract class u implements Closeable {

    interface a {
        a a(Context context);

        u build();
    }

    u() {
    }

    abstract InterfaceC2420d a();

    abstract t b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }
}
