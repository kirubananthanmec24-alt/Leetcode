select 
round(100*sum(min(order_date)=min(customer_pref_delivery_date))OVER()/count(*)OVER(),2) as immediate_percentage
from Delivery
group by customer_id LIMIT 1