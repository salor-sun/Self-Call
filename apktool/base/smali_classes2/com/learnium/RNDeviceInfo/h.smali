.class public final synthetic Lcom/learnium/RNDeviceInfo/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/learnium/RNDeviceInfo/i$a;


# direct methods
.method public synthetic constructor <init>(Lcom/learnium/RNDeviceInfo/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/learnium/RNDeviceInfo/h;->q:Lcom/learnium/RNDeviceInfo/i$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/learnium/RNDeviceInfo/h;->q:Lcom/learnium/RNDeviceInfo/i$a;

    invoke-static {v0}, Lcom/learnium/RNDeviceInfo/i$a;->a(Lcom/learnium/RNDeviceInfo/i$a;)V

    return-void
.end method
