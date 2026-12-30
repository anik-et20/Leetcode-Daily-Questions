# Write your MySQL query statement below
select tweet_id
from Tweets
group by content
having char_length(content)>15;