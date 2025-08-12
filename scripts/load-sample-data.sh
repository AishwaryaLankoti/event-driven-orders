#!/usr/bin/env bash
set -e
psql -h localhost -U orders -d orders -f scripts/init-db.sql
