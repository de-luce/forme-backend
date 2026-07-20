-- 为已有 watch_entry 表增加 sort_order（可重复执行前请先检查列是否存在）
USE forme;

ALTER TABLE watch_entry
  ADD COLUMN sort_order INT NOT NULL DEFAULT 0 COMMENT '同 status 内手动排序，升序';

-- 按 updated_at 降序回填各组顺序（追番中 / 已看完各自从 0 起）
SET @watching_rank := -1;
UPDATE watch_entry
SET sort_order = (@watching_rank := @watching_rank + 1)
WHERE status = 'watching'
ORDER BY updated_at DESC;

SET @done_rank := -1;
UPDATE watch_entry
SET sort_order = (@done_rank := @done_rank + 1)
WHERE status = 'done'
ORDER BY updated_at DESC;
