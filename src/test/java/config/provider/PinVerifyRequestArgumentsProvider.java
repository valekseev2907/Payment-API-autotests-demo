package config.provider;

import jdk.jfr.Description;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class PinVerifyRequestArgumentsProvider {

    public static class CryptTypePositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("ZPK"),
                Arguments.of("DUKPT")
            );
        }
    }

    public static class CryptTypeNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of("TEST")
            );
        }
    }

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
                Arguments.of("1234567890123456789"),
                Arguments.of("999999ABCDEF0000000"),
                Arguments.of(" 9999990000000000000"),
                Arguments.of("9999990000000000000 ")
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
                Arguments.of(-1)
            );
        }
    }

    public static class PinSecInfoPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("98765478008000"),
                Arguments.of("ABCDEF123456"),
                Arguments.of("A")
            );
        }
    }

    public static class PinSecInfoNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(""),
                Arguments.of("!@#$%"),
                Arguments.of("0123456789abcdef0123456789abcdef"),
                Arguments.of(" abcdef"),
                Arguments.of("abcdef ")
            );
        }
    }

    public static class PinBlockPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("7C0AD4A4C2AF22D9"),
                Arguments.of("ABCDEF0123456789")
            );
        }
    }

    public static class PinBlockNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("invalidblock"),
                Arguments.of(" abcdef0123456789"),
                Arguments.of("ABCDEF0123456789 ")
            );
        }
    }
}
