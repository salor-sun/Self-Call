package p245r5;

import android.graphics.Bitmap;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class r implements i {
    @Override // p174m4.f
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
        n.f(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // p174m4.f, p188n4.h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        n.g(bitmap, "value");
        bitmap.recycle();
    }
}
