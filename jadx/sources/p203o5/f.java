package p203o5;

import android.graphics.Bitmap;
import p188n4.a;
import p188n4.h;

/* JADX INFO: loaded from: classes.dex */
public interface f extends d {
    static f L(Bitmap bitmap, h hVar, p pVar, int i10, int i11) {
        return b.Y() ? new b(bitmap, hVar, pVar, i10, i11) : new i(bitmap, hVar, pVar, i10, i11);
    }

    static f L0(a aVar, p pVar, int i10, int i11) {
        return b.Y() ? new b(aVar, pVar, i10, i11) : new i(aVar, pVar, i10, i11);
    }

    static f N(Bitmap bitmap, h hVar, p pVar, int i10) {
        return L(bitmap, hVar, pVar, i10, 0);
    }

    static f r(a aVar, p pVar, int i10) {
        return L0(aVar, pVar, i10, 0);
    }

    a A();

    int i0();

    int u0();
}
