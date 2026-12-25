.class public final synthetic LB/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic q:Ly0/d;

.field public final synthetic r:Landroidx/compose/ui/e;

.field public final synthetic s:Ly0/R0;

.field public final synthetic t:Lkotlin/jvm/functions/Function1;

.field public final synthetic u:I

.field public final synthetic v:Z

.field public final synthetic w:I

.field public final synthetic x:I

.field public final synthetic y:Ljava/util/Map;

.field public final synthetic z:I


# direct methods
.method public synthetic constructor <init>(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/g;->q:Ly0/d;

    iput-object p2, p0, LB/g;->r:Landroidx/compose/ui/e;

    iput-object p3, p0, LB/g;->s:Ly0/R0;

    iput-object p4, p0, LB/g;->t:Lkotlin/jvm/functions/Function1;

    iput p5, p0, LB/g;->u:I

    iput-boolean p6, p0, LB/g;->v:Z

    iput p7, p0, LB/g;->w:I

    iput p8, p0, LB/g;->x:I

    iput-object p9, p0, LB/g;->y:Ljava/util/Map;

    iput p12, p0, LB/g;->z:I

    iput p13, p0, LB/g;->A:I

    iput p14, p0, LB/g;->B:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    iget-object v1, v0, LB/g;->q:Ly0/d;

    iget-object v2, v0, LB/g;->r:Landroidx/compose/ui/e;

    iget-object v3, v0, LB/g;->s:Ly0/R0;

    iget-object v4, v0, LB/g;->t:Lkotlin/jvm/functions/Function1;

    iget v5, v0, LB/g;->u:I

    iget-boolean v6, v0, LB/g;->v:Z

    iget v7, v0, LB/g;->w:I

    iget v8, v0, LB/g;->x:I

    iget-object v9, v0, LB/g;->y:Ljava/util/Map;

    iget v12, v0, LB/g;->z:I

    iget v13, v0, LB/g;->A:I

    iget v14, v0, LB/g;->B:I

    move-object/from16 v15, p1

    check-cast v15, LG/m;

    move-object/from16 v10, p2

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v16

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v1 .. v16}, LB/o;->b(Ly0/d;Landroidx/compose/ui/e;Ly0/R0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;La0/c0;LB/A;IIILG/m;I)LMa/D;

    move-result-object v1

    return-object v1
.end method
