package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f32598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32599d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Q7.d f32602g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f32596a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q7.f f32597b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f32600e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f32601f = new WeakReference(null);

    class a extends Q7.f {
        a() {
        }

        @Override // Q7.f
        public void a(int i10) {
            j.this.f32600e = true;
            b bVar = (b) j.this.f32601f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // Q7.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            j.this.f32600e = true;
            b bVar = (b) j.this.f32601f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public j(b bVar) {
        j(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f32596a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f32596a.measureText(charSequence, 0, charSequence.length());
    }

    private void i(String str) {
        this.f32598c = d(str);
        this.f32599d = c(str);
        this.f32600e = false;
    }

    public Q7.d e() {
        return this.f32602g;
    }

    public float f(String str) {
        if (!this.f32600e) {
            return this.f32599d;
        }
        i(str);
        return this.f32599d;
    }

    public TextPaint g() {
        return this.f32596a;
    }

    public float h(String str) {
        if (!this.f32600e) {
            return this.f32598c;
        }
        i(str);
        return this.f32598c;
    }

    public void j(b bVar) {
        this.f32601f = new WeakReference(bVar);
    }

    public void k(Q7.d dVar, Context context) {
        if (this.f32602g != dVar) {
            this.f32602g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f32596a, this.f32597b);
                b bVar = (b) this.f32601f.get();
                if (bVar != null) {
                    this.f32596a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f32596a, this.f32597b);
                this.f32600e = true;
            }
            b bVar2 = (b) this.f32601f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l(boolean z10) {
        this.f32600e = z10;
    }

    public void m(boolean z10) {
        this.f32600e = z10;
    }

    public void n(Context context) {
        this.f32602g.n(context, this.f32596a, this.f32597b);
    }
}
