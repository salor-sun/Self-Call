package com.facebook.react.views.scroll;

import Ma.v;
import Na.O;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.J;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30575a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void d(b bVar, Object obj, ReadableArray readableArray) {
            bVar.scrollTo(obj, new c(Math.round(J.h(readableArray.getDouble(0))), Math.round(J.h(readableArray.getDouble(1))), readableArray.getBoolean(2)));
        }

        private final void e(b bVar, Object obj, ReadableArray readableArray) {
            bVar.scrollToEnd(obj, new d(readableArray.getBoolean(0)));
        }

        public final Map a() {
            return O.k(v.a("scrollTo", 1), v.a("scrollToEnd", 2), v.a("flashScrollIndicators", 3));
        }

        public final void b(b bVar, Object obj, int i10, ReadableArray readableArray) {
            p026bb.n.g(bVar, "viewManager");
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (i10 == 1) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                d(bVar, obj, readableArray);
                return;
            }
            if (i10 == 2) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                e(bVar, obj, readableArray);
            } else {
                if (i10 == 3) {
                    bVar.flashScrollIndicators(obj);
                    return;
                }
                throw new IllegalArgumentException("Unsupported command " + i10 + " received by " + bVar.getClass().getSimpleName() + ".");
            }
        }

        public final void c(b bVar, Object obj, String str, ReadableArray readableArray) {
            p026bb.n.g(bVar, "viewManager");
            p026bb.n.g(str, "commandType");
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -402165208) {
                if (iHashCode != 28425985) {
                    if (iHashCode == 2055114131 && str.equals("scrollToEnd")) {
                        if (readableArray == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        e(bVar, obj, readableArray);
                        return;
                    }
                } else if (str.equals("flashScrollIndicators")) {
                    bVar.flashScrollIndicators(obj);
                    return;
                }
            } else if (str.equals("scrollTo")) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                d(bVar, obj, readableArray);
                return;
            }
            throw new IllegalArgumentException("Unsupported command " + str + " received by " + bVar.getClass().getSimpleName() + ".");
        }

        private a() {
        }
    }

    public interface b {
        void flashScrollIndicators(Object obj);

        void scrollTo(Object obj, c cVar);

        void scrollToEnd(Object obj, d dVar);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f30578c;

        public c(int i10, int i11, boolean z10) {
            this.f30576a = i10;
            this.f30577b = i11;
            this.f30578c = z10;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f30579a;

        public d(boolean z10) {
            this.f30579a = z10;
        }
    }
}
