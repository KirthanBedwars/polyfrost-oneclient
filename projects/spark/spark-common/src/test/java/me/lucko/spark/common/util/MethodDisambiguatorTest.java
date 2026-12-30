

package me.lucko.spark.common.util;

import me.lucko.spark.common.util.MethodDisambiguator.MethodDescription;
import me.lucko.spark.common.util.classfinder.FallbackClassFinder;
import me.lucko.spark.test.TestClass;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MethodDisambiguatorTest {

    private static final MethodDisambiguator DISAMBIGUATOR = new MethodDisambiguator(FallbackClassFinder.INSTANCE);

    @ParameterizedTest
    @CsvSource({
            "25, test(Ljava/lang/String;)V",
            "26, test(Ljava/lang/String;)V",
            "27, test(Ljava/lang/String;)V",
            "28, test(Ljava/lang/String;)V",
            "31, test(I)V",
            "32, test(I)V",
            "33, test(I)V",
            "34, test(I)V",
            "37, test(Z)V",
            "38, test(Z)V",
            "39, test(Z)V",
            "40, test(Z)V",
    })
    public void testSuccessfulDisambiguate(int line, String expectedDesc) {
        MethodDescription method = DISAMBIGUATOR.disambiguate(TestClass.class.getName(), "test", line).orElse(null);
        assertNotNull(method);
        assertEquals(expectedDesc, method.toString());
    }

    @ParameterizedTest
    @ValueSource(ints = {24, 29, 100})
    public void testUnsuccessfulDisambiguate(int line) {
        MethodDescription method = DISAMBIGUATOR.disambiguate(TestClass.class.getName(), "test", line).orElse(null);
        assertNull(method);
    }

}
