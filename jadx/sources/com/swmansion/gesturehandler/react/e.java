package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import A8.B;
import A8.C0625b;
import A8.p;
import A8.q;
import A8.t;
import A8.u;
import A8.x;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33360a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC0627d.c[] f33361b = {new q.d(), new B.b(), new A8.o.b(), new t.b(), new u.a(), new x.b(), new C0625b.C0001b(), new p.a(), new A8.m.b()};

    private e() {
    }

    public final AbstractC0627d.c a(AbstractC0627d abstractC0627d) {
        p026bb.n.g(abstractC0627d, "handler");
        for (AbstractC0627d.c cVar : f33361b) {
            if (p026bb.n.c(cVar.e(), abstractC0627d.getClass())) {
                return cVar;
            }
        }
        return null;
    }

    public final AbstractC0627d.c b(String str) {
        p026bb.n.g(str, "handlerName");
        for (AbstractC0627d.c cVar : f33361b) {
            if (p026bb.n.c(cVar.d(), str)) {
                return cVar;
            }
        }
        return null;
    }
}
