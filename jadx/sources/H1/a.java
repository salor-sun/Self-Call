package H1;

import G1.H;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6530c;

    private a(int i10, int i11, String str) {
        this.f6528a = i10;
        this.f6529b = i11;
        this.f6530c = str;
    }

    public static a a(H h10) {
        String str;
        h10.c0(2);
        int iM = h10.M();
        int i10 = iM >> 1;
        int iM2 = ((h10.M() >> 3) & 31) | ((iM & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i10 < 10 ? ".0" : ".");
        sb2.append(i10);
        sb2.append(iM2 < 10 ? ".0" : ".");
        sb2.append(iM2);
        return new a(i10, iM2, sb2.toString());
    }
}
