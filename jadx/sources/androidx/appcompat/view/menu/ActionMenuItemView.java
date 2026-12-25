package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.S;
import androidx.appcompat.widget.m0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends D implements k.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    e.b f20471A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private S f20472B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    b f20473C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f20474D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f20475E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f20476F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f20477G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f20478H;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    g f20479x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f20480y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f20481z;

    private class a extends S {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.S
        public p169m.e b() {
            b bVar = ActionMenuItemView.this.f20473C;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.S
        protected boolean c() {
            p169m.e eVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f20471A;
            return bVar != null && bVar.b(actionMenuItemView.f20479x) && (eVarB = b()) != null && eVarB.a();
        }
    }

    public static abstract class b {
        public abstract p169m.e a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean v() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void w() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f20480y);
        if (this.f20481z != null && (!this.f20479x.B() || (!this.f20474D && !this.f20475E))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f20480y : null);
        CharSequence contentDescription = this.f20479x.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f20479x.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f20479x.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            m0.a(this, z12 ? null : this.f20479x.getTitle());
        } else {
            m0.a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return u();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return u() && this.f20479x.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void c(g gVar, int i10) {
        this.f20479x = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.i(this));
        setId(gVar.getItemId());
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f20472B == null) {
            this.f20472B = new a();
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean f() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.f20479x;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f20471A;
        if (bVar != null) {
            bVar.b(this.f20479x);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f20474D = v();
        w();
    }

    @Override // androidx.appcompat.widget.D, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean zU = u();
        if (zU && (i12 = this.f20477G) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f20476F) : this.f20476F;
        if (mode != 1073741824 && this.f20476F > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zU || this.f20481z == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f20481z.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        S s10;
        if (this.f20479x.hasSubMenu() && (s10 = this.f20472B) != null && s10.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f20475E != z10) {
            this.f20475E = z10;
            g gVar = this.f20479x;
            if (gVar != null) {
                gVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f20481z = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f20478H;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        w();
    }

    public void setItemInvoker(e.b bVar) {
        this.f20471A = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f20477G = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f20473C = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f20480y = charSequence;
        w();
    }

    public boolean u() {
        return !TextUtils.isEmpty(getText());
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f20474D = v();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p099h.j.f36507v, i10, 0);
        this.f20476F = typedArrayObtainStyledAttributes.getDimensionPixelSize(p099h.j.f36512w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f20478H = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f20477G = -1;
        setSaveEnabled(false);
    }
}
