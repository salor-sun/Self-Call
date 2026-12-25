.class public final synthetic Lu8/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lu8/m;

.field public final synthetic r:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lu8/m;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu8/c;->q:Lu8/m;

    iput-object p2, p0, Lu8/c;->r:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu8/c;->q:Lu8/m;

    iget-object v1, p0, Lu8/c;->r:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/lalstef/selfcall/callengine/CallConnectionService;->a(Lu8/m;Ljava/lang/String;)V

    return-void
.end method
