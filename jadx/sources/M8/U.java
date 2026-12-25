package M8;

import com.android.billingclient.api.C1995e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U {
    public static final T a(T.C1047c c1047c, int i10, String str) {
        p026bb.n.g(c1047c, "<this>");
        return b(c1047c, i10, str, null);
    }

    public static final T b(T.C1047c c1047c, int i10, String str, G1 g10) {
        T yVar;
        p026bb.n.g(c1047c, "<this>");
        if (i10 == -3) {
            yVar = new T.y(str);
        } else if (i10 == -2) {
            yVar = new T.f(str);
        } else if (i10 == -1) {
            yVar = new T.x(str);
        } else if (i10 != 12) {
            switch (i10) {
                case 1:
                    yVar = new T.D(str);
                    break;
                case 2:
                    yVar = new T.z(str);
                    break;
                case 3:
                    yVar = new T.C1046b(str);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    yVar = new T.k(str);
                    break;
                case 5:
                    yVar = new T.C1048d(str);
                    break;
                case 6:
                    yVar = new T.C1045a(str);
                    break;
                case 7:
                    yVar = new T.i(str);
                    break;
                case 8:
                    yVar = new T.j(str);
                    break;
                default:
                    yVar = new T.C(str);
                    break;
            }
        } else {
            yVar = new T.n(str);
        }
        return yVar.j(g10);
    }

    public static final T c(C1995e c1995e) {
        p026bb.n.g(c1995e, "<this>");
        return b(T.f9919t, c1995e.c(), c1995e.a(), P8.c.b(c1995e.b()));
    }
}
