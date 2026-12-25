.class public final synthetic Lcom/learnium/RNDeviceInfo/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/learnium/RNDeviceInfo/i;

.field public final synthetic r:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/learnium/RNDeviceInfo/i;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/learnium/RNDeviceInfo/g;->q:Lcom/learnium/RNDeviceInfo/i;

    iput-object p2, p0, Lcom/learnium/RNDeviceInfo/g;->r:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/learnium/RNDeviceInfo/g;->q:Lcom/learnium/RNDeviceInfo/i;

    iget-object v1, p0, Lcom/learnium/RNDeviceInfo/g;->r:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/learnium/RNDeviceInfo/i;->a(Lcom/learnium/RNDeviceInfo/i;Landroid/content/Context;)V

    return-void
.end method
