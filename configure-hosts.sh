#!/bin/sh

clab_name="test-ripv2"

# Remove the default routes to ensure that routers and hosts are isolated
printf "Removing default routes from routers and hosts..."
sudo docker exec -d clab-$clab_name-vyos01 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos02 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos03 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos04 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos05 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos06 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-vyos07 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-host01 ip route del default via 172.20.20.1
sudo docker exec -d clab-$clab_name-host02 ip route del default via 172.20.20.1
printf " done!\n"

# Configure the addressing of host01
printf "Configuring host01 addressing..."
sudo docker exec -d clab-$clab_name-host01 ip link set eth1 up
sudo docker exec -d clab-$clab_name-host01 ip addr add 192.168.1.2/24 dev eth1
sudo docker exec -d clab-$clab_name-host01 ip route add default via 192.168.1.1
printf " done!\n"

# Configure the addressing of host02
printf "Configuring host02 addressing..."
sudo docker exec -d clab-$clab_name-host02 ip link set eth1 up
sudo docker exec -d clab-$clab_name-host02 ip addr add 192.168.2.2/24 dev eth1
sudo docker exec -d clab-$clab_name-host02 ip route add default via 192.168.2.1
printf " done!\n"
