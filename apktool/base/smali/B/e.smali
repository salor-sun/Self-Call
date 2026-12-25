.class public final synthetic LB/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic A:LB0/h$b;

.field public final synthetic B:LC/g;

.field public final synthetic C:Lkotlin/jvm/functions/Function1;

.field public final synthetic D:I

.field public final synthetic E:I

.field public final synthetic F:I

.field public final synthetic q:Landroidx/compose/ui/e;

.field public final synthetic r:Ly0/d;

.field public final synthetic s:Lkotlin/jvm/functions/Function1;

.field public final synthetic t:Z

.field public final synthetic u:Ljava/util/Map;

.field public final synthetic v:Ly0/R0;

.field public final synthetic w:I

.field public final synthetic x:Z

.field public final synthetic y:I

.field public final synthetic z:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/e;->q:Landroidx/compose/ui/e;

    iput-object p2, p0, LB/e;->r:Ly0/d;

    iput-object p3, p0, LB/e;->s:Lkotlin/jvm/functions/Function1;

    iput-boolean p4, p0, LB/e;->t:Z

    iput-object p5, p0, LB/e;->u:Ljava/util/Map;

    iput-object p6, p0, LB/e;->v:Ly0/R0;

    iput p7, p0, LB/e;->w:I

    iput-boolean p8, p0, LB/e;->x:Z

    iput p9, p0, LB/e;->y:I

    iput p10, p0, LB/e;->z:I

    iput-object p11, p0, LB/e;->A:LB0/h$b;

    iput-object p12, p0, LB/e;->B:LC/g;

    iput-object p14, p0, LB/e;->C:Lkotlin/jvm/functions/Function1;

    move/from16 p1, p16

    iput p1, p0, LB/e;->D:I

    move/from16 p1, p17

    iput p1, p0, LB/e;->E:I

    move/from16 p1, p18

    iput p1, p0, LB/e;->F:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    iget-object v1, v0, LB/e;->q:Landroidx/compose/ui/e;

    iget-object v2, v0, LB/e;->r:Ly0/d;

    iget-object v3, v0, LB/e;->s:Lkotlin/jvm/functions/Function1;

    iget-boolean v4, v0, LB/e;->t:Z

    iget-object v5, v0, LB/e;->u:Ljava/util/Map;

    iget-object v6, v0, LB/e;->v:Ly0/R0;

    iget v7, v0, LB/e;->w:I

    iget-boolean v8, v0, LB/e;->x:Z

    iget v9, v0, LB/e;->y:I

    iget v10, v0, LB/e;->z:I

    iget-object v11, v0, LB/e;->A:LB0/h$b;

    iget-object v12, v0, LB/e;->B:LC/g;

    iget-object v14, v0, LB/e;->C:Lkotlin/jvm/functions/Function1;

    iget v13, v0, LB/e;->D:I

    iget v15, v0, LB/e;->E:I

    move-object/from16 v16, v1

    iget v1, v0, LB/e;->F:I

    move-object/from16 v19, p1

    check-cast v19, LG/m;

    move-object/from16 v17, p2

    check-cast v17, Ljava/lang/Integer;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    move-result v20

    move/from16 v18, v1

    move-object/from16 v1, v16

    move/from16 v16, v13

    const/4 v13, 0x0

    move/from16 v17, v15

    const/4 v15, 0x0

    invoke-static/range {v1 .. v20}, LB/o;->j(Landroidx/compose/ui/e;Ly0/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Ly0/R0;IZIILB0/h$b;LC/g;La0/c0;Lkotlin/jvm/functions/Function1;LB/A;IIILG/m;I)LMa/D;

    move-result-object v1

    return-object v1
.end method
