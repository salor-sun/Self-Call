package com.facebook.imagepipeline.producers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p133j5.InterfaceC2583v;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2020e implements e0 {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final Set f28900D = p132j4.h.f("id", "uri_source");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Object f28901E = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f28902A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f28903B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final InterfaceC2583v f28904C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p287u5.b f28905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f28906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f28907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final g0 f28908t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f28909u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final u5.b.c f28910v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map f28911w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f28912x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p119i5.f f28913y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f28914z;

    public C2020e(p287u5.b bVar, String str, g0 g0Var, Object obj, u5.b.c cVar, boolean z10, boolean z11, p119i5.f fVar, InterfaceC2583v interfaceC2583v) {
        this(bVar, str, null, null, g0Var, obj, cVar, z10, z11, fVar, interfaceC2583v);
    }

    public static void c(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).b();
        }
    }

    public static void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).a();
        }
    }

    public static void f(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).d();
        }
    }

    public static void g(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized p119i5.f B() {
        return this.f28913y;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public p287u5.b E() {
        return this.f28905q;
    }

    @Override // U4.a
    public void J(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            o((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized boolean M() {
        return this.f28912x;
    }

    @Override // U4.a
    public Object P(String str) {
        return this.f28911w.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public u5.b.c S() {
        return this.f28910v;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public Object a() {
        return this.f28909u;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void b(f0 f0Var) {
        boolean z10;
        synchronized (this) {
            this.f28903B.add(f0Var);
            z10 = this.f28902A;
        }
        if (z10) {
            f0Var.b();
        }
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public InterfaceC2583v e() {
        return this.f28904C;
    }

    @Override // U4.a
    public Map getExtras() {
        return this.f28911w;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public String getId() {
        return this.f28906r;
    }

    public void h() {
        c(i());
    }

    public synchronized List i() {
        if (this.f28902A) {
            return null;
        }
        this.f28902A = true;
        return new ArrayList(this.f28903B);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void j(String str, String str2) {
        this.f28911w.put("origin", str);
        this.f28911w.put("origin_sub", str2);
    }

    public synchronized List l(boolean z10) {
        if (z10 == this.f28914z) {
            return null;
        }
        this.f28914z = z10;
        return new ArrayList(this.f28903B);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public String m() {
        return this.f28907s;
    }

    public synchronized List n(boolean z10) {
        if (z10 == this.f28912x) {
            return null;
        }
        this.f28912x = z10;
        return new ArrayList(this.f28903B);
    }

    @Override // U4.a
    public void o(String str, Object obj) {
        if (f28900D.contains(str)) {
            return;
        }
        this.f28911w.put(str, obj);
    }

    public synchronized List p(p119i5.f fVar) {
        if (fVar == this.f28913y) {
            return null;
        }
        this.f28913y = fVar;
        return new ArrayList(this.f28903B);
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public void s(String str) {
        j(str, "default");
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public g0 u() {
        return this.f28908t;
    }

    @Override // com.facebook.imagepipeline.producers.e0
    public synchronized boolean z() {
        return this.f28914z;
    }

    public C2020e(p287u5.b bVar, String str, String str2, Map map, g0 g0Var, Object obj, u5.b.c cVar, boolean z10, boolean z11, p119i5.f fVar, InterfaceC2583v interfaceC2583v) {
        this.f28905q = bVar;
        this.f28906r = str;
        HashMap map2 = new HashMap();
        this.f28911w = map2;
        map2.put("id", str);
        map2.put("uri_source", bVar == null ? "null-request" : bVar.v());
        J(map);
        this.f28907s = str2;
        this.f28908t = g0Var;
        this.f28909u = obj == null ? f28901E : obj;
        this.f28910v = cVar;
        this.f28912x = z10;
        this.f28913y = fVar;
        this.f28914z = z11;
        this.f28902A = false;
        this.f28903B = new ArrayList();
        this.f28904C = interfaceC2583v;
    }
}
