interfaces {
    ethernet eth0 {
        address "172.20.20.13/24"
        address "3fff:172:20:20::9/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.3.7.1/30"
    }
    ethernet eth2 {
        address "10.2.3.2/30"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwMy50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvZvwaC0T2r/57BUAuqB1JkK5d3AdFG8SjBkazdoYjEAV5Lvrsl1xL5ly65L5+RBmULcyTMOJYbNk0zkfTKXkE+cm5Bjwgfkom+cjffN/64P8l5U/i3gEusZeEpaxtyRNwhhFnHvBZcmTZrtY6AgTguDA/LJ/7bLQe9MWGvm3UMWcUMChitQTx0936bO1hej7OqyR6XXmC2TTfSUjPSaXyH/QVFvndQdq0ApwnAh6xehMgnoHCSBogZrZKTOhXwvUuPd+VwcS3e3dJgw0WThTZHVXDQ5rR8Hf3MiOM47x5iKDsDzSL9KJhfQg42+DBnCx396Xi7sNB6KLyhnBBJIqPQIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwM4IWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwM4IUdnlvczAzLnRlc3QtcmlwdjIuaW+HBKwUFA0wDQYJKoZIhvcNAQELBQADggEBAJsNzhOONpT2FuEhYUqCnJHLHf/lH2spsnWWOm7P9hsP5O6kL49fmqDiUyYnLWAZSTIzsP2TdDuQtrG2xTGDhpHhUs9vIk4vrTgSNbLOyMKjx/gfcldzb+DL60tjVzVQnFeFRQk5GPUqTnyqamC/0cJTPa0K1oEk/EiAj8ZiCuV7m4BXvCty1uvfaR380Bh4T9f+dC0Su4aCnhHlop9+ZFjGeKWvbcy7A2GtMe6KPX/hMMITEwWG44v0A5O9ikX0Sjr8Ugu2OvufG2z0TPHrTrEFC3xzkffufpgZHhG6xAtlNAhTNAKmIYGKxBcCY6DY7p3zzqFtoG19S05h3RWQiFc="
        private {
            key "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC9m/BoLRPav/nsFQC6oHUmQrl3cB0UbxKMGRrN2hiMQBXku+uyXXEvmXLrkvn5EGZQtzJMw4lhs2TTOR9MpeQT5ybkGPCB+Sib5yN983/rg/yXlT+LeAS6xl4SlrG3JE3CGEWce8FlyZNmu1joCBOC4MD8sn/tstB70xYa+bdQxZxQwKGK1BPHT3fps7WF6Ps6rJHpdeYLZNN9JSM9JpfIf9BUW+d1B2rQCnCcCHrF6EyCegcJIGiBmtkpM6FfC9S4935XBxLd7d0mDDRZOFNkdVcNDmtHwd/cyI4zjvHmIoOwPNIv0omF9CDjb4MGcLHf3peLuw0HoovKGcEEkio9AgMBAAECggEAEYVfacEAnK4wwggO0TASoz53NPo/Nawt4pRPTcZhjlQ9sa1L0megFe3wGKS0RLenPL4w/7bx8v1Iy9vzcHnD4bLyfRFw6BHGFuH8/Z6Kq5C+vqMkBBdLGJdMChuywGGybcUgaZ1l+anu3Qdi584XP3jVXISCHczwRwDygfuhXO09DdbSPRrNECzq6uHMk/9u03U1TiKs5NQrB9wzGeb5qbd4A8ho32szkB4PCjnS/2hfa19X9iPa5zsepRV7tE1s4Xx2MhLmUMHbXb3K/cH0nLhvMxLmpCnAGzAPmgQ6tT8JP5FwvFQtGC/PmghbKK+j402/wPNDGwvyyfs0JLOKYQKBgQDUZ78ykSp7uWwP15yuTvZq0oIpjcBB2pdqewM9qWyIDOsas5UuH2stbX4q3/+NLwAsPjaemG7UClyZZ5V2sJYez/G7Ll8CR2lHWSIYAiYjat/5ksV+4pEQZ/YPtlC0hh9nmjO+jshnvXSumW2b0WYTySynTzxVaTzla76acA3xxwKBgQDkhm6pUFxl4NO4OiI1+ef2E3Nr79T2ug6vLcovCq1l8EnmMCU3e1BcsfNztuz6DMm9XFN/4XvEBK9KOy/jQCqV1FZDDTfGCNCALJHQxsxsOfZBmU7wJ6A6cx/Rl8wTCmEvwmRfIwe0XhpXKDEHSjpyAE5imFoFzyJxs1LGirkD2wKBgQC6mA2COb7NhB3naO2Ov3WAcD/Ci3F7KLHd7ATz1XOvrVGYWmzSYO2Bse+lcLSKbeDD/T90Ycry4ctpRHMsGoM2vEzKuDjkwqE8+ZOW7cRdVtU95W80QYtYk0u5j9skS7MpC3ErlTl+0RPBEq4UtYbsGM3uiRAipFnH3bhK6eeGHwKBgByVJ+ArefMQJMsFEmRX5ohjtGsKq0NU0CNfAcvSdQ+r90JAQVdoKAwAAeg2N/uqf80ccCEtjbJdt6L8NighTXJCBawLSi+NyK5PZMmNI+JheYiI6VOmUSceYRtw9ghnovI7SRyRIBSSNI80KrWztg2uNh+k2JWja7Z27GKC1VNDAoGABLxe2h1bC9AsVtQzTKGGscaRc4ObrIy+XPqCrhlWUh8pYZPXRmgxMmS4xEQ5Q/hv0BZTqIudDiEDqYf24ZcuDrhf5GRm3FgCkkpyPRo3cDd4dYIpLPnDFrCLHbE9YR7ooS9xRGBOykqL3Z0uB5vxrsOuXeKWKVicr2JuZmDSSNg="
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
        interface eth3 {
        }
        network "10.2.3.0/30"
        network "10.3.7.0/30"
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
    host-name "vyos03"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$pTplUpAJPUhUKoSV$hW2zOVp9OKj8UHeWbrB9S0i81XL6sg5Dv/8/98EQM8j8TwD5Wtlh/ViTBAQHw21E0IAuLX4s1hpuMdzeafVxv1"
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
