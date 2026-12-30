# Write your MySQL query statement below

select p.firstName, p.lastName, a.city, a.state
from Person p
left Join Address a
On p.personId=a.personId;
