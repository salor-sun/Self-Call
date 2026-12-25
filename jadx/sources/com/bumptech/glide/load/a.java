package com.bumptech.glide.load;

import M3.y;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a, reason: collision with other inner class name */
    class C0385a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f28410a;

        C0385a(InputStream inputStream) {
            this.f28410a = inputStream;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.c(this.f28410a);
            } finally {
                this.f28410a.reset();
            }
        }
    }

    class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f28411a;

        b(ByteBuffer byteBuffer) {
            this.f28411a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.b(this.f28411a);
            } finally {
                Z3.a.d(this.f28411a);
            }
        }
    }

    class c implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f28412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G3.b f28413b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, G3.b bVar) {
            this.f28412a = parcelFileDescriptorRewinder;
            this.f28413b = bVar;
        }

        @Override // com.bumptech.glide.load.a.h
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
            y yVar = null;
            try {
                y yVar2 = new y(new FileInputStream(this.f28412a.a().getFileDescriptor()), this.f28413b);
                try {
                    ImageHeaderParser.ImageType imageTypeC = imageHeaderParser.c(yVar2);
                    yVar2.e();
                    this.f28412a.a();
                    return imageTypeC;
                } catch (Throwable th) {
                    th = th;
                    yVar = yVar2;
                    if (yVar != null) {
                        yVar.e();
                    }
                    this.f28412a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f28414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G3.b f28415b;

        d(ByteBuffer byteBuffer, G3.b bVar) {
            this.f28414a = byteBuffer;
            this.f28415b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.d(this.f28414a, this.f28415b);
            } finally {
                Z3.a.d(this.f28414a);
            }
        }
    }

    class e implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f28416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G3.b f28417b;

        e(InputStream inputStream, G3.b bVar) {
            this.f28416a = inputStream;
            this.f28417b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.a(this.f28416a, this.f28417b);
            } finally {
                this.f28416a.reset();
            }
        }
    }

    class f implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f28418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G3.b f28419b;

        f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, G3.b bVar) {
            this.f28418a = parcelFileDescriptorRewinder;
            this.f28419b = bVar;
        }

        @Override // com.bumptech.glide.load.a.g
        public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
            y yVar = null;
            try {
                y yVar2 = new y(new FileInputStream(this.f28418a.a().getFileDescriptor()), this.f28419b);
                try {
                    int iA = imageHeaderParser.a(yVar2, this.f28419b);
                    yVar2.e();
                    this.f28418a.a();
                    return iA;
                } catch (Throwable th) {
                    th = th;
                    yVar = yVar2;
                    if (yVar != null) {
                        yVar.e();
                    }
                    this.f28418a.a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private interface g {
        int a(ImageHeaderParser imageHeaderParser);
    }

    private interface h {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser);
    }

    public static int a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, G3.b bVar) {
        return d(list, new f(parcelFileDescriptorRewinder, bVar));
    }

    public static int b(List list, InputStream inputStream, G3.b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new y(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return d(list, new e(inputStream, bVar));
    }

    public static int c(List list, ByteBuffer byteBuffer, G3.b bVar) {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new d(byteBuffer, bVar));
    }

    private static int d(List list, g gVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iA = gVar.a((ImageHeaderParser) list.get(i10));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, G3.b bVar) {
        return h(list, new c(parcelFileDescriptorRewinder, bVar));
    }

    public static ImageHeaderParser.ImageType f(List list, InputStream inputStream, G3.b bVar) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new y(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return h(list, new C0385a(inputStream));
    }

    public static ImageHeaderParser.ImageType g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : h(list, new b(byteBuffer));
    }

    private static ImageHeaderParser.ImageType h(List list, h hVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageHeaderParser.ImageType imageTypeA = hVar.a((ImageHeaderParser) list.get(i10));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
