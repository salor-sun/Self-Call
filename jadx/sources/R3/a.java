package R3;

import D3.h;
import F3.v;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f15397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15398b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // R3.e
    public v a(v vVar, h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) vVar.get()).compress(this.f15397a, this.f15398b, byteArrayOutputStream);
        vVar.recycle();
        return new N3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f15397a = compressFormat;
        this.f15398b = i10;
    }
}
