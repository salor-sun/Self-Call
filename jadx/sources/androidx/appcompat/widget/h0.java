package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f21248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f21249c;

    private h0(Context context, TypedArray typedArray) {
        this.f21247a = context;
        this.f21248b = typedArray;
    }

    public static h0 t(Context context, int i10, int[] iArr) {
        return new h0(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static h0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new h0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static h0 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new h0(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f21248b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f21248b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f21248b.hasValue(i10) || (resourceId = this.f21248b.getResourceId(i10, 0)) == 0 || (colorStateListA = p113i.a.a(this.f21247a, resourceId)) == null) ? this.f21248b.getColorStateList(i10) : colorStateListA;
    }

    public float d(int i10, float f10) {
        return this.f21248b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f21248b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f21248b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f21248b.hasValue(i10) || (resourceId = this.f21248b.getResourceId(i10, 0)) == 0) ? this.f21248b.getDrawable(i10) : p113i.a.b(this.f21247a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f21248b.hasValue(i10) || (resourceId = this.f21248b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C1666k.b().d(this.f21247a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f21248b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, W0.h.e eVar) {
        int resourceId = this.f21248b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f21249c == null) {
            this.f21249c = new TypedValue();
        }
        return W0.h.i(this.f21247a, resourceId, this.f21249c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f21248b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f21248b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f21248b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f21248b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f21248b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f21248b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f21248b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f21248b;
    }

    public boolean s(int i10) {
        return this.f21248b.hasValue(i10);
    }

    public TypedValue w(int i10) {
        return this.f21248b.peekValue(i10);
    }

    public void x() {
        this.f21248b.recycle();
    }
}
