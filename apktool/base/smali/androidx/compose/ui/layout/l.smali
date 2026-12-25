.class final Landroidx/compose/ui/layout/l;
.super Landroidx/compose/ui/layout/m$a;
.source "SourceFile"


# instance fields
.field private final r:Lo0/n0;


# direct methods
.method public constructor <init>(Lo0/n0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/m$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/l;->r:Lo0/n0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected H()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/l;->r:Lo0/n0;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/n0;->getRoot()Lo0/I;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lo0/I;->C0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public P0()F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/l;->r:Lo0/n0;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/n0;->getDensity()LK0/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LK0/l;->P0()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getDensity()F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/l;->r:Lo0/n0;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/n0;->getDensity()LK0/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LK0/d;->getDensity()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method protected z()LK0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/l;->r:Lo0/n0;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/n0;->getLayoutDirection()LK0/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
