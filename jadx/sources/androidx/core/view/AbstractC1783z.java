package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.core.view.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1783z {

    /* JADX INFO: renamed from: androidx.core.view.z$a */
    public static final class a implements p294uc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Menu f23527a;

        a(Menu menu) {
            this.f23527a = menu;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return AbstractC1783z.b(this.f23527a);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.z$b */
    public static final class b implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23528q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Menu f23529r;

        b(Menu menu) {
            this.f23529r = menu;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MenuItem next() {
            Menu menu = this.f23529r;
            int i10 = this.f23528q;
            this.f23528q = i10 + 1;
            MenuItem item = menu.getItem(i10);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23528q < this.f23529r.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            Ma.D d10;
            Menu menu = this.f23529r;
            int i10 = this.f23528q - 1;
            this.f23528q = i10;
            MenuItem item = menu.getItem(i10);
            if (item != null) {
                menu.removeItem(item.getItemId());
                d10 = Ma.D.f10906a;
            } else {
                d10 = null;
            }
            if (d10 == null) {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    public static final p294uc.i a(Menu menu) {
        return new a(menu);
    }

    public static final Iterator b(Menu menu) {
        return new b(menu);
    }
}
