.class public final synthetic Lv8/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/lalstef/selfcall/panicgesture/PanicTileService;


# direct methods
.method public synthetic constructor <init>(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv8/g;->q:Lcom/lalstef/selfcall/panicgesture/PanicTileService;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lv8/g;->q:Lcom/lalstef/selfcall/panicgesture/PanicTileService;

    invoke-static {v0}, Lcom/lalstef/selfcall/panicgesture/PanicTileService;->a(Lcom/lalstef/selfcall/panicgesture/PanicTileService;)V

    return-void
.end method
