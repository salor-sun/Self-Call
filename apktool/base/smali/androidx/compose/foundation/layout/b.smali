.class final Landroidx/compose/foundation/layout/b;
.super Landroidx/compose/ui/e$c;
.source "SourceFile"

# interfaces
.implements Lo0/D;


# instance fields
.field private E:Lm0/a;

.field private F:F

.field private G:F


# direct methods
.method private constructor <init>(Lm0/a;FF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/e$c;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/layout/b;->E:Lm0/a;

    .line 4
    iput p2, p0, Landroidx/compose/foundation/layout/b;->F:F

    .line 5
    iput p3, p0, Landroidx/compose/foundation/layout/b;->G:F

    return-void
.end method

.method public synthetic constructor <init>(Lm0/a;FFLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/b;-><init>(Lm0/a;FF)V

    return-void
.end method


# virtual methods
.method public final M1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/b;->G:F

    .line 2
    .line 3
    return-void
.end method

.method public final N1(Lm0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/layout/b;->E:Lm0/a;

    .line 2
    .line 3
    return-void
.end method

.method public final O1(F)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/b;->F:F

    .line 2
    .line 3
    return-void
.end method

.method public d0(Landroidx/compose/ui/layout/j;Lm0/r;J)Lm0/t;
    .locals 7

    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/layout/b;->E:Lm0/a;

    .line 2
    .line 3
    iget v2, p0, Landroidx/compose/foundation/layout/b;->F:F

    .line 4
    .line 5
    iget v3, p0, Landroidx/compose/foundation/layout/b;->G:F

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move-object v4, p2

    .line 9
    move-wide v5, p3

    .line 10
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/layout/a;->b(Landroidx/compose/ui/layout/j;Lm0/a;FFLm0/r;J)Lm0/t;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
