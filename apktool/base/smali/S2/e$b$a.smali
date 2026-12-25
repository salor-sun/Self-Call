.class LS2/e$b$a;
.super Landroid/media/browse/MediaBrowser$ConnectionCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS2/e$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "a"
.end annotation


# instance fields
.field final synthetic a:LS2/e$b;


# direct methods
.method constructor <init>(LS2/e$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/browse/MediaBrowser$ConnectionCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnected()V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LS2/e$b;->b:LS2/e$b$b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LS2/e$b$b;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 11
    .line 12
    invoke-virtual {v0}, LS2/e$b;->a()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onConnectionFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LS2/e$b;->b:LS2/e$b$b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LS2/e$b$b;->d()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 11
    .line 12
    invoke-virtual {v0}, LS2/e$b;->b()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onConnectionSuspended()V
    .locals 1

    .line 1
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LS2/e$b;->b:LS2/e$b$b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LS2/e$b$b;->g()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, LS2/e$b$a;->a:LS2/e$b;

    .line 11
    .line 12
    invoke-virtual {v0}, LS2/e$b;->c()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
