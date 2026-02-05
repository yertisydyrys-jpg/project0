package edu.narxoz.galactic.dispatcher;

public class Result {
    private final boolean ok;
    private final String reason;

    public Result(boolean ok, String reason) {
        this.ok = ok;
        this.reason = reason;

        // Валидация: если неудача, причина не должна быть пустой
        if (!ok && (reason == null || reason.isEmpty())) {
            throw new IllegalArgumentException("Failure result must have a reason");
        }
    }

    public boolean ok() {
        return ok;
    }

    public String reason() {
        return reason;
    }
}