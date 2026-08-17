package config.provider;

import jdk.jfr.Description;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class PinTranslateRequestArgumentsProvider {

    @Description("regexp = [0-9]{16,19}")
    public static class PanPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("0000000000000000"),
                Arguments.of("9999999999999999"),
                Arguments.of("0000000000000000000"),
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
                    Arguments.of("123456789012345"),
                    Arguments.of("12345678901234567890"),
                    Arguments.of("12345678901234A7"),
                    Arguments.of("1234 5678 9012 3456"),
                    Arguments.of("１２３４５６７８９０１２３４５６")
            );
        }
    }

    public static class AcquirerIdPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(1),
                Arguments.of(1000),
                Arguments.of(Integer.MAX_VALUE)
            );
        }
    }

    public static class AcquirerIdNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Integer) null),
                Arguments.of(0),
                Arguments.of(-5)
            );
        }
    }

    public static class IssuerIdPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(1),
                Arguments.of(Integer.MAX_VALUE)
            );
        }
    }

    public static class IssuerIdNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Integer) null),
                Arguments.of(0),
                Arguments.of(-1)
            );
        }
    }

    public static class PinSecInfoPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("9876547800800001"),
                Arguments.of("ABCDEF1234567890"),
                Arguments.of("F")
            );
        }
    }

    public static class PinSecInfoNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(""),
                Arguments.of("GHIJKL"),
                Arguments.of("0123456789abcdefghi"),
                Arguments.of("абв123")
            );
        }
    }

    public static class PinBlockPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("7C0AD4A4C2AF22D9"),
                Arguments.of("0123456789ABCDEF"),
                Arguments.of("FFFFFFFFFFFFFFFF")
            );
        }
    }

    public static class PinBlockNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("123"),
                Arguments.of("GHIJKL1234567890"),
                Arguments.of("0123456789ABCDEFX")
            );
        }
    }
}
