package I2;

import G1.AbstractC0879a;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7495f;

    private a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f7490a = i10;
        this.f7491b = i11;
        this.f7492c = i12;
        this.f7493d = i13;
        this.f7494e = i14;
        this.f7495f = i15;
    }

    public static a a(String str) {
        AbstractC0879a.a(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strE = p009a8.b.e(strArrSplit[i15].trim());
            strE.getClass();
            switch (strE) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "layer":
                    i10 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new a(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}
