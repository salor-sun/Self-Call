package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final m f28333k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.b f28334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z3.f.b f28335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W3.b f28336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f28337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f28338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f28339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final F3.k f28340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f28341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f28342i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private V3.f f28343j;

    public e(Context context, G3.b bVar, Z3.f.b bVar2, W3.b bVar3, c.a aVar, Map map, List list, F3.k kVar, f fVar, int i10) {
        super(context.getApplicationContext());
        this.f28334a = bVar;
        this.f28336c = bVar3;
        this.f28337d = aVar;
        this.f28338e = list;
        this.f28339f = map;
        this.f28340g = kVar;
        this.f28341h = fVar;
        this.f28342i = i10;
        this.f28335b = Z3.f.a(bVar2);
    }

    public G3.b a() {
        return this.f28334a;
    }

    public List b() {
        return this.f28338e;
    }

    public synchronized V3.f c() {
        try {
            if (this.f28343j == null) {
                this.f28343j = (V3.f) this.f28337d.build().R();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f28343j;
    }

    public m d(Class cls) {
        m mVar = (m) this.f28339f.get(cls);
        if (mVar == null) {
            for (Map.Entry entry : this.f28339f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (m) entry.getValue();
                }
            }
        }
        return mVar == null ? f28333k : mVar;
    }

    public F3.k e() {
        return this.f28340g;
    }

    public f f() {
        return this.f28341h;
    }

    public int g() {
        return this.f28342i;
    }

    public i h() {
        return (i) this.f28335b.get();
    }
}
