.class public final synthetic Lcom/swmansion/rnscreens/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lbb/D;


# direct methods
.method public synthetic constructor <init>(Lbb/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/D;->q:Lbb/D;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/D;->q:Lbb/D;

    check-cast p1, Lcom/swmansion/rnscreens/U;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/L;->B(Lbb/D;Lcom/swmansion/rnscreens/U;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
