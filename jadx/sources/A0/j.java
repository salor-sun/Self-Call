package A0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ReplacementSpan {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final a f27A = new a(null);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f28B = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f29q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f30r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f31s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f32t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f33u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f34v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Paint.FontMetricsInt f35w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f36x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f37y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f38z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f35w;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        p026bb.n.t("fontMetrics");
        return null;
    }

    public final int b() {
        if (!this.f38z) {
            D0.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f37y;
    }

    public final int c() {
        return this.f34v;
    }

    public final int d() {
        if (!this.f38z) {
            D0.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f36x;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        float f10;
        int iA;
        this.f38z = true;
        float textSize = paint.getTextSize();
        this.f35w = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            D0.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i12 = this.f30r;
        if (i12 == 0) {
            f10 = this.f29q * this.f33u;
        } else {
            if (i12 != 1) {
                D0.a.b("Unsupported unit.");
                throw new Ma.g();
            }
            f10 = this.f29q * textSize;
        }
        this.f36x = k.a(f10);
        int i13 = this.f32t;
        if (i13 == 0) {
            iA = k.a(this.f31s * this.f33u);
        } else {
            if (i13 != 1) {
                D0.a.b("Unsupported unit.");
                throw new Ma.g();
            }
            iA = k.a(this.f31s * textSize);
        }
        this.f37y = iA;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f34v) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (fontMetricsInt.ascent + b() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + b();
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = iB + b();
                    }
                    break;
                default:
                    D0.a.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return d();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
    }
}
