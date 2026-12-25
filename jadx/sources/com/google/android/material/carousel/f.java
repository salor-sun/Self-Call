package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f32157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f32158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32160d;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f32161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f32162b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f32164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f32165e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f32163c = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f32166f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f32167g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f32168h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f32169i = -1;

        b(float f10, float f11) {
            this.f32161a = f10;
            this.f32162b = f11;
        }

        private static float j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        b a(float f10, float f11, float f12) {
            return d(f10, f11, f12, false, true);
        }

        b b(float f10, float f11, float f12) {
            return c(f10, f11, f12, false);
        }

        b c(float f10, float f11, float f12, boolean z10) {
            return d(f10, f11, f12, z10, false);
        }

        b d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.f32162b;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return e(f10, f11, f12, z10, z11, fAbs);
        }

        b e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        b f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f32169i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f32169i = this.f32163c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f32164d == null) {
                    this.f32164d = cVar;
                    this.f32166f = this.f32163c.size();
                }
                if (this.f32167g != -1 && this.f32163c.size() - this.f32167g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f32164d.f32173d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f32165e = cVar;
                this.f32167g = this.f32163c.size();
            } else {
                if (this.f32164d == null && cVar.f32173d < this.f32168h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f32165e != null && cVar.f32173d > this.f32168h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f32168h = cVar.f32173d;
            this.f32163c.add(cVar);
            return this;
        }

        b g(float f10, float f11, float f12, int i10) {
            return h(f10, f11, f12, i10, false);
        }

        b h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        f i() {
            if (this.f32164d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f32163c.size(); i10++) {
                c cVar = (c) this.f32163c.get(i10);
                arrayList.add(new c(j(this.f32164d.f32171b, this.f32161a, this.f32166f, i10), cVar.f32171b, cVar.f32172c, cVar.f32173d, cVar.f32174e, cVar.f32175f, cVar.f32176g, cVar.f32177h));
            }
            return new f(this.f32161a, arrayList, this.f32166f, this.f32167g);
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f32170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f32171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f32172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f32173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f32174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f32175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f32176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f32177h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f10) {
            return new c(C7.a.a(cVar.f32170a, cVar2.f32170a, f10), C7.a.a(cVar.f32171b, cVar2.f32171b, f10), C7.a.a(cVar.f32172c, cVar2.f32172c, f10), C7.a.a(cVar.f32173d, cVar2.f32173d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f32170a = f10;
            this.f32171b = f11;
            this.f32172c = f12;
            this.f32173d = f13;
            this.f32174e = z10;
            this.f32175f = f14;
            this.f32176g = f15;
            this.f32177h = f16;
        }
    }

    static f m(f fVar, f fVar2, float f10) {
        if (fVar.f() != fVar2.f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listG = fVar.g();
        List listG2 = fVar2.g();
        if (listG.size() != listG2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < fVar.g().size(); i10++) {
            arrayList.add(c.a((c) listG.get(i10), (c) listG2.get(i10), f10));
        }
        return new f(fVar.f(), arrayList, C7.a.c(fVar.b(), fVar2.b(), f10), C7.a.c(fVar.i(), fVar2.i(), f10));
    }

    static f n(f fVar, float f10) {
        b bVar = new b(fVar.f(), f10);
        float f11 = (f10 - fVar.j().f32171b) - (fVar.j().f32173d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            c cVar = (c) fVar.g().get(size);
            bVar.d((cVar.f32173d / 2.0f) + f11, cVar.f32172c, cVar.f32173d, size >= fVar.b() && size <= fVar.i(), cVar.f32174e);
            f11 += cVar.f32173d;
            size--;
        }
        return bVar.i();
    }

    c a() {
        return (c) this.f32158b.get(this.f32159c);
    }

    int b() {
        return this.f32159c;
    }

    c c() {
        return (c) this.f32158b.get(0);
    }

    c d() {
        for (int i10 = 0; i10 < this.f32158b.size(); i10++) {
            c cVar = (c) this.f32158b.get(i10);
            if (!cVar.f32174e) {
                return cVar;
            }
        }
        return null;
    }

    List e() {
        return this.f32158b.subList(this.f32159c, this.f32160d + 1);
    }

    float f() {
        return this.f32157a;
    }

    List g() {
        return this.f32158b;
    }

    c h() {
        return (c) this.f32158b.get(this.f32160d);
    }

    int i() {
        return this.f32160d;
    }

    c j() {
        List list = this.f32158b;
        return (c) list.get(list.size() - 1);
    }

    c k() {
        for (int size = this.f32158b.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f32158b.get(size);
            if (!cVar.f32174e) {
                return cVar;
            }
        }
        return null;
    }

    int l() {
        Iterator it = this.f32158b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f32174e) {
                i10++;
            }
        }
        return this.f32158b.size() - i10;
    }

    private f(float f10, List list, int i10, int i11) {
        this.f32157a = f10;
        this.f32158b = Collections.unmodifiableList(list);
        this.f32159c = i10;
        this.f32160d = i11;
    }
}
