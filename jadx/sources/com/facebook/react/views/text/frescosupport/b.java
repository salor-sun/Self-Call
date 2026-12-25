package com.facebook.react.views.text.frescosupport;

import A6.p;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.AbstractC2098f;
import com.facebook.react.uimanager.AbstractC2100g;
import com.facebook.react.uimanager.J;
import com.facebook.react.views.image.d;
import p026bb.n;
import p287u5.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final J4.b f30701A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Drawable f30702B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f30703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ReadableMap f30704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C4.b f30705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f30706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f30707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f30708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Uri f30709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f30710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f30711z;

    public b(Resources resources, int i10, int i11, int i12, Uri uri, ReadableMap readableMap, C4.b bVar, Object obj, String str) {
        n.g(resources, "resources");
        n.g(bVar, "draweeControllerBuilder");
        this.f30703r = i12;
        this.f30704s = readableMap;
        this.f30705t = bVar;
        this.f30706u = obj;
        this.f30707v = str;
        if (uri == null) {
            uri = Uri.EMPTY;
            n.f(uri, "EMPTY");
        }
        this.f30709x = uri;
        this.f30710y = (int) J.h(i11);
        this.f30711z = (int) J.h(i10);
        this.f30701A = new J4.b(G4.b.t(resources).a());
    }

    @Override // A6.p
    public Drawable a() {
        return this.f30702B;
    }

    @Override // A6.p
    public int b() {
        return this.f30711z;
    }

    @Override // A6.p
    public void c() {
        this.f30701A.i();
    }

    @Override // A6.p
    public void d() {
        this.f30701A.j();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        n.g(canvas, "canvas");
        n.g(charSequence, "text");
        n.g(paint, "paint");
        if (a() == null) {
            c cVarX = c.x(this.f30709x);
            d6.b.a aVar = p050d6.b.f34297D;
            n.d(cVarX);
            p050d6.b bVarB = d6.b.a.b(aVar, cVarX, this.f30704s, null, 4, null);
            ((G4.a) this.f30701A.f()).t(d.c(this.f30707v));
            this.f30705t.x();
            this.f30705t.D(this.f30701A.e());
            Object obj = this.f30706u;
            if (obj != null) {
                n.f(this.f30705t.z(obj), "setCallerContext(...)");
            }
            this.f30705t.B(bVarB);
            C4.a aVarA = this.f30705t.a();
            n.f(aVarA, "build(...)");
            this.f30701A.n(aVarA);
            this.f30705t.x();
            Drawable drawableG = this.f30701A.g();
            if (drawableG == null) {
                throw new IllegalStateException("Required value was null.");
            }
            drawableG.setBounds(0, 0, this.f30710y, this.f30711z);
            if (this.f30703r != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    AbstractC2100g.a();
                    drawableG.setColorFilter(AbstractC2098f.a(this.f30703r, BlendMode.SRC_IN));
                } else {
                    drawableG.setColorFilter(new PorterDuffColorFilter(this.f30703r, PorterDuff.Mode.SRC_IN));
                }
            }
            drawableG.setCallback(this.f30708w);
            this.f30702B = drawableG;
        }
        canvas.save();
        Drawable drawableA = a();
        if (drawableA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.translate(f10, ((i13 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - (drawableA.getBounds().height() / 2));
        drawableA.draw(canvas);
        canvas.restore();
    }

    @Override // A6.p
    public void e() {
        this.f30701A.i();
    }

    @Override // A6.p
    public void f() {
        this.f30701A.j();
    }

    @Override // A6.p
    public void g(TextView textView) {
        this.f30708w = textView;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        n.g(paint, "paint");
        n.g(charSequence, "text");
        if (fontMetricsInt != null) {
            int i12 = -this.f30711z;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i12;
            fontMetricsInt.bottom = 0;
        }
        return this.f30710y;
    }
}
