FROM nginx:alpine
COPY style.css /usr/share/nginx/html/css/style.css
EXPOSE 80
HEALTHCHECK --interval=5s --timeout=3s CMD wget -q --spider http://127.0.0.1/css/style.css || exit 1
