package expo.modules.image.records;

import F3.j;
import V3.f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import p026bb.n;
import p305v9.e;
import p305v9.k;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f34973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f34976d;

    public a(Drawable drawable) {
        n.g(drawable, "drawable");
        this.f34973a = drawable;
        this.f34974b = drawable.getIntrinsicWidth();
        this.f34975c = drawable.getIntrinsicHeight();
        this.f34976d = 1.0d;
    }

    @Override // expo.modules.image.records.b
    public k createGlideModelProvider(Context context) {
        n.g(context, "context");
        return new e(this.f34973a);
    }

    @Override // expo.modules.image.records.b
    public f createGlideOptions(Context context) {
        n.g(context, "context");
        V3.a aVarH = ((f) new f().d0(true)).h(j.f5272b);
        n.f(aVarH, "diskCacheStrategy(...)");
        return (f) aVarH;
    }

    @Override // expo.modules.image.records.b
    public int getHeight() {
        return this.f34975c;
    }

    @Override // expo.modules.image.records.b
    public double getPixelCount() {
        return b.a.a(this);
    }

    @Override // expo.modules.image.records.b
    public double getScale() {
        return this.f34976d;
    }

    @Override // expo.modules.image.records.b
    public int getWidth() {
        return this.f34974b;
    }

    @Override // expo.modules.image.records.b
    public boolean usesPlaceholderContentFit() {
        return b.a.b(this);
    }
}
