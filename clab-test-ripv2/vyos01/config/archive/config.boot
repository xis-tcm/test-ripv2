interfaces {
    ethernet eth0 {
        address "172.20.20.11/24"
        address "3fff:172:20:20::7/64"
        description "Management Interface"
    }
    ethernet eth1 {
        address "10.1.2.1/30"
    }
    ethernet eth2 {
        address "10.1.4.1/30"
    }
    ethernet eth3 {
        address "192.168.1.1/24"
    }
    loopback lo {
    }
}
pki {
    ca clab {
        certificate "MIIDiTCCAnGgAwIBAgICB+MwDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwDmY619+D1F8Y5lZfjwaKmLRugu5/2RRctRH5YczS5Ev2u2jDX44ufNe+F3Ln/zNimUBMEsgwKs6uzDQGCE/9TRBxnjPlYuOlC/Xp7UsNQLU5HiXHsk0NJhpzBwLWmv78TgM/5FJBRv3kPqcqcPMT4gwfJkY33xSxODDCIvS0JiytVD008mN0jWDrV7gPphGXkc0RszsrUr+SUqF4a0l4/UCnzWlVYiG/Aln8QPuTJNXWta9tozjIEKf9teqUq/qSHIvsO5iT78Nq5SxPuRd+vrWL3g0DrUHxMqR1zVgQrdfdrs2fmoWnKa5XvblOqLjppxJxmwQcmbo1EphRpKGEwIDAQABo2EwXzAOBgNVHQ8BAf8EBAMCAoQwHQYDVR0lBBYwFAYIKwYBBQUHAwIGCCsGAQUFBwMBMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFGpYH9LGlXJpyNUvyC5XVJs4T4shMA0GCSqGSIb3DQEBCwUAA4IBAQAhG9lHPJQ4YYJTtS0Suhc3KETjiAONBj6PWt13Lu1wLKrSqpVl8WJ+64Ol++VAiA7aQ0PJzo66K5pL2mNegTznr4v5Ew3TiKM7KUkZedlm92EXzjhKrhTCFnt3fAah1mjHY3VzLzMcHZILLDkdkxoVuoSdwIstmN4jv+D8lVeF7FCsev3bt9j6t2jTW6jW+7EJp50iGjTHW9HyDm0qIqTRBKmiwmlajU3VLhBpFP2erbiiwC2LqHeS0euPZo/kz2B0bbKfnIXEv4ZZbzvhWvewRs9cwx0kJrHiEjVuzW+jG+HcAv1BdSFuv9dpW6Jp9BMgH27VYvhRg6mqQ+oJzEzV"
    }
    certificate self {
        certificate "MIID1jCCAr6gAwIBAgICBnowDQYJKoZIhvcNAQELBQAwVjELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxGjAYBgNVBAMTEXRlc3QtcmlwdjIgbGFiIENBMB4XDTI1MTAyNDA2Mjk1MVoXDTI2MTAyNDA2Mjk1MVowWTELMAkGA1UEBhMCVVMxCTAHBgNVBAcTADEVMBMGA1UEChMMY29udGFpbmVybGFiMQkwBwYDVQQLEwAxHTAbBgNVBAMTFHZ5b3MwMS50ZXN0LXJpcHYyLmlvMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA0cLVzgNZHtJmd5u9/K7N1a1mi9Ru15MPJQjSX52kLsllhYXBTg+/mKmoMp5+C7orya4/g24Im1Y1ok4LqEtYkjxSBXOR9axgyCL5+w6rz3SaPLJlGuDI7OKNNG4p55oK31GzxoCgpvsArOtAVagaGOWUxBTgO8q85MG7M5f5JmJc8cgVOC2h5n7zcHZom4RCtl1nTj8q+BnqwhPjC6dLZOxvPndv462ctAZVREEXDZlJk0E6Q4AcGmLcGOaHZQz8gY7szGs7dm+BBllfAPTk5yp57Oooq76Xv1nQM3OV5RM8Tqn7zG4zhderUM91iZprRWNdWYca6sAwC/lAAJPr3wIDAQABo4GqMIGnMA4GA1UdDwEB/wQEAwIFoDAdBgNVHSUEFjAUBggrBgEFBQcDAgYIKwYBBQUHAwEwDgYDVR0OBAcEBQECAwQGMB8GA1UdIwQYMBaAFGpYH9LGlXJpyNUvyC5XVJs4T4shMEUGA1UdEQQ+MDyCBnZ5b3MwMYIWY2xhYi10ZXN0LXJpcHYyLXZ5b3MwMYIUdnlvczAxLnRlc3QtcmlwdjIuaW+HBKwUFAswDQYJKoZIhvcNAQELBQADggEBAA2kACDGNUEepvY8jeGq0lLcHJaPGG82u7MqD8Wkg2nirp6PE7l5lgH8kZ50rOimKw1qeA7gKDYnVgYB1N8kAyy3dUZXJh2wmXCoz+eQv2U4EDqq16yN1QoRIvqzrAkSqzDW65ZLFMKZW1Sik9YWqfrdsVszHn8/I/8pNvLMJ6G6O2UCu6DQ4PUEgAiVIcw4R2FJrJZK0Fg7NSctdT+jXsvtgyhcDoniHZF8OGw4D0NRY9mokilgWZW5TzqKAiwszlwub6uZYZzpa2xsO5I0vLG++ED1EWiYVeJxxJoeZx5wayEiL5vMfWJ/+BdkFdrJ9hg8mUXiCfatpmIyqHYPn4M="
        private {
            key "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQDRwtXOA1ke0mZ3m738rs3VrWaL1G7Xkw8lCNJfnaQuyWWFhcFOD7+Yqagynn4LuivJrj+DbgibVjWiTguoS1iSPFIFc5H1rGDIIvn7DqvPdJo8smUa4Mjs4o00binnmgrfUbPGgKCm+wCs60BVqBoY5ZTEFOA7yrzkwbszl/kmYlzxyBU4LaHmfvNwdmibhEK2XWdOPyr4GerCE+MLp0tk7G8+d2/jrZy0BlVEQRcNmUmTQTpDgBwaYtwY5odlDPyBjuzMazt2b4EGWV8A9OTnKnns6iirvpe/WdAzc5XlEzxOqfvMbjOF16tQz3WJmmtFY11ZhxrqwDAL+UAAk+vfAgMBAAECggEAK9iBHo3+m/2443mPjfjwF6EmVUYzYSZhPQmKB+iIwCri6LUbwfhywTN9cA9HI6ZnrsGYjx15+RZdIa8UqroNKownTPJqaSL+G/eLr1nSuguSjetwTNz9wt5cS8BXTA0cBrAqVuzeJ+lBq+OE0CLSSa/7l70RXg4zy9FfExrKPqZh6OypaTNjycBzHEz2Gxml+ddu5H0PSN1r9xU7hjAyVkcgfyJJlwX+d7kRWDzkSs4Z9x0C+Xb6MxW9yG/A0GoocXOcS5FQOCK8nfCb0NmNhzwEuiyBNsRci2el0UMEMjmDUrRiskQ11m2tsfTzjV4ZG1kERL4StTwUDE3AAtqYeQKBgQD0g0ol/NCWUACPoSrlvRu1SAc1wwYxHGMgNpBCoERNyIPaETnroxDJu/9q2kzfZUR2apw9GBiuerriI/SBUcsLiWuc+SjS/uoG/SH/6+oaphVj326bts3HVr5xEoysrfNM1MK1cEqwSTAF22jPAQDEeajDMxyp4MsT83KUwQ2rYwKBgQDbnZepMZf3lvARiIrymaSc1srKL0y22KeewDDGDFjohcm5e01QDWqoXd0l2mRoQC23WQbfVdzncj8kWvzgYSD/dZrStYjwTEK6xoj7+U2SdRRW4EEp46mlc0+u3qhuHcVwu8hDyZyf1ebAbnSxqlZxRDk8XK2KOVDJCpuOQKcsVQKBgQCCPRxVt5/zMJHb72DGFkCYAtG0VTkLF6/FDMsyceNv+wogMWTEmorqqXSXGcgwheQ9nvOxpxAef8jjg3tNFqAsePoVFrIkERvetR5TDvoXT7e9BtoHnwtkzlOKLvM3V0BtADbmJfXiiFlIBWKCQGqEPLkjoCn4YoBJFDdH/LynOQKBgQCXb5Dvu2Hl+W+rN3NQnD+VYstNJdaJUtYqsq4vMr5wACk8vFhwdf/w/2CKRJDuDis3/ayufh+ofPArWo57Dp7ZaLgMyd8WjA+LiXFWBu/FqPQQf+yPPQxzKRNuKt0LqX3HIcWTcMeOs8m9Ma1IAYQ/8GJjTCjiYmlhZ+4h5lUgTQKBgQC+g9GJUdicV0V9BDoTzzbX0v/TPILVvVZf5SU2oNlJo8BT1zAR5upXcIXoLa20RnwRLb7uJ4XqRGRE2jNti3/yacG0XfjRjZDcdIxDrwSvFLcUUV0lRF183L4l1rQ5RQsilZPzHIHoLLxhvPrQLIz5K7axzLd+YpPm4ZxcWgVQlA=="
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
        network "10.1.2.0/30"
        network "10.1.4.0/30"
        network "192.168.1.0/24"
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
    host-name "vyos01"
    login {
        user admin {
            authentication {
                encrypted-password "$6$rounds=656000$VBCXVVAJhPBqnnzc$lFnqylWlg4TVImrps0e9w2t7r4U/N6NwpnaMn6PuCYSp/ykLMZWqV9zFRHyl9KL1UlHTiQfv7Yt1FPgfotgov0"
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
