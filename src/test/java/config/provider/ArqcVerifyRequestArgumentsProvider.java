package config.provider;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class ArqcVerifyRequestArgumentsProvider {

    public static class CardNumPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(Long.MIN_VALUE),
                Arguments.of(0L),
                Arguments.of(1L),
                Arguments.of(Long.MAX_VALUE)
            );
        }
    }

    public static class CardNumNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Long) null)
            );
        }
    }

    public static class CardPsnPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(Integer.MIN_VALUE),
                Arguments.of(1),
                Arguments.of(Integer.MAX_VALUE)
            );
        }
    }

    public static class CardPsnNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Integer) null)
            );
        }
    }

    public static class CardTransactionNumPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(Short.MIN_VALUE),
                Arguments.of((short) 0),
                Arguments.of((short) 1),
                Arguments.of(Short.MAX_VALUE)
            );
        }
    }

    public static class CardTransactionNumNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Short) null)
            );
        }
    }

    public static class UnpredictableNumberPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of(Long.MIN_VALUE),
                Arguments.of(0L),
                Arguments.of(1L),
                Arguments.of(Long.MAX_VALUE)
            );
        }
    }

    public static class UnpredictableNumberNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((Long) null)
            );
        }
    }

    public static class CardRawDataPositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("00000000"),
                Arguments.of("ABCDEF0123456789")
            );
        }
    }

    public static class CardRawDataNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("raw-data!@#"),
                Arguments.of("абв123"),
                Arguments.of(" 00000000"),
                Arguments.of("00000000 ")
            );
        }
    }

    public static class CardCertificatePositiveProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of("0000000000000000"),
                Arguments.of("0123456789ABCDEF"),
                Arguments.of("C342193B5F91C978")
            );
        }
    }

    public static class CardCertificateNegativeProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of("short"),
                Arguments.of("invalid_chars!@"),
                Arguments.of(" абв123"),
                Arguments.of("0123456789ABCDEF ")
            );
        }
    }
}