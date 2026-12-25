.class final LE/q$a$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q$a;->a(Ly/o;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Z

.field final synthetic s:LE/r;

.field final synthetic t:Lxc/N;


# direct methods
.method constructor <init>(ZLE/r;Lxc/N;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LE/q$a$b;->r:Z

    .line 2
    .line 3
    iput-object p2, p0, LE/q$a$b;->s:LE/r;

    .line 4
    .line 5
    iput-object p3, p0, LE/q$a$b;->t:Lxc/N;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-boolean v0, p0, LE/q$a$b;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LE/q$a$b;->s:LE/r;

    .line 6
    .line 7
    invoke-virtual {v0}, LE/r;->e()LE/Y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LE/Y;->n()Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LE/s;->q:LE/s;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, LE/q$a$b;->t:Lxc/N;

    .line 30
    .line 31
    new-instance v4, LE/q$a$b$a;

    .line 32
    .line 33
    iget-object v0, p0, LE/q$a$b;->s:LE/r;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-direct {v4, v0, v2}, LE/q$a$b$a;-><init>(LE/r;LQa/e;)V

    .line 37
    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-static/range {v1 .. v6}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE/q$a$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
