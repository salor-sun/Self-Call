.class public final synthetic LN1/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioRouting$OnRoutingChangedListener;


# instance fields
.field public final synthetic a:LN1/P$l;


# direct methods
.method public synthetic constructor <init>(LN1/P$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/S;->a:LN1/P$l;

    return-void
.end method


# virtual methods
.method public final onRoutingChanged(Landroid/media/AudioRouting;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN1/S;->a:LN1/P$l;

    invoke-static {v0, p1}, LN1/P$l;->a(LN1/P$l;Landroid/media/AudioRouting;)V

    return-void
.end method
