package J3;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f7811a;

    public static class b extends a {

        class a implements d {
            a() {
            }

            @Override // J3.g.d
            public Class a() {
                return ParcelFileDescriptor.class;
            }

            @Override // J3.g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // J3.g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    public interface d {
        Class a();

        void b(Object obj);

        Object c(File file);
    }

    public static class e extends a {

        class a implements d {
            a() {
            }

            @Override // J3.g.d
            public Class a() {
                return InputStream.class;
            }

            @Override // J3.g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // J3.g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public g(d dVar) {
        this.f7811a = dVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(File file, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(file), new c(file, this.f7811a));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(File file) {
        return true;
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f7812a;

        public a(d dVar) {
            this.f7812a = dVar;
        }

        @Override // J3.o
        public final n c(r rVar) {
            return new g(this.f7812a);
        }

        @Override // J3.o
        public final void e() {
        }
    }

    private static final class c implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final File f7813q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final d f7814r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f7815s;

        c(File file, d dVar) {
            this.f7813q = file;
            this.f7814r = dVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f7814r.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            Object obj = this.f7815s;
            if (obj != null) {
                try {
                    this.f7814r.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objC = this.f7814r.c(this.f7813q);
                this.f7815s = objC;
                aVar.e(objC);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e10);
                }
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
