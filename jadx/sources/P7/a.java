package P7;

import B7.j;
import B7.k;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C1676v;
import androidx.core.widget.c;
import com.google.android.material.internal.m;

/* JADX INFO: loaded from: classes2.dex */
public class a extends C1676v {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f12863w = j.f1587s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int[][] f12864x = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ColorStateList f12865u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12866v;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, B7.a.f1311X);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f12865u == null) {
            int iD = J7.a.d(this, B7.a.f1328h);
            int iD2 = J7.a.d(this, B7.a.f1335m);
            int iD3 = J7.a.d(this, B7.a.f1341s);
            int[][] iArr = f12864x;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = J7.a.j(iD3, iD, 1.0f);
            iArr2[1] = J7.a.j(iD3, iD2, 0.54f);
            iArr2[2] = J7.a.j(iD3, iD2, 0.38f);
            iArr2[3] = J7.a.j(iD3, iD2, 0.38f);
            this.f12865u = new ColorStateList(iArr, iArr2);
        }
        return this.f12865u;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f12866v && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f12866v = z10;
        if (z10) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f12863w;
        super(W7.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = m.i(context2, attributeSet, k.f1823Z3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(k.f1833a4)) {
            c.d(this, Q7.c.a(context2, typedArrayI, k.f1833a4));
        }
        this.f12866v = typedArrayI.getBoolean(k.f1843b4, false);
        typedArrayI.recycle();
    }
}
