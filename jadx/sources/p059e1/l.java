package p059e1;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import p073f1.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Spannable {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f34376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f34377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f34379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f34380e;

        /* JADX INFO: renamed from: e1.l$a$a, reason: collision with other inner class name */
        public static class C0451a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f34381a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f34383c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f34384d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f34382b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0451a(TextPaint textPaint) {
                this.f34381a = textPaint;
            }

            public a a() {
                return new a(this.f34381a, this.f34382b, this.f34383c, this.f34384d);
            }

            public C0451a b(int i10) {
                this.f34383c = i10;
                return this;
            }

            public C0451a c(int i10) {
                this.f34384d = i10;
                return this;
            }

            public C0451a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f34382b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f34380e = k.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f34380e = null;
            }
            this.f34376a = textPaint;
            this.f34377b = textDirectionHeuristic;
            this.f34378c = i10;
            this.f34379d = i11;
        }

        public boolean a(a aVar) {
            if (this.f34378c != aVar.b() || this.f34379d != aVar.c() || this.f34376a.getTextSize() != aVar.e().getTextSize() || this.f34376a.getTextScaleX() != aVar.e().getTextScaleX() || this.f34376a.getTextSkewX() != aVar.e().getTextSkewX() || this.f34376a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f34376a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f34376a.getFlags() != aVar.e().getFlags() || !this.f34376a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f34376a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f34376a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f34378c;
        }

        public int c() {
            return this.f34379d;
        }

        public TextDirectionHeuristic d() {
            return this.f34377b;
        }

        public TextPaint e() {
            return this.f34376a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f34377b == aVar.d();
        }

        public int hashCode() {
            return c.b(Float.valueOf(this.f34376a.getTextSize()), Float.valueOf(this.f34376a.getTextScaleX()), Float.valueOf(this.f34376a.getTextSkewX()), Float.valueOf(this.f34376a.getLetterSpacing()), Integer.valueOf(this.f34376a.getFlags()), this.f34376a.getTextLocales(), this.f34376a.getTypeface(), Boolean.valueOf(this.f34376a.isElegantTextHeight()), this.f34377b, Integer.valueOf(this.f34378c), Integer.valueOf(this.f34379d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f34376a.getTextSize());
            sb2.append(", textScaleX=" + this.f34376a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f34376a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f34376a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f34376a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f34376a.getTextLocales());
            sb2.append(", typeface=" + this.f34376a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f34376a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f34377b);
            sb2.append(", breakStrategy=" + this.f34378c);
            sb2.append(", hyphenationFrequency=" + this.f34379d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f34376a = params.getTextPaint();
            this.f34377b = params.getTextDirection();
            this.f34378c = params.getBreakStrategy();
            this.f34379d = params.getHyphenationFrequency();
            this.f34380e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
