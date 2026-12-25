.class public final synthetic LB0/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB0/G;

.field public final synthetic r:LB0/E;


# direct methods
.method public synthetic constructor <init>(LB0/G;LB0/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB0/F;->q:LB0/G;

    iput-object p2, p0, LB0/F;->r:LB0/E;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB0/F;->q:LB0/G;

    iget-object v1, p0, LB0/F;->r:LB0/E;

    check-cast p1, LB0/H;

    invoke-static {v0, v1, p1}, LB0/G;->a(LB0/G;LB0/E;LB0/H;)LMa/D;

    move-result-object p1

    return-object p1
.end method
