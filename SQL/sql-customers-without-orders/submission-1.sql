-- Write your query below
select c.name
from customers c
where c.id not in (select c.id
from customers c
right join orders o
on c.id = o.customer_id);