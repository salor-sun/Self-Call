.class LS2/g$j;
.super LS2/g$i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/g$j$b;
    }
.end annotation


# instance fields
.field final synthetic f:LS2/g;


# direct methods
.method constructor <init>(LS2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$j;->f:LS2/g;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LS2/g$i;-><init>(LS2/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    new-instance v0, LS2/g$j$b;

    .line 2
    .line 3
    iget-object v1, p0, LS2/g$j;->f:LS2/g;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LS2/g$j$b;-><init>(LS2/g$j;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, LS2/g$h;->b:Landroid/service/media/MediaBrowserService;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService;->onCreate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public i(Ljava/lang/String;LS2/g$m;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance v0, LS2/g$j$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LS2/g$j$a;-><init>(LS2/g$j;Ljava/lang/Object;LS2/g$m;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LS2/g$j;->f:LS2/g;

    .line 7
    .line 8
    iget-object v1, p2, LS2/g;->s:LS2/g$f;

    .line 9
    .line 10
    iput-object v1, p2, LS2/g;->v:LS2/g$f;

    .line 11
    .line 12
    invoke-virtual {p2, p1, v0, p3}, LS2/g;->i(Ljava/lang/String;LS2/g$l;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LS2/g$j;->f:LS2/g;

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    iput-object p2, p1, LS2/g;->v:LS2/g$f;

    .line 19
    .line 20
    return-void
.end method
