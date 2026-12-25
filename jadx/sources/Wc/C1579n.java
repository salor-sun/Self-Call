package Wc;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Wc.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1579n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q f18380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f18381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f18382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f18383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Long f18384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f18385h;

    public C1579n(boolean z10, boolean z11, Q q10, Long l10, Long l11, Long l12, Long l13, Map map) {
        p026bb.n.g(map, "extras");
        this.f18378a = z10;
        this.f18379b = z11;
        this.f18380c = q10;
        this.f18381d = l10;
        this.f18382e = l11;
        this.f18383f = l12;
        this.f18384g = l13;
        this.f18385h = Na.O.t(map);
    }

    public static /* synthetic */ C1579n b(C1579n c1579n, boolean z10, boolean z11, Q q10, Long l10, Long l11, Long l12, Long l13, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = c1579n.f18378a;
        }
        if ((i10 & 2) != 0) {
            z11 = c1579n.f18379b;
        }
        if ((i10 & 4) != 0) {
            q10 = c1579n.f18380c;
        }
        if ((i10 & 8) != 0) {
            l10 = c1579n.f18381d;
        }
        if ((i10 & 16) != 0) {
            l11 = c1579n.f18382e;
        }
        if ((i10 & 32) != 0) {
            l12 = c1579n.f18383f;
        }
        if ((i10 & 64) != 0) {
            l13 = c1579n.f18384g;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            map = c1579n.f18385h;
        }
        Long l14 = l13;
        Map map2 = map;
        Long l15 = l11;
        Long l16 = l12;
        return c1579n.a(z10, z11, q10, l10, l15, l16, l14, map2);
    }

    public final C1579n a(boolean z10, boolean z11, Q q10, Long l10, Long l11, Long l12, Long l13, Map map) {
        p026bb.n.g(map, "extras");
        return new C1579n(z10, z11, q10, l10, l11, l12, l13, map);
    }

    public final Long c() {
        return this.f18383f;
    }

    public final Long d() {
        return this.f18381d;
    }

    public final Q e() {
        return this.f18380c;
    }

    public final boolean f() {
        return this.f18379b;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f18378a) {
            arrayList.add("isRegularFile");
        }
        if (this.f18379b) {
            arrayList.add("isDirectory");
        }
        if (this.f18381d != null) {
            arrayList.add("byteCount=" + this.f18381d);
        }
        if (this.f18382e != null) {
            arrayList.add("createdAt=" + this.f18382e);
        }
        if (this.f18383f != null) {
            arrayList.add("lastModifiedAt=" + this.f18383f);
        }
        if (this.f18384g != null) {
            arrayList.add("lastAccessedAt=" + this.f18384g);
        }
        if (!this.f18385h.isEmpty()) {
            arrayList.add("extras=" + this.f18385h);
        }
        return AbstractC1199u.t0(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ C1579n(boolean z10, boolean z11, Q q10, Long l10, Long l11, Long l12, Long l13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : q10, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? Na.O.i() : map);
    }
}
