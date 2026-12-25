.class public final synthetic Lcom/swmansion/rnscreens/gamma/tabs/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/navigation/f$c;


# instance fields
.field public final synthetic a:Lcom/swmansion/rnscreens/gamma/tabs/m;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/gamma/tabs/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/gamma/tabs/h;->a:Lcom/swmansion/rnscreens/gamma/tabs/m;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/gamma/tabs/h;->a:Lcom/swmansion/rnscreens/gamma/tabs/m;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/gamma/tabs/m;->f(Lcom/swmansion/rnscreens/gamma/tabs/m;Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method
