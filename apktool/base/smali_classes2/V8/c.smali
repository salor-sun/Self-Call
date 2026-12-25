.class public final synthetic LV8/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# instance fields
.field public final synthetic a:LV8/d;


# direct methods
.method public synthetic constructor <init>(LV8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV8/c;->a:LV8/d;

    return-void
.end method


# virtual methods
.method public final onAudioFocusChange(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LV8/c;->a:LV8/d;

    invoke-static {v0, p1}, LV8/d;->n(LV8/d;I)V

    return-void
.end method
