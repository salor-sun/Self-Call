package K3;

import D3.h;
import J3.n;
import J3.o;
import J3.r;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f8236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f8237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f8238d;

    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: K3.d$d, reason: collision with other inner class name */
    private static final class C0127d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String[] f8241A = {"_data"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Context f8242q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final n f8243r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final n f8244s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Uri f8245t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f8246u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f8247v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final h f8248w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final Class f8249x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private volatile boolean f8250y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d f8251z;

        C0127d(Context context, n nVar, n nVar2, Uri uri, int i10, int i11, h hVar, Class cls) {
            this.f8242q = context.getApplicationContext();
            this.f8243r = nVar;
            this.f8244s = nVar2;
            this.f8245t = uri;
            this.f8246u = i10;
            this.f8247v = i11;
            this.f8248w = hVar;
            this.f8249x = cls;
        }

        private n.a c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f8243r.a(h(this.f8245t), this.f8246u, this.f8247v, this.f8248w);
            }
            if (E3.b.a(this.f8245t)) {
                return this.f8244s.a(this.f8245t, this.f8246u, this.f8247v, this.f8248w);
            }
            return this.f8244s.a(g() ? MediaStore.setRequireOriginal(this.f8245t) : this.f8245t, this.f8246u, this.f8247v, this.f8248w);
        }

        private com.bumptech.glide.load.data.d e() {
            n.a aVarC = c();
            if (aVarC != null) {
                return aVarC.f7846c;
            }
            return null;
        }

        private boolean g() {
            return this.f8242q.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f8242q.getContentResolver().query(uri, f8241A, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f8249x;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d dVar = this.f8251z;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f8250y = true;
            com.bumptech.glide.load.data.d dVar = this.f8251z;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                com.bumptech.glide.load.data.d dVarE = e();
                if (dVarE == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f8245t));
                    return;
                }
                this.f8251z = dVarE;
                if (this.f8250y) {
                    cancel();
                } else {
                    dVarE.f(hVar, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.c(e10);
            }
        }
    }

    d(Context context, n nVar, n nVar2, Class cls) {
        this.f8235a = context.getApplicationContext();
        this.f8236b = nVar;
        this.f8237c = nVar2;
        this.f8238d = cls;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, h hVar) {
        return new n.a(new Y3.c(uri), new C0127d(this.f8235a, this.f8236b, this.f8237c, uri, i10, i11, hVar, this.f8238d));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && E3.b.c(uri);
    }

    private static abstract class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f8240b;

        a(Context context, Class cls) {
            this.f8239a = context;
            this.f8240b = cls;
        }

        @Override // J3.o
        public final n c(r rVar) {
            return new d(this.f8239a, rVar.d(File.class, this.f8240b), rVar.d(Uri.class, this.f8240b), this.f8240b);
        }

        @Override // J3.o
        public final void e() {
        }
    }
}
