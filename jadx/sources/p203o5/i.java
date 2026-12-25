package p203o5;

import android.graphics.Bitmap;
import p188n4.a;
import p188n4.h;

/* JADX INFO: loaded from: classes.dex */
class i extends b {
    protected i(a aVar, p pVar, int i10, int i11) {
        super(aVar, pVar, i10, i11);
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        p146k4.a.K("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    protected i(Bitmap bitmap, h hVar, p pVar, int i10, int i11) {
        super(bitmap, hVar, pVar, i10, i11);
    }
}
