.class public final Lp7/M;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final q:Lm7/a;


# direct methods
.method public constructor <init>(Lm7/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lm7/a;->e()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const-string v1, "ResolvableConnectionException can only be created with a connection result containing a resolution."

    .line 9
    .line 10
    invoke-static {v0, v1}, Lp7/n;->b(ZLjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lp7/M;->q:Lm7/a;

    .line 14
    .line 15
    return-void
.end method
