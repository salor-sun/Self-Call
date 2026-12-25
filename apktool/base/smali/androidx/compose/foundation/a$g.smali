.class final Landroidx/compose/foundation/a$g;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/a;->n2(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field final synthetic w:Landroidx/compose/foundation/a;

.field final synthetic x:J

.field final synthetic y:Lw/k;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/a;JLw/k;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/a$g;->w:Landroidx/compose/foundation/a;

    .line 2
    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/a$g;->x:J

    .line 4
    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/a$g;->y:Lw/k;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 6

    .line 1
    new-instance v0, Landroidx/compose/foundation/a$g;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/a$g;->w:Landroidx/compose/foundation/a;

    .line 4
    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/a$g;->x:J

    .line 6
    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/a$g;->y:Lw/k;

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/a$g;-><init>(Landroidx/compose/foundation/a;JLw/k;LQa/e;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/a$g;->v:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v4, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_3

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/a$g;->u:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Lw/o;

    .line 34
    .line 35
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Landroidx/compose/foundation/a$g;->w:Landroidx/compose/foundation/a;

    .line 47
    .line 48
    invoke-static {p1}, Landroidx/compose/foundation/a;->X1(Landroidx/compose/foundation/a;)Lxc/w0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    iput v5, p0, Landroidx/compose/foundation/a$g;->v:I

    .line 55
    .line 56
    invoke-static {p1, p0}, Lxc/z0;->g(Lxc/w0;LQa/e;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_4

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    :goto_0
    new-instance p1, Lw/n;

    .line 64
    .line 65
    iget-wide v5, p0, Landroidx/compose/foundation/a$g;->x:J

    .line 66
    .line 67
    invoke-direct {p1, v5, v6, v2}, Lw/n;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lw/o;

    .line 71
    .line 72
    invoke-direct {v1, p1}, Lw/o;-><init>(Lw/n;)V

    .line 73
    .line 74
    .line 75
    iget-object v5, p0, Landroidx/compose/foundation/a$g;->y:Lw/k;

    .line 76
    .line 77
    iput-object v1, p0, Landroidx/compose/foundation/a$g;->u:Ljava/lang/Object;

    .line 78
    .line 79
    iput v4, p0, Landroidx/compose/foundation/a$g;->v:I

    .line 80
    .line 81
    invoke-interface {v5, p1, p0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_5

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/a$g;->y:Lw/k;

    .line 89
    .line 90
    iput-object v2, p0, Landroidx/compose/foundation/a$g;->u:Ljava/lang/Object;

    .line 91
    .line 92
    iput v3, p0, Landroidx/compose/foundation/a$g;->v:I

    .line 93
    .line 94
    invoke-interface {p1, v1, p0}, Lw/k;->a(Lw/h;LQa/e;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_6

    .line 99
    .line 100
    :goto_2
    return-object v0

    .line 101
    :cond_6
    :goto_3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 102
    .line 103
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    check-cast p2, LQa/e;

    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a$g;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a$g;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/a$g;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/a$g;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
