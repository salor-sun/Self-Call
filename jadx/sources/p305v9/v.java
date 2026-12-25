package p305v9;

import android.content.Context;
import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p026bb.n;
import p308vc.q;
import p344y6.c;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f44760a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f44761b = new LinkedHashMap();

    private v() {
    }

    private final int a(Context context, String str) {
        if (str.length() == 0) {
            return -1;
        }
        Locale locale = Locale.ROOT;
        n.f(locale, "ROOT");
        String lowerCase = str.toLowerCase(locale);
        n.f(lowerCase, "toLowerCase(...)");
        String strH = q.H(lowerCase, "-", "_", false, 4, null);
        synchronized (this) {
            Map map = f44761b;
            Integer num = (Integer) map.get(strH);
            if (num != null) {
                return num.intValue();
            }
            int identifier = context.getResources().getIdentifier(strH, "raw", context.getPackageName());
            map.put(strH, Integer.valueOf(identifier));
            return identifier;
        }
    }

    public final Uri b(Context context, String str) {
        n.g(context, "context");
        n.g(str, "name");
        Uri uriE = c.e(context, str);
        if (!n.c(uriE, Uri.EMPTY)) {
            return uriE;
        }
        int iA = a(context, str);
        if (iA > 0) {
            return new Uri.Builder().scheme("res").path(String.valueOf(iA)).build();
        }
        return null;
    }
}
