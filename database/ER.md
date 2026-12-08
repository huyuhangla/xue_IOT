```mermaid
erDiagram
    user {
        VARCHAR username PK
        VARCHAR password "MD5+盐"
        VARCHAR email
    }

    article {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR title
        TEXT content
        VARCHAR cover_url
        VARCHAR author FK "idx_author"
        INT comment_count "冗余计数"
        DATETIME create_time
        DATETIME update_time
    }

    category {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR name UK
        VARCHAR creator FK
        DATETIME create_time
    }

    tag {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR name UK
        DATETIME create_time
    }

    article_tag {
        BIGINT article_id PK "Fk"
        BIGINT tag_id PK  "FK idx_tag_id"
    }

    article_category {
        BIGINT article_id PK "Fk"
        BIGINT category_id PK  "idx"
    }

    comment {
        BIGINT id PK "AUTO_INCREMENT"
        BIGINT article_id FK "idx"
        VARCHAR username FK "idx"
        TEXT content
        DATETIME create_time
    }

    user ||--o{ article : "创作 CASCADE"
    user ||--o{ comment : "发表 CASCADE"
    user ||--o{ category : "创建 SET NULL"
    article ||--o{ article_tag : ""
    tag ||--o{ article_tag : "CASCADE"
    article ||--o{ article_category : ""
    category ||--o{ article_category : "CASCADE"
    article ||--o{ comment : "CASCADE"
```