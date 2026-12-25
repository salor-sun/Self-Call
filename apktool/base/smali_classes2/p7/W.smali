.class public final Lp7/W;
.super Lq7/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lp7/W;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field q:Landroid/os/Bundle;

.field r:[Lm7/c;

.field s:I

.field t:Lp7/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp7/X;

    .line 2
    .line 3
    invoke-direct {v0}, Lp7/X;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp7/W;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>(Landroid/os/Bundle;[Lm7/c;ILp7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq7/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp7/W;->q:Landroid/os/Bundle;

    .line 5
    .line 6
    iput-object p2, p0, Lp7/W;->r:[Lm7/c;

    .line 7
    .line 8
    iput p3, p0, Lp7/W;->s:I

    .line 9
    .line 10
    iput-object p4, p0, Lp7/W;->t:Lp7/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    invoke-static {p1}, Lq7/c;->a(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lp7/W;->q:Landroid/os/Bundle;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {p1, v2, v1, v3}, Lq7/c;->d(Landroid/os/Parcel;ILandroid/os/Bundle;Z)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    iget-object v2, p0, Lp7/W;->r:[Lm7/c;

    .line 14
    .line 15
    invoke-static {p1, v1, v2, p2, v3}, Lq7/c;->m(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    iget v2, p0, Lp7/W;->s:I

    .line 20
    .line 21
    invoke-static {p1, v1, v2}, Lq7/c;->f(Landroid/os/Parcel;II)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    iget-object v2, p0, Lp7/W;->t:Lp7/e;

    .line 26
    .line 27
    invoke-static {p1, v1, v2, p2, v3}, Lq7/c;->j(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0}, Lq7/c;->b(Landroid/os/Parcel;I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
