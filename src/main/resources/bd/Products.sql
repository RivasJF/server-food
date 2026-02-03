CREATE TABLE products (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price NUMERIC(8,2) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATE NOT NULL,
    CONSTRAINT uk_products_name UNIQUE (name)
);

CREATE TABLE sale_sessions (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    date DATE NOT NULL,
    opened_at TIMESTAMP NOT NULL,
    closed_at TIMESTAMP,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_sale_sessions_date UNIQUE (date)
);

CREATE TABLE sale_session_products (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sale_session_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    CONSTRAINT fk_ssp_sale_session
        FOREIGN KEY (sale_session_id)
        REFERENCES sale_sessions (id),
    CONSTRAINT fk_ssp_product
        FOREIGN KEY (product_id)
        REFERENCES products (id)
);

CREATE TABLE sales (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    discount NUMERIC(8,2) NOT NULL,
    total NUMERIC(8,2) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    sale_session_id BIGINT NOT NULL,
    CONSTRAINT fk_sales_sale_session
        FOREIGN KEY (sale_session_id)
        REFERENCES sale_sessions (id)
);

CREATE TABLE sale_details(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    product_price NUMERIC(8,2) NOT NULL,
    quantity INTEGER NOT NULL,
    subtotal NUMERIC(8,2) NOT NULL,
    sale_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    CONSTRAINT fk_sd_sale
        FOREIGN KEY (sale_id)
        REFERENCES sales (id),
    CONSTRAINT fk_sd_product
        FOREIGN KEY (product_id)
        REFERENCES products (id)
);

CREATE TABLE debtors(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL,
    CONSTRAINT uk_debtors_name UNIQUE (name)
);

CREATE TABLE debts(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    amount NUMERIC(8,2) NOT NULL,
    date DATE NOT NULL,
    status VARCHAR(10) NOT NULL,
    debtor_id BIGINT NOT NULL,
    sale_id BIGINT NOT NULL,
    CONSTRAINT fk_debts_debtor
        FOREIGN KEY (debtor_id)
        REFERENCES debtors (id),
    CONSTRAINT fk_debts_sale
        FOREIGN KEY (sale_id)
        REFERENCES sales (id),
    CONSTRAINT uk_debts_sales_id UNIQUE (sale_id)
);





