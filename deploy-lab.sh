#!/bin/bash

clab deploy --topo  test-ripv2.yml

./configure-hosts.sh
