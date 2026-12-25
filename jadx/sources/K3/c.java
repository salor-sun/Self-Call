package K3;

import D3.h;
import J3.n;
import J3.o;
import J3.r;
import M3.E;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8233a;

    public c(Context context) {
        this.f8233a = context.getApplicationContext();
    }

    private boolean e(h hVar) {
        Long l10 = (Long) hVar.c(E.f9548d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, h hVar) {
        if (E3.b.e(i10, i11) && e(hVar)) {
            return new n.a(new Y3.c(uri), E3.c.g(this.f8233a, uri));
        }
        return null;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return E3.b.d(uri);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8234a;

        public a(Context context) {
            this.f8234a = context;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new c(this.f8234a);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
