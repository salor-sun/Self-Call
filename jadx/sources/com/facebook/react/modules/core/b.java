package com.facebook.react.modules.core;

import Ma.D;
import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0404b f29661f = new C0404b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static b f29662g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private P5.b.a f29663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque[] f29664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Choreographer.FrameCallback f29667e;

    public enum a {
        PERF_MARKERS(0),
        DISPATCH_UI(1),
        NATIVE_ANIMATED_MODULE(2),
        TIMERS_EVENTS(3),
        IDLE_EVENT(4);


        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f29674x = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f29675q;

        a(int i10) {
            this.f29675q = i10;
        }

        public static EnumEntries f() {
            return f29674x;
        }

        public final int g() {
            return this.f29675q;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.b$b, reason: collision with other inner class name */
    public static final class C0404b {
        public /* synthetic */ C0404b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a() {
            b bVar = b.f29662g;
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }

        public final void b(P5.b bVar) {
            n.g(bVar, "choreographerProvider");
            if (b.f29662g == null) {
                b.f29662g = new b(bVar, null);
            }
        }

        private C0404b() {
        }
    }

    public /* synthetic */ b(P5.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(b bVar, P5.b bVar2) {
        bVar.f29663a = bVar2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, long j10) {
        synchronized (bVar.f29664b) {
            try {
                bVar.f29666d = false;
                int length = bVar.f29664b.length;
                for (int i10 = 0; i10 < length; i10++) {
                    ArrayDeque arrayDeque = bVar.f29664b[i10];
                    int size = arrayDeque.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) arrayDeque.pollFirst();
                        if (frameCallback != null) {
                            frameCallback.doFrame(j10);
                            bVar.f29665c--;
                        } else {
                            p146k4.a.m("ReactNative", "Tried to execute non-existent frame callback");
                        }
                    }
                }
                bVar.j();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final b h() {
        return f29661f.a();
    }

    public static final void i(P5.b bVar) {
        f29661f.b(bVar);
    }

    private final void j() {
        A5.a.a(this.f29665c >= 0);
        if (this.f29665c == 0 && this.f29666d) {
            P5.b.a aVar = this.f29663a;
            if (aVar != null) {
                aVar.b(this.f29667e);
            }
            this.f29666d = false;
        }
    }

    private final void l() {
        if (this.f29666d) {
            return;
        }
        P5.b.a aVar = this.f29663a;
        if (aVar == null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: Z5.j
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.react.modules.core.b.m(this.f19545q);
                }
            });
        } else {
            aVar.a(this.f29667e);
            this.f29666d = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b bVar) {
        synchronized (bVar.f29664b) {
            bVar.l();
            D d10 = D.f10906a;
        }
    }

    public final void k(a aVar, Choreographer.FrameCallback frameCallback) {
        n.g(aVar, "type");
        n.g(frameCallback, "callback");
        synchronized (this.f29664b) {
            this.f29664b[aVar.g()].addLast(frameCallback);
            boolean z10 = true;
            int i10 = this.f29665c + 1;
            this.f29665c = i10;
            if (i10 <= 0) {
                z10 = false;
            }
            A5.a.a(z10);
            l();
            D d10 = D.f10906a;
        }
    }

    public final void n(a aVar, Choreographer.FrameCallback frameCallback) {
        n.g(aVar, "type");
        synchronized (this.f29664b) {
            try {
                if (this.f29664b[aVar.g()].removeFirstOccurrence(frameCallback)) {
                    this.f29665c--;
                    j();
                } else {
                    p146k4.a.m("ReactNative", "Tried to remove non-existent frame callback");
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private b(final P5.b bVar) {
        int size = a.f().size();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[size];
        for (int i10 = 0; i10 < size; i10++) {
            arrayDequeArr[i10] = new ArrayDeque();
        }
        this.f29664b = arrayDequeArr;
        this.f29667e = new Choreographer.FrameCallback() { // from class: Z5.h
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                com.facebook.react.modules.core.b.g(this.f19542q, j10);
            }
        };
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: Z5.i
            @Override // java.lang.Runnable
            public final void run() {
                com.facebook.react.modules.core.b.d(this.f19543q, bVar);
            }
        });
    }
}
