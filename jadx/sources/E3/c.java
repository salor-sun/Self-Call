package E3;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f4557q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f4558r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InputStream f4559s;

    static class a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f4560b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f4561a;

        a(ContentResolver contentResolver) {
            this.f4561a = contentResolver;
        }

        @Override // E3.d
        public Cursor a(Uri uri) {
            return this.f4561a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f4560b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f4562b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f4563a;

        b(ContentResolver contentResolver) {
            this.f4563a = contentResolver;
        }

        @Override // E3.d
        public Cursor a(Uri uri) {
            return this.f4563a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f4562b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    c(Uri uri, e eVar) {
        this.f4557q = uri;
        this.f4558r = eVar;
    }

    private static c c(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.c.d(context).k().g(), dVar, com.bumptech.glide.c.d(context).f(), context.getContentResolver()));
    }

    public static c e(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws Throwable {
        InputStream inputStreamD = this.f4558r.d(this.f4557q);
        int iA = inputStreamD != null ? this.f4558r.a(this.f4557q) : -1;
        return iA != -1 ? new g(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f4559s;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public D3.a d() {
        return D3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void f(h hVar, com.bumptech.glide.load.data.d.a aVar) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.f4559s = inputStreamH;
            aVar.e(inputStreamH);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e10);
            }
            aVar.c(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
