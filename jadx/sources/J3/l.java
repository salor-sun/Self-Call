package J3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7833a;

    public l(Context context) {
        this.f7833a = context;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(uri), new b(this.f7833a, uri));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return E3.b.c(uri);
    }

    public static final class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7834a;

        public a(Context context) {
            this.f7834a = context;
        }

        @Override // J3.o
        public n c(r rVar) {
            return new l(this.f7834a);
        }

        @Override // J3.o
        public void e() {
        }
    }

    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String[] f7835s = {"_data"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Context f7836q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Uri f7837r;

        b(Context context, Uri uri) {
            this.f7836q = context;
            this.f7837r = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            Cursor cursorQuery = this.f7836q.getContentResolver().query(this.f7837r, f7835s, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.e(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f7837r));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
