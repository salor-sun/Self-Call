.class final Landroidx/compose/foundation/layout/j;
.super Landroidx/compose/ui/e$c;
.source "SourceFile"

# interfaces
.implements Lo0/D;


# instance fields
.field private E:F

.field private F:F

.field private G:F

.field private H:F

.field private I:Z


# direct methods
.method private constructor <init>(FFFFZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/e$c;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/layout/j;->E:F

    .line 4
    iput p2, p0, Landroidx/compose/foundation/layout/j;->F:F

    .line 5
    iput p3, p0, Landroidx/compose/foundation/layout/j;->G:F

    .line 6
    iput p4, p0, Landroidx/compose/foundation/layout/j;->H:F

    .line 7
    iput-boolean p5, p0, Landroidx/compose/foundation/layout/j;->I:Z

    return-void
.end method

.method public synthetic constructor <init>(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/layout/j;-><init>(FFFFZ)V

    return-void
.end method

.method public static synthetic M1(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/j;->N1(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final N1(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 7

    .line 1
    iget-boolean v2, p0, Landroidx/compose/foundation/layout/j;->I:Z

    .line 2
    .line 3
    if-eqz v2, :cond_0

    .line 4
    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/j;->E:F

    .line 6
    .line 7
    invoke-interface {p2, v2}, LK0/d;->i0(F)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget v0, p0, Landroidx/compose/foundation/layout/j;->F:F

    .line 12
    .line 13
    invoke-interface {p2, v0}, LK0/d;->i0(F)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v5, 0x4

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, p1

    .line 21
    move-object v0, p2

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/m$a;->S(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v2, p0, Landroidx/compose/foundation/layout/j;->E:F

    .line 27
    .line 28
    invoke-interface {p2, v2}, LK0/d;->i0(F)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    iget v0, p0, Landroidx/compose/foundation/layout/j;->F:F

    .line 33
    .line 34
    invoke-interface {p2, v0}, LK0/d;->i0(F)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v5, 0x4

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v1, p1

    .line 42
    move-object v0, p2

    .line 43
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/m$a;->L(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    sget-object v0, LMa/D;->a:LMa/D;

    .line 47
    .line 48
    return-object v0
.end method


# virtual methods
.method public final O1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/j;->H:F

    .line 2
    .line 3
    return-void
.end method

.method public final P1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/j;->G:F

    .line 2
    .line 3
    return-void
.end method

.method public final Q1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/j;->I:Z

    .line 2
    .line 3
    return-void
.end method

.method public final R1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/j;->E:F

    .line 2
    .line 3
    return-void
.end method

.method public final S1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/j;->F:F

    .line 2
    .line 3
    return-void
.end method

.method public d0(Landroidx/compose/ui/layout/j;Lm0/r;J)Lm0/t;
    .locals 10

    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/j;->E:F

    .line 2
    .line 3
    invoke-interface {p1, v0}, LK0/d;->i0(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/foundation/layout/j;->G:F

    .line 8
    .line 9
    invoke-interface {p1, v1}, LK0/d;->i0(F)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v0, v1

    .line 14
    iget v1, p0, Landroidx/compose/foundation/layout/j;->F:F

    .line 15
    .line 16
    invoke-interface {p1, v1}, LK0/d;->i0(F)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p0, Landroidx/compose/foundation/layout/j;->H:F

    .line 21
    .line 22
    invoke-interface {p1, v2}, LK0/d;->i0(F)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/2addr v1, v2

    .line 27
    neg-int v2, v0

    .line 28
    neg-int v3, v1

    .line 29
    invoke-static {p3, p4, v2, v3}, LK0/c;->i(JII)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    invoke-interface {p2, v2, v3}, Lm0/r;->U(J)Landroidx/compose/ui/layout/m;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, Landroidx/compose/ui/layout/m;->C0()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    add-int/2addr v2, v0

    .line 42
    invoke-static {p3, p4, v2}, LK0/c;->g(JI)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {p2}, Landroidx/compose/ui/layout/m;->t0()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    add-int/2addr v0, v1

    .line 51
    invoke-static {p3, p4, v0}, LK0/c;->f(JI)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    new-instance v7, Landroidx/compose/foundation/layout/i;

    .line 56
    .line 57
    invoke-direct {v7, p0, p2}, Landroidx/compose/foundation/layout/i;-><init>(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;)V

    .line 58
    .line 59
    .line 60
    const/4 v8, 0x4

    .line 61
    const/4 v9, 0x0

    .line 62
    const/4 v6, 0x0

    .line 63
    move-object v3, p1

    .line 64
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/j;->k0(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method
