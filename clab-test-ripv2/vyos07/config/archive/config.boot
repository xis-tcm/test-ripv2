interfaces {
    ethernet eth0 {
        address "172.20.20.17/24"
        address "3fff:172:20:20::7/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.6.7.2/30"
    }
    ethernet eth2 {
        address "10.3.7.2/30"
    }
    ethernet eth3 {
        address "192.168.2.1/24"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwNy50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAzVmhtyHgq+brhySi23HtMpLHpxbUOA0U9rzt5Cl3WOm4emOqvXZVKPsjGC4INo2IBZBkUNdSxjBPc7sSxO3VC7S7yxGQfc3rImNrwy9HVyFpnyC7slj61Yui3LCZBGS9m7rOFdu2ud0DDJQLr6ibYWf6EVqiLUYoljDDSR6+TQYQmuSM9J8yAHc1eBJvP5AAYrVpH8XdxOYWFbDdpiDP5AerfOhh4TWpN8PYHxJ/sRNMGockLruLhiu9hOlrxuCo1SzARWebUgbmEYoKNPmHBnT9g5kG3X8UfGRKNt10QiRyscCn0woujKRMch5qZl3XHJZPzyxoWF1ypK5fcGq1iQIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwN4IWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwN4IUdnlvczA3LnRlc3QtcmlwdjIuaW+HBKwUFBEwDQYJKoZIhvcNAQELBQADggEBAKj+YwT2XO2cqYGiu5UZiesa1wTBCRHGzWElFhz0VpdNDLeEEXGIhFLrlw1LO9Dr0mtD4EGyOVd0oBgq9HL6UefzHhmgjCLbFPX5lJ8Wji0tjb9Yhw5XGsDR2GR4x3vfOjtZNpNrz3CgAckabK+IDXHU+tyQ9b3fbluiNSIm/Zs6kxkMKlLCZWs+3eISKAyWTGVAsrRXh+9LvrKnmUmanV+M8UBJWJ0hU5xk2w+Y3Jigds8o44n9i/rcmqubxT4bhKpHufFz3zOWP00TINQ/EuKpBrO6IvJJ9pv8IfV8MdfZNc0OAwWRdXHbMGYs8SmDLaEDIYvNxLQ53B1f8Ec3Dbw="
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDNWaG3IeCr5uuHJKLbce0yksenFtQ4DRT2vO3kKXdY6bh6Y6q9dlUo+yMYLgg2jYgFkGRQ11LGME9zuxLE7dULtLvLEZB9zesiY2vDL0dXIWmfILuyWPrVi6LcsJkEZL2bus4V27a53QMMlAuvqJthZ/oRWqItRiiWMMNJHr5NBhCa5Iz0nzIAdzV4Em8/kABitWkfxd3E5hYVsN2mIM/kB6t86GHhNak3w9gfEn+xE0wahyQuu4uGK72E6WvG4KjVLMBFZ5tSBuYRigo0+YcGdP2DmQbdfxR8ZEo23XRCJHKxwKfTCi6MpExyHmpmXdcclk/PLGhYXXKkrl9warWJAgMBAAECggEAJ4SMPnXiirJRuRwvyxNNlmHw0hLunCrIUgNhtHrWYOH5gnQTs4pGMTDDPC//nJ/4ATocVAJcB4/cemUR45vxV+NcEGQ87jjmeyOu5Uz/6aCgduMRu+yruNS6bsX9bH8GjiWQ61vw+iuyHoWPCirkXAZqdVR/yT6rKNwReMzVynR7yAKw5YGQG2ieug49I/HZ6zOZoXsdzP6Su/OaaWMVMOoS9keQBoBo0fHUjS7fNM3NMOJvrzpIWsA1ZB94FdY7+g6joisFXuGOXaDNN4iF+LBIOvT8jZynSbEVwNXlNOZYSXPlpZ9etzh6h9/LoA4QD7wTFPI5r6hxe5jPsmCmEQKBgQD5LMfOOOOlNfhcG2eWAdN8poxystU4Cwlzx6XqeLl65vF+bRf+sn7gS16PRHFf3h8ZfnB+k5FlhY3HqH1eTnRTMcj50kY6lC4dDMufaNNbepsCINaP4IIRExabYWEjEKINI+N4mnxpI+T0W/Kc0rnR5a2Cookq1GvUVC4RHEhyiwKBgQDS+Y0EEVc+lTfstnJa3Hz79bHWFseUGuEa59rqy1+6j33cgvmWISViATVUkNZMKWdJxrjbpYRxaMaNw/c2XWuRJXz940jYyWXfXO+P5UiQsASCGX/Q0MuMf3YgygtrCX2VDk6MJ8634O3AKxJRmUo4FfFE/mmfEhGVydZiZlBeuwKBgAKaujfollCKwN7NloaV3E0IPJ2SSvI8A0xHgO9zdZTYRxvoLgEGgpb7krByqbCz1KVikfBwwGtMOxAkLbNHpKWd9pjN3tgL5nN9R7+Ry+u/21DpYPS+Bv4AshLLsMU6DkeO4XjIPJaovmLjdyS2eyS7ftXHtyFQeRQOETEyl3tDAoGBAJQVyA6P4W4zLRMBKRlv5GaymYYNbT8e8tyA29+sqt/3cj/Cy0++qk+1S2q1U0YYVcCqNP0vm9xC0AOYBsDpJ+S0rJxE2dAY5WG4CQs2xA2TD0cGgPngZM+UdCUlzIfwHG7woN+t3WKiBh+529zcvQTLGhP0g8y80Q0TpGBjMoybAoGAQOn9Cc35Cvi6k2dvU1ODUnwCD8Hqs+KxXIv0321t5hAQ7lBOmqKCfbF2ofWHpwFV7VTghFS3xrsZ1wksBEM8kfNVEzYOuE8Ch43TmudvqoEcFl5hpychK/mMqY4b7oYhSpOXi9L1ZNWdr8gsBXIkLACigKlhAat/X4rE3GhSDwQ="
        }
    }
}
protocols {
    rip {
        interface eth1 {
        }
        interface eth2 {
        }
        interface eth3 {
        }
        network "10.3.7.0/30"
        network "10.6.7.0/30"
        network "192.168.2.0/24"
        passive-interface "eth3"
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
    host-name "vyos07"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$LU2Yx4aVBghGNHmU$oy6aAgMib6HqX6ZfGleyWwqlMzqCd.kX1zbFg7LpwIXLLtAbBMhCGiJQgOekLlkmwxeed3qnh.RY/6sOxl81h0"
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
