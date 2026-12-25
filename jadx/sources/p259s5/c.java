package p259s5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import p026bb.n;
import p073f1.e;
import p245r5.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f42848h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i iVar, e eVar, f fVar) {
        super(iVar, eVar, fVar);
        n.g(iVar, "bitmapPool");
        n.g(eVar, "decodeBuffers");
        n.g(fVar, "platformDecoderOptions");
        this.f42848h = fVar;
    }

    @Override // p259s5.b
    public int d(int i10, int i11, BitmapFactory.Options options) {
        n.g(options, "options");
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return p357z5.c.i(i10, i11, config);
    }
}
