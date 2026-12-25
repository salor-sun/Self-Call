package V7;

import B7.k;
import Q7.b;
import Q7.c;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.D;

/* JADX INFO: loaded from: classes2.dex */
public class a extends D {
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void u(Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, k.f1893g4);
        int iY = y(getContext(), typedArrayObtainStyledAttributes, k.f1913i4, k.f1922j4);
        typedArrayObtainStyledAttributes.recycle();
        if (iY >= 0) {
            setLineHeight(iY);
        }
    }

    private static boolean v(Context context) {
        return b.b(context, B7.a.f1325f0, true);
    }

    private static int w(Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, k.f1931k4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(k.f1940l4, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private void x(AttributeSet attributeSet, int i10, int i11) {
        int iW;
        Context context = getContext();
        if (v(context)) {
            Resources.Theme theme = context.getTheme();
            if (z(context, theme, attributeSet, i10, i11) || (iW = w(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            u(theme, iW);
        }
    }

    private static int y(Context context, TypedArray typedArray, int... iArr) {
        int iD = -1;
        for (int i10 = 0; i10 < iArr.length && iD < 0; i10++) {
            iD = c.d(context, typedArray, iArr[i10], -1);
        }
        return iD;
    }

    private static boolean z(Context context, Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, k.f1931k4, i10, i11);
        int iY = y(context, typedArrayObtainStyledAttributes, k.f1949m4, k.f1958n4);
        typedArrayObtainStyledAttributes.recycle();
        return iY != -1;
    }

    @Override // androidx.appcompat.widget.D, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (v(context)) {
            u(context.getTheme(), i10);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(W7.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        x(attributeSet, i10, 0);
    }
}
