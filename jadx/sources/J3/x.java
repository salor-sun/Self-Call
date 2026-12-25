package J3;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class x implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f7883b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f7884a;

    public interface c {
        com.bumptech.glide.load.data.d a(Uri uri);
    }

    public x(c cVar) {
        this.f7884a = cVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(Uri uri, int i10, int i11, D3.h hVar) {
        return new n.a(new Y3.c(uri), this.f7884a.a(uri));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return f7883b.contains(uri.getScheme());
    }

    public static final class a implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f7885a;

        public a(ContentResolver contentResolver) {
            this.f7885a = contentResolver;
        }

        @Override // J3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f7885a, uri);
        }

        @Override // J3.o
        public n c(r rVar) {
            return new x(this);
        }

        @Override // J3.o
        public void e() {
        }
    }

    public static class b implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f7886a;

        public b(ContentResolver contentResolver) {
            this.f7886a = contentResolver;
        }

        @Override // J3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f7886a, uri);
        }

        @Override // J3.o
        public n c(r rVar) {
            return new x(this);
        }

        @Override // J3.o
        public void e() {
        }
    }

    public static class d implements o, c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f7887a;

        public d(ContentResolver contentResolver) {
            this.f7887a = contentResolver;
        }

        @Override // J3.x.c
        public com.bumptech.glide.load.data.d a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f7887a, uri);
        }

        @Override // J3.o
        public n c(r rVar) {
            return new x(this);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
