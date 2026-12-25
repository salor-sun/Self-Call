package C9;

import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends PictureDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2576b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Picture picture, int i10, int i11) {
        super(picture);
        n.g(picture, "picture");
        this.f2575a = i10;
        this.f2576b = i11;
    }

    public final int a() {
        return this.f2576b;
    }

    public final int b() {
        return this.f2575a;
    }
}
