.class public abstract LZ8/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/util/Set;

.field private static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 29

    .line 1
    const-string v27, "note"

    .line 2
    .line 3
    const-string v28, "isFavorite"

    .line 4
    .line 5
    const-string v1, "phoneNumbers"

    .line 6
    .line 7
    const-string v2, "emails"

    .line 8
    .line 9
    const-string v3, "addresses"

    .line 10
    .line 11
    const-string v4, "note"

    .line 12
    .line 13
    const-string v5, "birthday"

    .line 14
    .line 15
    const-string v6, "dates"

    .line 16
    .line 17
    const-string v7, "instantMessageAddresses"

    .line 18
    .line 19
    const-string v8, "urlAddresses"

    .line 20
    .line 21
    const-string v9, "extraNames"

    .line 22
    .line 23
    const-string v10, "relationships"

    .line 24
    .line 25
    const-string v11, "phoneticFirstName"

    .line 26
    .line 27
    const-string v12, "phoneticLastName"

    .line 28
    .line 29
    const-string v13, "phoneticMiddleName"

    .line 30
    .line 31
    const-string v14, "namePrefix"

    .line 32
    .line 33
    const-string v15, "nameSuffix"

    .line 34
    .line 35
    const-string v16, "name"

    .line 36
    .line 37
    const-string v17, "firstName"

    .line 38
    .line 39
    const-string v18, "middleName"

    .line 40
    .line 41
    const-string v19, "lastName"

    .line 42
    .line 43
    const-string v20, "nickname"

    .line 44
    .line 45
    const-string v21, "id"

    .line 46
    .line 47
    const-string v22, "jobTitle"

    .line 48
    .line 49
    const-string v23, "company"

    .line 50
    .line 51
    const-string v24, "department"

    .line 52
    .line 53
    const-string v25, "image"

    .line 54
    .line 55
    const-string v26, "imageAvailable"

    .line 56
    .line 57
    filled-new-array/range {v1 .. v28}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v0}, LNa/X;->g([Ljava/lang/Object;)Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LZ8/n;->a:Ljava/util/Set;

    .line 66
    .line 67
    const-string v19, "data5"

    .line 68
    .line 69
    const-string v20, "starred"

    .line 70
    .line 71
    const-string v1, "raw_contact_id"

    .line 72
    .line 73
    const-string v2, "contact_id"

    .line 74
    .line 75
    const-string v3, "lookup"

    .line 76
    .line 77
    const-string v4, "mimetype"

    .line 78
    .line 79
    const-string v5, "display_name"

    .line 80
    .line 81
    const-string v6, "photo_uri"

    .line 82
    .line 83
    const-string v7, "photo_thumb_uri"

    .line 84
    .line 85
    const-string v8, "data1"

    .line 86
    .line 87
    const-string v9, "data2"

    .line 88
    .line 89
    const-string v10, "data5"

    .line 90
    .line 91
    const-string v11, "data3"

    .line 92
    .line 93
    const-string v12, "data4"

    .line 94
    .line 95
    const-string v13, "data6"

    .line 96
    .line 97
    const-string v14, "data7"

    .line 98
    .line 99
    const-string v15, "data8"

    .line 100
    .line 101
    const-string v16, "data9"

    .line 102
    .line 103
    const-string v17, "data1"

    .line 104
    .line 105
    const-string v18, "data4"

    .line 106
    .line 107
    filled-new-array/range {v1 .. v20}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v0}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sput-object v0, LZ8/n;->b:Ljava/util/List;

    .line 116
    .line 117
    return-void
.end method

.method public static final synthetic a()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, LZ8/n;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, LZ8/n;->a:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    :cond_0
    return-object p0
.end method

.method public static final d(LZ8/f;Ljava/util/Set;)Landroid/os/Bundle;
    .locals 3

    .line 1
    const-string v0, "keys"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LZ8/f;->a()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    invoke-static {v0, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LZ8/c;

    .line 40
    .line 41
    invoke-virtual {v2, p1}, LZ8/c;->L(Ljava/util/Set;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    :cond_1
    const/4 p1, 0x0

    .line 54
    if-eqz p0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0}, LZ8/f;->b()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move v0, p1

    .line 62
    :goto_1
    if-eqz p0, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0}, LZ8/f;->c()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    :cond_3
    new-instance p0, Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 71
    .line 72
    .line 73
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "data"

    .line 79
    .line 80
    invoke-virtual {p0, v1, v2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 81
    .line 82
    .line 83
    const-string v1, "hasNextPage"

    .line 84
    .line 85
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "hasPreviousPage"

    .line 89
    .line 90
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    return-object p0
.end method
