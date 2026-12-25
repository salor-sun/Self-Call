package A6;

import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends MetricAffectingSpan implements i {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f160v = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AssetManager f165u;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(Paint paint, int i10, int i11, String str, String str2, AssetManager assetManager) {
            Typeface typefaceA = com.facebook.react.views.text.p.a(paint.getTypeface(), i10, i11, str2, assetManager);
            paint.setFontFeatureSettings(str);
            paint.setTypeface(typefaceA);
            paint.setSubpixelText(true);
        }

        private a() {
        }
    }

    public c(int i10, int i11, String str, String str2, AssetManager assetManager) {
        p026bb.n.g(assetManager, "assetManager");
        this.f161q = i10;
        this.f162r = i11;
        this.f163s = str;
        this.f164t = str2;
        this.f165u = assetManager;
    }

    public final String a() {
        return this.f164t;
    }

    public final String b() {
        return this.f163s;
    }

    public final int c() {
        int i10 = this.f161q;
        if (i10 == -1) {
            return 0;
        }
        return i10;
    }

    public final int d() {
        int i10 = this.f162r;
        if (i10 == -1) {
            return 400;
        }
        return i10;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "ds");
        f160v.b(textPaint, this.f161q, this.f162r, this.f163s, this.f164t, this.f165u);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        p026bb.n.g(textPaint, "paint");
        f160v.b(textPaint, this.f161q, this.f162r, this.f163s, this.f164t, this.f165u);
    }
}
