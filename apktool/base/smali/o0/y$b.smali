.class final Lo0/y$b;
.super Lo0/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo0/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic M:Lo0/y;


# direct methods
.method public constructor <init>(Lo0/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/y$b;->M:Lo0/y;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lo0/T;-><init>(Lo0/d0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected O1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/T;->p1()Lo0/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo0/I;->g0()Lo0/U;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lo0/U;->G1()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public U(J)Landroidx/compose/ui/layout/m;
    .locals 5

    .line 1
    invoke-static {p0, p1, p2}, Lo0/T;->G1(Lo0/T;J)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo0/T;->p1()Lo0/I;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lo0/I;->F0()LI/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, v0, LI/c;->q:[Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {v0}, LI/c;->o()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v0, :cond_0

    .line 20
    .line 21
    aget-object v3, v1, v2

    .line 22
    .line 23
    check-cast v3, Lo0/I;

    .line 24
    .line 25
    invoke-virtual {v3}, Lo0/I;->g0()Lo0/U;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-static {v3}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    sget-object v4, Lo0/I$g;->s:Lo0/I$g;

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Lo0/U;->Q1(Lo0/I$g;)V

    .line 35
    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p0}, Lo0/T;->p1()Lo0/I;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lo0/I;->l0()Lm0/s;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0}, Lo0/T;->p1()Lo0/I;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lo0/I;->M()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-interface {v0, p0, v1, p1, p2}, Lm0/s;->d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p0, p1}, Lo0/T;->H1(Lo0/T;Lm0/t;)V

    .line 61
    .line 62
    .line 63
    return-object p0
.end method

.method public c1(Lm0/a;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lo0/T;->I1()Lo0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lo0/b;->H()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/high16 v0, -0x80000000

    .line 23
    .line 24
    :goto_0
    invoke-virtual {p0}, Lo0/T;->K1()Lq/K;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, p1, v0}, Lq/K;->u(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    return v0
.end method
