package p075f3;

import Gc.h;
import Qa.e;
import Sa.d;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.util.Size;
import p026bb.z;
import p061e3.r;
import p061e3.u;
import p229q3.g;
import p229q3.i;
import p229q3.o;
import p313w3.AbstractC3091b;
import p313w3.p;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC2406m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageDecoder.Source f35422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AutoCloseable f35423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f35424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f35425d;

    public static final class a implements InterfaceC2406m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f35426a;

        public a(h hVar) {
            this.f35426a = hVar;
        }

        private final boolean b(o oVar) {
            Bitmap.Config configG = i.g(oVar);
            return configG == Bitmap.Config.ARGB_8888 || configG == Bitmap.Config.HARDWARE;
        }

        @Override // p075f3.InterfaceC2406m.a
        public InterfaceC2406m a(p103h3.o oVar, o oVar2, r rVar) {
            ImageDecoder.Source sourceB;
            if (b(oVar2) && (sourceB = S.b(oVar.c(), oVar2, false)) != null) {
                return new I(sourceB, oVar.c(), oVar2, this.f35426a);
            }
            return null;
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f35427t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f35428u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f35429v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f35431x;

        b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35429v = obj;
            this.f35431x |= Integer.MIN_VALUE;
            return I.this.a(this);
        }
    }

    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f35433b;

        public c(z zVar) {
            this.f35433b = zVar;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jB = C2405l.b(width, height, I.this.f35424c.k(), I.this.f35424c.j(), g.c(I.this.f35424c));
            int iC = p.c(jB);
            int iD = p.d(jB);
            if (width > 0 && height > 0 && (width != iC || height != iD)) {
                double d10 = C2405l.d(width, height, iC, iD, I.this.f35424c.j());
                z zVar = this.f35433b;
                boolean z10 = d10 < 1.0d;
                zVar.f27359q = z10;
                if (z10 || I.this.f35424c.i() == p243r3.c.EXACT) {
                    imageDecoder.setTargetSize(p055db.a.b(((double) width) * d10), p055db.a.b(d10 * ((double) height)));
                }
            }
            I.this.e(imageDecoder);
        }
    }

    public I(ImageDecoder.Source source, AutoCloseable autoCloseable, o oVar, h hVar) {
        this.f35422a = source;
        this.f35423b = autoCloseable;
        this.f35424c = oVar;
        this.f35425d = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder$OnPartialImageListener() { // from class: f3.H
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return I.f(decodeException);
            }
        });
        imageDecoder.setAllocator(AbstractC3091b.d(i.g(this.f35424c)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!i.e(this.f35424c) ? 1 : 0);
        if (i.i(this.f35424c) != null) {
            imageDecoder.setTargetColorSpace(i.i(this.f35424c));
        }
        imageDecoder.setUnpremultipliedRequired(!i.k(this.f35424c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p075f3.InterfaceC2406m
    public Object a(e eVar) {
        b bVar;
        I i10;
        h hVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i11 = bVar.f35431x;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f35431x = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f35429v;
        Object objE = Ra.b.e();
        int i12 = bVar.f35431x;
        if (i12 == 0) {
            Ma.r.b(obj);
            h hVar2 = this.f35425d;
            bVar.f35427t = this;
            bVar.f35428u = hVar2;
            bVar.f35431x = 1;
            if (hVar2.b(bVar) == objE) {
                return objE;
            }
            i10 = this;
            hVar = hVar2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) bVar.f35428u;
            i10 = (I) bVar.f35427t;
            Ma.r.b(obj);
        }
        try {
            AutoCloseable autoCloseable = i10.f35423b;
            try {
                z zVar = new z();
                C2404k c2404k = new C2404k(u.d(ImageDecoder.decodeBitmap(i10.f35422a, A.a(i10.new c(zVar))), false, 1, null), zVar.f27359q);
                Ya.a.a(autoCloseable, null);
                hVar.a();
                return c2404k;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ya.a.a(autoCloseable, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            hVar.a();
            throw th3;
        }
    }
}
