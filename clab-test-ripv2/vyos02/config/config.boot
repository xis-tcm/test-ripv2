interfaces {
    ethernet eth0 {
        address "172.20.20.12/24"
        address "3fff:172:20:20::4/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.1.2.2/30"
    }
    ethernet eth2 {
        address "10.2.3.1/30"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwMi50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAprEtN/9UQAJjufaZ2S4s42a37hwZAbMmcDFucOrnQ6Ii0Og0LItKlWwm4SqueZ9dQfC0yZeHzluBXvw3DyhrjObg2QUyzvINVIV2nf2cZzcdtd7GNX4+a6vHmE6yKJ7PE/yy54kdGL6DM5WRg7BHFQHB8ZMvXPvlBvrHcE9ZFIvdFs+ZsH7igZgIQH4fpy7Pt8TQpXrWtMvZ2JMg6uz96pWRsXHyJ+9dcwBuTrEIDXfNCvnMcrXPuRJyh2kwqCrvqz/C2Ntc1G55mcN8VdloqB1JolANSEBwqEV1UoEAdQgku/0mSzwTf/SeShYgl6Upibl1+mQyw7Q3CdeWew3xfQIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwMoIWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwMoIUdnlvczAyLnRlc3QtcmlwdjIuaW+HBKwUFAwwDQYJKoZIhvcNAQELBQADggEBAIuCeeVNq+PBbRGDkUrC7QkFAVtw/VfLnIZDwyLn78vJO7SMgEIASb2IaTqde1Ko6nYwxktc30Y1FUwRhGSOCJyqHkxlaelhmfpF6BKzvcWALcIdpxW+tjdcRkwxRXS/q+O5HsB/x4XE0nhk4BVdzLEpHC8aSMayXDUhCEDznLS3azeWIc+wEN/shBKFV3KwMXYFGW1ltLXdvpkLcmZQR5HkFL34o8/+Y+Wqy8tW7XsU4YwW+J/P8MytXbjGCDRWwbw8M5FEmbsWohX6IcQk3JeiKC3jmUrZSlgE7dUHOamEXf1Wo0eIXKCMzX3JpadZW1nzWjCU8hzZerjNHeQZ0rs="
        private {
            key "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCmsS03/1RAAmO59pnZLizjZrfuHBkBsyZwMW5w6udDoiLQ6DQsi0qVbCbhKq55n11B8LTJl4fOW4Fe/DcPKGuM5uDZBTLO8g1UhXad/ZxnNx213sY1fj5rq8eYTrIons8T/LLniR0YvoMzlZGDsEcVAcHxky9c++UG+sdwT1kUi90Wz5mwfuKBmAhAfh+nLs+3xNCleta0y9nYkyDq7P3qlZGxcfIn711zAG5OsQgNd80K+cxytc+5EnKHaTCoKu+rP8LY21zUbnmZw3xV2WioHUmiUA1IQHCoRXVSgQB1CCS7/SZLPBN/9J5KFiCXpSmJuXX6ZDLDtDcJ15Z7DfF9AgMBAAECggEAEO7nsowQAW6ctdvstgjAS5t4LMqS6b7KtVP4LaVXN+IlGka0YiAGRBaX/oCo97buMNAkdWQcyiQ2iLEjYLlQ75/WkIU8K5SgMQlbyuHj/QI21O5cATwhWCu7m2fHJmQ3kga2H9ooaAaWamuTvCZwmhwzGPjEM3RtSB+6mdidqn3+z80vCtGDbtrum0ZG1zT4Nghs8jgjKyNz8K8lI7vn/obDnWdUtCD4jzmm1rgRsewlxWqp7DokuiBSkW7UljgEmc0GsBOXbO5+PZlhtiBVsLY1r9FM7WGnq+6lGSZXphN7ntqO5JruW7GZ2IqUJYUNLtz8D2/bgKHa+19EjNj1+wKBgQDOePk128W5obTOw8TY+WJqFuNkS+0GD2Qc686CKmIYfPpBpOKVRkRLce8gzWsOW2d3oSOlZ4PO7VTOB6qc0T2H9upXvvy/LVRvBin+ZQVUZ95GZIkpltwn4uZnyCjVRhcsHtw5IWE3NhXSasXAV+d1kEq5tW9E6UJCv7jJrg1vvwKBgQDOrV9iY43o5N9XoFXo0OnHM9eZbiRrhg+8Tep713CCPdaaAbfoQWjASMYp01+vNnGhlgplnFo1FNZ5xJ4QmRdTXqzNjkF1d/YtaUv1gneHtDRiZFOPUgGXyczpXTjlIBfqlbNJrMFZMqpiMsdhYSsOIWDvDKVLqNPBNyJcISLtwwKBgFRLR1MZuoui3TJc8oyyo980IPndlZMXzYORMeoqa4ob2//Y1TikS1WR2lLGCqL95iwM+YSZ0lI0yp6iuqDzO++6esoACyfx1brOBW76x0ZCcZjDiswT7yXJmM9eBG2uA9/baYVZf1sPFbGmLb3tJW31zswqqpaztH2T0FlmWc35AoGBALEeWzQSZTdFjTGnMniHMRGKGCZhAc0z4qBZla3z/3NeU19AQb9E7uR6eXi2sLWTTuZPkzFpQNVkujk4is1mpVrJNAYk92wYFlzsdDA+Uvl1Mb9wgzu756mRQ45qWaviSRy8lh15c2lhxirJoZyOjTta15uFltK0KGTZPxT9QNXJAoGBAMBL3R0gyjCjmVplxyM6AiUT2nW6UB8jXT/DaCD7OO4EfsYDceYqHWZgw6YxWLKBSM6Y+x3iVVAusWtK1c9Gji3COAmeba8AvtijlsH6u9LUzy4N+t0/DcfRYP9ac3oo51V7sResuwPBWh10bv5K+cIEj00cqSjXpP6LWqw7ZHhs"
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
        network "10.1.2.0/30"
        network "10.2.3.0/30"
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
    host-name "vyos02"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$rKfz9gYF8vMByGTz$2Khs4LDEC5fRrQ4AnSPXmYRZjGJPRvAhtVVH.n53bxio/sDf41bzDiZn6YhIe4eKTZWt8O/yd8XFXB62gqN3r."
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
