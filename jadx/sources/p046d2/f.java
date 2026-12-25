package p046d2;

import G1.O;
import I1.n;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p009a8.f f34109a = p009a8.f.g(",");

    public static final class a {
        public abstract f a();

        public abstract a b(long j10);

        public abstract a c(String str);

        public abstract a d(String str);

        public abstract a e(String str);
    }

    public static Uri b(Uri uri) {
        return uri.getQueryParameter("CMCD") != null ? O.e(uri, "CMCD") : uri;
    }

    public abstract n a(n nVar);
}
