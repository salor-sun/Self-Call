package K3;

import D3.h;
import J3.n;
import J3.o;
import J3.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f8252a;

    public g(n nVar) {
        this.f8252a = nVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(URL url, int i10, int i11, h hVar) {
        return this.f8252a.a(new J3.h(url), i10, i11, hVar);
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(URL url) {
        return true;
    }

    public static class a implements o {
        @Override // J3.o
        public n c(r rVar) {
            return new g(rVar.d(J3.h.class, InputStream.class));
        }

        @Override // J3.o
        public void e() {
        }
    }
}
