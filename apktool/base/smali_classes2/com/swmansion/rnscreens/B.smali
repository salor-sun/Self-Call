.class public final synthetic Lcom/swmansion/rnscreens/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/swmansion/rnscreens/L;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/B;->q:Lcom/swmansion/rnscreens/L;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/B;->q:Lcom/swmansion/rnscreens/L;

    check-cast p1, Lcom/swmansion/rnscreens/A;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/L;->C(Lcom/swmansion/rnscreens/L;Lcom/swmansion/rnscreens/A;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
