package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.material.datepicker.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2295d implements C2292a.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0424d f32319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f32320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final InterfaceC0424d f32317s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final InterfaceC0424d f32318t = new b();
    public static final Parcelable.Creator<C2295d> CREATOR = new c();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$a */
    class a implements InterfaceC0424d {
        a() {
        }

        @Override // com.google.android.material.datepicker.C2295d.InterfaceC0424d
        public boolean a(List list, long j10) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2292a.c cVar = (C2292a.c) it.next();
                if (cVar != null && cVar.r(j10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.C2295d.InterfaceC0424d
        public int getId() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$b */
    class b implements InterfaceC0424d {
        b() {
        }

        @Override // com.google.android.material.datepicker.C2295d.InterfaceC0424d
        public boolean a(List list, long j10) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2292a.c cVar = (C2292a.c) it.next();
                if (cVar != null && !cVar.r(j10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.C2295d.InterfaceC0424d
        public int getId() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$c */
    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2295d createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(C2292a.c.class.getClassLoader());
            int i10 = parcel.readInt();
            InterfaceC0424d interfaceC0424d = (i10 != 2 && i10 == 1) ? C2295d.f32317s : C2295d.f32318t;
            return new C2295d((List) p073f1.g.g(arrayList), interfaceC0424d, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2295d[] newArray(int i10) {
            return new C2295d[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$d, reason: collision with other inner class name */
    private interface InterfaceC0424d {
        boolean a(List list, long j10);

        int getId();
    }

    /* synthetic */ C2295d(List list, InterfaceC0424d interfaceC0424d, a aVar) {
        this(list, interfaceC0424d);
    }

    public static C2292a.c c(List list) {
        return new C2295d(list, f32318t);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2295d)) {
            return false;
        }
        C2295d c2295d = (C2295d) obj;
        return this.f32320r.equals(c2295d.f32320r) && this.f32319q.getId() == c2295d.f32319q.getId();
    }

    public int hashCode() {
        return this.f32320r.hashCode();
    }

    @Override // com.google.android.material.datepicker.C2292a.c
    public boolean r(long j10) {
        return this.f32319q.a(this.f32320r, j10);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeList(this.f32320r);
        parcel.writeInt(this.f32319q.getId());
    }

    private C2295d(List list, InterfaceC0424d interfaceC0424d) {
        this.f32320r = list;
        this.f32319q = interfaceC0424d;
    }
}
