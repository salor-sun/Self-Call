.class LS2/g$i$a;
.super LS2/g$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/g$i;->h(Ljava/lang/String;LS2/g$m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:LS2/g$m;

.field final synthetic g:LS2/g$i;


# direct methods
.method constructor <init>(LS2/g$i;Ljava/lang/Object;LS2/g$m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$i$a;->g:LS2/g$i;

    .line 2
    .line 3
    iput-object p3, p0, LS2/g$i$a;->f:LS2/g$m;

    .line 4
    .line 5
    invoke-direct {p0, p2}, LS2/g$l;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method bridge synthetic d(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LS2/e$h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS2/g$i$a;->h(LS2/e$h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method h(LS2/e$h;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LS2/g$i$a;->f:LS2/g$m;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, LS2/g$m;->b(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v0, v1}, LS2/e$h;->writeToParcel(Landroid/os/Parcel;I)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LS2/g$i$a;->f:LS2/g$m;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LS2/g$m;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
