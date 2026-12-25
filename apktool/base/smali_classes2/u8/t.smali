.class public final synthetic Lu8/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaPlayer$OnCompletionListener;


# instance fields
.field public final synthetic a:Lab/a;


# direct methods
.method public synthetic constructor <init>(Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu8/t;->a:Lab/a;

    return-void
.end method


# virtual methods
.method public final onCompletion(Landroid/media/MediaPlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lu8/t;->a:Lab/a;

    invoke-static {v0, p1}, Lu8/u;->b(Lab/a;Landroid/media/MediaPlayer;)V

    return-void
.end method
