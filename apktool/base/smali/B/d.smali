.class public final synthetic LB/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Ly0/d;

.field public final synthetic r:Landroidx/compose/ui/e;

.field public final synthetic s:Ly0/R0;

.field public final synthetic t:Lkotlin/jvm/functions/Function1;

.field public final synthetic u:I

.field public final synthetic v:Z

.field public final synthetic w:I

.field public final synthetic x:Ljava/util/Map;

.field public final synthetic y:I

.field public final synthetic z:I


# direct methods
.method public synthetic constructor <init>(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/d;->q:Ly0/d;

    iput-object p2, p0, LB/d;->r:Landroidx/compose/ui/e;

    iput-object p3, p0, LB/d;->s:Ly0/R0;

    iput-object p4, p0, LB/d;->t:Lkotlin/jvm/functions/Function1;

    iput p5, p0, LB/d;->u:I

    iput-boolean p6, p0, LB/d;->v:Z

    iput p7, p0, LB/d;->w:I

    iput-object p8, p0, LB/d;->x:Ljava/util/Map;

    iput p9, p0, LB/d;->y:I

    iput p10, p0, LB/d;->z:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, LB/d;->q:Ly0/d;

    iget-object v1, p0, LB/d;->r:Landroidx/compose/ui/e;

    iget-object v2, p0, LB/d;->s:Ly0/R0;

    iget-object v3, p0, LB/d;->t:Lkotlin/jvm/functions/Function1;

    iget v4, p0, LB/d;->u:I

    iget-boolean v5, p0, LB/d;->v:Z

    iget v6, p0, LB/d;->w:I

    iget-object v7, p0, LB/d;->x:Ljava/util/Map;

    iget v8, p0, LB/d;->y:I

    iget v9, p0, LB/d;->z:I

    move-object v10, p1

    check-cast v10, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v11

    invoke-static/range {v0 .. v11}, LB/o;->k(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;IILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
