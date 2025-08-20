#!/bin/bash
echo "Starting Standalone Zeebe Broker..."

exec java \
  -cp "zeebe.jar:classes" \
  io.camunda.zeebe.broker.StandaloneBroker
