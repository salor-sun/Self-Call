package T2;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f16660g = new a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f16666f;

    public a(int i10, int i11, int i12, int i13, int i14, Typeface typeface) {
        this.f16661a = i10;
        this.f16662b = i11;
        this.f16663c = i12;
        this.f16664d = i13;
        this.f16665e = i14;
        this.f16666f = typeface;
    }

    public static a a(CaptioningManager.CaptionStyle captionStyle) {
        return new a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f16660g.f16661a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f16660g.f16662b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f16660g.f16663c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f16660g.f16664d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f16660g.f16665e, captionStyle.getTypeface());
    }
}
