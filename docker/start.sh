#!/bin/bash

# 创建日志目录
mkdir -p logs

# 获取当前时间作为日志文件名
current_time=$(date "+%Y%m%d-%H%M%S")
log_file="logs/app_${current_time}.log"

# 后台运行Java应用
nohup java -jar back.jar --spring.config.location=file:./application.yml > ${log_file} 2>&1 &

# 获取进程ID
pid=$!
echo "Application started with PID: ${pid}"
echo "Log file: ${log_file}" 