.class public final synthetic LV8/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LL9/c;


# direct methods
.method public synthetic constructor <init>(LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV8/f;->q:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LV8/f;->q:LL9/c;

    invoke-static {v0}, Lexpo/modules/audio/AudioPlayer;->W(LL9/c;)Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method
