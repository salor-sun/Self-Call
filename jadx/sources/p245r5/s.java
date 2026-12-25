package p245r5;

import android.graphics.Bitmap;
import java.util.Set;
import p026bb.n;
import p132j4.m;

/* JADX INFO: loaded from: classes.dex */
public final class s implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f42399a;

    public s() {
        Set setB = m.b();
        n.f(setB, "newIdentityHashSet(...)");
        this.f42399a = setB;
    }

    @Override // p174m4.f
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
        n.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f42399a.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // p174m4.f, p188n4.h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        n.g(bitmap, "value");
        this.f42399a.remove(bitmap);
        bitmap.recycle();
    }
}
