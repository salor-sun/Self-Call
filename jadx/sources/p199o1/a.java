package p199o1;

import android.content.Context;
import android.net.Uri;
import p030c1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f40366a;

    a(a aVar) {
        this.f40366a = aVar;
    }

    public static a g(Context context, Uri uri) {
        return new f(null, context, uri);
    }

    public static a h(Context context, Uri uri) {
        String strC = c.c(uri);
        if (c.d(context, uri)) {
            strC = c.b(uri);
        }
        if (strC == null) {
            throw new IllegalArgumentException("Could not get document ID from Uri: " + uri);
        }
        Uri uriA = c.a(uri, strC);
        if (uriA != null) {
            return new g(null, context, uriA);
        }
        throw new NullPointerException("Failed to build documentUri from a tree: " + uri);
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract a c(String str);

    public abstract a d(String str, String str2);

    public abstract boolean e();

    public abstract boolean f();

    public abstract String i();

    public abstract String j();

    public abstract Uri k();

    public abstract boolean l();

    public abstract boolean m();

    public abstract long n();

    public abstract long o();

    public abstract a[] p();
}
