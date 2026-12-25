.class final Lo7/V;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:I

.field private final b:Lm7/a;


# direct methods
.method constructor <init>(Lm7/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lp7/n;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lo7/V;->b:Lm7/a;

    .line 8
    .line 9
    iput p2, p0, Lo7/V;->a:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method final a()I
    .locals 1

    .line 1
    iget v0, p0, Lo7/V;->a:I

    .line 2
    .line 3
    return v0
.end method

.method final b()Lm7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/V;->b:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method
