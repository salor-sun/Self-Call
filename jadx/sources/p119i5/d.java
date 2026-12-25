package p119i5;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import p132j4.i;
import p175m5.c;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final d f37635m = b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap.Config f37643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bitmap.Config f37644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f37645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorSpace f37646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f37647l;

    public d(e eVar) {
        this.f37636a = eVar.l();
        this.f37637b = eVar.k();
        this.f37638c = eVar.h();
        this.f37639d = eVar.n();
        this.f37640e = eVar.m();
        this.f37641f = eVar.g();
        this.f37642g = eVar.j();
        this.f37643h = eVar.c();
        this.f37644i = eVar.b();
        this.f37645j = eVar.f();
        eVar.d();
        this.f37646k = eVar.e();
        this.f37647l = eVar.i();
    }

    public static d a() {
        return f37635m;
    }

    public static e b() {
        return new e();
    }

    protected i.a c() {
        return i.b(this).a("minDecodeIntervalMs", this.f37636a).a("maxDimensionPx", this.f37637b).c("decodePreviewFrame", this.f37638c).c("useLastFrameForPreview", this.f37639d).c("useEncodedImageForPreview", this.f37640e).c("decodeAllFrames", this.f37641f).c("forceStaticImage", this.f37642g).b("bitmapConfigName", this.f37643h.name()).b("animatedBitmapConfigName", this.f37644i.name()).b("customImageDecoder", this.f37645j).b("bitmapTransformation", null).b("colorSpace", this.f37646k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f37636a != dVar.f37636a || this.f37637b != dVar.f37637b || this.f37638c != dVar.f37638c || this.f37639d != dVar.f37639d || this.f37640e != dVar.f37640e || this.f37641f != dVar.f37641f || this.f37642g != dVar.f37642g) {
            return false;
        }
        boolean z10 = this.f37647l;
        if (z10 || this.f37643h == dVar.f37643h) {
            return (z10 || this.f37644i == dVar.f37644i) && this.f37645j == dVar.f37645j && this.f37646k == dVar.f37646k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.f37636a * 31) + this.f37637b) * 31) + (this.f37638c ? 1 : 0)) * 31) + (this.f37639d ? 1 : 0)) * 31) + (this.f37640e ? 1 : 0)) * 31) + (this.f37641f ? 1 : 0)) * 31) + (this.f37642g ? 1 : 0);
        if (!this.f37647l) {
            iOrdinal = (iOrdinal * 31) + this.f37643h.ordinal();
        }
        if (!this.f37647l) {
            int i10 = iOrdinal * 31;
            Bitmap.Config config = this.f37644i;
            iOrdinal = i10 + (config != null ? config.ordinal() : 0);
        }
        int i11 = iOrdinal * 31;
        c cVar = this.f37645j;
        int iHashCode = (i11 + (cVar != null ? cVar.hashCode() : 0)) * 961;
        ColorSpace colorSpace = this.f37646k;
        return iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + c().toString() + "}";
    }
}
