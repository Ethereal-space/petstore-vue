-- 创建购物车表
CREATE TABLE cart (
    username VARCHAR(80) NOT NULL COMMENT '用户名',
    itemid VARCHAR(10) NOT NULL COMMENT '商品ID',
    quantity INT NOT NULL DEFAULT 1 COMMENT '商品数量',
    PRIMARY KEY (username, itemid),
    CONSTRAINT fk_cart_username FOREIGN KEY (username) REFERENCES account (userid),
    CONSTRAINT fk_cart_itemid FOREIGN KEY (itemid) REFERENCES item (itemid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- 创建索引
CREATE INDEX idx_cart_username ON cart(username);
CREATE INDEX idx_cart_itemid ON cart(itemid); 