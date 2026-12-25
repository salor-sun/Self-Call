package G1;

import android.net.Uri;

/* JADX INFO: renamed from: G1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0885g {
    default com.google.common.util.concurrent.o a(D1.G g10) {
        byte[] bArr = g10.f2869k;
        if (bArr != null) {
            return c(bArr);
        }
        Uri uri = g10.f2871m;
        if (uri != null) {
            return b(uri);
        }
        return null;
    }

    com.google.common.util.concurrent.o b(Uri uri);

    com.google.common.util.concurrent.o c(byte[] bArr);
}
