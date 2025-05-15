#!/bin/bash

# Cesta k root certifikátu uvnitř kontejneru
CERT_PATH="/etc/x509/ca/rootCA.pem"

echo "Importing mkcert root CA to Java truststore..."
keytool -importcert -trustcacerts -alias mkcert-local \
  -file "$CERT_PATH" \
  -keystore "$JAVA_HOME/lib/security/cacerts" \
  -storepass changeit -noprompt

exec /opt/keycloak/bin/kc.sh start --https-certificate-file=/certs/api/server-cert.pem --https-certificate-key-file=/certs/api/server-key.pem --hostname 10.0.0.58 --https-port=8443 --http-enabled true --truststore-paths=/conf/truststores/rootCA.pem,/conf/truststores/server-cert.pem