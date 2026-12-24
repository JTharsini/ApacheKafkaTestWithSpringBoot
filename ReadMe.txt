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

my part:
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