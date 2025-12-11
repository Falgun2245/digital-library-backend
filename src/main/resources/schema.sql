-- 1. Category Table
CREATE TABLE IF NOT EXISTS CategoryTable(
    categoryId BIGSERIAL PRIMARY KEY,
    categoryName VARCHAR(100) NOT NULL UNIQUE,
    createTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Author Table
CREATE TABLE IF NOT EXISTS authorTable(
    authorId BIGSERIAL PRIMARY KEY,
    authorName VARCHAR(100) NOT NULL,
    authorImage VARCHAR(255),
    authorCreateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    authorUpdateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    category_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES CategoryTable(categoryId)
);

-- 3. User Table
CREATE TABLE IF NOT EXISTS user_Table(
    userId BIGSERIAL PRIMARY KEY,
    user_name VARCHAR(50) NOT NULL,
    user_email VARCHAR(100) NOT NULL UNIQUE,
    user_password VARCHAR(255) NOT NULL,
    userAddress VARCHAR(255) NOT NULL,
    userPhoneNo VARCHAR(15) NOT NULL UNIQUE,
    user_image VARCHAR(255),
    userCreateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    userUpdateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 4. Books Table
CREATE TABLE IF NOT EXISTS books_table(
    bookId BIGSERIAL PRIMARY KEY,
    book_name VARCHAR(150) NOT NULL,
    bookImages VARCHAR(255),
    book_createTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    book_price DOUBLE PRECISION NOT NULL,
    book_updateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    user_id BIGINT,
    category_id BIGINT,
    author_id BIGINT,

    FOREIGN KEY (user_id) REFERENCES user_Table(userId),
    FOREIGN KEY (category_id) REFERENCES CategoryTable(categoryId),
    FOREIGN KEY (author_id) REFERENCES authorTable(authorId)
);

-- 5. Book Copies Table
CREATE TABLE IF NOT EXISTS bookCopiesTable(
    copiesId BIGSERIAL PRIMARY KEY,
    copyStatus VARCHAR(20) NOT NULL,
    barCode VARCHAR(50) NOT NULL UNIQUE,
    copiesCreateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    copiesUpdateTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    book_id BIGINT,
    FOREIGN KEY (book_id) REFERENCES books_table(bookId)
);

-- 6. Book Issue Table
CREATE TABLE IF NOT EXISTS bookIssueTable(
    id BIGSERIAL PRIMARY KEY,
    bookIssueName VARCHAR(50) NOT NULL,
    book_Issue_Date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    book_Return_Date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    user_id BIGINT,
    book_id BIGINT,

    FOREIGN KEY (user_id) REFERENCES user_Table(userId),
    FOREIGN KEY (book_id) REFERENCES books_table(bookId)
);

-- 7. Transactions Table
CREATE TABLE IF NOT EXISTS transactions(
    id BIGSERIAL PRIMARY KEY,
    transectionAmount BIGINT NOT NULL,
    createTime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    orderId VARCHAR(255) NOT NULL UNIQUE,
    paymentId VARCHAR(255) NOT NULL UNIQUE,
    signature VARCHAR(255) NOT NULL UNIQUE,
    paymentMethod VARCHAR(50) NOT NULL,
    paymentStatus VARCHAR(50) NOT NULL,
    currency VARCHAR(50) NOT NULL,

    user_id BIGINT,
    book_id BIGINT,

    FOREIGN KEY (user_id) REFERENCES user_Table(userId),
    FOREIGN KEY (book_id) REFERENCES books_table(bookId)
);

-- Prevent updating transaction amount
CREATE OR REPLACE FUNCTION prevent_update_transection_amount()
RETURNS trigger
AS
$BODY$
BEGIN
    IF NEW.transectionAmount IS DISTINCT FROM OLD.transectionAmount
    THEN
        RAISE EXCEPTION 'Transaction amount cannot be updated once created';
    END IF;

    RETURN NEW;
END;
$BODY$;

-- problem is remaining to solve --> Expected $$ sign.

CREATE TRIGGER no_update_transection_amount_trigger
BEFORE UPDATE ON transactions
FOR EACH ROW
EXECUTE FUNCTION prevent_update_transection_amount();