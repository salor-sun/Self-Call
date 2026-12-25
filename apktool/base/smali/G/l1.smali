.class public final synthetic LG/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LG/j1;

.field public final synthetic r:Lq/P;

.field public final synthetic s:Lq/P;

.field public final synthetic t:Ljava/util/List;

.field public final synthetic u:Ljava/util/List;

.field public final synthetic v:Lq/P;

.field public final synthetic w:Ljava/util/List;

.field public final synthetic x:Lq/P;

.field public final synthetic y:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(LG/j1;Lq/P;Lq/P;Ljava/util/List;Ljava/util/List;Lq/P;Ljava/util/List;Lq/P;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/l1;->q:LG/j1;

    iput-object p2, p0, LG/l1;->r:Lq/P;

    iput-object p3, p0, LG/l1;->s:Lq/P;

    iput-object p4, p0, LG/l1;->t:Ljava/util/List;

    iput-object p5, p0, LG/l1;->u:Ljava/util/List;

    iput-object p6, p0, LG/l1;->v:Lq/P;

    iput-object p7, p0, LG/l1;->w:Ljava/util/List;

    iput-object p8, p0, LG/l1;->x:Lq/P;

    iput-object p9, p0, LG/l1;->y:Ljava/util/Set;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, LG/l1;->q:LG/j1;

    iget-object v1, p0, LG/l1;->r:Lq/P;

    iget-object v2, p0, LG/l1;->s:Lq/P;

    iget-object v3, p0, LG/l1;->t:Ljava/util/List;

    iget-object v4, p0, LG/l1;->u:Ljava/util/List;

    iget-object v5, p0, LG/l1;->v:Lq/P;

    iget-object v6, p0, LG/l1;->w:Ljava/util/List;

    iget-object v7, p0, LG/l1;->x:Lq/P;

    iget-object v8, p0, LG/l1;->y:Ljava/util/Set;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    invoke-static/range {v0 .. v10}, LG/j1$g;->z(LG/j1;Lq/P;Lq/P;Ljava/util/List;Ljava/util/List;Lq/P;Ljava/util/List;Lq/P;Ljava/util/Set;J)LMa/D;

    move-result-object p1

    return-object p1
.end method
