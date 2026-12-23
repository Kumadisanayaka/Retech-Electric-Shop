create database retech_electronic_shop_management_system_db;

use retech_electronic_shop_management_system_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    last_login_at DATETIME NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);



CREATE TABLE job_roles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_code VARCHAR(20) NOT NULL UNIQUE,
    job_role_id INT NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    salary DECIMAL(10,2),
    hire_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_employees_job_roles
        FOREIGN KEY (job_role_id)
        REFERENCES job_roles(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE technician_categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE technician_category_details (
    employee_id INT NOT NULL,
    category_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (employee_id, category_id),
    CONSTRAINT fk_technician_details_employee
        FOREIGN KEY (employee_id)
        REFERENCES employees(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_technician_details_category
        FOREIGN KEY (category_id)
        REFERENCES technician_categories(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE customers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_code VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(150),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE devices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    device_code VARCHAR(20) NOT NULL UNIQUE,
    device_name VARCHAR(100) NOT NULL,
    brand VARCHAR(100),
    model VARCHAR(100),
    serial_number VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_devices_customers
        FOREIGN KEY (customer_id)
        REFERENCES customers(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE repair_estimates (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estimate_code VARCHAR(20) NOT NULL UNIQUE,
    device_id INT NOT NULL,
    employee_id INT NOT NULL,
    estimated_amount DECIMAL(10,2) NOT NULL,
    estimated_days INT,
    expected_completion_date DATE,
    status VARCHAR(20) DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_repair_estimates_devices
        FOREIGN KEY (device_id)
        REFERENCES devices(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_repair_estimates_employees
        FOREIGN KEY (employee_id)
        REFERENCES employees(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE spare_part_categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE spare_parts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    category_id INT NOT NULL,
    part_code VARCHAR(30) NOT NULL UNIQUE,
    part_name VARCHAR(150) NOT NULL,
    description TEXT,
    brand VARCHAR(100),
    purchase_price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    selling_price DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    stock_quantity INT NOT NULL DEFAULT 0,
    reorder_level INT NOT NULL DEFAULT 5,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_spare_parts_categories
        FOREIGN KEY (category_id)
        REFERENCES spare_part_categories(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE repair_estimate_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estimate_id INT NOT NULL,
    spare_part_id INT,
    description VARCHAR(255) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_estimate_items_estimates
        FOREIGN KEY (estimate_id)
        REFERENCES repair_estimates(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_estimate_items_spare_parts
        FOREIGN KEY (spare_part_id)
        REFERENCES spare_parts(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE suppliers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_code VARCHAR(20) NOT NULL UNIQUE,
    supplier_name VARCHAR(150) NOT NULL,
    contact_person VARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(150),
    address VARCHAR(255),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE supplier_spare_parts (
    supplier_id INT NOT NULL,
    spare_part_id INT NOT NULL,
    purchase_price DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (supplier_id, spare_part_id),
    CONSTRAINT fk_supplier_spare_parts_supplier
        FOREIGN KEY (supplier_id)
        REFERENCES suppliers(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_supplier_spare_parts_part
        FOREIGN KEY (spare_part_id)
        REFERENCES spare_parts(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE purchases (
    id INT AUTO_INCREMENT PRIMARY KEY,
    purchase_code VARCHAR(20) NOT NULL UNIQUE,
    supplier_id INT NOT NULL,
    employee_id INT NOT NULL,
    purchase_date DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    status VARCHAR(20) DEFAULT 'RECEIVED',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_purchases_suppliers
        FOREIGN KEY (supplier_id)
        REFERENCES suppliers(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_purchases_employees
        FOREIGN KEY (employee_id)
        REFERENCES employees(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE purchase_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    purchase_id INT NOT NULL,
    spare_part_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_purchase_items_purchases
        FOREIGN KEY (purchase_id)
        REFERENCES purchases(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_purchase_items_spare_parts
        FOREIGN KEY (spare_part_id)
        REFERENCES spare_parts(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE repair_jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    job_code VARCHAR(20) NOT NULL UNIQUE,
    estimate_id INT NOT NULL UNIQUE,
    employee_id INT NOT NULL,
    start_date DATE NOT NULL,
    expected_completion_date DATE,
    actual_completion_date DATE,
    status VARCHAR(30) DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_repair_jobs_estimates
        FOREIGN KEY (estimate_id)
        REFERENCES repair_estimates(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_repair_jobs_employees
        FOREIGN KEY (employee_id)
        REFERENCES employees(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE repair_job_parts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    repair_job_id INT NOT NULL,
    spare_part_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_repair_job_parts_jobs
        FOREIGN KEY (repair_job_id)
        REFERENCES repair_jobs(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_repair_job_parts_spare_parts
        FOREIGN KEY (spare_part_id)
        REFERENCES spare_parts(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE repair_returns (
    id INT AUTO_INCREMENT PRIMARY KEY,
    repair_job_id INT NOT NULL UNIQUE,
    return_date DATETIME NOT NULL,
    received_by VARCHAR(100),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_repair_returns_jobs
        FOREIGN KEY (repair_job_id)
        REFERENCES repair_jobs(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE invoices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_code VARCHAR(20) NOT NULL UNIQUE,
    customer_id INT NOT NULL,
    repair_job_id INT UNIQUE,
    invoice_date DATE NOT NULL,
    invoice_type VARCHAR(20) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    status VARCHAR(20) DEFAULT 'UNPAID',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_invoices_customers
        FOREIGN KEY (customer_id)
        REFERENCES customers(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_invoices_repair_jobs
        FOREIGN KEY (repair_job_id)
        REFERENCES repair_jobs(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE invoice_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id INT NOT NULL,
    spare_part_id INT,
    description VARCHAR(255) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_invoice_items_invoices
        FOREIGN KEY (invoice_id)
        REFERENCES invoices(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_invoice_items_spare_parts
        FOREIGN KEY (spare_part_id)
        REFERENCES spare_parts(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE TABLE payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    payment_code VARCHAR(20) NOT NULL UNIQUE,
    invoice_id INT NOT NULL UNIQUE,
    payment_date DATETIME NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    reference_number VARCHAR(100),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payments_invoices
        FOREIGN KEY (invoice_id)
        REFERENCES invoices(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

INSERT INTO users (username, password, status)
VALUES
('admin', 'admin123', 'ACTIVE'),
('manager', 'manager123', 'ACTIVE'),
('cashier', 'cashier123', 'ACTIVE'),
('technician1', 'tech123', 'ACTIVE'),
('technician2', 'tech456', 'INACTIVE');

INSERT INTO job_roles (role_name)
VALUES
('Manager'),
('Technician'),
('Cashier'),
('Sales Assistant'),
('Store Keeper');

INSERT INTO employees (
    employee_code,
    job_role_id,
    first_name,
    last_name,
    phone,
    address,
    salary,
    hire_date,
    status
)
VALUES
('EMP001', 1, 'Nimal', 'Perera', '0771234567', 'Colombo', 75000.00, '2025-01-10', 'ACTIVE'),
('EMP002', 2, 'Kamal', 'Silva', '0772345678', 'Gampaha', 55000.00, '2025-02-15', 'ACTIVE'),
('EMP003', 2, 'Sunil', 'Fernando', '0773456789', 'Negombo', 50000.00, '2025-03-01', 'ACTIVE'),
('EMP004', 3, 'Amal', 'Jayasinghe', '0774567890', 'Wattala', 45000.00, '2025-04-05', 'ACTIVE'),
('EMP005', 4, 'Saman', 'Peris', '0775678901', 'Colombo', 40000.00, '2025-05-12', 'ACTIVE'),
('EMP006', 5, 'Ruwan', 'Silva', '0776789012', 'Ja-Ela', 42000.00, '2025-06-20', 'ACTIVE');

INSERT INTO technician_categories (category_name)
VALUES
('Refrigerator Repair'),
('Washing Machine Repair'),
('Television Repair'),
('Air Conditioner Repair'),
('Microwave Oven Repair'),
('General Electrical Repair');

INSERT INTO technician_category_details (
    employee_id,
    category_id
)
VALUES
(2, 1),
(2, 2),
(2, 4),
(3, 3),
(3, 6),
(3, 5);

INSERT INTO customers (
    customer_code,
    first_name,
    last_name,
    phone,
    email,
    address
)
VALUES
('CUS001', 'Kasun', 'Perera', '0711234567', 'kasun@gmail.com', 'Colombo'),
('CUS002', 'Nuwan', 'Silva', '0722345678', 'nuwan@gmail.com', 'Negombo'),
('CUS003', 'Tharindu', 'Fernando', '0753456789', 'tharindu@gmail.com', 'Gampaha'),
('CUS004', 'Chamari', 'Jayasinghe', '0764567890', 'chamari@gmail.com', 'Wattala'),
('CUS005', 'Dilshan', 'Peris', '0775678901', 'dilshan@gmail.com', 'Ja-Ela');

INSERT INTO devices (
    customer_id,
    device_code,
    device_name,
    brand,
    model,
    serial_number
)
VALUES
(1, 'DEV001', 'Refrigerator', 'Samsung', 'RT38', 'SAM123456'),
(1, 'DEV002', 'Television', 'LG', '43LM5500', 'LG123456'),
(2, 'DEV003', 'Washing Machine', 'Samsung', 'WA70', 'SAM789012'),
(3, 'DEV004', 'Air Conditioner', 'Panasonic', 'CS-XU12', 'PAN123456'),
(4, 'DEV005', 'Microwave Oven', 'Sharp', 'R-20', 'SHA456789'),
(5, 'DEV006', 'Refrigerator', 'LG', 'GN-B202', 'LG789012');

INSERT INTO spare_part_categories (category_name)
VALUES
('Refrigerator Parts'),
('Washing Machine Parts'),
('Television Parts'),
('Air Conditioner Parts'),
('Microwave Oven Parts'),
('Electrical Accessories');

INSERT INTO spare_parts (
    category_id,
    part_code,
    part_name,
    description,
    brand,
    purchase_price,
    selling_price,
    stock_quantity,
    reorder_level,
    status
)
VALUES
(1, 'SP001', 'Refrigerator Compressor', 'Refrigerator cooling compressor', 'Samsung', 12000.00, 15000.00, 10, 2, 'ACTIVE'),
(1, 'SP002', 'Refrigerator Thermostat', 'Temperature control unit', 'Universal', 1500.00, 2200.00, 15, 3, 'ACTIVE'),
(2, 'SP003', 'Drain Pump', 'Washing machine water drain pump', 'LG', 2500.00, 3500.00, 8, 2, 'ACTIVE'),
(2, 'SP004', 'Inlet Valve', 'Water inlet control valve', 'Universal', 1800.00, 2500.00, 12, 3, 'ACTIVE'),
(3, 'SP005', 'TV Power Supply Board', 'Television power supply board', 'Samsung', 4500.00, 6000.00, 5, 2, 'ACTIVE'),
(3, 'SP006', 'LED Backlight Strip', 'LED television backlight strip', 'LG', 2000.00, 3000.00, 20, 5, 'ACTIVE'),
(4, 'SP007', 'AC Capacitor', 'Air conditioner starting capacitor', 'Universal', 1200.00, 1800.00, 15, 3, 'ACTIVE'),
(5, 'SP008', 'Microwave Magnetron', 'Microwave oven magnetron', 'Sharp', 5000.00, 6500.00, 4, 2, 'ACTIVE'),
(6, 'SP009', 'Electrical Plug', 'Three pin electrical plug', 'Orange', 150.00, 250.00, 50, 10, 'ACTIVE'),
(6, 'SP010', 'Electrical Cable', 'Electrical connection cable', 'Kelani', 100.00, 180.00, 100, 20, 'ACTIVE');

INSERT INTO suppliers (
    supplier_code,
    supplier_name,
    contact_person,
    phone,
    email,
    address,
    status
)
VALUES
('SUP001', 'Lanka Electrical Suppliers', 'Ruwan Perera', '0112345678', 'lanka@gmail.com', 'Colombo', 'ACTIVE'),
('SUP002', 'Tech Parts Distributors', 'Nimal Silva', '0113456789', 'techparts@gmail.com', 'Gampaha', 'ACTIVE'),
('SUP003', 'Electro World', 'Kamal Fernando', '0314567890', 'electroworld@gmail.com', 'Negombo', 'ACTIVE'),
('SUP004', 'Power Tech Solutions', 'Saman Jayasinghe', '0115678901', 'powertech@gmail.com', 'Wattala', 'ACTIVE');

INSERT INTO supplier_spare_parts (
    supplier_id,
    spare_part_id,
    purchase_price
)
VALUES
(1, 1, 12000.00),
(1, 2, 1500.00),
(1, 9, 150.00),
(1, 10, 100.00),
(2, 3, 2500.00),
(2, 4, 1800.00),
(2, 6, 2000.00),
(3, 5, 4500.00),
(3, 7, 1200.00),
(4, 8, 5000.00),
(4, 1, 12500.00);

INSERT INTO purchases (
    purchase_code,
    supplier_id,
    employee_id,
    purchase_date,
    total_amount,
    status,
    notes
)
VALUES
('PUR001', 1, 6, '2026-01-05', 39750.00, 'RECEIVED', 'Monthly spare parts purchase'),
('PUR002', 2, 6, '2026-01-12', 45200.00, 'RECEIVED', 'Washing machine parts purchase'),
('PUR003', 3, 6, '2026-01-20', 28500.00, 'RECEIVED', 'Electrical and AC parts purchase'),
('PUR004', 4, 6, '2026-02-01', 25000.00, 'RECEIVED', 'Refrigerator and microwave parts purchase');

INSERT INTO purchase_items (
    purchase_id,
    spare_part_id,
    quantity,
    unit_price,
    subtotal
)
VALUES
(1, 1, 3, 12000.00, 36000.00),
(1, 2, 1, 1500.00, 1500.00),
(1, 9, 15, 150.00, 2250.00),
(2, 3, 10, 2500.00, 25000.00),
(2, 4, 6, 1800.00, 10800.00),
(2, 6, 4, 2000.00, 8000.00),
(3, 5, 5, 4500.00, 22500.00),
(3, 7, 5, 1200.00, 6000.00),
(4, 8, 5, 5000.00, 25000.00);

INSERT INTO repair_estimates (
    estimate_code,
    device_id,
    employee_id,
    estimated_amount,
    estimated_days,
    expected_completion_date,
    status,
    notes
)
VALUES
('EST001', 1, 2, 18500.00, 3, '2026-12-13', 'ACCEPTED', 'Refrigerator cooling issue'),
('EST002', 3, 2, 6000.00, 2, '2026-12-12', 'ACCEPTED', 'Washing machine water drainage issue'),
('EST003', 4, 3, 8000.00, 3, '2026-12-14', 'ACCEPTED', 'Air conditioner not cooling'),
('EST004', 5, 3, 7000.00, 2, '2026-12-13', 'REJECTED', 'Microwave heating issue');


INSERT INTO repair_estimate_items (
    estimate_id,
    spare_part_id,
    description,
    quantity,
    unit_price,
    subtotal
)
VALUES
(1, NULL, 'Labour Charge', 1, 3500.00, 3500.00),
(2, 3, 'Drain Pump', 1, 3500.00, 3500.00),
(2, NULL, 'Labour Charge', 1, 2500.00, 2500.00),
(3, 7, 'AC Capacitor', 1, 1800.00, 1800.00),
(3, NULL, 'Labour Charge', 1, 6200.00, 6200.00),
(4, 8, 'Microwave Magnetron', 1, 6500.00, 6500.00),
(4, NULL, 'Labour Charge', 1, 500.00, 500.00);

INSERT INTO repair_jobs (
    job_code,
    estimate_id,
    employee_id,
    start_date,
    expected_completion_date,
    actual_completion_date,
    status,
    notes
)
VALUES
('JOB001', 1, 2, '2026-12-10', '2026-12-13', NULL, 'IN_PROGRESS', 'Refrigerator repair started'),
('JOB002', 2, 2, '2026-12-10', '2026-12-12', NULL, 'IN_PROGRESS', 'Washing machine repair started'),
('JOB003', 3, 3, '2026-12-10', '2026-12-14', NULL, 'PENDING', 'Air conditioner repair scheduled');

INSERT INTO repair_job_parts (
    repair_job_id,
    spare_part_id,
    quantity,
    unit_price,
    subtotal
)
VALUES
(1, 1, 1, 15000.00, 15000.00),
(2, 3, 1, 3500.00, 3500.00),
(3, 7, 1, 1800.00, 1800.00);

INSERT INTO repair_returns (
    repair_job_id,
    return_date,
    received_by,
    notes
)
VALUES
(1, '2026-12-10 16:30:00', 'Kasun Perera', 'Refrigerator repaired and handed over');

INSERT INTO invoices (
    invoice_code,
    customer_id,
    repair_job_id,
    invoice_date,
    invoice_type,
    total_amount,
    status,
    notes
)
VALUES
('INV001', 1, 1, '2026-12-10', 'REPAIR', 18500.00, 'UNPAID', 'Refrigerator repair invoice'),
('INV002', 2, NULL, '2026-12-10', 'SALE', 1400.00, 'UNPAID', 'Direct spare parts sale');

INSERT INTO invoice_items (
    invoice_id,
    spare_part_id,
    description,
    quantity,
    unit_price,
    subtotal
)
VALUES
(1, 1, 'Refrigerator Compressor', 1, 15000.00, 15000.00),
(1, NULL, 'Labour Charge', 1, 3500.00, 3500.00),
(2, 9, 'Electrical Plug', 2, 250.00, 500.00),
(2, 10, 'Electrical Cable', 5, 180.00, 900.00);

INSERT INTO payments (
    payment_code,
    invoice_id,
    payment_date,
    amount,
    payment_method,
    reference_number,
    notes
)
VALUES
('PAY001', 1, '2026-12-10 16:35:00', 18500.00, 'CASH', NULL, 'Full payment for repair invoice'),
('PAY002', 2, '2026-12-10 17:00:00', 1400.00, 'CASH', NULL, 'Full payment for direct sale');

SELECT
    i.invoice_code,
    i.invoice_type,
    i.total_amount,
    i.status,
    p.payment_code,
    p.amount AS paid_amount,
    p.payment_method
FROM invoices i
LEFT JOIN payments p
ON i.id = p.invoice_id;

SELECT
    re.estimate_code,
    re.status AS estimate_status,
    rj.job_code,
    rj.status AS job_status
FROM repair_estimates re
LEFT JOIN repair_jobs rj
ON re.id = rj.estimate_id;

SELECT
    i.invoice_code,
    i.invoice_type,
    i.total_amount,
    i.status,
    p.payment_code,
    p.amount AS paid_amount,
    p.payment_method
FROM invoices i
LEFT JOIN payments p
ON i.id = p.invoice_id;

SELECT
    re.estimate_code,
    re.status AS estimate_status,
    rj.job_code,
    rj.status AS job_status
FROM repair_estimates re
LEFT JOIN repair_jobs rj
ON re.id = rj.estimate_id;


ALTER TABLE customers
ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE';


desc repair_estimates;

desc users;


