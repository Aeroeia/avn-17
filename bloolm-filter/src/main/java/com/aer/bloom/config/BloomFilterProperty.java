package com.aer.bloom.config;

import lombok.Data;

@Data
public class BloomFilterProperty {

    private String name = "aer-bloom-filter";

    private Long expectedInsertions = 20000L;

    private Double falseProbability = 0.01D;
}
