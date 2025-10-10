package br.com.alura.comex.kafka.serializers;

import java.nio.charset.StandardCharsets;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.alura.comex.kafka.CategoriaMessageDTO;

public class CategoriaMessageSerializer implements Serializer<CategoriaMessageDTO> {

    @Override
    public byte[] serialize(String arg0, CategoriaMessageDTO arg1) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String jsonString = objectMapper.writeValueAsString(arg1);
            return jsonString.getBytes(StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new SerializationException("Unhandled exception serializing DTO: " + e.getLocalizedMessage());
        }
    }
}
