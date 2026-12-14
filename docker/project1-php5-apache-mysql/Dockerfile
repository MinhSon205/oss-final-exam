FROM php:5.6-apache
# Extension mysqli để PHP kết nối MySQL
RUN docker-php-ext-install mysqli
COPY src/ /var/www/html/
EXPOSE 80
