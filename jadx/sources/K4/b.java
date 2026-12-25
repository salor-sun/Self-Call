package K4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements K4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8253e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private K4.a f8254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8255b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorFilter f8256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f8257d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(K4.a aVar) {
        this.f8254a = aVar;
    }

    @Override // K4.d
    public int a() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.a();
    }

    @Override // K4.d
    public int b() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.b();
    }

    @Override // K4.a
    public int c() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return -1;
        }
        n.d(aVar);
        return aVar.c();
    }

    @Override // K4.a
    public void clear() {
        K4.a aVar = this.f8254a;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // K4.a
    public void d(Rect rect) {
        n.g(rect, "bounds");
        K4.a aVar = this.f8254a;
        if (aVar != null) {
            aVar.d(rect);
        }
        this.f8257d = rect;
    }

    @Override // K4.a
    public int e() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return -1;
        }
        n.d(aVar);
        return aVar.e();
    }

    @Override // K4.a
    public void f(ColorFilter colorFilter) {
        K4.a aVar = this.f8254a;
        if (aVar != null) {
            aVar.f(colorFilter);
        }
        this.f8256c = colorFilter;
    }

    @Override // K4.d
    public int g() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.g();
    }

    @Override // K4.a
    public boolean h(Drawable drawable, Canvas canvas, int i10) {
        n.g(drawable, "parent");
        n.g(canvas, "canvas");
        K4.a aVar = this.f8254a;
        return aVar != null && aVar.h(drawable, canvas, i10);
    }

    @Override // K4.a
    public void j(K4.a.InterfaceC0128a interfaceC0128a) {
        K4.a aVar = this.f8254a;
        if (aVar != null) {
            aVar.j(interfaceC0128a);
        }
    }

    @Override // K4.d
    public int k() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.k();
    }

    @Override // K4.d
    public int l(int i10) {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.l(i10);
    }

    @Override // K4.a
    public void m(int i10) {
        K4.a aVar = this.f8254a;
        if (aVar != null) {
            aVar.m(i10);
        }
        this.f8255b = i10;
    }

    @Override // K4.d
    public int n() {
        K4.a aVar = this.f8254a;
        if (aVar == null) {
            return 0;
        }
        n.d(aVar);
        return aVar.n();
    }
}
