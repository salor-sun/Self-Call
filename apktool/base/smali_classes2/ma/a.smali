.class public final synthetic Lma/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/MediaScannerConnection$OnScanCompletedListener;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic b:Lxc/w;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicInteger;Lxc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lma/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p2, p0, Lma/a;->b:Lxc/w;

    return-void
.end method


# virtual methods
.method public final onScanCompleted(Ljava/lang/String;Landroid/net/Uri;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lma/a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v1, p0, Lma/a;->b:Lxc/w;

    invoke-static {v0, v1, p1, p2}, Lma/b$a;->z(Ljava/util/concurrent/atomic/AtomicInteger;Lxc/w;Ljava/lang/String;Landroid/net/Uri;)V

    return-void
.end method
