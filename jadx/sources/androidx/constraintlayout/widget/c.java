package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int[] f22817q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f22818r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Context f22819s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected Q0.i f22820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f22821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected String f22822v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View[] f22823w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private HashMap f22824x;

    public c(Context context) {
        super(context);
        this.f22817q = new int[32];
        this.f22821u = false;
        this.f22823w = null;
        this.f22824x = new HashMap();
        this.f22819s = context;
        g(null);
    }

    private void a(String str) {
        if (str == null || str.length() == 0 || this.f22819s == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iF = f(strTrim);
        if (iF != 0) {
            this.f22824x.put(Integer.valueOf(iF), strTrim);
            b(iF);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f22818r + 1;
        int[] iArr = this.f22817q;
        if (i11 > iArr.length) {
            this.f22817q = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f22817q;
        int i12 = this.f22818r;
        iArr2[i12] = i10;
        this.f22818r = i12 + 1;
    }

    private int e(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f22819s.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int f(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iE = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objE = constraintLayout.e(0, str);
            if (objE instanceof Integer) {
                iE = ((Integer) objE).intValue();
            }
        }
        if (iE == 0 && constraintLayout != null) {
            iE = e(constraintLayout, str);
        }
        if (iE == 0) {
            try {
                iE = h.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iE == 0 ? this.f22819s.getResources().getIdentifier(str, "id", this.f22819s.getPackageName()) : iE;
    }

    protected void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        d((ConstraintLayout) parent);
    }

    protected void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f22818r; i10++) {
            View viewH = constraintLayout.h(this.f22817q[i10]);
            if (viewH != null) {
                viewH.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewH.setTranslationZ(viewH.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f23099a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f23232t1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f22822v = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f22817q, this.f22818r);
    }

    public abstract void h(Q0.e eVar, boolean z10);

    public void i(ConstraintLayout constraintLayout) {
    }

    public void j(ConstraintLayout constraintLayout) {
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    public void l(ConstraintLayout constraintLayout) {
        String str;
        int iE;
        if (isInEditMode()) {
            setIds(this.f22822v);
        }
        Q0.i iVar = this.f22820t;
        if (iVar == null) {
            return;
        }
        iVar.c();
        for (int i10 = 0; i10 < this.f22818r; i10++) {
            int i11 = this.f22817q[i10];
            View viewH = constraintLayout.h(i11);
            if (viewH == null && (iE = e(constraintLayout, (str = (String) this.f22824x.get(Integer.valueOf(i11))))) != 0) {
                this.f22817q[i10] = iE;
                this.f22824x.put(Integer.valueOf(iE), str);
                viewH = constraintLayout.h(iE);
            }
            if (viewH != null) {
                this.f22820t.b(constraintLayout.i(viewH));
            }
        }
        this.f22820t.a(constraintLayout.f22713s);
    }

    public void m() {
        if (this.f22820t == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f22775n0 = (Q0.e) this.f22820t;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f22822v;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f22821u) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f22822v = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f22818r = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f22822v = null;
        this.f22818r = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22817q = new int[32];
        this.f22821u = false;
        this.f22823w = null;
        this.f22824x = new HashMap();
        this.f22819s = context;
        g(attributeSet);
    }
}
