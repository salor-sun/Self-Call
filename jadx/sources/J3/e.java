package J3;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f7795a;

    public interface a {
        Class a();

        void b(Object obj);

        Object c(String str);
    }

    public e(a aVar) {
        this.f7795a = aVar;
    }

    @Override // J3.n
    public n.a a(Object obj, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(obj), new b(obj.toString(), this.f7795a));
    }

    @Override // J3.n
    public boolean b(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    private static final class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f7796q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final a f7797r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Object f7798s;

        b(String str, a aVar) {
            this.f7796q = str;
            this.f7797r = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f7797r.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f7797r.b(this.f7798s);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return D3.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            try {
                Object objC = this.f7797r.c(this.f7796q);
                this.f7798s = objC;
                aVar.e(objC);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    public static final class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f7799a = new a();

        class a implements a {
            a() {
            }

            @Override // J3.e.a
            public Class a() {
                return InputStream.class;
            }

            @Override // J3.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // J3.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // J3.o
        public n c(r rVar) {
            return new e(this.f7799a);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
