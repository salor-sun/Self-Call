package Q3;

import Z3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a implements D3.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0196a f13625f = new C0196a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f13626g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f13629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0196a f13630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Q3.b f13631e;

    /* JADX INFO: renamed from: Q3.a$a, reason: collision with other inner class name */
    static class C0196a {
        C0196a() {
        }

        A3.a a(A3.a.InterfaceC0000a interfaceC0000a, A3.c cVar, ByteBuffer byteBuffer, int i10) {
            return new A3.e(interfaceC0000a, cVar, byteBuffer, i10);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f13632a = l.g(0);

        b() {
        }

        synchronized A3.d a(ByteBuffer byteBuffer) {
            A3.d dVar;
            try {
                dVar = (A3.d) this.f13632a.poll();
                if (dVar == null) {
                    dVar = new A3.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVar.p(byteBuffer);
        }

        synchronized void b(A3.d dVar) {
            dVar.a();
            this.f13632a.offer(dVar);
        }
    }

    public a(Context context, List list, G3.d dVar, G3.b bVar) {
        this(context, list, dVar, bVar, f13626g, f13625f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, A3.d dVar, D3.h hVar) {
        StringBuilder sb2;
        long jB = Z3.g.b();
        try {
            A3.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.f13672a) == D3.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                A3.a aVarA = this.f13630d.a(this.f13631e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.f(config);
                aVarA.e();
                Bitmap bitmapD = aVarA.d();
                if (bitmapD == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.f13627a, aVarA, L3.h.c(), i10, i11, bitmapD));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + Z3.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append("Decoded GIF from stream in ");
            sb2.append(Z3.g.a(jB));
            Log.v("BufferGifDecoder", sb2.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + Z3.g.a(jB));
            }
            throw th;
        }
    }

    private static int e(A3.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i10, int i11, D3.h hVar) {
        A3.d dVarA = this.f13629c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, hVar);
        } finally {
            this.f13629c.b(dVarA);
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, D3.h hVar) {
        return !((Boolean) hVar.c(i.f13673b)).booleanValue() && com.bumptech.glide.load.a.g(this.f13628b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List list, G3.d dVar, G3.b bVar, b bVar2, C0196a c0196a) {
        this.f13627a = context.getApplicationContext();
        this.f13628b = list;
        this.f13630d = c0196a;
        this.f13631e = new Q3.b(dVar, bVar);
        this.f13629c = bVar2;
    }
}
