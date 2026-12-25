package J3;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class y implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f7888b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f7889a;

    public y(n nVar) {
        this.f7889a = nVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, D3.h hVar) {
        return this.f7889a.a(new h(uri.toString()), i10, i11, hVar);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f7888b.contains(uri.getScheme());
    }

    public static class a implements o {
        @Override // J3.o
        public n c(r rVar) {
            return new y(rVar.d(h.class, InputStream.class));
        }

        @Override // J3.o
        public void e() {
        }
    }
}
