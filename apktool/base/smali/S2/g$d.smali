.class LS2/g$d;
.super LS2/g$l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/g;->n(Ljava/lang/String;Landroid/os/Bundle;LS2/g$f;Lb/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:Lb/b;

.field final synthetic g:LS2/g;


# direct methods
.method constructor <init>(LS2/g;Ljava/lang/Object;Lb/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$d;->g:LS2/g;

    .line 2
    .line 3
    iput-object p3, p0, LS2/g$d;->f:Lb/b;

    .line 4
    .line 5
    invoke-direct {p0, p2}, LS2/g$l;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method c(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/g$d;->f:Lb/b;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1, p1}, Lb/b;->b(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method bridge synthetic d(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS2/g$d;->h(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method h(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/g$d;->f:Lb/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lb/b;->b(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
