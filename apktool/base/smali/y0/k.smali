.class public final synthetic Ly0/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:J

.field public final synthetic r:[F

.field public final synthetic s:Lbb/B;

.field public final synthetic t:Lbb/A;


# direct methods
.method public synthetic constructor <init>(J[FLbb/B;Lbb/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Ly0/k;->q:J

    iput-object p3, p0, Ly0/k;->r:[F

    iput-object p4, p0, Ly0/k;->s:Lbb/B;

    iput-object p5, p0, Ly0/k;->t:Lbb/A;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-wide v0, p0, Ly0/k;->q:J

    iget-object v2, p0, Ly0/k;->r:[F

    iget-object v3, p0, Ly0/k;->s:Lbb/B;

    iget-object v4, p0, Ly0/k;->t:Lbb/A;

    move-object v5, p1

    check-cast v5, Ly0/v;

    invoke-static/range {v0 .. v5}, Ly0/m;->a(J[FLbb/B;Lbb/A;Ly0/v;)LMa/D;

    move-result-object p1

    return-object p1
.end method
