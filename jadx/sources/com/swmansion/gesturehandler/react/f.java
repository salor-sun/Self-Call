package com.swmansion.gesturehandler.react;

import A8.AbstractC0627d;
import A8.q;
import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements A8.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f33362d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f33363a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f33364b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f33365c = new SparseArray();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final int[] f(ReadableMap readableMap, String str) {
        ReadableArray array = readableMap.getArray(str);
        p026bb.n.d(array);
        int size = array.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = array.getInt(i10);
        }
        return iArr;
    }

    @Override // A8.e
    public boolean a(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(abstractC0627d2, "otherHandler");
        if (abstractC0627d2 instanceof q) {
            return ((q) abstractC0627d2).X0();
        }
        return abstractC0627d2 instanceof k.b;
    }

    @Override // A8.e
    public boolean b(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(abstractC0627d2, "otherHandler");
        int[] iArr = (int[]) this.f33364b.get(abstractC0627d.T());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == abstractC0627d2.T()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // A8.e
    public boolean c(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(abstractC0627d2, "otherHandler");
        int[] iArr = (int[]) this.f33365c.get(abstractC0627d.T());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == abstractC0627d2.T()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // A8.e
    public boolean d(AbstractC0627d abstractC0627d, AbstractC0627d abstractC0627d2) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(abstractC0627d2, "otherHandler");
        int[] iArr = (int[]) this.f33363a.get(abstractC0627d.T());
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == abstractC0627d2.T()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(AbstractC0627d abstractC0627d, ReadableMap readableMap) {
        p026bb.n.g(abstractC0627d, "handler");
        p026bb.n.g(readableMap, "config");
        abstractC0627d.A0(this);
        if (readableMap.hasKey("waitFor")) {
            this.f33363a.put(abstractC0627d.T(), f(readableMap, "waitFor"));
        }
        if (readableMap.hasKey("simultaneousHandlers")) {
            this.f33364b.put(abstractC0627d.T(), f(readableMap, "simultaneousHandlers"));
        }
        if (readableMap.hasKey("blocksHandlers")) {
            this.f33365c.put(abstractC0627d.T(), f(readableMap, "blocksHandlers"));
        }
    }

    public final void g(int i10) {
        this.f33363a.remove(i10);
        this.f33364b.remove(i10);
    }

    public final void h() {
        this.f33363a.clear();
        this.f33364b.clear();
    }
}
