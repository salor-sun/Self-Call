package Kb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.O;
import Nb.c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0130a f8289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f8290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f8291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f8292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f8293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f8296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f8297i;

    /* JADX INFO: renamed from: Kb.a$a, reason: collision with other inner class name */
    public enum EnumC0130a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f8298A = Ta.a.a(a());

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final C0131a f8299r = new C0131a(null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final Map f8300s;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f8308q;

        /* JADX INFO: renamed from: Kb.a$a$a, reason: collision with other inner class name */
        public static final class C0131a {
            public /* synthetic */ C0131a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EnumC0130a a(int i10) {
                EnumC0130a enumC0130a = (EnumC0130a) EnumC0130a.f8300s.get(Integer.valueOf(i10));
                return enumC0130a == null ? EnumC0130a.UNKNOWN : enumC0130a;
            }

            private C0131a() {
            }
        }

        static {
            EnumC0130a[] enumC0130aArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(enumC0130aArrValues.length), 16));
            for (EnumC0130a enumC0130a : enumC0130aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0130a.f8308q), enumC0130a);
            }
            f8300s = linkedHashMap;
        }

        EnumC0130a(int i10) {
            this.f8308q = i10;
        }

        public static final EnumC0130a g(int i10) {
            return f8299r.a(i10);
        }
    }

    public a(EnumC0130a enumC0130a, c cVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        n.g(enumC0130a, "kind");
        n.g(cVar, "metadataVersion");
        this.f8289a = enumC0130a;
        this.f8290b = cVar;
        this.f8291c = strArr;
        this.f8292d = strArr2;
        this.f8293e = strArr3;
        this.f8294f = str;
        this.f8295g = i10;
        this.f8296h = str2;
        this.f8297i = bArr;
    }

    private final boolean h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final String[] a() {
        return this.f8291c;
    }

    public final String[] b() {
        return this.f8292d;
    }

    public final EnumC0130a c() {
        return this.f8289a;
    }

    public final c d() {
        return this.f8290b;
    }

    public final String e() {
        String str = this.f8294f;
        if (this.f8289a == EnumC0130a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public final List f() {
        String[] strArr = this.f8291c;
        if (this.f8289a != EnumC0130a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List listE = strArr != null ? AbstractC1193n.e(strArr) : null;
        return listE == null ? AbstractC1199u.l() : listE;
    }

    public final String[] g() {
        return this.f8293e;
    }

    public final boolean i() {
        return h(this.f8295g, 2);
    }

    public final boolean j() {
        return h(this.f8295g, 16) && !h(this.f8295g, 32);
    }

    public String toString() {
        return this.f8289a + " version=" + this.f8290b;
    }
}
