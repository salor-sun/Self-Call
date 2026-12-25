.class public final synthetic Ly/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:[Landroidx/compose/ui/layout/m;

.field public final synthetic r:Ly/s;

.field public final synthetic s:I

.field public final synthetic t:I

.field public final synthetic u:Landroidx/compose/ui/layout/j;

.field public final synthetic v:[I


# direct methods
.method public synthetic constructor <init>([Landroidx/compose/ui/layout/m;Ly/s;IILandroidx/compose/ui/layout/j;[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/r;->q:[Landroidx/compose/ui/layout/m;

    iput-object p2, p0, Ly/r;->r:Ly/s;

    iput p3, p0, Ly/r;->s:I

    iput p4, p0, Ly/r;->t:I

    iput-object p5, p0, Ly/r;->u:Landroidx/compose/ui/layout/j;

    iput-object p6, p0, Ly/r;->v:[I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Ly/r;->q:[Landroidx/compose/ui/layout/m;

    iget-object v1, p0, Ly/r;->r:Ly/s;

    iget v2, p0, Ly/r;->s:I

    iget v3, p0, Ly/r;->t:I

    iget-object v4, p0, Ly/r;->u:Landroidx/compose/ui/layout/j;

    iget-object v5, p0, Ly/r;->v:[I

    move-object v6, p1

    check-cast v6, Landroidx/compose/ui/layout/m$a;

    invoke-static/range {v0 .. v6}, Ly/s;->h([Landroidx/compose/ui/layout/m;Ly/s;IILandroidx/compose/ui/layout/j;[ILandroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
