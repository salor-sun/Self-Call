.class public abstract Lo7/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo7/n$a;
    }
.end annotation


# instance fields
.field private final a:[Lm7/c;

.field private final b:Z

.field private final c:I


# direct methods
.method protected constructor <init>([Lm7/c;ZI)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/n;->a:[Lm7/c;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    :cond_0
    iput-boolean v0, p0, Lo7/n;->b:Z

    .line 13
    .line 14
    iput p3, p0, Lo7/n;->c:I

    .line 15
    .line 16
    return-void
.end method

.method public static a()Lo7/n$a;
    .locals 2

    .line 1
    new-instance v0, Lo7/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo7/n$a;-><init>(Lo7/P;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method protected abstract b(Ln7/a$b;LA7/g;)V
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo7/n;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Lo7/n;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()[Lm7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/n;->a:[Lm7/c;

    .line 2
    .line 3
    return-object v0
.end method
