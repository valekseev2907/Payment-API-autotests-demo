package config.provider;

import jdk.jfr.Description;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class PinEncryptRequestArgumentsProvider {

    @Description("regexp = ^999999[0-1]{2}[0-9]{11}")
    public static class PanPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("9999990000000000007"),
                Arguments.of("9999991100000000004"),
                Arguments.of("9999990099999999997"),
                Arguments.of("9999991199999999994")
            );
        }
    }

    public static class PanNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("9999999999999999999"),
                Arguments.of("1234567890123456789"),
                Arguments.of("7013340000000000000"),
                Arguments.of("9999990212345678912"),
                Arguments.of("абвгд1234567890")
            );
        }
    }

    public static class PinPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("1234"),
                Arguments.of("1234F"),
                Arguments.of("12345678FF"),
                Arguments.of("123456789012"),
                Arguments.of("123456F")
            );
        }
    }

    public static class PinNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("123"),
                Arguments.of("1234567890123"),
                Arguments.of("12FG"),
                Arguments.of("1234FFFFF1"),
                Arguments.of("abcd"),
                Arguments.of("1234!!!!"),
                Arguments.of("1234FFFFFFFFF")
            );
        }
    }
}
