FROM quay.io/keycloak/keycloak:26.2.2

ENV KC_HEALTH_ENABLED=true
ENV KC_METRICS_ENABLED=true

WORKDIR /opt/keycloak

RUN /opt/keycloak/bin/kc.sh build

EXPOSE 8080

CMD ["start-dev"]
