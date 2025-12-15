package org.solid.lsp.withoutIsp;

public class Bicycle extends Vehicle{

    @Override
    void drive() {
        throw new UnsupportedOperationException("Bicycle has no engine");
    }
}
