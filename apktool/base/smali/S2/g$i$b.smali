.class LS2/g$i$b;
.super LS2/g$h$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/g$i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic r:LS2/g$i;


# direct methods
.method constructor <init>(LS2/g$i;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$i$b;->r:LS2/g$i;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LS2/g$h$c;-><init>(LS2/g$h;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadItem(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/g$i$b;->r:LS2/g$i;

    .line 2
    .line 3
    new-instance v1, LS2/g$m;

    .line 4
    .line 5
    invoke-direct {v1, p2}, LS2/g$m;-><init>(Landroid/service/media/MediaBrowserService$Result;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, LS2/g$i;->h(Ljava/lang/String;LS2/g$m;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
