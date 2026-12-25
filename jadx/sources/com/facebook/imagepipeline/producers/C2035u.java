package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2035u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2035u f29032a = new C2035u();

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.u$a */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private C2035u() {
    }

    public static final p105h5.j a(p287u5.b bVar, p105h5.j jVar, p105h5.j jVar2, Map map) {
        String strF;
        p026bb.n.g(bVar, "imageRequest");
        if (bVar.c() == p287u5.b.EnumC0588b.SMALL) {
            return jVar;
        }
        if (bVar.c() == p287u5.b.EnumC0588b.DEFAULT) {
            return jVar2;
        }
        if (bVar.c() != p287u5.b.EnumC0588b.DYNAMIC || map == null || (strF = bVar.f()) == null) {
            return null;
        }
        return (p105h5.j) map.get(strF);
    }
}
