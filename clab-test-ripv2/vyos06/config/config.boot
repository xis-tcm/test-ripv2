interfaces {
    ethernet eth0 {
        address "172.20.20.16/24"
        address "3fff:172:20:20::3/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.6.7.1/30"
    }
    ethernet eth2 {
        address "10.5.6.2/30"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwNi50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA2Yt4XU/7tkJTX4h/qJxuxYEYKIfaBHiqib5WDtIDrZV2XhEWZeb96iUL1x6NCrRYmGkcIzYtCRsfofVMshVJZdmyB2DVeSDlDHjZ7fnlvEA8HvfY16Eo5i5L9HFy4C0hMK+TaEnMvmrFiv6blOd68sKkVY6X4hTN+cNHl1+Rc6vQRAkbi9/w1kPNJrEas/iygoJx/LWdiaxO9POSU4U80GLFH7GfII4P82AcKBUjqf5+dOePFOIUAyN3TAsa3TJx24nMr/YN6u7C0Rg68CWA0x67iZIJscRh1cTvMzX/5nEygrlxuT3LiDyJxzDc0F5jz+aMUKDKdDMptB7wGJPIAwIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwNoIWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwNoIUdnlvczA2LnRlc3QtcmlwdjIuaW+HBKwUFBAwDQYJKoZIhvcNAQELBQADggEBADc589ShVM+dxeTQgg8/J39sZCCfkW+IkbKf1bGk1FyvnDlKJcftm0Ye9hRbQkEgN0dk+DimyD7zw2S6Tx6xooRqvDKaFIchDFfjsabl1reVfiTyIUrsNfbA7wV4fHLM6IvnhXtdGso1H0YhI1EgFkpC4fk08y8i5PvdgrWLJnBlKhy3QQadNKeFwtK/zQ5bmnjachRpKmA2sMRCr8/1FaDDR9r60pbk+2CP2uoBw8JdnI/Qr0hG/sJYVZ1O1ndm0agWiCEzC97YLDKazgNdqTHiEvriZHQQYcO8nHiBKJgYyMLhXxNjFvkwjyoMQ+pHh/82vZ070BonukbATOd5Otc="
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDZi3hdT/u2QlNfiH+onG7FgRgoh9oEeKqJvlYO0gOtlXZeERZl5v3qJQvXHo0KtFiYaRwjNi0JGx+h9UyyFUll2bIHYNV5IOUMeNnt+eW8QDwe99jXoSjmLkv0cXLgLSEwr5NoScy+asWK/puU53rywqRVjpfiFM35w0eXX5Fzq9BECRuL3/DWQ80msRqz+LKCgnH8tZ2JrE7085JThTzQYsUfsZ8gjg/zYBwoFSOp/n50548U4hQDI3dMCxrdMnHbicyv9g3q7sLRGDrwJYDTHruJkgmxxGHVxO8zNf/mcTKCuXG5PcuIPInHMNzQXmPP5oxQoMp0Mym0HvAYk8gDAgMBAAECggEAFJB5wym4QS05kA/UBX6C0s/BFrUU4mmnsVgD7uhiaZ/LLdmOqk5bgAKa1m3bEQElri6izB9Rwt5vWeeEJazGdfF4wfgg5eTlUg2rMt2gc8WyCTljpFU7NlsiWfakJdXjoSRlGlgo7x0iabZnbabeI/b2AufKVW2jCkev9lAV7KmguOIRY8BIkEOKFceGrunIBww7SyoZmXHOeAHFcVvTPF8sim/RKq/K8fmBp9mkVpdb5r8Y9Hqs29tyJfmvQF5k8E6GWClqx3h680kSeO9RfP0yDe2IoeM6AwmOiIfYoaMFq45LIfgprDE3RY9YvIF/omBTeEgBc7MtnnO6oeEq3QKBgQD03c24khbKHD94OXnd8xvXE0FwdbpYawT3U6CEJZK30ALTFRB2NmtzPQJ5OSk5Vh1ljCD3RNa5YW20XvPy0rTqUMssKWgt1gcT1WzZv96V7b26aYJkp6vGhTWRU/rzEWMIs6uTQzASWNYpr/2DMPVrDmsIKbd7e4WPJzkfv9Q8FQKBgQDjb6X+kAN4z9hA9GT4GTY2dFw+e3iANYlWvhh9WjafPzWdOPG2vYIvjD8PLTzGmD1A9dHoNZpWMe8Iw7S5QMg6V9m9/qBue9euYv7asnxwuFm1jFDNCvvGTMTwPVyKz8Q+ymEcwf4CED2M2GYy8aqnrCCUHKFES3gnUvE3I43BtwKBgB0I6+rVz8P5Y4FC93Nc71EqZFkMbKMtVXJqRR9GQUZwcNVMqx4JR+ZrNo7fO0ckMeonmoUXcYqbxeFcXPrPB0q9d8ntwv+kYER2yyhqut72SMgA2MhMpW6tvvNTjO8jgaW3gEG+9sVGKWbaCmpy9LbUB9b481u+AtE9qmVcXrMdAoGAOnfpZJgBTH2iSpCJpH5WwYkIbcewIsWgmPwlr5QRlr7ZOaH6AdCWN0MGsxAeH6/jj1+ipt+g3afYm5g0TaupzdXn1EAxXjXYLKymd/KKqy+5YELCQvQf5cq2lkwwDj97Y+kDLjFw63bhW+QF4fLevFwzw9/YVYZRTUq1WEd7meECgYEAwDxKRigIP90XM/pMq/K39FPFe7YeSP63G51WID0j4LEp7orodxokZX+Ya2Vlyi+kJzv6BYgL+wZmWvaznKIyHeHeJjMlm4Td2D3MfeXNca1r7CUjq6tlWd7berEerqPkfs8VV2wqXlGcEBYoRFRfOh1wMR8CKnHDEfyvDtAOahw="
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
        network "10.5.6.0/30"
        network "10.6.7.0/30"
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
    host-name "vyos06"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$7Ur3DbNBNk7PbbSk$tL3cee/7h3PeUHAxCI7tQX8P9okaEbKJDxvOkCG5aX2MtuSaRbykCDGBlyC.hXI.76OploBBbYCvh5NLbXkmw1"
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
