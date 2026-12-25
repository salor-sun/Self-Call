.class final Lo0/U$e;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/U;->I1(JFLkotlin/jvm/functions/Function1;Ld0/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lo0/U;

.field final synthetic s:Lo0/n0;

.field final synthetic t:J


# direct methods
.method constructor <init>(Lo0/U;Lo0/n0;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/U$e;->r:Lo0/U;

    .line 2
    .line 3
    iput-object p2, p0, Lo0/U$e;->s:Lo0/n0;

    .line 4
    .line 5
    iput-wide p3, p0, Lo0/U$e;->t:J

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
    .locals 9

    .line 1
    iget-object v0, p0, Lo0/U$e;->r:Lo0/U;

    .line 2
    .line 3
    invoke-static {v0}, Lo0/U;->a1(Lo0/U;)Lo0/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lo0/O;->a(Lo0/I;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lo0/U$e;->r:Lo0/U;

    .line 15
    .line 16
    invoke-static {v0}, Lo0/U;->c1(Lo0/U;)Lo0/N;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lo0/N;->h()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lo0/U$e;->r:Lo0/U;

    .line 27
    .line 28
    invoke-static {v0}, Lo0/U;->d1(Lo0/U;)Lo0/d0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lo0/d0;->t2()Lo0/d0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lo0/d0;->m2()Lo0/T;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lo0/S;->s1()Landroidx/compose/ui/layout/m$a;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Lo0/U$e;->r:Lo0/U;

    .line 50
    .line 51
    invoke-static {v0}, Lo0/U;->d1(Lo0/U;)Lo0/d0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lo0/d0;->t2()Lo0/d0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0}, Lo0/S;->s1()Landroidx/compose/ui/layout/m$a;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 66
    .line 67
    iget-object v0, p0, Lo0/U$e;->s:Lo0/n0;

    .line 68
    .line 69
    invoke-interface {v0}, Lo0/n0;->getPlacementScope()Landroidx/compose/ui/layout/m$a;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    :cond_2
    move-object v2, v1

    .line 74
    iget-object v0, p0, Lo0/U$e;->r:Lo0/U;

    .line 75
    .line 76
    iget-wide v4, p0, Lo0/U$e;->t:J

    .line 77
    .line 78
    invoke-static {v0}, Lo0/U;->d1(Lo0/U;)Lo0/d0;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lo0/d0;->m2()Lo0/T;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-static {v3}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const/4 v7, 0x2

    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v6, 0x0

    .line 92
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/m$a;->P(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;JFILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo0/U$e;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
