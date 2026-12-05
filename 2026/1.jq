[inputs]
| group_by(.)
| sort_by(length)
| .[-3:], .[:3]
| reduce (.[].[0] | tonumber) as $num (1; . * $num)
