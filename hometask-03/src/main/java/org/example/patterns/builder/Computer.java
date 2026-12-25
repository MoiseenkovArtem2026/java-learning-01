package org.example.patterns.builder;

import java.util.Objects;

public final class Computer {
    private final String processor;
    private final int ramGb;
    private final int storageGb;
    private final boolean wifi;

    private Computer(Builder builder) {
        this.processor = builder.processor;
        this.ramGb = builder.ramGb;
        this.storageGb = builder.storageGb;
        this.wifi = builder.wifi;
    }

    public String getProcessor() { return processor; }
    public int getRamGb() { return ramGb; }
    public int getStorageGb() { return storageGb; }
    public boolean hasWifi() { return wifi; }

    public static class Builder {
        private String processor;
        private int ramGb;
        private int storageGb;
        private boolean wifi;

        public Builder processor(String processor) {
            this.processor = Objects.requireNonNull(processor);
            return this;
        }

        public Builder ramGb(int ramGb) {
            if (ramGb <= 0) throw new IllegalArgumentException("RAM must be positive");
            this.ramGb = ramGb;
            return this;
        }

        public Builder storageGb(int storageGb) {
            if (storageGb <= 0) throw new IllegalArgumentException("Storage must be positive");
            this.storageGb = storageGb;
            return this;
        }

        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Computer build() {
            if (processor == null || processor.isBlank()) {
                throw new IllegalStateException("Processor must be specified");
            }
            if (ramGb == 0 || storageGb == 0) {
                throw new IllegalStateException("RAM and storage must be specified");
            }
            return new Computer(this);
        }
    }
}
