#!/usr/bin/env bash
# 实时查看后端日志（部署到服务器后与 jar 同目录，或直接用绝对路径）
set -euo pipefail
LOG_FILE="${1:-/home/code/backend/logs/for-me.log}"
if [[ ! -f "$LOG_FILE" ]]; then
  echo "日志文件不存在: $LOG_FILE" >&2
  echo "请先启动服务: systemctl start forme-backend" >&2
  exit 1
fi
exec tail -f "$LOG_FILE"
