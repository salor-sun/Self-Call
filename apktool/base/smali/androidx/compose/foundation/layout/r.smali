.class public final synthetic Landroidx/compose/foundation/layout/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Landroidx/compose/foundation/layout/s;

.field public final synthetic r:I

.field public final synthetic s:Landroidx/compose/ui/layout/m;

.field public final synthetic t:I

.field public final synthetic u:Landroidx/compose/ui/layout/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/s;ILandroidx/compose/ui/layout/m;ILandroidx/compose/ui/layout/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/layout/r;->q:Landroidx/compose/foundation/layout/s;

    iput p2, p0, Landroidx/compose/foundation/layout/r;->r:I

    iput-object p3, p0, Landroidx/compose/foundation/layout/r;->s:Landroidx/compose/ui/layout/m;

    iput p4, p0, Landroidx/compose/foundation/layout/r;->t:I

    iput-object p5, p0, Landroidx/compose/foundation/layout/r;->u:Landroidx/compose/ui/layout/j;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/r;->q:Landroidx/compose/foundation/layout/s;

    iget v1, p0, Landroidx/compose/foundation/layout/r;->r:I

    iget-object v2, p0, Landroidx/compose/foundation/layout/r;->s:Landroidx/compose/ui/layout/m;

    iget v3, p0, Landroidx/compose/foundation/layout/r;->t:I

    iget-object v4, p0, Landroidx/compose/foundation/layout/r;->u:Landroidx/compose/ui/layout/j;

    move-object v5, p1

    check-cast v5, Landroidx/compose/ui/layout/m$a;

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/layout/s;->M1(Landroidx/compose/foundation/layout/s;ILandroidx/compose/ui/layout/m;ILandroidx/compose/ui/layout/j;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
