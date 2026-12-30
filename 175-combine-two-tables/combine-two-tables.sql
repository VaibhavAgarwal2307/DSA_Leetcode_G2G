# Write your MySQL query statement below

select p.firstName, p.lastName, a.city, a.state
from Address a
right Join Person p
On p.personId=a.personId;
