.class public final synthetic Ly/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lm0/a;

.field public final synthetic r:F

.field public final synthetic s:I

.field public final synthetic t:I

.field public final synthetic u:I

.field public final synthetic v:Landroidx/compose/ui/layout/m;

.field public final synthetic w:I


# direct methods
.method public synthetic constructor <init>(Lm0/a;FIIILandroidx/compose/ui/layout/m;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/a;->q:Lm0/a;

    iput p2, p0, Ly/a;->r:F

    iput p3, p0, Ly/a;->s:I

    iput p4, p0, Ly/a;->t:I

    iput p5, p0, Ly/a;->u:I

    iput-object p6, p0, Ly/a;->v:Landroidx/compose/ui/layout/m;

    iput p7, p0, Ly/a;->w:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Ly/a;->q:Lm0/a;

    iget v1, p0, Ly/a;->r:F

    iget v2, p0, Ly/a;->s:I

    iget v3, p0, Ly/a;->t:I

    iget v4, p0, Ly/a;->u:I

    iget-object v5, p0, Ly/a;->v:Landroidx/compose/ui/layout/m;

    iget v6, p0, Ly/a;->w:I

    move-object v7, p1

    check-cast v7, Landroidx/compose/ui/layout/m$a;

    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/a;->a(Lm0/a;FIIILandroidx/compose/ui/layout/m;ILandroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
