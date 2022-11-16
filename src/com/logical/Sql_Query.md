--Second highest salary
SELECT MAX(SALARY) FROM employees 
WHERE SALARY < (SELECT MAX(SALARY) FROM employees);

--Inner join.

SELECT Orders.OrderID, Customers.CustomerName
FROM Orders
INNER JOIN Customers ON Orders.CustomerID = Customers.CustomerID;

--Nth salary from table.
select min(salary) from   
(select distinct salary from emp order by salary desc)   
where rownum < 3;  

2nd highest <3,  3rd highest <4

-->Join

SQL SELECT ID, NAME, AMOUNT,DATE  
FROM CUSTOMER  
LEFT JOIN ORDER  
ON CUSTOMER.ID = ORDER.CUSTOMER_ID;  
--Inner join

SELECT
    product_name,
    category_name,
    list_price
FROM
    production.products p
INNER JOIN production.categories c 
    ON c.category_id = p.category_id