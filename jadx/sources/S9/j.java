package S9;

import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final String a(String str) {
        n.g(str, "eventName");
        if (!q.N(str, "on", false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(2);
        n.f(strSubstring, "substring(...)");
        return "top" + strSubstring;
    }
}
