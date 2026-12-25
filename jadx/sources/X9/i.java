package X9;

import Na.O;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p012ab.a f18658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f18659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f18660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S9.g f18661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f18662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18663f;

    public i(p012ab.a aVar, Map map, Map map2, S9.g gVar, Map map3, Map map4) {
        p026bb.n.g(aVar, "legacyConstantsProvider");
        p026bb.n.g(map, "syncFunctions");
        p026bb.n.g(map2, "asyncFunctions");
        p026bb.n.g(map3, "properties");
        p026bb.n.g(map4, "constants");
        this.f18658a = aVar;
        this.f18659b = map;
        this.f18660c = map2;
        this.f18661d = gVar;
        this.f18662e = map3;
        this.f18663f = map4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j(i iVar, i iVar2) {
        return O.o((Map) iVar.f18658a.invoke(), (Map) iVar2.f18658a.invoke());
    }

    public final Map b() {
        return this.f18660c;
    }

    public final Map c() {
        return this.f18663f;
    }

    public final S9.g d() {
        return this.f18661d;
    }

    public final L9.d e() {
        return new L9.d(this.f18659b.values().iterator(), this.f18660c.values().iterator());
    }

    public final p012ab.a f() {
        return this.f18658a;
    }

    public final Map g() {
        return this.f18662e;
    }

    public final Map h() {
        return this.f18659b;
    }

    public final i i(final i iVar) {
        if (iVar == null) {
            return this;
        }
        p012ab.a aVar = new p012ab.a() { // from class: X9.h
            @Override // p012ab.a
            public final Object invoke() {
                return i.j(this.f18656q, iVar);
            }
        };
        Map mapO = O.o(this.f18659b, iVar.f18659b);
        Map mapO2 = O.o(this.f18660c, iVar.f18660c);
        S9.g gVar = this.f18661d;
        return new i(aVar, mapO, mapO2, gVar != null ? gVar.b(iVar.f18661d) : null, O.o(this.f18662e, iVar.f18662e), O.o(this.f18663f, iVar.f18663f));
    }
}
