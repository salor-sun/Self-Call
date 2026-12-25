package p335xb;

import Hb.InterfaceC0914b;
import Qb.f;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: renamed from: xb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3128h implements InterfaceC0914b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f45241b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f45242a;

    /* JADX INFO: renamed from: xb.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC3128h a(Object obj, f fVar) {
            n.g(obj, "value");
            if (AbstractC3126f.l(obj.getClass())) {
                return new v(fVar, (Enum) obj);
            }
            if (obj instanceof Annotation) {
                return new i(fVar, (Annotation) obj);
            }
            if (obj instanceof Object[]) {
                return new l(fVar, (Object[]) obj);
            }
            return obj instanceof Class ? new r(fVar, (Class) obj) : new x(fVar, obj);
        }

        private a() {
        }
    }

    public /* synthetic */ AbstractC3128h(f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    @Override // Hb.InterfaceC0914b
    public f getName() {
        return this.f45242a;
    }

    private AbstractC3128h(f fVar) {
        this.f45242a = fVar;
    }
}
