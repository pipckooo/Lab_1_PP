import java.math.BigInteger;

/**
 * Клас LucasNumber описує число Люка:
 * його порядковий номер та значення.
 */
public class LucasNumber {
    private int index;
    private BigInteger value;

    /**
     * Конструктор втсавленням
     * @param index номер числа
     * @param value значення число
     */
    public LucasNumber(int index, BigInteger value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public BigInteger getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "L(" + index + ") = " + value;
    }
}
