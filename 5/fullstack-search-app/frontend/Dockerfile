# Lightweight web server - no build needed
FROM nginx:alpine
WORKDIR /usr/share/nginx/html
COPY public/ .
COPY src/ ./app/
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 3000
CMD ["nginx", "-g", "daemon off;"]
