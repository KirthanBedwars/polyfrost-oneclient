

package me.lucko.spark.common.platform.serverconfig;

import com.google.common.collect.ImmutableMap;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PropertiesConfigParserTest {

    @Test
    public void testParse() throws IOException {
        String properties =
                "hello=world\n" +
                "a.b.c=1\n" +
                "foo=true\n";

        Map<String, Object> parse = PropertiesConfigParser.INSTANCE.parse(new BufferedReader(new StringReader(properties)));
        assertEquals(ImmutableMap.of(
                "hello", "world",
                "a.b.c", 1L,
                "foo", true
        ), parse);
    }

}
