package p091g5;

import android.graphics.Bitmap;
import p188n4.h;

/* JADX INFO: loaded from: classes.dex */
public class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f35819a;

    private f() {
    }

    public static f b() {
        if (f35819a == null) {
            f35819a = new f();
        }
        return f35819a;
    }

    @Override // p188n4.h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }
}
