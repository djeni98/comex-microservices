package br.com.alura.comex.kafka;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import br.com.alura.comex.kafka.serializers.CategoriaMessageSerializer;


@Component
public class CategoriaProducer {
    @Value("${bootstrap.servers}") 
    private String kafkaServer;

    public void sendMessage(CategoriaMessageDTO messageDTO) {
        var producer = new KafkaProducer<String, CategoriaMessageDTO>(properties());
        var record = new ProducerRecord<>("categoria.cadastrada", messageDTO.getKey(), messageDTO);

        producer.send(record, (data, ex) -> {
            if (ex != null) {
                System.out.println("Erro ao enviar mensagem para o Kafka.");
                ex.printStackTrace();
                return;
            }

            System.out.println("Mensagem enviada para topic=" + data.topic() + ", key=" + messageDTO.getKey());
        });

        producer.close();
    }


    private Properties properties() {
        Properties properties = new Properties();
        properties.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServer);
        properties.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, CategoriaMessageSerializer.class.getName());
        return properties;
    }
}
