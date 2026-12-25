.class LS2/g$j$b;
.super LS2/g$i$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/g$j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic s:LS2/g$j;


# direct methods
.method constructor <init>(LS2/g$j;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$j$b;->s:LS2/g$j;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LS2/g$i$b;-><init>(LS2/g$i;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-static {p3}, LS2/n;->a(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS2/g$j$b;->s:LS2/g$j;

    .line 5
    .line 6
    iget-object v1, v0, LS2/g$j;->f:LS2/g;

    .line 7
    .line 8
    iget-object v2, v1, LS2/g;->s:LS2/g$f;

    .line 9
    .line 10
    iput-object v2, v1, LS2/g;->v:LS2/g$f;

    .line 11
    .line 12
    new-instance v1, LS2/g$m;

    .line 13
    .line 14
    invoke-direct {v1, p2}, LS2/g$m;-><init>(Landroid/service/media/MediaBrowserService$Result;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1, v1, p3}, LS2/g$j;->i(Ljava/lang/String;LS2/g$m;Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LS2/g$j$b;->s:LS2/g$j;

    .line 21
    .line 22
    iget-object p1, p1, LS2/g$j;->f:LS2/g;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    iput-object p2, p1, LS2/g;->v:LS2/g$f;

    .line 26
    .line 27
    return-void
.end method
