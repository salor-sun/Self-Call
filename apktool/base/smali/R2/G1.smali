.class public final synthetic LR2/G1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Landroid/app/PendingIntent;


# direct methods
.method public synthetic constructor <init>(LR2/N1;Landroid/app/PendingIntent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/G1;->a:LR2/N1;

    iput-object p2, p0, LR2/G1;->b:Landroid/app/PendingIntent;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/G1;->a:LR2/N1;

    iget-object v1, p0, LR2/G1;->b:Landroid/app/PendingIntent;

    check-cast p1, LR2/A$c;

    invoke-static {v0, v1, p1}, LR2/N1;->s1(LR2/N1;Landroid/app/PendingIntent;LR2/A$c;)V

    return-void
.end method
