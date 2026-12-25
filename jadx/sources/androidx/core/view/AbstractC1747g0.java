package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.core.view.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1747g0 {

    /* JADX INFO: renamed from: androidx.core.view.g0$a */
    public static final class a implements p294uc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f23461a;

        a(ViewGroup viewGroup) {
            this.f23461a = viewGroup;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return AbstractC1747g0.c(this.f23461a);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.g0$b */
    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f23462r = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator c(View view) {
            p294uc.i iVarA;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (iVarA = AbstractC1747g0.a(viewGroup)) == null) {
                return null;
            }
            return iVarA.iterator();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.g0$c */
    public static final class c implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23463q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ViewGroup f23464r;

        c(ViewGroup viewGroup) {
            this.f23464r = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f23464r;
            int i10 = this.f23463q;
            this.f23463q = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23463q < this.f23464r.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f23464r;
            int i10 = this.f23463q - 1;
            this.f23463q = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.g0$d */
    public static final class d implements p294uc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f23465a;

        public d(ViewGroup viewGroup) {
            this.f23465a = viewGroup;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return new W(AbstractC1747g0.a(this.f23465a).iterator(), b.f23462r);
        }
    }

    public static final p294uc.i a(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public static final p294uc.i b(ViewGroup viewGroup) {
        return new d(viewGroup);
    }

    public static final Iterator c(ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
