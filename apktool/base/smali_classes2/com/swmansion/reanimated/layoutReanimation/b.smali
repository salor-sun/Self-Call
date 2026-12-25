.class public final synthetic Lcom/swmansion/reanimated/layoutReanimation/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lr6/g;


# direct methods
.method public synthetic constructor <init>(Lr6/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/layoutReanimation/b;->q:Lr6/g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/layoutReanimation/b;->q:Lr6/g;

    invoke-interface {v0}, Lr6/g;->a()V

    return-void
.end method
