package D1;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import G1.AbstractC0899v;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3035f = G1.Y.G0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3036g = G1.Y.G0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0739v[] f3040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3041e;

    public X(C0739v... c0739vArr) {
        this("", c0739vArr);
    }

    public static X b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f3035f);
        return new X(bundle.getString(f3036g, ""), (C0739v[]) (parcelableArrayList == null ? AbstractC1937u.F() : AbstractC0886h.d(new p009a8.e() { // from class: D1.W
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return C0739v.e((Bundle) obj);
            }
        }, parcelableArrayList)).toArray(new C0739v[0]));
    }

    private static void e(String str, String str2, String str3, int i10) {
        AbstractC0899v.e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    private static String f(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int g(int i10) {
        return i10 | 16384;
    }

    private void i() {
        String strF = f(this.f3040d[0].f3346d);
        int iG = g(this.f3040d[0].f3348f);
        int i10 = 1;
        while (true) {
            C0739v[] c0739vArr = this.f3040d;
            if (i10 >= c0739vArr.length) {
                return;
            }
            if (!strF.equals(f(c0739vArr[i10].f3346d))) {
                C0739v[] c0739vArr2 = this.f3040d;
                e("languages", c0739vArr2[0].f3346d, c0739vArr2[i10].f3346d, i10);
                return;
            } else {
                if (iG != g(this.f3040d[i10].f3348f)) {
                    e("role flags", Integer.toBinaryString(this.f3040d[0].f3348f), Integer.toBinaryString(this.f3040d[i10].f3348f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public X a(String str) {
        return new X(str, this.f3040d);
    }

    public C0739v c(int i10) {
        return this.f3040d[i10];
    }

    public int d(C0739v c0739v) {
        int i10 = 0;
        while (true) {
            C0739v[] c0739vArr = this.f3040d;
            if (i10 >= c0739vArr.length) {
                return -1;
            }
            if (c0739v == c0739vArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && X.class == obj.getClass()) {
            X x10 = (X) obj;
            if (this.f3038b.equals(x10.f3038b) && Arrays.equals(this.f3040d, x10.f3040d)) {
                return true;
            }
        }
        return false;
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f3040d.length);
        for (C0739v c0739v : this.f3040d) {
            arrayList.add(c0739v.k());
        }
        bundle.putParcelableArrayList(f3035f, arrayList);
        bundle.putString(f3036g, this.f3038b);
        return bundle;
    }

    public int hashCode() {
        if (this.f3041e == 0) {
            this.f3041e = ((527 + this.f3038b.hashCode()) * 31) + Arrays.hashCode(this.f3040d);
        }
        return this.f3041e;
    }

    public String toString() {
        return this.f3038b + ": " + Arrays.toString(this.f3040d);
    }

    public X(String str, C0739v... c0739vArr) {
        AbstractC0879a.a(c0739vArr.length > 0);
        this.f3038b = str;
        this.f3040d = c0739vArr;
        this.f3037a = c0739vArr.length;
        int iK = I.k(c0739vArr[0].f3357o);
        this.f3039c = iK == -1 ? I.k(c0739vArr[0].f3356n) : iK;
        i();
    }
}
