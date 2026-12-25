package M3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface u {

    public static final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f9617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final G3.b f9618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f9619c;

        b(InputStream inputStream, List list, G3.b bVar) {
            this.f9618b = (G3.b) Z3.k.d(bVar);
            this.f9619c = (List) Z3.k.d(list);
            this.f9617a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // M3.u
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f9617a.a(), null, options);
        }

        @Override // M3.u
        public void b() {
            this.f9617a.c();
        }

        @Override // M3.u
        public int c() {
            return com.bumptech.glide.load.a.b(this.f9619c, this.f9617a.a(), this.f9618b);
        }

        @Override // M3.u
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.f9619c, this.f9617a.a(), this.f9618b);
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();

    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f9614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f9615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final G3.b f9616c;

        a(ByteBuffer byteBuffer, List list, G3.b bVar) {
            this.f9614a = byteBuffer;
            this.f9615b = list;
            this.f9616c = bVar;
        }

        private InputStream e() {
            return Z3.a.g(Z3.a.d(this.f9614a));
        }

        @Override // M3.u
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // M3.u
        public int c() {
            return com.bumptech.glide.load.a.c(this.f9615b, Z3.a.d(this.f9614a), this.f9616c);
        }

        @Override // M3.u
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.f9615b, Z3.a.d(this.f9614a));
        }

        @Override // M3.u
        public void b() {
        }
    }

    public static final class c implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final G3.b f9620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f9621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f9622c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, G3.b bVar) {
            this.f9620a = (G3.b) Z3.k.d(bVar);
            this.f9621b = (List) Z3.k.d(list);
            this.f9622c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // M3.u
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f9622c.a().getFileDescriptor(), null, options);
        }

        @Override // M3.u
        public int c() {
            return com.bumptech.glide.load.a.a(this.f9621b, this.f9622c, this.f9620a);
        }

        @Override // M3.u
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.f9621b, this.f9622c, this.f9620a);
        }

        @Override // M3.u
        public void b() {
        }
    }
}
