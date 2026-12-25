package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import com.google.android.material.internal.g;

/* JADX INFO: loaded from: classes2.dex */
public class e implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f32693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f32694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f32695s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32696t;

    static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0427a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f32697q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        g f32698r;

        /* JADX INFO: renamed from: com.google.android.material.navigation.e$a$a, reason: collision with other inner class name */
        class C0427a implements Parcelable.Creator {
            C0427a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        a() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f32697q);
            parcel.writeParcelable(this.f32698r, 0);
        }

        a(Parcel parcel) {
            this.f32697q = parcel.readInt();
            this.f32698r = (g) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    public void a(int i10) {
        this.f32696t = i10;
    }

    public void b(d dVar) {
        this.f32694r = dVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(androidx.appcompat.view.menu.e eVar, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(Parcelable parcelable) {
        if (parcelable instanceof a) {
            a aVar = (a) parcelable;
            this.f32694r.o(aVar.f32697q);
            this.f32694r.n(D7.c.b(this.f32694r.getContext(), aVar.f32698r));
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean g(m mVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f32696t;
    }

    @Override // androidx.appcompat.view.menu.j
    public Parcelable h() {
        a aVar = new a();
        aVar.f32697q = this.f32694r.getSelectedItemId();
        aVar.f32698r = D7.c.c(this.f32694r.getBadgeDrawables());
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        if (this.f32695s) {
            return;
        }
        if (z10) {
            this.f32694r.d();
        } else {
            this.f32694r.p();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void l(Context context, androidx.appcompat.view.menu.e eVar) {
        this.f32693q = eVar;
        this.f32694r.a(eVar);
    }

    public void m(boolean z10) {
        this.f32695s = z10;
    }
}
