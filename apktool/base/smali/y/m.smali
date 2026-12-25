.class public final synthetic Ly/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Landroidx/compose/ui/e;

.field public final synthetic r:LT/d;

.field public final synthetic s:Z

.field public final synthetic t:Lab/o;

.field public final synthetic u:I

.field public final synthetic v:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e;LT/d;ZLab/o;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/m;->q:Landroidx/compose/ui/e;

    iput-object p2, p0, Ly/m;->r:LT/d;

    iput-boolean p3, p0, Ly/m;->s:Z

    iput-object p4, p0, Ly/m;->t:Lab/o;

    iput p5, p0, Ly/m;->u:I

    iput p6, p0, Ly/m;->v:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Ly/m;->q:Landroidx/compose/ui/e;

    iget-object v1, p0, Ly/m;->r:LT/d;

    iget-boolean v2, p0, Ly/m;->s:Z

    iget-object v3, p0, Ly/m;->t:Lab/o;

    iget v4, p0, Ly/m;->u:I

    iget v5, p0, Ly/m;->v:I

    move-object v6, p1

    check-cast v6, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v7

    invoke-static/range {v0 .. v7}, Ly/n;->b(Landroidx/compose/ui/e;LT/d;ZLab/o;IILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
