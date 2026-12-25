.class public final synthetic Lcom/swmansion/rnscreens/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/swmansion/rnscreens/T;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/N;->q:Lcom/swmansion/rnscreens/T;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/N;->q:Lcom/swmansion/rnscreens/T;

    check-cast p1, Ljava/lang/Number;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/T;->p2(Lcom/swmansion/rnscreens/T;Ljava/lang/Number;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method
