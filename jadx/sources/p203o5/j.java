package p203o5;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h implements g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f40396t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f40397u;

    public j(Drawable drawable) {
        this.f40396t = drawable;
    }

    @Override // p203o5.g
    public Drawable A0() {
        Drawable.ConstantState constantState;
        Drawable drawable = this.f40396t;
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    @Override // p203o5.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f40396t = null;
        this.f40397u = true;
    }

    @Override // p203o5.e, p203o5.m
    public int getHeight() {
        Drawable drawable = this.f40396t;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p203o5.e, p203o5.m
    public int getWidth() {
        Drawable drawable = this.f40396t;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p203o5.e
    public boolean isClosed() {
        return this.f40397u;
    }

    @Override // p203o5.e
    public int k() {
        return getWidth() * getHeight() * 4;
    }
}
