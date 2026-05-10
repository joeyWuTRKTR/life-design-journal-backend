#!/bin/bash

# Load environment variables from .env file
if [ -f .env ]; then
    export $(cat .env | grep -v '^#' | xargs)
    echo "✓ Environment variables loaded from .env"
else
    echo "✗ .env file not found. Copy from .env.example first:"
    echo "  cp .env.example .env"
    exit 1
fi