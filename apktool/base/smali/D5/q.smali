.class public final synthetic LD5/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/uimanager/o0;


# instance fields
.field public final synthetic a:Lcom/facebook/react/animated/NativeAnimatedModule;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/animated/NativeAnimatedModule;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD5/q;->a:Lcom/facebook/react/animated/NativeAnimatedModule;

    iput-wide p2, p0, LD5/q;->b:J

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/uimanager/F;)V
    .locals 3

    .line 1
    iget-object v0, p0, LD5/q;->a:Lcom/facebook/react/animated/NativeAnimatedModule;

    iget-wide v1, p0, LD5/q;->b:J

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/animated/NativeAnimatedModule;->a(Lcom/facebook/react/animated/NativeAnimatedModule;JLcom/facebook/react/uimanager/F;)V

    return-void
.end method
