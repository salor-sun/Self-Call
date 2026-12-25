package p039ca;

import Ma.D;
import Z9.c;
import android.net.Uri;
import android.os.Bundle;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import p025ba.i;
import p026bb.E;
import p026bb.n;
import p125ib.d;
import p322wc.a;

/* JADX INFO: loaded from: classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f27862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F f27863b;

    public X(d dVar) {
        n.g(dVar, "klass");
        this.f27862a = dVar;
        F qVar = n.c(dVar, E.b(D.class)) ? new F.q() : n.c(dVar, E.b(Bundle.class)) ? new F.e() : n.c(dVar, E.b(int[].class)) ? new F.m() : n.c(dVar, E.b(float[].class)) ? new F.l() : n.c(dVar, E.b(double[].class)) ? new F.h() : n.c(dVar, E.b(boolean[].class)) ? new F.d() : n.c(dVar, E.b(byte[].class)) ? new F.f() : n.c(dVar, E.b(URI.class)) ? new F.t() : n.c(dVar, E.b(URL.class)) ? new F.u() : n.c(dVar, E.b(Uri.class)) ? new F.a() : n.c(dVar, E.b(File.class)) ? new F.k() : n.c(dVar, E.b(Pair.class)) ? new F.p() : n.c(dVar, E.b(Long.TYPE)) ? new F.n() : n.c(dVar, E.b(a.class)) ? new F.i() : n.c(dVar, E.b(Object.class)) ? new F.b() : null;
        this.f27863b = qVar == null ? Map.class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.o() : Enum.class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.j() : c.class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.s() : i.class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.r() : Object[].class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.c() : Collection.class.isAssignableFrom(Za.a.b(this.f27862a)) ? new F.g() : new F.q() : qVar;
    }

    public final Object b(Object obj) {
        return this.f27863b.a(obj);
    }
}
