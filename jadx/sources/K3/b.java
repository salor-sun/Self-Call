package K3;

import D3.h;
import J3.n;
import J3.o;
import J3.r;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8231a;

    public b(Context context) {
        this.f8231a = context.getApplicationContext();
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, h hVar) {
        if (E3.b.e(i10, i11)) {
            return new n.a(new Y3.c(uri), E3.c.e(this.f8231a, uri));
        }
        return null;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return E3.b.b(uri);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8232a;

        public a(Context context) {
            this.f8232a = context;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new b(this.f8232a);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
