.class public final synthetic Ls/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lbb/D;

.field public final synthetic r:Ljava/lang/Object;

.field public final synthetic s:Ls/d;

.field public final synthetic t:Ls/q;

.field public final synthetic u:Ls/k;

.field public final synthetic v:F

.field public final synthetic w:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lbb/D;Ljava/lang/Object;Ls/d;Ls/q;Ls/k;FLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls/M;->q:Lbb/D;

    iput-object p2, p0, Ls/M;->r:Ljava/lang/Object;

    iput-object p3, p0, Ls/M;->s:Ls/d;

    iput-object p4, p0, Ls/M;->t:Ls/q;

    iput-object p5, p0, Ls/M;->u:Ls/k;

    iput p6, p0, Ls/M;->v:F

    iput-object p7, p0, Ls/M;->w:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Ls/M;->q:Lbb/D;

    iget-object v1, p0, Ls/M;->r:Ljava/lang/Object;

    iget-object v2, p0, Ls/M;->s:Ls/d;

    iget-object v3, p0, Ls/M;->t:Ls/q;

    iget-object v4, p0, Ls/M;->u:Ls/k;

    iget v5, p0, Ls/M;->v:F

    iget-object v6, p0, Ls/M;->w:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    invoke-static/range {v0 .. v8}, Ls/S;->a(Lbb/D;Ljava/lang/Object;Ls/d;Ls/q;Ls/k;FLkotlin/jvm/functions/Function1;J)LMa/D;

    move-result-object p1

    return-object p1
.end method
