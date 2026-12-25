package androidx.vectordrawable.graphics.drawable;

import W0.k;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
public class f extends androidx.vectordrawable.graphics.drawable.e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final PorterDuff.Mode f26255A = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f26256r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PorterDuffColorFilter f26257s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorFilter f26258t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f26259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f26260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable.ConstantState f26261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float[] f26262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Matrix f26263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Rect f26264z;

    private static class b extends AbstractC0354f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f26291b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f26290a = X0.d.d(string2);
            }
            this.f26292c = k.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.AbstractC0354f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.h(xmlPullParser, "pathData")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f26228d);
                f(typedArrayI, xmlPullParser);
                typedArrayI.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f26312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f26313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f26314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f26315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f26316f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f26317g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f26318h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f26319i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f26320j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f26321k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Paint f26322l;

        public h(h hVar) {
            this.f26313c = null;
            this.f26314d = f.f26255A;
            if (hVar != null) {
                this.f26311a = hVar.f26311a;
                g gVar = new g(hVar.f26312b);
                this.f26312b = gVar;
                if (hVar.f26312b.f26299e != null) {
                    gVar.f26299e = new Paint(hVar.f26312b.f26299e);
                }
                if (hVar.f26312b.f26298d != null) {
                    this.f26312b.f26298d = new Paint(hVar.f26312b.f26298d);
                }
                this.f26313c = hVar.f26313c;
                this.f26314d = hVar.f26314d;
                this.f26315e = hVar.f26315e;
            }
        }

        public boolean a(int i10, int i11) {
            return i10 == this.f26316f.getWidth() && i11 == this.f26316f.getHeight();
        }

        public boolean b() {
            return !this.f26321k && this.f26317g == this.f26313c && this.f26318h == this.f26314d && this.f26320j == this.f26315e && this.f26319i == this.f26312b.getRootAlpha();
        }

        public void c(int i10, int i11) {
            if (this.f26316f == null || !a(i10, i11)) {
                this.f26316f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f26321k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f26316f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f26322l == null) {
                Paint paint = new Paint();
                this.f26322l = paint;
                paint.setFilterBitmap(true);
            }
            this.f26322l.setAlpha(this.f26312b.getRootAlpha());
            this.f26322l.setColorFilter(colorFilter);
            return this.f26322l;
        }

        public boolean f() {
            return this.f26312b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f26312b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26311a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f26312b.g(iArr);
            this.f26321k |= zG;
            return zG;
        }

        public void i() {
            this.f26317g = this.f26313c;
            this.f26318h = this.f26314d;
            this.f26319i = this.f26312b.getRootAlpha();
            this.f26320j = this.f26315e;
            this.f26321k = false;
        }

        public void j(int i10, int i11) {
            this.f26316f.eraseColor(0);
            this.f26312b.b(new Canvas(this.f26316f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }

        public h() {
            this.f26313c = null;
            this.f26314d = f.f26255A;
            this.f26312b = new g();
        }
    }

    f() {
        this.f26260v = true;
        this.f26262x = new float[9];
        this.f26263y = new Matrix();
        this.f26264z = new Rect();
        this.f26256r = new h();
    }

    static int a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static f b(Resources resources, int i10, Resources.Theme theme) {
        f fVar = new f();
        fVar.f26254q = W0.h.f(resources, i10, theme);
        fVar.f26261w = new i(fVar.f26254q.getConstantState());
        return fVar;
    }

    private void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f26256r;
        g gVar = hVar.f26312b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f26302h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f26278b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f26310p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f26311a = cVar.f26293d | hVar.f26311a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f26278b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f26310p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f26311a = bVar.f26293d | hVar.f26311a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f26278b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f26310p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f26311a = dVar2.f26287k | hVar.f26311a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean e() {
        return isAutoMirrored() && Y0.a.f(this) == 1;
    }

    private static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f26256r;
        g gVar = hVar.f26312b;
        hVar.f26314d = f(k.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListC = k.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListC != null) {
            hVar.f26313c = colorStateListC;
        }
        hVar.f26315e = k.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f26315e);
        gVar.f26305k = k.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f26305k);
        float f10 = k.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f26306l);
        gVar.f26306l = f10;
        if (gVar.f26305k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f26303i = typedArray.getDimension(3, gVar.f26303i);
        float dimension = typedArray.getDimension(2, gVar.f26304j);
        gVar.f26304j = dimension;
        if (gVar.f26303i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f26308n = string;
            gVar.f26310p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    Object c(String str) {
        return this.f26256r.f26312b.f26310p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f26254q;
        if (drawable == null) {
            return false;
        }
        Y0.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f26264z);
        if (this.f26264z.width() <= 0 || this.f26264z.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f26258t;
        if (colorFilter == null) {
            colorFilter = this.f26257s;
        }
        canvas.getMatrix(this.f26263y);
        this.f26263y.getValues(this.f26262x);
        float fAbs = Math.abs(this.f26262x[0]);
        float fAbs2 = Math.abs(this.f26262x[4]);
        float fAbs3 = Math.abs(this.f26262x[1]);
        float fAbs4 = Math.abs(this.f26262x[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f26264z.width() * fAbs);
        int iHeight = (int) (this.f26264z.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f26264z;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.f26264z.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f26264z.offsetTo(0, 0);
        this.f26256r.c(iMin, iMin2);
        if (!this.f26260v) {
            this.f26256r.j(iMin, iMin2);
        } else if (!this.f26256r.b()) {
            this.f26256r.j(iMin, iMin2);
            this.f26256r.i();
        }
        this.f26256r.d(canvas, colorFilter, this.f26264z);
        canvas.restoreToCount(iSave);
    }

    void g(boolean z10) {
        this.f26260v = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f26254q;
        return drawable != null ? Y0.a.d(drawable) : this.f26256r.f26312b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f26254q;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f26256r.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f26254q;
        return drawable != null ? Y0.a.e(drawable) : this.f26258t;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f26254q != null) {
            return new i(this.f26254q.getConstantState());
        }
        this.f26256r.f26311a = getChangingConfigurations();
        return this.f26256r;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f26254q;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f26256r.f26312b.f26304j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f26254q;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f26256r.f26312b.f26303i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f26254q;
        return drawable != null ? Y0.a.h(drawable) : this.f26256r.f26315e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f26256r;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f26256r.f26313c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f26259u && super.mutate() == this) {
            this.f26256r = new h(this.f26256r);
            this.f26259u = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f26256r;
        ColorStateList colorStateList = hVar.f26313c;
        if (colorStateList == null || (mode = hVar.f26314d) == null) {
            z10 = false;
        } else {
            this.f26257s = i(this.f26257s, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f26256r.f26312b.getRootAlpha() != i10) {
            this.f26256r.f26312b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            Y0.a.j(drawable, z10);
        } else {
            this.f26256r.f26315e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            Y0.a.n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            Y0.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f26256r;
        if (hVar.f26313c != colorStateList) {
            hVar.f26313c = colorStateList;
            this.f26257s = i(this.f26257s, colorStateList, hVar.f26314d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            Y0.a.p(drawable, mode);
            return;
        }
        h hVar = this.f26256r;
        if (hVar.f26314d != mode) {
            hVar.f26314d = mode;
            this.f26257s = i(this.f26257s, hVar.f26313c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f26254q;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f26323a;

        public i(Drawable.ConstantState constantState) {
            this.f26323a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f26323a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26323a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f26254q = (VectorDrawable) this.f26323a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f26254q = (VectorDrawable) this.f26323a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f26254q = (VectorDrawable) this.f26323a.newDrawable(resources, theme);
            return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f26258t = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$f, reason: collision with other inner class name */
    private static abstract class AbstractC0354f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected X0.d.b[] f26290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f26291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26293d;

        public AbstractC0354f() {
            super();
            this.f26290a = null;
            this.f26292c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            X0.d.b[] bVarArr = this.f26290a;
            if (bVarArr != null) {
                X0.d.b.h(bVarArr, path);
            }
        }

        public X0.d.b[] getPathData() {
            return this.f26290a;
        }

        public String getPathName() {
            return this.f26291b;
        }

        public void setPathData(X0.d.b[] bVarArr) {
            if (X0.d.b(this.f26290a, bVarArr)) {
                X0.d.k(this.f26290a, bVarArr);
            } else {
                this.f26290a = X0.d.f(bVarArr);
            }
        }

        public AbstractC0354f(AbstractC0354f abstractC0354f) {
            super();
            this.f26290a = null;
            this.f26292c = 0;
            this.f26291b = abstractC0354f.f26291b;
            this.f26293d = abstractC0354f.f26293d;
            this.f26290a = X0.d.f(abstractC0354f.f26290a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f26254q;
        if (drawable != null) {
            Y0.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f26256r;
        hVar.f26312b = new g();
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f26225a);
        h(typedArrayI, xmlPullParser, theme);
        typedArrayI.recycle();
        hVar.f26311a = getChangingConfigurations();
        hVar.f26321k = true;
        d(resources, xmlPullParser, attributeSet, theme);
        this.f26257s = i(this.f26257s, hVar.f26313c, hVar.f26314d);
    }

    f(h hVar) {
        this.f26260v = true;
        this.f26262x = new float[9];
        this.f26263y = new Matrix();
        this.f26264z = new Rect();
        this.f26256r = hVar;
        this.f26257s = i(this.f26257s, hVar.f26313c, hVar.f26314d);
    }

    private static class c extends AbstractC0354f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f26265e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        W0.d f26266f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f26267g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        W0.d f26268h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f26269i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f26270j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f26271k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f26272l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f26273m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Paint.Cap f26274n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Paint.Join f26275o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f26276p;

        c() {
            this.f26267g = 0.0f;
            this.f26269i = 1.0f;
            this.f26270j = 1.0f;
            this.f26271k = 0.0f;
            this.f26272l = 1.0f;
            this.f26273m = 0.0f;
            this.f26274n = Paint.Cap.BUTT;
            this.f26275o = Paint.Join.MITER;
            this.f26276p = 4.0f;
        }

        private Paint.Cap e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f26265e = null;
            if (k.h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f26291b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f26290a = X0.d.d(string2);
                }
                this.f26268h = k.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f26270j = k.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f26270j);
                this.f26274n = e(k.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f26274n);
                this.f26275o = f(k.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f26275o);
                this.f26276p = k.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f26276p);
                this.f26266f = k.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f26269i = k.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f26269i);
                this.f26267g = k.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f26267g);
                this.f26272l = k.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f26272l);
                this.f26273m = k.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f26273m);
                this.f26271k = k.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f26271k);
                this.f26292c = k.g(typedArray, xmlPullParser, "fillType", 13, this.f26292c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            return this.f26268h.i() || this.f26266f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            return this.f26266f.j(iArr) | this.f26268h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f26227c);
            h(typedArrayI, xmlPullParser, theme);
            typedArrayI.recycle();
        }

        float getFillAlpha() {
            return this.f26270j;
        }

        int getFillColor() {
            return this.f26268h.e();
        }

        float getStrokeAlpha() {
            return this.f26269i;
        }

        int getStrokeColor() {
            return this.f26266f.e();
        }

        float getStrokeWidth() {
            return this.f26267g;
        }

        float getTrimPathEnd() {
            return this.f26272l;
        }

        float getTrimPathOffset() {
            return this.f26273m;
        }

        float getTrimPathStart() {
            return this.f26271k;
        }

        void setFillAlpha(float f10) {
            this.f26270j = f10;
        }

        void setFillColor(int i10) {
            this.f26268h.k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f26269i = f10;
        }

        void setStrokeColor(int i10) {
            this.f26266f.k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f26267g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f26272l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f26273m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f26271k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f26267g = 0.0f;
            this.f26269i = 1.0f;
            this.f26270j = 1.0f;
            this.f26271k = 0.0f;
            this.f26272l = 1.0f;
            this.f26273m = 0.0f;
            this.f26274n = Paint.Cap.BUTT;
            this.f26275o = Paint.Join.MITER;
            this.f26276p = 4.0f;
            this.f26265e = cVar.f26265e;
            this.f26266f = cVar.f26266f;
            this.f26267g = cVar.f26267g;
            this.f26269i = cVar.f26269i;
            this.f26268h = cVar.f26268h;
            this.f26292c = cVar.f26292c;
            this.f26270j = cVar.f26270j;
            this.f26271k = cVar.f26271k;
            this.f26272l = cVar.f26272l;
            this.f26273m = cVar.f26273m;
            this.f26274n = cVar.f26274n;
            this.f26275o = cVar.f26275o;
            this.f26276p = cVar.f26276p;
        }
    }

    private static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Matrix f26294q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f26295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f26296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f26297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f26298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f26299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f26300f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26301g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final d f26302h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f26303i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f26304j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f26305k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f26306l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f26307m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f26308n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Boolean f26309o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final C2856a f26310p;

        public g() {
            this.f26297c = new Matrix();
            this.f26303i = 0.0f;
            this.f26304j = 0.0f;
            this.f26305k = 0.0f;
            this.f26306l = 0.0f;
            this.f26307m = 255;
            this.f26308n = null;
            this.f26309o = null;
            this.f26310p = new C2856a();
            this.f26302h = new d();
            this.f26295a = new Path();
            this.f26296b = new Path();
        }

        private static float a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f26277a.set(matrix);
            dVar2.f26277a.preConcat(dVar2.f26286j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f26278b.size()) {
                e eVar = (e) dVar2.f26278b.get(i12);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f26277a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof AbstractC0354f) {
                    d(dVar2, (AbstractC0354f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, AbstractC0354f abstractC0354f, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f26305k;
            float f11 = i11 / this.f26306l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f26277a;
            this.f26297c.set(matrix);
            this.f26297c.postScale(f10, f11);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            abstractC0354f.d(this.f26295a);
            Path path = this.f26295a;
            this.f26296b.reset();
            if (abstractC0354f.c()) {
                this.f26296b.setFillType(abstractC0354f.f26292c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f26296b.addPath(path, this.f26297c);
                canvas.clipPath(this.f26296b);
                return;
            }
            c cVar = (c) abstractC0354f;
            float f12 = cVar.f26271k;
            if (f12 != 0.0f || cVar.f26272l != 1.0f) {
                float f13 = cVar.f26273m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f26272l + f13) % 1.0f;
                if (this.f26300f == null) {
                    this.f26300f = new PathMeasure();
                }
                this.f26300f.setPath(this.f26295a, false);
                float length = this.f26300f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f26300f.getSegment(f16, length, path, true);
                    this.f26300f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f26300f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f26296b.addPath(path, this.f26297c);
            if (cVar.f26268h.l()) {
                W0.d dVar2 = cVar.f26268h;
                if (this.f26299e == null) {
                    Paint paint = new Paint(1);
                    this.f26299e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f26299e;
                if (dVar2.h()) {
                    Shader shaderF = dVar2.f();
                    shaderF.setLocalMatrix(this.f26297c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.f26270j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(f.a(dVar2.e(), cVar.f26270j));
                }
                paint2.setColorFilter(colorFilter);
                this.f26296b.setFillType(cVar.f26292c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f26296b, paint2);
            }
            if (cVar.f26266f.l()) {
                W0.d dVar3 = cVar.f26266f;
                if (this.f26298d == null) {
                    Paint paint3 = new Paint(1);
                    this.f26298d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f26298d;
                Paint.Join join = cVar.f26275o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f26274n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f26276p);
                if (dVar3.h()) {
                    Shader shaderF2 = dVar3.f();
                    shaderF2.setLocalMatrix(this.f26297c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.f26269i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(f.a(dVar3.e(), cVar.f26269i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f26267g * fMin * fE);
                canvas.drawPath(this.f26296b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            c(this.f26302h, f26294q, canvas, i10, i11, colorFilter);
        }

        public boolean f() {
            if (this.f26309o == null) {
                this.f26309o = Boolean.valueOf(this.f26302h.a());
            }
            return this.f26309o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f26302h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f26307m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f26307m = i10;
        }

        public g(g gVar) {
            this.f26297c = new Matrix();
            this.f26303i = 0.0f;
            this.f26304j = 0.0f;
            this.f26305k = 0.0f;
            this.f26306l = 0.0f;
            this.f26307m = 255;
            this.f26308n = null;
            this.f26309o = null;
            C2856a c2856a = new C2856a();
            this.f26310p = c2856a;
            this.f26302h = new d(gVar.f26302h, c2856a);
            this.f26295a = new Path(gVar.f26295a);
            this.f26296b = new Path(gVar.f26296b);
            this.f26303i = gVar.f26303i;
            this.f26304j = gVar.f26304j;
            this.f26305k = gVar.f26305k;
            this.f26306l = gVar.f26306l;
            this.f26301g = gVar.f26301g;
            this.f26307m = gVar.f26307m;
            this.f26308n = gVar.f26308n;
            String str = gVar.f26308n;
            if (str != null) {
                c2856a.put(str, this);
            }
            this.f26309o = gVar.f26309o;
        }
    }

    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f26277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f26278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f26279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f26280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f26281e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f26282f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f26283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f26284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f26285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Matrix f26286j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f26287k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int[] f26288l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f26289m;

        public d(d dVar, C2856a c2856a) {
            AbstractC0354f bVar;
            super();
            this.f26277a = new Matrix();
            this.f26278b = new ArrayList();
            this.f26279c = 0.0f;
            this.f26280d = 0.0f;
            this.f26281e = 0.0f;
            this.f26282f = 1.0f;
            this.f26283g = 1.0f;
            this.f26284h = 0.0f;
            this.f26285i = 0.0f;
            Matrix matrix = new Matrix();
            this.f26286j = matrix;
            this.f26289m = null;
            this.f26279c = dVar.f26279c;
            this.f26280d = dVar.f26280d;
            this.f26281e = dVar.f26281e;
            this.f26282f = dVar.f26282f;
            this.f26283g = dVar.f26283g;
            this.f26284h = dVar.f26284h;
            this.f26285i = dVar.f26285i;
            this.f26288l = dVar.f26288l;
            String str = dVar.f26289m;
            this.f26289m = str;
            this.f26287k = dVar.f26287k;
            if (str != null) {
                c2856a.put(str, this);
            }
            matrix.set(dVar.f26286j);
            ArrayList arrayList = dVar.f26278b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f26278b.add(new d((d) obj, c2856a));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f26278b.add(bVar);
                    Object obj2 = bVar.f26291b;
                    if (obj2 != null) {
                        c2856a.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f26286j.reset();
            this.f26286j.postTranslate(-this.f26280d, -this.f26281e);
            this.f26286j.postScale(this.f26282f, this.f26283g);
            this.f26286j.postRotate(this.f26279c, 0.0f, 0.0f);
            this.f26286j.postTranslate(this.f26284h + this.f26280d, this.f26285i + this.f26281e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f26288l = null;
            this.f26279c = k.f(typedArray, xmlPullParser, "rotation", 5, this.f26279c);
            this.f26280d = typedArray.getFloat(1, this.f26280d);
            this.f26281e = typedArray.getFloat(2, this.f26281e);
            this.f26282f = k.f(typedArray, xmlPullParser, "scaleX", 3, this.f26282f);
            this.f26283g = k.f(typedArray, xmlPullParser, "scaleY", 4, this.f26283g);
            this.f26284h = k.f(typedArray, xmlPullParser, "translateX", 6, this.f26284h);
            this.f26285i = k.f(typedArray, xmlPullParser, "translateY", 7, this.f26285i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f26289m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean a() {
            for (int i10 = 0; i10 < this.f26278b.size(); i10++) {
                if (((e) this.f26278b.get(i10)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i10 = 0; i10 < this.f26278b.size(); i10++) {
                zB |= ((e) this.f26278b.get(i10)).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayI = k.i(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f26226b);
            e(typedArrayI, xmlPullParser);
            typedArrayI.recycle();
        }

        public String getGroupName() {
            return this.f26289m;
        }

        public Matrix getLocalMatrix() {
            return this.f26286j;
        }

        public float getPivotX() {
            return this.f26280d;
        }

        public float getPivotY() {
            return this.f26281e;
        }

        public float getRotation() {
            return this.f26279c;
        }

        public float getScaleX() {
            return this.f26282f;
        }

        public float getScaleY() {
            return this.f26283g;
        }

        public float getTranslateX() {
            return this.f26284h;
        }

        public float getTranslateY() {
            return this.f26285i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f26280d) {
                this.f26280d = f10;
                d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f26281e) {
                this.f26281e = f10;
                d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f26279c) {
                this.f26279c = f10;
                d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f26282f) {
                this.f26282f = f10;
                d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f26283g) {
                this.f26283g = f10;
                d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f26284h) {
                this.f26284h = f10;
                d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f26285i) {
                this.f26285i = f10;
                d();
            }
        }

        public d() {
            super();
            this.f26277a = new Matrix();
            this.f26278b = new ArrayList();
            this.f26279c = 0.0f;
            this.f26280d = 0.0f;
            this.f26281e = 0.0f;
            this.f26282f = 1.0f;
            this.f26283g = 1.0f;
            this.f26284h = 0.0f;
            this.f26285i = 0.0f;
            this.f26286j = new Matrix();
            this.f26289m = null;
        }
    }
}
