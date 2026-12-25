package androidx.fragment.app;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
final class C extends Writer {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f23806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private StringBuilder f23807r = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    C(String str) {
        this.f23806q = str;
    }

    private void a() {
        if (this.f23807r.length() > 0) {
            Log.d(this.f23806q, this.f23807r.toString());
            StringBuilder sb2 = this.f23807r;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f23807r.append(c10);
            }
        }
    }
}
