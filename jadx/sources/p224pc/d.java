package p224pc;

import Na.AbstractC1182c;
import Na.AbstractC1193n;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f41529s = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f41530q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f41531r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC1182c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f41532s = -1;

        b() {
        }

        @Override // Na.AbstractC1182c
        protected void a() {
            do {
                int i10 = this.f41532s + 1;
                this.f41532s = i10;
                if (i10 >= d.this.f41530q.length) {
                    break;
                }
            } while (d.this.f41530q[this.f41532s] == null);
            if (this.f41532s >= d.this.f41530q.length) {
                b();
                return;
            }
            Object obj = d.this.f41530q[this.f41532s];
            n.e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            d(obj);
        }
    }

    private d(Object[] objArr, int i10) {
        super(null);
        this.f41530q = objArr;
        this.f41531r = i10;
    }

    private final void o(int i10) {
        Object[] objArr = this.f41530q;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.f41530q, length);
        n.f(objArrCopyOf, "copyOf(...)");
        this.f41530q = objArrCopyOf;
    }

    @Override // p224pc.c
    public int a() {
        return this.f41531r;
    }

    @Override // p224pc.c
    public void b(int i10, Object obj) {
        n.g(obj, "value");
        o(i10);
        if (this.f41530q[i10] == null) {
            this.f41531r = a() + 1;
        }
        this.f41530q[i10] = obj;
    }

    @Override // p224pc.c
    public Object get(int i10) {
        return AbstractC1193n.a0(this.f41530q, i10);
    }

    @Override // p224pc.c, java.lang.Iterable
    public Iterator iterator() {
        return new b();
    }

    public d() {
        this(new Object[20], 0);
    }
}
