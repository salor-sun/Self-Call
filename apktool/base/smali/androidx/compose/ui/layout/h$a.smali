.class final Landroidx/compose/ui/layout/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/z;
.implements Landroidx/compose/ui/layout/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/layout/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final synthetic q:Landroidx/compose/ui/layout/h$c;

.field final synthetic r:Landroidx/compose/ui/layout/h;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/layout/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/h$a;->r:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Landroidx/compose/ui/layout/h;->k(Landroidx/compose/ui/layout/h;)Landroidx/compose/ui/layout/h$c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public J(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->r:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/layout/h;->l(Landroidx/compose/ui/layout/h;)Lq/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lo0/I;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Landroidx/compose/ui/layout/h$a;->r:Landroidx/compose/ui/layout/h;

    .line 16
    .line 17
    invoke-static {v1}, Landroidx/compose/ui/layout/h;->j(Landroidx/compose/ui/layout/h;)Lo0/I;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lo0/I;->S()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, p0, Landroidx/compose/ui/layout/h$a;->r:Landroidx/compose/ui/layout/h;

    .line 30
    .line 31
    invoke-static {v2}, Landroidx/compose/ui/layout/h;->i(Landroidx/compose/ui/layout/h;)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lo0/I;->N()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->r:Landroidx/compose/ui/layout/h;

    .line 43
    .line 44
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/layout/h;->b(Landroidx/compose/ui/layout/h;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public L0(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/d;->L0(I)F

    move-result p1

    return p1
.end method

.method public M(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/l;->M(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public M0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/d;->M0(F)F

    move-result p1

    return p1
.end method

.method public O(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1, p2}, LK0/l;->O(J)F

    move-result p1

    return p1
.end method

.method public P0()F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$c;->P0()F

    move-result v0

    return v0
.end method

.method public S0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/d;->S0(F)F

    move-result p1

    return p1
.end method

.method public T(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/d;->T(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public V0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm0/t;
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    .line 2
    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/h$c;->V0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm0/t;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public Z0(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1, p2}, LK0/d;->Z0(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public c0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$c;->c0()Z

    move-result v0

    return v0
.end method

.method public getDensity()F
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$c;->getDensity()F

    move-result v0

    return v0
.end method

.method public getLayoutDirection()LK0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$c;->getLayoutDirection()LK0/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1}, LK0/d;->i0(F)I

    move-result p1

    return p1
.end method

.method public m0(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    invoke-interface {v0, p1, p2}, LK0/d;->m0(J)F

    move-result p1

    return p1
.end method

.method public z0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lm0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$a;->q:Landroidx/compose/ui/layout/h$c;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/j;->z0(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lm0/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
