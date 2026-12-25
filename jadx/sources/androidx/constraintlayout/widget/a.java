package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Q0.a f22798A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22799y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22800z;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void o(Q0.e eVar, int i10, boolean z10) {
        this.f22800z = i10;
        if (z10) {
            int i11 = this.f22799y;
            if (i11 == 5) {
                this.f22800z = 1;
            } else if (i11 == 6) {
                this.f22800z = 0;
            }
        } else {
            int i12 = this.f22799y;
            if (i12 == 5) {
                this.f22800z = 0;
            } else if (i12 == 6) {
                this.f22800z = 1;
            }
        }
        if (eVar instanceof Q0.a) {
            ((Q0.a) eVar).P0(this.f22800z);
        }
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f22798A = new Q0.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f23099a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f23211q1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23204p1) {
                    this.f22798A.O0(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.f23218r1) {
                    this.f22798A.Q0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f22820t = this.f22798A;
        m();
    }

    public int getMargin() {
        return this.f22798A.M0();
    }

    public int getType() {
        return this.f22799y;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(Q0.e eVar, boolean z10) {
        o(eVar, this.f22799y, z10);
    }

    public boolean n() {
        return this.f22798A.K0();
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f22798A.O0(z10);
    }

    public void setDpMargin(int i10) {
        this.f22798A.Q0((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f22798A.Q0(i10);
    }

    public void setType(int i10) {
        this.f22799y = i10;
    }
}
