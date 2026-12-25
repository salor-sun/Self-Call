package p344y6;

import W0.h;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f45739a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f45740b = new HashMap();

    private c() {
    }

    private final int a(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        f45740b.put(str, Integer.valueOf(identifier));
        return identifier;
    }

    public static final synchronized void b() {
        f45740b.clear();
    }

    public static final Drawable c(Context context, String str) {
        n.g(context, "context");
        int iD = d(context, str);
        if (iD > 0) {
            return h.f(context.getResources(), iD, null);
        }
        return null;
    }

    public static final int d(Context context, String str) {
        n.g(context, "context");
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        String strH = q.H(lowerCase, "-", "_", false, 4, null);
        try {
            return Integer.parseInt(strH);
        } catch (NumberFormatException unused) {
            synchronized (f45739a) {
                try {
                    Integer num = (Integer) f45740b.get(strH);
                    return num != null ? num.intValue() : f45739a.a(context, strH);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final Uri e(Context context, String str) {
        n.g(context, "context");
        int iD = d(context, str);
        if (iD > 0) {
            Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(iD)).build();
            n.d(uriBuild);
            return uriBuild;
        }
        Uri uri = Uri.EMPTY;
        n.d(uri);
        return uri;
    }
}
