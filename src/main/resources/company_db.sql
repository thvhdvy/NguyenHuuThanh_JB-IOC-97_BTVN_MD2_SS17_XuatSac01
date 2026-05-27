CREATE TABLE employees (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    department VARCHAR(255) NOT NULL,
    salary DECIMAL(10,2) NOT NULL CHECK(salary > 0)
);

CREATE TABLE projects (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    budget DECIMAL(10,2) NOT NULL CHECK(budget > 0)
);

CREATE TABLE assignments (
    employee_id INT REFERENCES employees(id),
    project_id INT REFERENCES projects(id),
    role VARCHAR(255) NOT NULL,
    
    PRIMARY KEY(employee_id, project_id)
);

ALTER TABLE projects
ALTER COLUMN budget TYPE DECIMAL(15,2);

ALTER TABLE employees
ALTER COLUMN salary TYPE DECIMAL(15,2);