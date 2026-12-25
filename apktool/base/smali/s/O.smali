.class public final synthetic Ls/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lbb/D;

.field public final synthetic r:F

.field public final synthetic s:Ls/d;

.field public final synthetic t:Ls/k;

.field public final synthetic u:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lbb/D;FLs/d;Ls/k;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls/O;->q:Lbb/D;

    iput p2, p0, Ls/O;->r:F

    iput-object p3, p0, Ls/O;->s:Ls/d;

    iput-object p4, p0, Ls/O;->t:Ls/k;

    iput-object p5, p0, Ls/O;->u:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Ls/O;->q:Lbb/D;

    iget v1, p0, Ls/O;->r:F

    iget-object v2, p0, Ls/O;->s:Ls/d;

    iget-object v3, p0, Ls/O;->t:Ls/k;

    iget-object v4, p0, Ls/O;->u:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-static/range {v0 .. v6}, Ls/S;->b(Lbb/D;FLs/d;Ls/k;Lkotlin/jvm/functions/Function1;J)LMa/D;

    move-result-object p1

    return-object p1
.end method
