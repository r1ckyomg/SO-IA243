FROM nginx:alpine
COPY img/ /usr/share/nginx/html/img/
EXPOSE 80
HEALTHCHECK --interval=5s --timeout=3s CMD wget -q --spider http://127.0.0.1/img/avatar.svg || exit 1
