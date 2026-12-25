.class final LE/q$a$e;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q$a;->a(Ly/o;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Ljava/lang/String;

.field final synthetic s:LE/r;

.field final synthetic t:Lxc/N;


# direct methods
.method constructor <init>(Ljava/lang/String;LE/r;Lxc/N;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$a$e;->r:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LE/q$a$e;->s:LE/r;

    .line 4
    .line 5
    iput-object p3, p0, LE/q$a$e;->t:Lxc/N;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lv0/C;)V
    .locals 3

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/q$a$e;->r:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lv0/A;->p(Lv0/C;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LE/q$a$e;->s:LE/r;

    .line 12
    .line 13
    invoke-virtual {v0}, LE/r;->f()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v0, LE/q$a$e$a;

    .line 20
    .line 21
    iget-object v1, p0, LE/q$a$e;->s:LE/r;

    .line 22
    .line 23
    iget-object v2, p0, LE/q$a$e;->t:Lxc/N;

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, LE/q$a$e$a;-><init>(LE/r;Lxc/N;)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {p1, v2, v0, v1, v2}, Lv0/A;->e(Lv0/C;Ljava/lang/String;Lab/a;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv0/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/q$a$e;->a(Lv0/C;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
