package androidx.compose.ui.draganddrop;

import W.b;
import W.c;
import W.d;
import W.f;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Iterator;
import p012ab.o;
import p198o0.X;
import p225q.C2857b;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidDragAndDropManager implements View.OnDragListener, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f21710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f21711b = new d(null, null, 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2857b f21712c = new C2857b(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f21713d = new X() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // p198o0.X
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public d e() {
            return this.f21714b.f21711b;
        }

        public int hashCode() {
            return this.f21714b.f21711b.hashCode();
        }

        @Override // p198o0.X
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void f(d node) {
        }
    };

    public AndroidDragAndDropManager(o oVar) {
        this.f21710a = oVar;
    }

    @Override // W.c
    public void a(f fVar) {
        this.f21712c.add(fVar);
    }

    @Override // W.c
    public boolean b(f fVar) {
        return this.f21712c.contains(fVar);
    }

    public e d() {
        return this.f21713d;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        b bVar = new b(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zM1 = this.f21711b.M1(bVar);
                Iterator<E> it = this.f21712c.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).c1(bVar);
                }
                return zM1;
            case 2:
                this.f21711b.U(bVar);
                return false;
            case 3:
                return this.f21711b.C0(bVar);
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                this.f21711b.Q0(bVar);
                this.f21712c.clear();
                return false;
            case 5:
                this.f21711b.l0(bVar);
                return false;
            case 6:
                this.f21711b.a0(bVar);
                return false;
            default:
                return false;
        }
    }
}
