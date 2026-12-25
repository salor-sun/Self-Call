package p335xb;

import Qb.c;
import Za.a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    public static final C3127g a(Annotation[] annotationArr, c cVar) {
        n.g(annotationArr, "<this>");
        n.g(cVar, "fqName");
        for (Annotation annotation : annotationArr) {
            if (n.c(AbstractC3126f.e(a.b(a.a(annotation))).a(), cVar)) {
                if (annotation != null) {
                    return new C3127g(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C3127g(annotation);
        }
        return null;
    }

    public static final List b(Annotation[] annotationArr) {
        n.g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C3127g(annotation));
        }
        return arrayList;
    }
}
