.class public final Lj8/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj8/a$a;
    }
.end annotation


# instance fields
.field private a:I

.field private b:Lj8/d$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lj8/d$a;->q:Lj8/d$a;

    .line 5
    .line 6
    iput-object v0, p0, Lj8/a;->b:Lj8/d$a;

    .line 7
    .line 8
    return-void
.end method

.method public static b()Lj8/a;
    .locals 1

    .line 1
    new-instance v0, Lj8/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lj8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Lj8/d;
    .locals 3

    .line 1
    new-instance v0, Lj8/a$a;

    .line 2
    .line 3
    iget v1, p0, Lj8/a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lj8/a;->b:Lj8/d$a;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lj8/a$a;-><init>(ILj8/d$a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public c(I)Lj8/a;
    .locals 0

    .line 1
    iput p1, p0, Lj8/a;->a:I

    .line 2
    .line 3
    return-object p0
.end method
