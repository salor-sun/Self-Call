package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C1671p;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import p087g1.B;

/* JADX INFO: loaded from: classes2.dex */
public class CheckableImageButton extends C1671p implements Checkable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f32478w = {R.attr.state_checked};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f32479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f32480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f32481v;

    class a extends C1734a {
        a() {
        }

        @Override // androidx.core.view.C1734a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C1734a
        public void g(View view, B b10) {
            super.g(view, b10);
            b10.s0(CheckableImageButton.this.a());
            b10.t0(CheckableImageButton.this.isChecked());
        }
    }

    static class b extends p171m1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f32483s;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f32483s = parcel.readInt() == 1;
        }

        @Override // p171m1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32483s ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            b(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p099h.a.f36093A);
    }

    public boolean a() {
        return this.f32480u;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f32479t;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f32479t) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f32478w;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        setChecked(bVar.f32483s);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f32483s = this.f32479t;
        return bVar;
    }

    public void setCheckable(boolean z10) {
        if (this.f32480u != z10) {
            this.f32480u = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f32480u || this.f32479t == z10) {
            return;
        }
        this.f32479t = z10;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z10) {
        this.f32481v = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f32481v) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f32479t);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f32480u = true;
        this.f32481v = true;
        AbstractC1735a0.m0(this, new a());
    }
}
