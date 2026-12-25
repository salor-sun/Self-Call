package androidx.constraintlayout.helper.widget;

import Q0.e;
import Q0.g;
import Q0.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.j;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private g f22697A;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.j, androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f22697A = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f23099a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == i.f23106b1) {
                    this.f22697A.S1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23113c1) {
                    this.f22697A.Y0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23183m1) {
                    this.f22697A.d1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23190n1) {
                    this.f22697A.a1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23120d1) {
                    this.f22697A.b1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23127e1) {
                    this.f22697A.e1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23134f1) {
                    this.f22697A.c1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23141g1) {
                    this.f22697A.Z0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f23009L1) {
                    this.f22697A.X1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f22949B1) {
                    this.f22697A.M1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23003K1) {
                    this.f22697A.W1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23246v1) {
                    this.f22697A.G1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f22961D1) {
                    this.f22697A.O1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23259x1) {
                    this.f22697A.I1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f22973F1) {
                    this.f22697A.Q1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f23271z1) {
                    this.f22697A.K1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f23239u1) {
                    this.f22697A.F1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f22955C1) {
                    this.f22697A.N1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f23253w1) {
                    this.f22697A.H1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f22967E1) {
                    this.f22697A.P1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f22991I1) {
                    this.f22697A.U1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.f23265y1) {
                    this.f22697A.J1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f22985H1) {
                    this.f22697A.T1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == i.f22943A1) {
                    this.f22697A.L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f22997J1) {
                    this.f22697A.V1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f22979G1) {
                    this.f22697A.R1(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f22820t = this.f22697A;
        m();
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(e eVar, boolean z10) {
        this.f22697A.K0(z10);
    }

    @Override // androidx.constraintlayout.widget.j
    public void n(l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            lVar.S0(mode, size, mode2, size2);
            setMeasuredDimension(lVar.N0(), lVar.M0());
        }
    }

    @Override // androidx.constraintlayout.widget.c, android.view.View
    protected void onMeasure(int i10, int i11) {
        n(this.f22697A, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f22697A.F1(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f22697A.G1(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f22697A.H1(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f22697A.I1(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f22697A.J1(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f22697A.K1(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f22697A.L1(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f22697A.M1(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f22697A.R1(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f22697A.S1(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f22697A.Y0(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f22697A.Z0(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f22697A.b1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f22697A.c1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f22697A.e1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f22697A.T1(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f22697A.U1(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f22697A.V1(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f22697A.W1(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f22697A.X1(i10);
        requestLayout();
    }
}
