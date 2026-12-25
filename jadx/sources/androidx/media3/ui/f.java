package androidx.media3.ui;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f25370A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f25371B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f25372C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f25373D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private StaticLayout f25374E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private StaticLayout f25375F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f25376G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f25377H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f25378I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f25379J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f25380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f25382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f25383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f25384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f25385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f25386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f25387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f25388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f25389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f25390k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f25391l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25392m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f25393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f25394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f25396q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f25397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25398s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f25399t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f25400u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f25401v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f25402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f25403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f25404y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f25405z;

    public f(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f25384e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f25383d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f25380a = fRound;
        this.f25381b = fRound;
        this.f25382c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f25385f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f25386g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f25387h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f25390k, (Rect) null, this.f25379J, this.f25387h);
    }

    private void d(Canvas canvas, boolean z10) {
        if (z10) {
            e(canvas);
            return;
        }
        AbstractC0879a.e(this.f25379J);
        AbstractC0879a.e(this.f25390k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f25374E;
        StaticLayout staticLayout2 = this.f25375F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f25376G, this.f25377H);
        if (Color.alpha(this.f25400u) > 0) {
            this.f25386g.setColor(this.f25400u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f25378I, 0.0f, staticLayout.getWidth() + this.f25378I, staticLayout.getHeight(), this.f25386g);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.f25402w;
        if (i10 == 1) {
            this.f25385f.setStrokeJoin(Paint.Join.ROUND);
            this.f25385f.setStrokeWidth(this.f25380a);
            this.f25385f.setColor(this.f25401v);
            this.f25385f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f25385f;
            float f10 = this.f25381b;
            float f11 = this.f25382c;
            textPaint.setShadowLayer(f10, f11, f11, this.f25401v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f25401v;
            int i12 = z10 ? this.f25401v : -1;
            float f12 = this.f25381b / 2.0f;
            this.f25385f.setColor(this.f25398s);
            this.f25385f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f25385f.setShadowLayer(this.f25381b, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.f25385f.setShadowLayer(this.f25381b, f12, f12, i12);
        }
        this.f25385f.setColor(this.f25398s);
        this.f25385f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f25385f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    private void f() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f25390k;
        int i11 = this.f25372C;
        int i12 = this.f25370A;
        int i13 = this.f25373D;
        int i14 = this.f25371B;
        float f12 = i11 - i12;
        float f13 = i12 + (this.f25394o * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.f25391l * f14);
        int iRound = Math.round(f12 * this.f25396q);
        float f16 = this.f25397r;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.f25395p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f25393n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.f25379J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.f25379J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.f25393n;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.f25379J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.f25379J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    private void g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f25388i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f25388i);
        int i10 = this.f25372C - this.f25370A;
        int i11 = this.f25373D - this.f25371B;
        this.f25385f.setTextSize(this.f25403x);
        int i12 = (int) ((this.f25403x * 0.125f) + 0.5f);
        int i13 = i12 * 2;
        int i14 = i10 - i13;
        float f10 = this.f25396q;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i14 = (int) (i14 * f10);
        }
        int i15 = i14;
        String str = "SubtitlePainter";
        if (i15 <= 0) {
            AbstractC0899v.i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f25404y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f25404y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f25402w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i16 = 0;
            while (i16 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i16]);
                i16++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.f25399t) > 0) {
            int i17 = this.f25402w;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f25399t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f25399t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f25389j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f25385f, i15, alignment2, this.f25383d, this.f25384e, true);
        this.f25374E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f25374E.getLineCount();
        int iMax2 = 0;
        int i18 = 0;
        while (i18 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f25374E.getLineWidth(i18)), iMax2);
            i18++;
            str = str;
        }
        String str2 = str;
        if (this.f25396q == f12 || iMax2 >= i15) {
            i15 = iMax2;
        }
        int i19 = i15 + i13;
        float f13 = this.f25394o;
        if (f13 != f12) {
            int iRound2 = Math.round(i10 * f13);
            int i20 = this.f25370A;
            int i21 = iRound2 + i20;
            int i22 = this.f25395p;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.f25372C);
        } else {
            iMax = ((i10 - i19) / 2) + this.f25370A;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            AbstractC0899v.i(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.f25391l;
        if (f14 != f12) {
            if (this.f25392m == 0) {
                iRound = Math.round(i11 * f14) + this.f25371B;
                int i24 = this.f25393n;
                if (i24 == 2) {
                    iRound -= height;
                } else if (i24 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f25374E.getLineBottom(0) - this.f25374E.getLineTop(0);
                float f15 = this.f25391l;
                if (f15 >= 0.0f) {
                    iRound = Math.round(f15 * lineBottom) + this.f25371B;
                } else {
                    iRound = Math.round((f15 + 1.0f) * lineBottom) + this.f25373D;
                    iRound -= height;
                }
            }
            int i25 = iRound + height;
            int i26 = this.f25373D;
            if (i25 > i26) {
                iRound = i26 - height;
            } else {
                int i27 = this.f25371B;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            iRound = (this.f25373D - height) - ((int) (i11 * this.f25405z));
        }
        this.f25374E = new StaticLayout(spannableStringBuilder, this.f25385f, i23, alignment2, this.f25383d, this.f25384e, true);
        this.f25375F = new StaticLayout(spannableStringBuilder2, this.f25385f, i23, alignment2, this.f25383d, this.f25384e, true);
        this.f25376G = iMax;
        this.f25377H = iRound;
        this.f25378I = i12;
    }

    public void b(F1.a aVar, T2.a aVar2, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aVar.f5014d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f5011a)) {
            return;
        } else {
            i14 = aVar.f5022l ? aVar.f5023m : aVar2.f16663c;
        }
        if (a(this.f25388i, aVar.f5011a) && Objects.equals(this.f25389j, aVar.f5012b) && this.f25390k == aVar.f5014d && this.f25391l == aVar.f5015e && this.f25392m == aVar.f5016f && Integer.valueOf(this.f25393n).equals(Integer.valueOf(aVar.f5017g)) && this.f25394o == aVar.f5018h && Integer.valueOf(this.f25395p).equals(Integer.valueOf(aVar.f5019i)) && this.f25396q == aVar.f5020j && this.f25397r == aVar.f5021k && this.f25398s == aVar2.f16661a && this.f25399t == aVar2.f16662b && this.f25400u == i14 && this.f25402w == aVar2.f16664d && this.f25401v == aVar2.f16665e && Objects.equals(this.f25385f.getTypeface(), aVar2.f16666f) && this.f25403x == f10 && this.f25404y == f11 && this.f25405z == f12 && this.f25370A == i10 && this.f25371B == i11 && this.f25372C == i12 && this.f25373D == i13) {
            d(canvas, z10);
            return;
        }
        this.f25388i = aVar.f5011a;
        this.f25389j = aVar.f5012b;
        this.f25390k = aVar.f5014d;
        this.f25391l = aVar.f5015e;
        this.f25392m = aVar.f5016f;
        this.f25393n = aVar.f5017g;
        this.f25394o = aVar.f5018h;
        this.f25395p = aVar.f5019i;
        this.f25396q = aVar.f5020j;
        this.f25397r = aVar.f5021k;
        this.f25398s = aVar2.f16661a;
        this.f25399t = aVar2.f16662b;
        this.f25400u = i14;
        this.f25402w = aVar2.f16664d;
        this.f25401v = aVar2.f16665e;
        this.f25385f.setTypeface(aVar2.f16666f);
        this.f25403x = f10;
        this.f25404y = f11;
        this.f25405z = f12;
        this.f25370A = i10;
        this.f25371B = i11;
        this.f25372C = i12;
        this.f25373D = i13;
        if (z10) {
            AbstractC0879a.e(this.f25388i);
            g();
        } else {
            AbstractC0879a.e(this.f25390k);
            f();
        }
        d(canvas, z10);
    }
}
