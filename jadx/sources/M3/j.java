package M3;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class j extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f9571b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(D3.f.f3440a);

    @Override // D3.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f9571b);
    }

    @Override // M3.g
    protected Bitmap c(G3.d dVar, Bitmap bitmap, int i10, int i11) {
        return B.b(dVar, bitmap, i10, i11);
    }

    @Override // D3.f
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // D3.f
    public int hashCode() {
        return -670243078;
    }
}
