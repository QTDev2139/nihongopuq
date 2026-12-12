#!/bin/bash
set -e

create_database() {
    local db_name="$1"
    local db_user="$2"
    local db_password="$3"

    psql -v ON_ERROR_STOP=1 \
        --username "$POSTGRES_USER" \
        --dbname postgres \
        -v db_name="$db_name" \
        -v db_user="$db_user" \
        -v db_password="$db_password" <<'EOSQL'

CREATE ROLE :"db_user"
WITH LOGIN PASSWORD :'db_password';

CREATE DATABASE :"db_name"
OWNER :"db_user";

REVOKE ALL ON DATABASE :"db_name"
FROM PUBLIC;

GRANT CONNECT ON DATABASE :"db_name"
TO :"db_user";

EOSQL
}

create_database \
    identity_db \
    "$IDENTITY_DB_USER" \
    "$IDENTITY_DB_PASSWORD"

create_database \
    learning_db \
    "$LEARNING_DB_USER" \
    "$LEARNING_DB_PASSWORD"

create_database \
    exam_db \
    "$EXAM_DB_USER" \
    "$EXAM_DB_PASSWORD"

create_database \
    analytics_db \
    "$ANALYTICS_DB_USER" \
    "$ANALYTICS_DB_PASSWORD"