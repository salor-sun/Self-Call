package p260s6;

import android.content.Context;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.A;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private A f42870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private A f42871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private A f42872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private A f42873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private A f42874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A f42875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private A f42876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A f42877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private A f42878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private A f42879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private A f42880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private A f42881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private A f42882m;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42883a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.BORDER_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BORDER_TOP_LEFT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.BORDER_TOP_RIGHT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.BORDER_TOP_START_RADIUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[d.BORDER_TOP_END_RADIUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[d.BORDER_BOTTOM_START_RADIUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[d.BORDER_BOTTOM_END_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[d.BORDER_START_START_RADIUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[d.BORDER_START_END_RADIUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[d.BORDER_END_START_RADIUS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[d.BORDER_END_END_RADIUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f42883a = iArr;
        }
    }

    public e() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    private final k a(l lVar, l lVar2, l lVar3, l lVar4, float f10, float f11) {
        float fB = lVar.b() + lVar3.b();
        float fA = lVar.a() + lVar2.a();
        float fB2 = lVar2.b() + lVar4.b();
        float fA2 = lVar3.a() + lVar4.a();
        float fMin = fB > 0.0f ? Math.min(f11 / fB, 1.0f) : 0.0f;
        float fMin2 = fA > 0.0f ? Math.min(f10 / fA, 1.0f) : 0.0f;
        float fMin3 = fB2 > 0.0f ? Math.min(f11 / fB2, 1.0f) : 0.0f;
        float fMin4 = fA2 > 0.0f ? Math.min(f10 / fA2, 1.0f) : 0.0f;
        return new k(new l(lVar.a() * Math.min(fMin2, fMin), lVar.b() * Math.min(fMin2, fMin)), new l(lVar2.a() * Math.min(fMin3, fMin2), lVar2.b() * Math.min(fMin3, fMin2)), new l(lVar3.a() * Math.min(fMin4, fMin), lVar3.b() * Math.min(fMin4, fMin)), new l(lVar4.a() * Math.min(fMin4, fMin3), lVar4.b() * Math.min(fMin4, fMin3)));
    }

    public final A b(d dVar) {
        n.g(dVar, "property");
        switch (a.f42883a[dVar.ordinal()]) {
            case 1:
                return this.f42870a;
            case 2:
                return this.f42871b;
            case 3:
                return this.f42872c;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return this.f42873d;
            case 5:
                return this.f42874e;
            case 6:
                return this.f42875f;
            case 7:
                return this.f42876g;
            case 8:
                return this.f42877h;
            case 9:
                return this.f42878i;
            case 10:
                return this.f42879j;
            case 11:
                return this.f42880k;
            case 12:
                return this.f42881l;
            case 13:
                return this.f42882m;
            default:
                throw new Ma.n();
        }
    }

    public final boolean c() {
        return (this.f42870a == null && this.f42871b == null && this.f42872c == null && this.f42873d == null && this.f42874e == null && this.f42875f == null && this.f42876g == null && this.f42877h == null && this.f42878i == null && this.f42879j == null && this.f42880k == null && this.f42881l == null && this.f42882m == null) ? false : true;
    }

    public final k d(int i10, Context context, float f10, float f11) {
        n.g(context, "context");
        l lVar = new l(0.0f, 0.0f);
        if (i10 == 0) {
            A a10 = this.f42879j;
            if (a10 == null && (a10 = this.f42875f) == null && (a10 = this.f42871b) == null) {
                a10 = this.f42870a;
            }
            l lVar2 = a10 != null ? new l(a10, f10, f11) : lVar;
            A a11 = this.f42881l;
            if (a11 == null && (a11 = this.f42876g) == null && (a11 = this.f42872c) == null) {
                a11 = this.f42870a;
            }
            l lVar3 = a11 != null ? new l(a11, f10, f11) : lVar;
            A a12 = this.f42880k;
            if (a12 == null && (a12 = this.f42877h) == null && (a12 = this.f42873d) == null) {
                a12 = this.f42870a;
            }
            l lVar4 = a12 != null ? new l(a12, f10, f11) : lVar;
            A a13 = this.f42882m;
            if (a13 == null && (a13 = this.f42878i) == null && (a13 = this.f42874e) == null) {
                a13 = this.f42870a;
            }
            if (a13 != null) {
                lVar = new l(a13, f10, f11);
            }
            return a(lVar2, lVar3, lVar4, lVar, f10, f11);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
        if (com.facebook.react.modules.i18nmanager.a.f29713a.a().d(context)) {
            A a14 = this.f42881l;
            if (a14 == null && (a14 = this.f42876g) == null && (a14 = this.f42872c) == null) {
                a14 = this.f42870a;
            }
            l lVar5 = a14 != null ? new l(a14, f10, f11) : lVar;
            A a15 = this.f42879j;
            if (a15 == null && (a15 = this.f42875f) == null && (a15 = this.f42871b) == null) {
                a15 = this.f42870a;
            }
            l lVar6 = a15 != null ? new l(a15, f10, f11) : lVar;
            A a16 = this.f42882m;
            if (a16 == null && (a16 = this.f42878i) == null && (a16 = this.f42874e) == null) {
                a16 = this.f42870a;
            }
            l lVar7 = a16 != null ? new l(a16, f10, f11) : lVar;
            A a17 = this.f42880k;
            if (a17 == null && (a17 = this.f42877h) == null && (a17 = this.f42873d) == null) {
                a17 = this.f42870a;
            }
            if (a17 != null) {
                lVar = new l(a17, f10, f11);
            }
            return a(lVar5, lVar6, lVar7, lVar, f10, f11);
        }
        A a18 = this.f42881l;
        if (a18 == null && (a18 = this.f42876g) == null && (a18 = this.f42871b) == null) {
            a18 = this.f42870a;
        }
        l lVar8 = a18 != null ? new l(a18, f10, f11) : lVar;
        A a19 = this.f42879j;
        if (a19 == null && (a19 = this.f42875f) == null && (a19 = this.f42872c) == null) {
            a19 = this.f42870a;
        }
        l lVar9 = a19 != null ? new l(a19, f10, f11) : lVar;
        A a20 = this.f42882m;
        if (a20 == null && (a20 = this.f42877h) == null && (a20 = this.f42873d) == null) {
            a20 = this.f42870a;
        }
        l lVar10 = a20 != null ? new l(a20, f10, f11) : lVar;
        A a21 = this.f42880k;
        if (a21 == null && (a21 = this.f42878i) == null && (a21 = this.f42874e) == null) {
            a21 = this.f42870a;
        }
        if (a21 != null) {
            lVar = new l(a21, f10, f11);
        }
        return a(lVar8, lVar9, lVar10, lVar, f10, f11);
    }

    public final void e(d dVar, A a10) {
        n.g(dVar, "property");
        switch (a.f42883a[dVar.ordinal()]) {
            case 1:
                this.f42870a = a10;
                return;
            case 2:
                this.f42871b = a10;
                return;
            case 3:
                this.f42872c = a10;
                return;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                this.f42873d = a10;
                return;
            case 5:
                this.f42874e = a10;
                return;
            case 6:
                this.f42875f = a10;
                return;
            case 7:
                this.f42876g = a10;
                return;
            case 8:
                this.f42877h = a10;
                return;
            case 9:
                this.f42878i = a10;
                return;
            case 10:
                this.f42879j = a10;
                return;
            case 11:
                this.f42880k = a10;
                return;
            case 12:
                this.f42881l = a10;
                return;
            case 13:
                this.f42882m = a10;
                return;
            default:
                throw new Ma.n();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.c(this.f42870a, eVar.f42870a) && n.c(this.f42871b, eVar.f42871b) && n.c(this.f42872c, eVar.f42872c) && n.c(this.f42873d, eVar.f42873d) && n.c(this.f42874e, eVar.f42874e) && n.c(this.f42875f, eVar.f42875f) && n.c(this.f42876g, eVar.f42876g) && n.c(this.f42877h, eVar.f42877h) && n.c(this.f42878i, eVar.f42878i) && n.c(this.f42879j, eVar.f42879j) && n.c(this.f42880k, eVar.f42880k) && n.c(this.f42881l, eVar.f42881l) && n.c(this.f42882m, eVar.f42882m);
    }

    public int hashCode() {
        A a10 = this.f42870a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        A a11 = this.f42871b;
        int iHashCode2 = (iHashCode + (a11 == null ? 0 : a11.hashCode())) * 31;
        A a12 = this.f42872c;
        int iHashCode3 = (iHashCode2 + (a12 == null ? 0 : a12.hashCode())) * 31;
        A a13 = this.f42873d;
        int iHashCode4 = (iHashCode3 + (a13 == null ? 0 : a13.hashCode())) * 31;
        A a14 = this.f42874e;
        int iHashCode5 = (iHashCode4 + (a14 == null ? 0 : a14.hashCode())) * 31;
        A a15 = this.f42875f;
        int iHashCode6 = (iHashCode5 + (a15 == null ? 0 : a15.hashCode())) * 31;
        A a16 = this.f42876g;
        int iHashCode7 = (iHashCode6 + (a16 == null ? 0 : a16.hashCode())) * 31;
        A a17 = this.f42877h;
        int iHashCode8 = (iHashCode7 + (a17 == null ? 0 : a17.hashCode())) * 31;
        A a18 = this.f42878i;
        int iHashCode9 = (iHashCode8 + (a18 == null ? 0 : a18.hashCode())) * 31;
        A a19 = this.f42879j;
        int iHashCode10 = (iHashCode9 + (a19 == null ? 0 : a19.hashCode())) * 31;
        A a20 = this.f42880k;
        int iHashCode11 = (iHashCode10 + (a20 == null ? 0 : a20.hashCode())) * 31;
        A a21 = this.f42881l;
        int iHashCode12 = (iHashCode11 + (a21 == null ? 0 : a21.hashCode())) * 31;
        A a22 = this.f42882m;
        return iHashCode12 + (a22 != null ? a22.hashCode() : 0);
    }

    public String toString() {
        return "BorderRadiusStyle(uniform=" + this.f42870a + ", topLeft=" + this.f42871b + ", topRight=" + this.f42872c + ", bottomLeft=" + this.f42873d + ", bottomRight=" + this.f42874e + ", topStart=" + this.f42875f + ", topEnd=" + this.f42876g + ", bottomStart=" + this.f42877h + ", bottomEnd=" + this.f42878i + ", startStart=" + this.f42879j + ", startEnd=" + this.f42880k + ", endStart=" + this.f42881l + ", endEnd=" + this.f42882m + ")";
    }

    public e(A a10, A a11, A a12, A a13, A a14, A a15, A a16, A a17, A a18, A a19, A a20, A a21, A a22) {
        this.f42870a = a10;
        this.f42871b = a11;
        this.f42872c = a12;
        this.f42873d = a13;
        this.f42874e = a14;
        this.f42875f = a15;
        this.f42876g = a16;
        this.f42877h = a17;
        this.f42878i = a18;
        this.f42879j = a19;
        this.f42880k = a20;
        this.f42881l = a21;
        this.f42882m = a22;
    }

    public /* synthetic */ e(A a10, A a11, A a12, A a13, A a14, A a15, A a16, A a17, A a18, A a19, A a20, A a21, A a22, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : a10, (i10 & 2) != 0 ? null : a11, (i10 & 4) != 0 ? null : a12, (i10 & 8) != 0 ? null : a13, (i10 & 16) != 0 ? null : a14, (i10 & 32) != 0 ? null : a15, (i10 & 64) != 0 ? null : a16, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? null : a17, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : a18, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : a19, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : a20, (i10 & 2048) != 0 ? null : a21, (i10 & 4096) != 0 ? null : a22);
    }
}
