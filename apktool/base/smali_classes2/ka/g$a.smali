.class final Lka/g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lka/g;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:Lka/g;


# direct methods
.method constructor <init>(Lka/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lka/g$a;->q:Lka/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lka/g$a;->q:Lka/g;

    .line 2
    .line 3
    const-string v1, "onLocaleSettingsChanged"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    invoke-static {v0, v1, v2, v3, v2}, LW9/c;->k(LW9/c;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lka/g$a;->q:Lka/g;

    .line 11
    .line 12
    const-string v1, "onCalendarSettingsChanged"

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3, v2}, LW9/c;->k(LW9/c;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lka/g$a;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
