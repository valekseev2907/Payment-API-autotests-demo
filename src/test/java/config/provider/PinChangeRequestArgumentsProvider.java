package config.provider;

import jdk.jfr.Description;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class PinChangeRequestArgumentsProvider {

    @Description("regexp = ^999999[0-9]{13}")
    public static class PanPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("9999990000000000007"),
                Arguments.of("9999999999999999999")
            );
        }
    }

    public static class PanNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("1234567890123456"),
                Arguments.of("0000000000000000000"),
                Arguments.of("abcd1234567890"),
                Arguments.of(" 9999990010056666239"),
                Arguments.of("9999990010056666239 ")
            );
        }
    }

    public static class PinBlockNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(""),
                Arguments.of("123"),
                Arguments.of("ka-ka-ha"),
                Arguments.of(" 7C0AD4A4C2AF22D9"),
                Arguments.of("7C0AD4A4C2AF22D9 ")
            );
        }
    }
}
