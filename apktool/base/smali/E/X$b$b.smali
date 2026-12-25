.class final LE/X$b$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/X$b;->a(Landroidx/compose/ui/e;LG/m;I)Landroidx/compose/ui/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field synthetic w:F

.field final synthetic x:LE/Y;


# direct methods
.method constructor <init>(LE/Y;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/X$b$b;->x:LE/Y;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    check-cast p3, LQa/e;

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2, p3}, LE/X$b$b;->z(Lxc/N;FLQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LE/X$b$b;->u:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LE/X$b$b;->v:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lxc/N;

    .line 15
    .line 16
    iget p1, p0, LE/X$b$b;->w:F

    .line 17
    .line 18
    new-instance v3, LE/X$b$b$a;

    .line 19
    .line 20
    iget-object v1, p0, LE/X$b$b;->x:LE/Y;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v3, v1, p1, v2}, LE/X$b$b$a;-><init>(LE/Y;FLQa/e;)V

    .line 24
    .line 25
    .line 26
    const/4 v4, 0x3

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 30
    .line 31
    .line 32
    sget-object p1, LMa/D;->a:LMa/D;

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1
.end method

.method public final z(Lxc/N;FLQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LE/X$b$b;

    .line 2
    .line 3
    iget-object v1, p0, LE/X$b$b;->x:LE/Y;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, LE/X$b$b;-><init>(LE/Y;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LE/X$b$b;->v:Ljava/lang/Object;

    .line 9
    .line 10
    iput p2, v0, LE/X$b$b;->w:F

    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LE/X$b$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
