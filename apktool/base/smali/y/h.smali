.class public final synthetic Ly/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Landroidx/compose/ui/layout/m;

.field public final synthetic r:Lm0/r;

.field public final synthetic s:Landroidx/compose/ui/layout/j;

.field public final synthetic t:I

.field public final synthetic u:I

.field public final synthetic v:Ly/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/m;Lm0/r;Landroidx/compose/ui/layout/j;IILy/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/h;->q:Landroidx/compose/ui/layout/m;

    iput-object p2, p0, Ly/h;->r:Lm0/r;

    iput-object p3, p0, Ly/h;->s:Landroidx/compose/ui/layout/j;

    iput p4, p0, Ly/h;->t:I

    iput p5, p0, Ly/h;->u:I

    iput-object p6, p0, Ly/h;->v:Ly/j;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Ly/h;->q:Landroidx/compose/ui/layout/m;

    iget-object v1, p0, Ly/h;->r:Lm0/r;

    iget-object v2, p0, Ly/h;->s:Landroidx/compose/ui/layout/j;

    iget v3, p0, Ly/h;->t:I

    iget v4, p0, Ly/h;->u:I

    iget-object v5, p0, Ly/h;->v:Ly/j;

    move-object v6, p1

    check-cast v6, Landroidx/compose/ui/layout/m$a;

    invoke-static/range {v0 .. v6}, Ly/j;->b(Landroidx/compose/ui/layout/m;Lm0/r;Landroidx/compose/ui/layout/j;IILy/j;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
