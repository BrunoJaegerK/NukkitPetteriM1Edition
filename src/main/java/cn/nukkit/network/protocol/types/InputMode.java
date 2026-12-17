package cn.nukkit.network.protocol.types;

public enum InputMode {

    UNDEFINED(0),
    MOUSE(1),
    TOUCH(2),
    GAME_PAD(3),
    MOTION_CONTROLLER(4),
    /** @since v2259 */
    GAME_PAD_AND_MOUSE(5),
    COUNT(6);

    private final int ordinal;

    private static final InputMode[] VALUES = values();

    InputMode(int ordinal) {
        this.ordinal = ordinal;
    }

    public int getOrdinal() {
        return ordinal;
    }

    public static InputMode fromOrdinal(int ordinal) {
        return VALUES[ordinal];
    }
}
