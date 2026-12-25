package p061e3;

import Ma.j;
import android.content.Context;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.Lazy;
import p089g3.g;
import p159l3.d;
import p229q3.f;
import p313w3.AbstractC3093d;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f34451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f.b f34452b = f.b.f41965p;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Lazy f34453c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Lazy f34454d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j.c f34455e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private h f34456f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final l.a f34457g = new l.a();

        public a(Context context) {
            this.f34451a = AbstractC3093d.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d d(a aVar) {
            return d.a.d(new d.a(), aVar.f34451a, 0.0d, 2, null).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p089g3.a e() {
            return g.d();
        }

        public final r c() {
            Context context = this.f34451a;
            f.b bVar = this.f34452b;
            f.b bVarA = bVar.a((8191 & 1) != 0 ? bVar.f41966a : null, (8191 & 2) != 0 ? bVar.f41967b : null, (8191 & 4) != 0 ? bVar.f41968c : null, (8191 & 8) != 0 ? bVar.f41969d : null, (8191 & 16) != 0 ? bVar.f41970e : null, (8191 & 32) != 0 ? bVar.f41971f : null, (8191 & 64) != 0 ? bVar.f41972g : null, (8191 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? bVar.f41973h : null, (8191 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? bVar.f41974i : null, (8191 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? bVar.f41975j : null, (8191 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? bVar.f41976k : null, (8191 & 2048) != 0 ? bVar.f41977l : null, (8191 & 4096) != 0 ? bVar.f41978m : null, (8191 & 8192) != 0 ? bVar.f41979n : this.f34457g.a());
            Lazy lazyB = this.f34453c;
            if (lazyB == null) {
                lazyB = j.b(new p012ab.a() { // from class: e3.p
                    @Override // p012ab.a
                    public final Object invoke() {
                        return r.a.d(this.f34450q);
                    }
                });
            }
            Lazy lazyB2 = this.f34454d;
            if (lazyB2 == null) {
                lazyB2 = j.b(new p012ab.a() { // from class: e3.q
                    @Override // p012ab.a
                    public final Object invoke() {
                        return r.a.e();
                    }
                });
            }
            j.c cVar = this.f34455e;
            if (cVar == null) {
                cVar = j.c.f34441b;
            }
            h hVar = this.f34456f;
            if (hVar == null) {
                hVar = new h();
            }
            return new v(new v.a(context, bVarA, lazyB, lazyB2, cVar, hVar, null));
        }

        public final a f(h hVar) {
            this.f34456f = hVar;
            return this;
        }
    }

    p089g3.a a();

    f.b b();

    h c();

    d d();

    p229q3.d e(f fVar);
}
