.class final LY7/n;
.super LY7/j;
.source "SourceFile"


# instance fields
.field final synthetic r:LY7/t;


# direct methods
.method constructor <init>(LY7/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY7/n;->r:LY7/t;

    .line 2
    .line 3
    invoke-direct {p0}, LY7/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 2
    .line 3
    invoke-static {v0}, LY7/t;->d(LY7/t;)Landroid/os/IInterface;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, LY7/t;->f(LY7/t;)LY7/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "Unbind from service."

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    new-array v3, v2, [Ljava/lang/Object;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v3}, LY7/i;->d(Ljava/lang/String;[Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 22
    .line 23
    invoke-static {v0}, LY7/t;->a(LY7/t;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0}, LY7/t;->b(LY7/t;)Landroid/content/ServiceConnection;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 35
    .line 36
    invoke-static {v0, v2}, LY7/t;->j(LY7/t;Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static {v0, v1}, LY7/t;->k(LY7/t;Landroid/os/IInterface;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 46
    .line 47
    invoke-static {v0, v1}, LY7/t;->i(LY7/t;Landroid/content/ServiceConnection;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    iget-object v0, p0, LY7/n;->r:LY7/t;

    .line 51
    .line 52
    invoke-static {v0}, LY7/t;->l(LY7/t;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
