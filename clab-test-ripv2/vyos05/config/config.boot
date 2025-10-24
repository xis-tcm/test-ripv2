interfaces {
    ethernet eth0 {
        address "172.20.20.15/24"
        address "3fff:172:20:20::5/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.4.5.2/30"
    }
    ethernet eth2 {
        address "10.5.6.1/30"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwNS50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA3nxTegiHR7gRBzgprJkO87TCAooG+mbFaD3XuiGoJ7mRTwGb4GYoC4dhpqRAHG2ZAAI22gHhKbSVXn3zsVAAbbkU9uphMefwbMTOto4stv0QCj+3Rt9CgBbxRRxFGTTS3q/HrAlRd8KKYqn6pC3wYXpMygNGC4dno8mI8NI2Ps3i8rfwN28+KeHDOXHU7hl/o2VzpCdBcewVRrggTBWruLSL3yxISqJFse9DAvzDPuic5aUAnAAk9ll4JiFHc33N0zvXr+ePg6kJbRpXUcDxBOsxqsDCyjFPiC6kwCljTYjK9xxAhajLgSCMJZKq91AJVPoctZ1J2JLE2gvFOU5twQIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwNYIWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwNYIUdnlvczA1LnRlc3QtcmlwdjIuaW+HBKwUFA8wDQYJKoZIhvcNAQELBQADggEBADqo9G6r5xvV8ksr1BhFLuJrNB1PcmR4hC0ftulbnXAmDq1keBi9gf+PrOnQrK8bKXChrs6IwaELGd7DV0EPHEMj6OjhSULJPuYPEL8ycLgCpFcomjIO/SVPh44MKYd5cf4RprvyQNK4ueRrtRv1dGSmT49d6Dv3Cj7xXaJ2KVKGZeAQhGabm3Du5h+47L2jl4OFa+PyFAefPJiDGpi7Aaqk5r5fGsTxv/Qh4V4BW+qs3dxZQyc641vzavJAr50sA8FVeoSn7YJzBZUyv8C2adPatELtpdHY7qz7b5UDUJhdUNfh3Paj0iksyykgh2UXLuXXWNeOFYetlldiaPHqcBI="
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDefFN6CIdHuBEHOCmsmQ7ztMICigb6ZsVoPde6IagnuZFPAZvgZigLh2GmpEAcbZkAAjbaAeEptJVeffOxUABtuRT26mEx5/BsxM62jiy2/RAKP7dG30KAFvFFHEUZNNLer8esCVF3wopiqfqkLfBhekzKA0YLh2ejyYjw0jY+zeLyt/A3bz4p4cM5cdTuGX+jZXOkJ0Fx7BVGuCBMFau4tIvfLEhKokWx70MC/MM+6JzlpQCcACT2WXgmIUdzfc3TO9ev54+DqQltGldRwPEE6zGqwMLKMU+ILqTAKWNNiMr3HECFqMuBIIwlkqr3UAlU+hy1nUnYksTaC8U5Tm3BAgMBAAECggEAD1XP9i0gz/V0vQPmwXYSVQN8TOsBJKDRUghTNonr2oMcrC6u9RZtg6/q7+7J2XvHbDv61meDQtnm4sq5MZtTUDzN4GAS33r+dCzTl7swg1Npl99A7YJlhckvC6WxcJWWxFEm6OmCg0f2PGs9crQU6c8hfFoh6ZkFcIFrbjf7E7SBzIlW8NMX+YrbsgBJpFWSLR/yOmd4eH6TKryxBIlEoBpFaeli2pyR5pyBzwI3AQUsmFj4XGgQ0ZL9Qk+SOnZokRV/fDVj9508Z1q0aN+nshCC7u8ylKTbhCMljVaQhHV2sGe0xjhr5KDGbLTAu8K3v53g1vkHFqEDFdHmKJeSnQKBgQDfyQBYwdrCb01oRebJIOP8NygmyoIRX9IC9ELv+RQXGpa8ySH/wsmiGjlKthkVBLgqihm+XiVg6glURx564jokQKPJgSYMzst9UQ8xNKiPno3jVxEq8TOqv0XymMuqrDTIwQBh3dOK0nxqeEBcTGklX3s7QjGt3ATS6gE2+mTn3QKBgQD+g29HqAQNhemllOqoQD2LxVICAnOmUW4JH6U+/UKLoNtRaAbstWLf6MjqvaLj1uszm09fk4D08qMzrf/kd3/RVAZZQsg+meDRrtwGjqlbVnTTJ3XfSozUZ0hnUdlbzPsGmMB2Xqio6ae2ilS0gXpK+7VJtPC2oKQ7tJCy2yvRNQKBgQCFR7klI4+ebZu0lq007JncBR2svL9qiZ8Sk1eqhLYqbHOKTGAra1+bY/LrRDj8A6uL6mQatQeeCMU1pIXKuiHWpYjm4jw/NIqNQFHEBJC/uLbYx2o6IR2ce/601bu3Eoj9Z7VKlEsBSws+fhAW6ItW7t7+FBZyba+Rzjya+dZPIQKBgFosz1ygFu+DpsjX/lwmhqfi/a9glwEykL4CzFWI/e7iy1IIfYuYqLOUkrs4/WGkYCkkufavGF2xKknBOI0GGe9cyfMOSkyD0Lf6MFLScQa/lxzJOmYmz8bh4TFaOpzf/4DS1j4aQ7+1KYrvcBuUVHQEwrKevTq3p/jPfQUhymCRAoGANe25yny/alrzbI7gsbTqrm1KSra4/BKpc2AyaiAC+QsP1us4WtR91KT+W0Oj3tzBR+SiGaf+kOhKAPzy6FwKCHykgFSwBsjFOaO7kfyzLDWg3UmH9A3tDEkT3nFFJzbplw+RkeIWOVkUfxqWERE02Tu7YJJuIg4jedds6JUYr40="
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
        network "10.4.5.0/30"
        network "10.5.6.0/30"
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
    host-name "vyos05"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$wQZJNAXydF5o4Qvv$3i9U5TllDYA9sg9ElAnBzzB8EkLApB.CBjxcL1wvQozCdqli8OvqciYPSudrgXyQO2R2ruNZH79oXPC1x9i9E0"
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
