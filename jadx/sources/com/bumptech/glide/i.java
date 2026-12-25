package com.bumptech.glide;

import F3.t;
import F3.v;
import J3.o;
import J3.p;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f28356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U3.a f28357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final U3.e f28358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final U3.f f28359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f28360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final R3.f f28361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final U3.b f28362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final U3.d f28363h = new U3.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final U3.c f28364i = new U3.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p073f1.e f28365j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public i() {
        p073f1.e eVarE = p005a4.a.e();
        this.f28365j = eVarE;
        this.f28356a = new p(eVarE);
        this.f28357b = new U3.a();
        this.f28358c = new U3.e();
        this.f28359d = new U3.f();
        this.f28360e = new com.bumptech.glide.load.data.f();
        this.f28361f = new R3.f();
        this.f28362g = new U3.b();
        v(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f28358c.d(cls, cls2)) {
            for (Class cls5 : this.f28361f.b(cls4, cls3)) {
                arrayList.add(new F3.i(cls, cls4, cls5, this.f28358c.b(cls, cls4), this.f28361f.a(cls4, cls5), this.f28365j));
            }
        }
        return arrayList;
    }

    public i a(Class cls, D3.d dVar) {
        this.f28357b.a(cls, dVar);
        return this;
    }

    public i b(Class cls, D3.k kVar) {
        this.f28359d.a(cls, kVar);
        return this;
    }

    public i c(Class cls, Class cls2, D3.j jVar) {
        e("legacy_append", cls, cls2, jVar);
        return this;
    }

    public i d(Class cls, Class cls2, o oVar) {
        this.f28356a.a(cls, cls2, oVar);
        return this;
    }

    public i e(String str, Class cls, Class cls2, D3.j jVar) {
        this.f28358c.a(str, jVar, cls, cls2);
        return this;
    }

    public List g() {
        List listB = this.f28362g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public t h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        t tVarA = this.f28364i.a(cls, cls2, cls3);
        t tVar = null;
        if (this.f28364i.c(tVarA)) {
            return null;
        }
        if (tVarA != null) {
            return tVarA;
        }
        List listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            tVar = new t(cls4, cls5, cls6, listF, this.f28365j);
        }
        this.f28364i.d(cls4, cls5, cls6, tVar);
        return tVar;
    }

    public List i(Object obj) {
        return this.f28356a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List listA = this.f28363h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.f28356a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f28358c.d((Class) it.next(), cls2)) {
                    if (!this.f28361f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f28363h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public D3.k k(v vVar) {
        D3.k kVarB = this.f28359d.b(vVar.b());
        if (kVarB != null) {
            return kVarB;
        }
        throw new d(vVar.b());
    }

    public com.bumptech.glide.load.data.e l(Object obj) {
        return this.f28360e.a(obj);
    }

    public D3.d m(Object obj) {
        D3.d dVarB = this.f28357b.b(obj.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(obj.getClass());
    }

    public boolean n(v vVar) {
        return this.f28359d.b(vVar.b()) != null;
    }

    public i o(Class cls, Class cls2, D3.j jVar) {
        q("legacy_prepend_all", cls, cls2, jVar);
        return this;
    }

    public i p(Class cls, Class cls2, o oVar) {
        this.f28356a.f(cls, cls2, oVar);
        return this;
    }

    public i q(String str, Class cls, Class cls2, D3.j jVar) {
        this.f28358c.e(str, jVar, cls, cls2);
        return this;
    }

    public i r(ImageHeaderParser imageHeaderParser) {
        this.f28362g.a(imageHeaderParser);
        return this;
    }

    public i s(com.bumptech.glide.load.data.e.a aVar) {
        this.f28360e.b(aVar);
        return this;
    }

    public i t(Class cls, Class cls2, R3.e eVar) {
        this.f28361f.c(cls, cls2, eVar);
        return this;
    }

    public i u(Class cls, Class cls2, o oVar) {
        this.f28356a.g(cls, cls2, oVar);
        return this;
    }

    public final i v(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f28358c.f(arrayList);
        return this;
    }
}
