CREATE TABLE IF NOT EXISTS watch_entry (
  id VARCHAR(64) NOT NULL PRIMARY KEY,
  title VARCHAR(500) NOT NULL,
  status VARCHAR(32) NOT NULL,
  current_ep INT NOT NULL DEFAULT 0,
  total_ep INT NULL,
  url VARCHAR(2000) NOT NULL DEFAULT '',
  updated_at BIGINT NOT NULL
);

CREATE TABLE IF NOT EXISTS work_hours_cell (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  calendar_year SMALLINT NOT NULL,
  month_num TINYINT NOT NULL,
  day_num TINYINT NOT NULL,
  hours_value VARCHAR(64) NOT NULL,
  UNIQUE (calendar_year, month_num, day_num)
);
