.class public abstract LA/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LA/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    invoke-static {v0}, LA/g;->a(I)LA/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LA/g;->a:LA/f;

    .line 8
    .line 9
    return-void
.end method

.method public static final a(I)LA/f;
    .locals 0

    .line 1
    invoke-static {p0}, LA/c;->a(I)LA/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LA/g;->b(LA/b;)LA/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static final b(LA/b;)LA/f;
    .locals 1

    .line 1
    new-instance v0, LA/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0, p0, p0}, LA/f;-><init>(LA/b;LA/b;LA/b;LA/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final c(F)LA/f;
    .locals 0

    .line 1
    invoke-static {p0}, LA/c;->b(F)LA/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LA/g;->b(LA/b;)LA/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
