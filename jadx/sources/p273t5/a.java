package p273t5;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import p048d4.d;
import p048d4.i;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends p287u5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f43243e;

    public a(int i10, int i11) {
        k.b(Boolean.valueOf(i10 > 0));
        k.b(Boolean.valueOf(i11 > 0));
        this.f43241c = i10;
        this.f43242d = i11;
    }

    @Override // p287u5.a, p287u5.d
    public d a() {
        if (this.f43243e == null) {
            this.f43243e = new i(String.format(null, "i%dr%d", Integer.valueOf(this.f43241c), Integer.valueOf(this.f43242d)));
        }
        return this.f43243e;
    }

    @Override // p287u5.a
    public void d(Bitmap bitmap) {
        NativeBlurFilter.a(bitmap, this.f43241c, this.f43242d);
    }
}
