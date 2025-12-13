CREATE TABLE report_price_history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_code VARCHAR(50) NOT NULL,
    old_market_price DECIMAL(18,2),
    new_market_price DECIMAL(18,2),
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

DELIMITER $$

CREATE PROCEDURE update_market_price_with_history(
    IN p_code VARCHAR(50),
    IN p_new_price DECIMAL(18,2)
)
BEGIN
    DECLARE v_old_price DECIMAL(18,2);

    -- Get the old price
    SELECT market_price INTO v_old_price
    FROM report
    WHERE code = p_code;

    -- Insert previous price into history table
    INSERT INTO report_price_history (company_code, old_market_price, new_market_price)
    VALUES (p_code, v_old_price, p_new_price);

    -- Update report with new price
    UPDATE report
    SET market_price = p_new_price
    WHERE code = p_code;
END$$

DELIMITER ;
