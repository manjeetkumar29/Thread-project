#!/bin/bash

# Load environment variables from .env file and run Spring Boot
set -a
source .env
set +a

# Run Spring Boot
./mvnw spring-boot:run
