.class public final synthetic LR2/P2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/PendingIntent;


# direct methods
.method public synthetic constructor <init>(ILandroid/app/PendingIntent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/P2;->a:I

    iput-object p2, p0, LR2/P2;->b:Landroid/app/PendingIntent;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 2

    .line 1
    iget v0, p0, LR2/P2;->a:I

    iget-object v1, p0, LR2/P2;->b:Landroid/app/PendingIntent;

    invoke-static {v0, v1, p1}, LR2/S2;->u2(ILandroid/app/PendingIntent;LR2/N1;)V

    return-void
.end method
