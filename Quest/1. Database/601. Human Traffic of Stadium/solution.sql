WITH eligible AS (
    SELECT id, visit_date, people
    FROM Stadium
    WHERE people >= 100
),
numbered AS (
    SELECT
        id,
        visit_date,
        people,
        id - ROW_NUMBER() OVER (ORDER BY id) AS grp
    FROM eligible
),
qualified AS (
    SELECT grp
    FROM numbered
    GROUP BY grp
    HAVING COUNT(*) >= 3
)
SELECT
    n.id,
    n.visit_date,
    n.people
FROM numbered n
JOIN qualified q
    ON n.grp = q.grp
ORDER BY n.visit_date;