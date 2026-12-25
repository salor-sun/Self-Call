package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f23336a = aVar.p(iconCompat.f23336a, 1);
        iconCompat.f23338c = aVar.j(iconCompat.f23338c, 2);
        iconCompat.f23339d = aVar.r(iconCompat.f23339d, 3);
        iconCompat.f23340e = aVar.p(iconCompat.f23340e, 4);
        iconCompat.f23341f = aVar.p(iconCompat.f23341f, 5);
        iconCompat.f23342g = (ColorStateList) aVar.r(iconCompat.f23342g, 6);
        iconCompat.f23344i = aVar.t(iconCompat.f23344i, 7);
        iconCompat.f23345j = aVar.t(iconCompat.f23345j, 8);
        iconCompat.i();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.j(aVar.f());
        int i10 = iconCompat.f23336a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f23338c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f23339d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f23340e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f23341f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f23342g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f23344i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f23345j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
