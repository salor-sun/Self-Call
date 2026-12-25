package B3;

import D3.h;
import D3.j;
import F3.v;
import Z3.k;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G3.b f1247c;

    public b(List list, a aVar, G3.b bVar) {
        this.f1245a = list;
        this.f1246b = (a) k.d(aVar);
        this.f1247c = (G3.b) k.d(bVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, h hVar) {
        return this.f1246b.b(Z3.a.b(inputStream), i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, h hVar) {
        ImageHeaderParser.ImageType imageTypeF = com.bumptech.glide.load.a.f(this.f1245a, inputStream, this.f1247c);
        return imageTypeF.equals(ImageHeaderParser.ImageType.AVIF) || imageTypeF.equals(ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }
}
