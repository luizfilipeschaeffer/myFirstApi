#!/bin/bash

echo "Iniciando My First API..."
echo
echo "1. Iniciando PostgreSQL com Docker..."
docker-compose up -d postgres
echo
echo "2. Aguardando PostgreSQL inicializar..."
sleep 10
echo
echo "3. Executando aplicação Spring Boot..."
mvn spring-boot:run
