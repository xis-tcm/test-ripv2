interfaces {
    ethernet eth0 {
        address "172.20.20.14/24"
        address "3fff:172:20:20::8/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.4.5.1/30"
    }
    ethernet eth2 {
        address "10.1.4.2/30"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwNC50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1jyTezrSMcrMAOxkNQ4bnkcP28HMQjOlGgsvnQ+KtR6jp1+BxGtVLQ1ygUzl3Wabg+jwNANP5guMkPihgPqfdAyi96SOqWECFzImxwLswcyFnQ2bRC6jPjfJq1Pz8BTLp9e6g5afLK5wSHP8dVBoKy+hO//8D1rh5m8MWB/tbze9aqS+iXHzA5IGgLAWprTn9gO40tW2sUxfsV3gTM5wjkMl+IdOd5ZTRgYYkrvmbXX5dPffG+GNQ8TyUlwNPQ8QPA3ttFBbnNjxkteNaNGCz3YlUOYfHsYZa2CHa8HEhV/c8DB77DlkIsTwNj/26u09PNRNV0CA3Xq/lKobo3RJ0wIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwNIIWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwNIIUdnlvczA0LnRlc3QtcmlwdjIuaW+HBKwUFA4wDQYJKoZIhvcNAQELBQADggEBAFee721hZvgd+c6ThGIojqohomH5kOMC0h36MjiJiuKntOtvYwDwYtn6u7RItmVIhWaqrSL1Em9xL8Yi5qwwLk70U2TDLWG3Tf6Ko5hE6I8Ck7lMnBFLwgP1ubtICIoAZkZPo/BeFjosN9wmQjA5tqpYmJmKJQz5+IwObzkSHXJuCpzjdI05XmSTP9I9Jeu9EaXyGTdFbTXz2/wL0+PqM26FsLHyeML5UkS0EPQS/jrmgmWZvjrJqaERWje3arGxX7ihDTay+O/0rB3j2+IAw+I+EgB/wPTDKPk8BIlM9LJuwF+0ASTalDWM8m1Optb9RQMRTqS7MtGDKmoLgaiMXYM="
        private {
            key "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDWPJN7OtIxyswA7GQ1DhueRw/bwcxCM6UaCy+dD4q1HqOnX4HEa1UtDXKBTOXdZpuD6PA0A0/mC4yQ+KGA+p90DKL3pI6pYQIXMibHAuzBzIWdDZtELqM+N8mrU/PwFMun17qDlp8srnBIc/x1UGgrL6E7//wPWuHmbwxYH+1vN71qpL6JcfMDkgaAsBamtOf2A7jS1baxTF+xXeBMznCOQyX4h053llNGBhiSu+Ztdfl0998b4Y1DxPJSXA09DxA8De20UFuc2PGS141o0YLPdiVQ5h8exhlrYIdrwcSFX9zwMHvsOWQixPA2P/bq7T081E1XQIDder+UqhujdEnTAgMBAAECggEAAJoZiteGwRjGokBQ7gypYljlDcxOB+ff0HTGu52HIqyS77cHIHUov2Tx2ZADm52BMO4fDYQTJvfke1xeVqjdnYtuZu9xkyyL4/UUi6t2So2uav/WW/1mIOFW9m/YqlWZMgkbSFcVkyAi68XEOosDb+p76n4+ETWMl4OW7269P1W/TLmab6w4xy4VJEIKk99zQrbsG0qSFlk2kNQaUNzgXBJsgNRT7mP3wtWvAKF86Z/hrCL/I48ERIF9Tzvblq7SDDPrKUIftbx5bPFCMHvq0f6Qh84Ryf5FRZaKfBrb99iUg16iRZXzaLFHU7h825LmgnPWbs4ORxM2QP0X0R7JyQKBgQDxYJMM3IyPW6jvH0/pBxPGe4qKZzTiRFh6EwKowFvvjBzoCC0vTLQkStKDm/QQMrSYGKktX7sp7mVxUIsEE+JfbX2wxXa+csRXPozBxRYWa7LXySnQnqNVZydEu+HR80NZu17u/qQsGwP+2KWiRepEv6xw8TgnCgXI4avAnxfi5wKBgQDjNxaiMqJt0mglzVw8cIWJtv3mB8g5CAqoMTAeLNmqyXN+VOG0HVH8NvVyXffwFxgniqUZ015v6d54QYjK15NYmDFlM8Q1fTzkn5rZGvHQm9RyjXSUUl/EA7CFHZ8Z6COPZBSUw/a9ly6+U1WaqoL0OYuFT7SfwE5f4PwLR3EwNQKBgFMzVLy0MQchMyPpiSPrupdJ8kEuvf3YTR8W+m2skIQLqdMZLmoFaHqyB8oxsXj74WAj7/yh6OPVNsZOWvy21erK1O5fwkR3TtI7z0zjYG+uA+F5h55PcEF54wFAOeCil26QtXJv96r0TPZFOyKqMswrvYbYvuBGBiRuFUO6EwO1AoGBAJlBEvccCArjHHRC66+oham5z89T+GzfS7DeXII95iMX9dqEDiiaji38M9mMICvEp/ojvfCJbO03ZWLfcRDADxZ2sPp9zB339xaNwLgnQGtgcA9D8hoI5ackhe+DZ0jmFvYknu0osEh4rIKbWuYTlHh+R+kHNeF6qGJrMhW5flLxAoGBAPANwJu9P4rUfjdQtA/9n6jZhKnQE10UEhsD1ssyV/6NbMiweH2FG1br7y2SLv+ktKARAGtsDoCWhLvfKNGNg7EKXdj/0AgeU6BrI+ns4RIX6oViwIuiKoMwZDoalGJLykRF5V/FBxT3bXhRC0no5Q2utJ8ziAlgeoQ9UJ7jq3a1"
        }
    }
}
protocols {
    rip {
        interface eth1 {
            split-horizon {
                disable
            }
        }
        interface eth2 {
            split-horizon {
                disable
            }
        }
        network "10.1.4.0/30"
        network "10.4.5.0/30"
    }
}
service {
    https {
        api {
            keys {
                id admin {
                    key "admin"
                }
            }
            rest {
            }
        }
        certificates {
            ca-certificate "clab"
            certificate "self"
        }
        listen-address "0.0.0.0"
    }
    ntp {
        allow-client {
            address "127.0.0.0/8"
            address "169.254.0.0/16"
            address "10.0.0.0/8"
            address "172.16.0.0/12"
            address "192.168.0.0/16"
            address "::1/128"
            address "fe80::/10"
            address "fc00::/7"
        }
        server time1.vyos.net {
        }
        server time2.vyos.net {
        }
        server time3.vyos.net {
        }
    }
    ssh {
        listen-address "0.0.0.0"
    }
}
system {
    config-management {
        commit-revisions "100"
    }
    host-name "vyos04"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$.RQmtCI2zkcb.vqA$a36vcYlXRTgGTgms83w7hKyofNm9xPHjssR5C.9Fr2ENS5HuQ8vhMyMqwQqGcc6E8r0VI2qDtMjBfx0b6t3Q11"
                public-keys clab {
                    key "AAAAB3NzaC1yc2EAAAADAQABAAABgQCrNNRvXqLqgzLt/RnlXU5HGKIjhQWlW5hr0OCJz8zMR9TeraWe+pOehLlzhJQ4Nd9SF/7mekT2jQitbv47Nrb9p2FRAnoxRVWuGXc+tPsa8tlZnV9cVZ7EBaxRU27xBmU0bfLI8u08/atsCsri30nPoZj0MvGMLHDnp++FA+3NM/3WNOdv+eJ06H0KNmW8swq/tzkWbX+OmxCG3FDs9l0Q1mcMVePHwCy1AwClkcd3bOpIcvQ6h49wBlTwoKK8tmcbuT62wkN2AWEcYwTHgul1P0JTtUbYylX+q5lBqMcZm0YWJMY2idyGHLyOCPNaV+YdiegvnIqyKLfiUEQ3nyUQK9KpiNQs2xFZ5TUg26wzZpvAyzRpLYlycw3L6Rc82fKxO60ZgZsmvtzYEga8Cp+KMMdOhbzBxn5rRy1pTp7CgVFLldEL9i2HBzaJEqwbsC5DdjzxoU0wYUq/jvBfGY8wutQHp2txCaMGUOA/GEYPUuzKQRFj5JgKwYkMxZ0oock="
                    type "ssh-rsa"
                }
            }
        }
    }
    syslog {
        local {
            facility all {
                level "info"
            }
            facility local7 {
                level "debug"
            }
        }
    }
}


// Warning: Do not remove the following line.
// vyos-config-version: "bgp@6:broadcast-relay@1:cluster@2:config-management@1:conntrack@6:conntrack-sync@2:container@3:dhcp-relay@2:dhcp-server@11:dhcpv6-server@6:dns-dynamic@4:dns-forwarding@4:firewall@19:flow-accounting@1:https@7:ids@1:interfaces@33:ipoe-server@4:ipsec@13:isis@3:l2tp@9:lldp@3:mdns@1:monitoring@2:nat@8:nat66@3:ntp@3:openconnect@3:openvpn@4:ospf@2:pim@1:policy@8:pppoe-server@11:pptp@5:qos@2:quagga@11:reverse-proxy@3:rip@1:rpki@2:salt@1:snmp@3:ssh@2:sstp@6:system@29:vrf@3:vrrp@4:vyos-accel-ppp@2:wanloadbalance@4:webproxy@2"
// Release version: 1.5-stream-2025-Q2
