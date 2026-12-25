package W9;

import S9.g;
import X9.i;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f18239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f18240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f18241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function2 f18242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f18243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p012ab.a f18244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f18245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f18246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f18247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map f18248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f18249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final L9.d f18250m;

    public e(String str, i iVar, Map map, Map map2, Function2 function2, List list) {
        n.g(str, "name");
        n.g(iVar, "objectDefinition");
        n.g(map, "viewManagerDefinitions");
        n.g(map2, "eventListeners");
        n.g(list, "classData");
        this.f18238a = str;
        this.f18239b = iVar;
        this.f18240c = map;
        this.f18241d = map2;
        this.f18242e = function2;
        this.f18243f = list;
        this.f18244g = iVar.f();
        this.f18245h = iVar.h();
        this.f18246i = iVar.b();
        this.f18247j = iVar.d();
        this.f18248k = iVar.g();
        this.f18249l = iVar.c();
        this.f18250m = iVar.e();
    }

    public final Map a() {
        return this.f18246i;
    }

    public final List b() {
        return this.f18243f;
    }

    public final Map c() {
        return this.f18241d;
    }

    public final g d() {
        return this.f18247j;
    }

    public final String e() {
        return this.f18238a;
    }

    public final i f() {
        return this.f18239b;
    }

    public final Function2 g() {
        return this.f18242e;
    }

    public final Map h() {
        return this.f18240c;
    }
}
