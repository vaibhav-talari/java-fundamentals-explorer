package org.java17.explorer;

import java.util.Comparator;
import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

public class PseudoRandomNumGenExample {

	public static void main(String[] args) {

		// List of available algorithms
		RandomGeneratorFactory.all().sorted(Comparator.comparing(RandomGeneratorFactory::name))
				.forEach(factory -> System.out.println(String.format("%s\t%s\t%s\t%s", factory.group(), factory.name(),
						factory.isJumpable(), factory.isSplittable())));

		// printing random gen
		System.out.println(getPseudoInts("L128X1024MixRandom", 100));
	}

	public static IntStream getPseudoInts(String algorithm, int streamSize) {
		// returns an IntStream with size @streamSize of random numbers generated using
		// the @algorithm
		// where the lower bound is 0 and the upper is 100 (exclusive)
		return RandomGeneratorFactory.of(algorithm).create().ints(streamSize, 0, 100);
	}

}
