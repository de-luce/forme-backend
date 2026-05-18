-- ForMe 数据库建表（MySQL 8+）
-- 使用：mysql -u root -p < forme.sql   或在客户端中执行

CREATE DATABASE IF NOT EXISTS forme
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE forme;

-- 追番列表（原 forme-watch.json）
CREATE TABLE IF NOT EXISTS watch_entry (
  id VARCHAR(64) NOT NULL COMMENT '前端生成的 UUID',
  title VARCHAR(500) NOT NULL,
  status VARCHAR(32) NOT NULL COMMENT 'watching / done',
  current_ep INT NOT NULL DEFAULT 0,
  updated_at BIGINT NOT NULL COMMENT '毫秒时间戳',
  PRIMARY KEY (id),
  KEY idx_watch_updated (updated_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 若库中 watch_entry 仍有 total_ep 或 url 列，可执行：
-- ALTER TABLE watch_entry DROP COLUMN total_ep;
-- ALTER TABLE watch_entry DROP COLUMN url;

-- 工时单元格（原 forme-work.json 按年展开的 dayKey -> 工时字符串）
CREATE TABLE IF NOT EXISTS work_hours_cell (
  id BIGINT NOT NULL AUTO_INCREMENT,
  calendar_year SMALLINT NOT NULL COMMENT '公历年，如 2025',
  month_num TINYINT NOT NULL COMMENT '1-12',
  day_num TINYINT NOT NULL COMMENT '1-31',
  hours_value VARCHAR(64) NOT NULL COMMENT '与前端一致的工时字符串，如 8.30',
  PRIMARY KEY (id),
  UNIQUE KEY uk_work_day (calendar_year, month_num, day_num),
  KEY idx_work_year (calendar_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
