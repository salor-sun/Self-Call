package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.c0;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends c0 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f30635n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Integer f30636o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Integer f30637p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        n.g(context, "context");
        this.f30635n0 = true;
    }

    private final ColorStateList r(int i10) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i10});
    }

    public final void s(Drawable drawable, Integer num) {
        n.g(drawable, "drawable");
        if (num == null) {
            drawable.clearColorFilter();
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        setBackground(new RippleDrawable(r(i10), new ColorDrawable(i10), null));
    }

    @Override // androidx.appcompat.widget.c0, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f30635n0 || isChecked() == z10) {
            super.setChecked(isChecked());
            return;
        }
        this.f30635n0 = false;
        super.setChecked(z10);
        setTrackColor(z10);
    }

    public final void setOn(boolean z10) {
        if (isChecked() != z10) {
            super.setChecked(z10);
            setTrackColor(z10);
        }
        this.f30635n0 = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        n.f(thumbDrawable, "getThumbDrawable(...)");
        s(thumbDrawable, num);
        if (num == null || !(super.getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateListR = r(num.intValue());
        Drawable background = super.getBackground();
        n.e(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateListR);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        n.f(trackDrawable, "getTrackDrawable(...)");
        s(trackDrawable, num);
    }

    public final void setTrackColorForFalse(Integer num) {
        if (n.c(num, this.f30636o0)) {
            return;
        }
        this.f30636o0 = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.f30636o0);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (n.c(num, this.f30637p0)) {
            return;
        }
        this.f30637p0 = num;
        if (isChecked()) {
            setTrackColor(this.f30637p0);
        }
    }

    private final void setTrackColor(boolean z10) {
        Integer num = this.f30637p0;
        if (num == null && this.f30636o0 == null) {
            return;
        }
        if (!z10) {
            num = this.f30636o0;
        }
        setTrackColor(num);
    }
}
