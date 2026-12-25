.class final Landroidx/compose/foundation/a$i;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/a;->o2(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lw/k;

.field final synthetic w:Lw/n;

.field final synthetic x:Landroidx/compose/foundation/a;


# direct methods
.method constructor <init>(Lw/k;Lw/n;Landroidx/compose/foundation/a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/a$i;->v:Lw/k;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/a$i;->w:Lw/n;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/a$i;->x:Landroidx/compose/foundation/a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, Landroidx/compose/foundation/a$i;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/a$i;->v:Lw/k;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/a$i;->w:Lw/n;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/compose/foundation/a$i;->x:Landroidx/compose/foundation/a;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/compose/foundation/a$i;-><init>(Lw/k;Lw/n;Landroidx/compose/foundation/a;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/a$i;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lu/g;->a()J

    .line 35
    .line 36
    .line 37
    move-result-wide v4

    .line 38
    iput v3, p0, Landroidx/compose/foundation/a$i;->u:I

    .line 39
    .line 40
    invoke-static {v4, v5, p0}, Lxc/Y;->a(JLQa/e;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/a$i;->v:Lw/k;

    .line 48
    .line 49
    iget-object v1, p0, Landroidx/compose/foundation/a$i;->w:Lw/n;

    .line 50
    .line 51
    iput v2, p0, Landroidx/compose/foundation/a$i;->u:I

    .line 52
    .line 53
    invoke-interface {p1, v1, p0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_4

    .line 58
    .line 59
    :goto_1
    return-object v0

    .line 60
    :cond_4
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/a$i;->x:Landroidx/compose/foundation/a;

    .line 61
    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/a$i;->w:Lw/n;

    .line 63
    .line 64
    invoke-static {p1, v0}, Landroidx/compose/foundation/a;->b2(Landroidx/compose/foundation/a;Lw/n;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, LMa/D;->a:LMa/D;

    .line 68
    .line 69
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a$i;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a$i;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/a$i;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/a$i;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
