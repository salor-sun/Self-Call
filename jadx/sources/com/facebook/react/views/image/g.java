package com.facebook.react.views.image;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends F4.g implements C4.d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f30389u = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private static final class b extends Drawable {
        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            n.g(canvas, "canvas");
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public g() {
        super(new b());
    }

    @Override // C4.d
    public void a(String str, Object obj) {
        n.g(str, "id");
    }

    @Override // C4.d
    public void f(String str) {
        n.g(str, "id");
    }

    @Override // F4.g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        x(i10, 10000);
        return super.onLevelChange(i10);
    }

    @Override // C4.d
    public void r(String str, Throwable th) {
        n.g(str, "id");
        n.g(th, "throwable");
    }

    public abstract void x(int i10, int i11);
}
