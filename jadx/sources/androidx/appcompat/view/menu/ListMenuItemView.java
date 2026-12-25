package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.h0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f20486A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Context f20487B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f20488C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Drawable f20489D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20490E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private LayoutInflater f20491F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f20492G;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f20493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f20494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RadioButton f20495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f20496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private CheckBox f20497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f20498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f20499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f20500x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LinearLayout f20501y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f20502z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36094B);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f20501y;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void d() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(p099h.g.f36249h, (ViewGroup) this, false);
        this.f20497u = checkBox;
        a(checkBox);
    }

    private void e() {
        ImageView imageView = (ImageView) getInflater().inflate(p099h.g.f36250i, (ViewGroup) this, false);
        this.f20494r = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(p099h.g.f36252k, (ViewGroup) this, false);
        this.f20495s = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f20491F == null) {
            this.f20491F = LayoutInflater.from(getContext());
        }
        return this.f20491F;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f20499w;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f20500x;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20500x.getLayoutParams();
        rect.top += this.f20500x.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i10) {
        this.f20493q = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f20493q;
    }

    public void h(boolean z10, char c10) {
        int i10 = (z10 && this.f20493q.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f20498v.setText(this.f20493q.h());
        }
        if (this.f20498v.getVisibility() != i10) {
            this.f20498v.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f20502z);
        TextView textView = (TextView) findViewById(p099h.f.f36212N);
        this.f20496t = textView;
        int i10 = this.f20486A;
        if (i10 != -1) {
            textView.setTextAppearance(this.f20487B, i10);
        }
        this.f20498v = (TextView) findViewById(p099h.f.f36205G);
        ImageView imageView = (ImageView) findViewById(p099h.f.f36208J);
        this.f20499w = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f20489D);
        }
        this.f20500x = (ImageView) findViewById(p099h.f.f36234s);
        this.f20501y = (LinearLayout) findViewById(p099h.f.f36228m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f20494r != null && this.f20488C) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f20494r.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f20495s == null && this.f20497u == null) {
            return;
        }
        if (this.f20493q.m()) {
            if (this.f20495s == null) {
                g();
            }
            compoundButton = this.f20495s;
            view = this.f20497u;
        } else {
            if (this.f20497u == null) {
                d();
            }
            compoundButton = this.f20497u;
            view = this.f20495s;
        }
        if (z10) {
            compoundButton.setChecked(this.f20493q.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f20497u;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f20495s;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f20493q.m()) {
            if (this.f20495s == null) {
                g();
            }
            compoundButton = this.f20495s;
        } else {
            if (this.f20497u == null) {
                d();
            }
            compoundButton = this.f20497u;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f20492G = z10;
        this.f20488C = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f20500x;
        if (imageView != null) {
            imageView.setVisibility((this.f20490E || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f20493q.z() || this.f20492G;
        if (z10 || this.f20488C) {
            ImageView imageView = this.f20494r;
            if (imageView == null && drawable == null && !this.f20488C) {
                return;
            }
            if (imageView == null) {
                e();
            }
            if (drawable == null && !this.f20488C) {
                this.f20494r.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f20494r;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f20494r.getVisibility() != 0) {
                this.f20494r.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f20496t.getVisibility() != 8) {
                this.f20496t.setVisibility(8);
            }
        } else {
            this.f20496t.setText(charSequence);
            if (this.f20496t.getVisibility() != 0) {
                this.f20496t.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        h0 h0VarV = h0.v(getContext(), attributeSet, p099h.j.f36376T1, i10, 0);
        this.f20502z = h0VarV.g(p099h.j.f36384V1);
        this.f20486A = h0VarV.n(p099h.j.f36380U1, -1);
        this.f20488C = h0VarV.a(p099h.j.f36388W1, false);
        this.f20487B = context;
        this.f20489D = h0VarV.g(p099h.j.f36392X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, p099h.a.f36130y, 0);
        this.f20490E = typedArrayObtainStyledAttributes.hasValue(0);
        h0VarV.x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
