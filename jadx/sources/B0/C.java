package B0;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static final y a() {
        return Build.VERSION.SDK_INT >= 28 ? new A() : new B();
    }

    public static final String b(String str, r rVar) {
        int iL = rVar.l() / 100;
        if (iL >= 0 && iL < 2) {
            return str + "-thin";
        }
        if (2 <= iL && iL < 4) {
            return str + "-light";
        }
        if (iL == 4) {
            return str;
        }
        if (iL == 5) {
            return str + "-medium";
        }
        if ((6 <= iL && iL < 8) || 8 > iL || iL >= 11) {
            return str;
        }
        return str + "-black";
    }
}
