FROM crpi-6fuyt7rc8btnw6m9.cn-shenzhen.personal.cr.aliyuncs.com/trisc/java25-jre
COPY target/applet-poc.jar /app.jar
ENV TZ=Asia/Shanghai

RUN mkdir -p /app/applet_poc_logs && \
    chmod -R 777 /app/applet_poc_logs

CMD sh -c "tail -f /dev/null & pid=\$!; echo \"Process PID: \$pid\"; sleep 10; kill \$pid; echo \"Process killed\""