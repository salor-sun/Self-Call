package p329x5;

import android.graphics.Bitmap;
import p026bb.n;
import p188n4.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f45185a = new b();

    private b() {
    }

    public static final boolean a(a aVar, a aVar2) {
        if (aVar == null || aVar2 == null) {
            return false;
        }
        Object objM = aVar2.M();
        n.f(objM, "get(...)");
        Bitmap bitmap = (Bitmap) objM;
        if (aVar.a()) {
            bitmap.setHasAlpha(true);
        }
        aVar.b(bitmap);
        return true;
    }
}
