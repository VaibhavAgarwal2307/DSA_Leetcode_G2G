# Write your MySQL query statement below

With FirstLogins as 
(select player_id, min(event_date) as first_date 
from Activity
group by player_id)

select round(count(a.player_id)/count(distinct f.player_id),2) as fraction 
from FirstLogins f
left join Activity a on
a.player_id=f.player_id
and a.event_date = date_add(f.first_date, interval 1 day);