.class public final synthetic Lc/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lc/j$g;

.field public final synthetic r:I

.field public final synthetic s:Landroid/content/IntentSender$SendIntentException;


# direct methods
.method public synthetic constructor <init>(Lc/j$g;ILandroid/content/IntentSender$SendIntentException;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/m;->q:Lc/j$g;

    iput p2, p0, Lc/m;->r:I

    iput-object p3, p0, Lc/m;->s:Landroid/content/IntentSender$SendIntentException;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lc/m;->q:Lc/j$g;

    iget v1, p0, Lc/m;->r:I

    iget-object v2, p0, Lc/m;->s:Landroid/content/IntentSender$SendIntentException;

    invoke-static {v0, v1, v2}, Lc/j$g;->q(Lc/j$g;ILandroid/content/IntentSender$SendIntentException;)V

    return-void
.end method
