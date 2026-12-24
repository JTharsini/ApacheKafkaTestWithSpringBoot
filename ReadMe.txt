-download Apache Kafka 3.9.0 Scala latest & extract
-copy server.properties and zookeeper.properties from C:\kafka\kafka_2.13-3.9.0\config to C:\kafka\kafka_2.13-3.9.0\bin\windows
-run cmd as administrator, navigate to C:\kafka\kafka_2.13-3.9.0\bin\windows and execute zookeeper-server-start.bat zookeeper.properties
-run cmd as administrator, navigate to C:\kafka\kafka_2.13-3.9.0\bin\windows and execute kafka-server-start.bat server.properties: wmic error comes.
remove wmic part in kafka-server-start.bat. That line will be remained as follows:
IF ["%KAFKA_HEAP_OPTS%"] EQU [""] (
        set KAFKA_HEAP_OPTS=-Xmx1G -Xms1G
    )
)
-run cmd as administrator, navigate to C:\kafka\kafka_2.13-3.9.0\bin\windows and execute kafka-server-start.bat server.properties again
-to create second instance of kafka server copy server.properties from C:\kafka\kafka_2.13-3.9.0\bin\windows, rename it as server2.properties
and edit server2.properties. 
-uncomment this listeners=PLAINTEXT://:9093 and use new port and log.dirs=/tmp/kafka-logs2 use different location
-run cmd as administrator, navigate to C:\kafka\kafka_2.13-3.9.0\bin\windows and execute kafka-server-start.bat server2.properties
-create topic: kafka-topics.bat --create --topic jeya --bootstrap-server localhost:9092 --partitions 4 --replication-factor 2
-get details about a particular topic: kafka-topics.bat --describe --topic jeya --bootstrap-server localhost:9092
-get details about available topics: kafka-topics.bat --list --bootstrap-server localhost:9092
-create spring boot application:
dependencies: Spring Web, Spring for Apache Kafka, Spring Boot DevTools
-Kafka will store data in binary=> need to specify serializer in yaml file

https://youtu.be/gpx7smdUkgU?si=_khby6VD31APHhaW
-------------------------
-Added compose.yml
-composing image for producer and consumer happening inside compose.yml file.

-docker compose up -d
-docker login -u jeyatharsini
-docker compose build producer consumer
-docker tag apachekafkatestwithspringboot-producer:latest jeyatharsini/producer:latest
-docker tag apachekafkatestwithspringboot-consumer:latest jeyatharsini/consumer:latest
-docker push jeyatharsini/producer:latest
-docker push jeyatharsini/consumer:latest
-docker compose down

Docker compose application uses KRaft (Kafka Raft) — not ZooKeeper.
Evidence in compose.yml:
- KAFKA_PROCESS_ROLES: controller on controller-1 and controller-2, and KAFKA_PROCESS_ROLES: broker on broker-1 (dedicated KRaft roles).
- KAFKA_CONTROLLER_QUORUM_VOTERS: 1@controller-1:9091,2@controller-2:9092 with KAFKA_CONTROLLER_LISTENER_NAMES: CONTROLLER — the controllers form the KRaft metadata quorum.
- There is no ZooKeeper service or KAFKA_ZOOKEEPER_CONNECT anywhere in the file; it uses the official apache/kafka:latest image directly in KRaft mode.
original local Windows setup use ZooKeeper (zookeeper-server-start.bat + kafka-server-start.bat), but the Docker Compose stack does not.

-----------------
kraft usage manually:
 config\kraft\server.properties is already set up for a single combined broker + controller on localhost:9092
-C:\kafka\kafka_2.13-3.9.0\config\kraft\server.properties and change log.dirs to a Windows path (optionally set num.partitions=4):
log.dirs=C:/kafka/kraft-combined-logs
-Generate a cluster ID:
C:\kafka\kafka_2.13-3.9.0\bin\windows\kafka-storage.bat random-uuid: 
example generated cluster id: cf885SudS96tHbXgFtelSQ
-Format the log directory once (replace <CLUSTER_ID> with the UUID:
C:\kafka\kafka_2.13-3.9.0\bin\windows\kafka-storage.bat format --standalone -t cf885SudS96tHbXgFtelSQ -c C:\kafka\kafka_2.13-3.9.0\config\kraft\server.properties
-Start Kafka:
C:\kafka\kafka_2.13-3.9.0\bin\windows\kafka-server-start.bat C:\kafka\kafka_2.13-3.9.0\config\kraft\server.properties
-Create the jeya topic used by the producer/consumer (in another terminal):
C:\kafka\kafka_2.13-3.9.0\bin\windows\kafka-topics.bat --create --if-not-exists --topic jeya --bootstrap-server localhost:9092 --partitions 4 --replication-factor 1

in docker execution:
      SPRING_KAFKA_CONSUMER_PROPERTIES_SPRING_JSON_USE_TYPE_HEADERS: "false"
      SPRING_KAFKA_CONSUMER_PROPERTIES_SPRING_JSON_VALUE_DEFAULT_TYPE: com.jeya.consumer.model.Course
does thing by:
            use:
              type:
                headers: false
            value:
              default:
                type: com.jeya.consumer.model.Course