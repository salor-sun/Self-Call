package com.facebook.react.views.image;

import Na.AbstractC1199u;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements p287u5.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30387b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f30388a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p287u5.d a(List list) {
            n.g(list, "postprocessors");
            int size = list.size();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (size != 0) {
                return size != 1 ? new e(list, defaultConstructorMarker) : (p287u5.d) list.get(0);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ e(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // p287u5.d
    public p048d4.d a() {
        List list = this.f30388a;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((p287u5.d) it.next()).a());
        }
        return new p048d4.f(arrayList);
    }

    @Override // p287u5.d
    public p188n4.a b(Bitmap bitmap, p091g5.d dVar) {
        Bitmap bitmap2;
        n.g(bitmap, "sourceBitmap");
        n.g(dVar, "bitmapFactory");
        p188n4.a aVarB = null;
        try {
            p188n4.a aVarClone = null;
            for (p287u5.d dVar2 : this.f30388a) {
                if (aVarClone == null || (bitmap2 = (Bitmap) aVarClone.M()) == null) {
                    bitmap2 = bitmap;
                }
                aVarB = dVar2.b(bitmap2, dVar);
                p188n4.a.E(aVarClone);
                aVarClone = aVarB.clone();
            }
            if (aVarB != null) {
                p188n4.a aVarClone2 = aVarB.clone();
                n.f(aVarClone2, "clone(...)");
                p188n4.a.E(aVarB);
                return aVarClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + this.f30388a.size()).toString());
        } catch (Throwable th) {
            p188n4.a.E(null);
            throw th;
        }
    }

    @Override // p287u5.d
    public String getName() {
        return "MultiPostProcessor (" + AbstractC1199u.t0(this.f30388a, ",", null, null, 0, null, null, 62, null) + ")";
    }

    private e(List list) {
        this.f30388a = new LinkedList(list);
    }
}
